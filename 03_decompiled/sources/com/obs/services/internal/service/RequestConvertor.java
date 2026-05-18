package com.obs.services.internal.service;

import com.obs.log.ILogger;
import com.obs.log.LoggerBuilder;
import com.obs.services.internal.Constants;
import com.obs.services.internal.IConvertor;
import com.obs.services.internal.IHeaders;
import com.obs.services.internal.RepeatableRequestEntity;
import com.obs.services.internal.RestStorageService;
import com.obs.services.internal.ServiceException;
import com.obs.services.internal.SimpleProgressManager;
import com.obs.services.internal.io.ProgressInputStream;
import com.obs.services.internal.service.AbstractRequestConvertor;
import com.obs.services.internal.utils.Mimetypes;
import com.obs.services.internal.utils.RestUtils;
import com.obs.services.internal.utils.ServiceUtils;
import com.obs.services.model.AppendObjectRequest;
import com.obs.services.model.AuthTypeEnum;
import com.obs.services.model.BucketTypeEnum;
import com.obs.services.model.CopyObjectRequest;
import com.obs.services.model.CopyPartRequest;
import com.obs.services.model.CreateBucketRequest;
import com.obs.services.model.ExtensionBucketPermissionEnum;
import com.obs.services.model.ExtensionObjectPermissionEnum;
import com.obs.services.model.GetObjectRequest;
import com.obs.services.model.InitiateMultipartUploadRequest;
import com.obs.services.model.ListObjectsRequest;
import com.obs.services.model.ListVersionsRequest;
import com.obs.services.model.ModifyObjectRequest;
import com.obs.services.model.ObjectMetadata;
import com.obs.services.model.PutObjectBasicRequest;
import com.obs.services.model.PutObjectRequest;
import com.obs.services.model.RestoreObjectRequest;
import com.obs.services.model.RestoreObjectResult;
import com.obs.services.model.SetObjectMetadataRequest;
import com.obs.services.model.SpecialParamEnum;
import com.obs.services.model.SseCHeader;
import com.obs.services.model.SseKmsHeader;
import com.obs.services.model.UploadPartRequest;
import com.obs.services.model.fs.ListContentSummaryRequest;
import com.obs.services.model.fs.NewBucketRequest;
import com.obs.services.model.fs.WriteFileRequest;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class RequestConvertor extends AclHeaderConvertor {
    private static final ILogger log = LoggerBuilder.getLogger("com.obs.services.ObsClient");

    private long getContentLengthFromFile(PutObjectRequest putObjectRequest, long j, long j2) {
        if (putObjectRequest.getOffset() <= 0 || putObjectRequest.getOffset() >= j2) {
            return (j < 0 || j > j2) ? j2 : j;
        }
        if (j <= 0 || j > j2 - putObjectRequest.getOffset()) {
            j = j2 - putObjectRequest.getOffset();
        }
        try {
            long skip = putObjectRequest.getInput().skip(putObjectRequest.getOffset());
            ILogger iLogger = log;
            if (!iLogger.isDebugEnabled()) {
                return j;
            }
            iLogger.debug((CharSequence) ("Skip " + skip + " bytes; offset : " + putObjectRequest.getOffset()));
            return j;
        } catch (IOException e) {
            ServiceUtils.closeStream(putObjectRequest.getInput());
            throw new ServiceException(e);
        }
    }

    private void selectAllowedHeader(Map<String, String> map, ObjectMetadata objectMetadata) {
        for (Map.Entry<String, Object> entry : objectMetadata.getAllMetadata().entrySet()) {
            String key = entry.getKey();
            if (ServiceUtils.isValid(key)) {
                String trim = key.trim();
                ThreadLocal<Boolean> threadLocal = RestStorageService.CAN_USE_STANDARD_HTTP_HEADERS;
                if ((threadLocal.get() != null && (threadLocal.get() == null || threadLocal.get().booleanValue())) || !Constants.ALLOWED_REQUEST_HTTP_HEADER_METADATA_NAMES.contains(trim.toLowerCase())) {
                    map.put(trim, entry.getValue() == null ? "" : entry.getValue().toString());
                }
            }
        }
    }

    private void setBaseHeaderFromMetadata(String str, Map<String, String> map, ObjectMetadata objectMetadata) {
        IConvertor iConvertor = getIConvertor(str);
        IHeaders iHeaders = getIHeaders(str);
        selectAllowedHeader(map, objectMetadata);
        if (ServiceUtils.isValid(objectMetadata.getContentMd5())) {
            map.put("Content-MD5", objectMetadata.getContentMd5().trim());
        }
        if (ServiceUtils.isValid(objectMetadata.getContentEncoding())) {
            map.put("Content-Encoding", objectMetadata.getContentEncoding().trim());
        }
        if (ServiceUtils.isValid(objectMetadata.getContentDisposition())) {
            map.put("Content-Disposition", objectMetadata.getContentDisposition().trim());
        }
        if (ServiceUtils.isValid(objectMetadata.getCacheControl())) {
            map.put("Cache-Control", objectMetadata.getCacheControl().trim());
        }
        if (ServiceUtils.isValid(objectMetadata.getContentLanguage())) {
            map.put("Content-Language", objectMetadata.getContentLanguage().trim());
        }
        if (ServiceUtils.isValid(objectMetadata.getExpires())) {
            map.put("Expires", objectMetadata.getExpires().trim());
        }
        if (objectMetadata.getObjectStorageClass() != null) {
            putHeader(map, iHeaders.storageClassHeader(), iConvertor.transStorageClass(objectMetadata.getObjectStorageClass()));
        }
        if (objectMetadata.getWebSiteRedirectLocation() != null) {
            putHeader(map, iHeaders.websiteRedirectLocationHeader(), objectMetadata.getWebSiteRedirectLocation());
        }
    }

    public AbstractRequestConvertor.TransResult transAppendObjectRequest(AppendObjectRequest appendObjectRequest) throws ServiceException {
        AbstractRequestConvertor.TransResult transPutObjectRequest = transPutObjectRequest(appendObjectRequest);
        HashMap hashMap = new HashMap();
        hashMap.put(SpecialParamEnum.APPEND.getOriginalStringCode(), "");
        hashMap.put("position", String.valueOf(appendObjectRequest.getPosition()));
        transPutObjectRequest.setParams(hashMap);
        return transPutObjectRequest;
    }

    public void transConditionCopyHeaders(CopyObjectRequest copyObjectRequest, Map<String, String> map, IHeaders iHeaders) {
        if (copyObjectRequest.getIfModifiedSince() != null) {
            putHeader(map, iHeaders.copySourceIfModifiedSinceHeader(), ServiceUtils.formatRfc822Date(copyObjectRequest.getIfModifiedSince()));
        }
        if (copyObjectRequest.getIfUnmodifiedSince() != null) {
            putHeader(map, iHeaders.copySourceIfUnmodifiedSinceHeader(), ServiceUtils.formatRfc822Date(copyObjectRequest.getIfUnmodifiedSince()));
        }
        if (ServiceUtils.isValid(copyObjectRequest.getIfMatchTag())) {
            putHeader(map, iHeaders.copySourceIfMatchHeader(), copyObjectRequest.getIfMatchTag().trim());
        }
        if (ServiceUtils.isValid(copyObjectRequest.getIfNoneMatchTag())) {
            putHeader(map, iHeaders.copySourceIfNoneMatchHeader(), copyObjectRequest.getIfNoneMatchTag().trim());
        }
    }

    public void transConditionGetObjectHeaders(GetObjectRequest getObjectRequest, Map<String, String> map) {
        if (getObjectRequest.getIfModifiedSince() != null) {
            map.put("If-Modified-Since", ServiceUtils.formatRfc822Date(getObjectRequest.getIfModifiedSince()));
        }
        if (getObjectRequest.getIfUnmodifiedSince() != null) {
            map.put("If-Unmodified-Since", ServiceUtils.formatRfc822Date(getObjectRequest.getIfUnmodifiedSince()));
        }
        if (ServiceUtils.isValid(getObjectRequest.getIfMatchTag())) {
            map.put("If-Match", getObjectRequest.getIfMatchTag().trim());
        }
        if (ServiceUtils.isValid(getObjectRequest.getIfNoneMatchTag())) {
            map.put("If-None-Match", getObjectRequest.getIfNoneMatchTag().trim());
        }
        if (getObjectRequest.isAutoUnzipResponse()) {
            return;
        }
        map.put("Accept-Encoding", "identity");
    }

    public AbstractRequestConvertor.TransResult transCopyObjectRequest(CopyObjectRequest copyObjectRequest) throws ServiceException {
        HashMap hashMap = new HashMap();
        IConvertor iConvertor = getIConvertor(copyObjectRequest.getBucketName());
        IHeaders iHeaders = getIHeaders(copyObjectRequest.getBucketName());
        ObjectMetadata objectMetadata = copyObjectRequest.getNewObjectMetadata() == null ? new ObjectMetadata() : copyObjectRequest.getNewObjectMetadata();
        putHeader(hashMap, iHeaders.metadataDirectiveHeader(), copyObjectRequest.isReplaceMetadata() ? Constants.DERECTIVE_REPLACE : Constants.DERECTIVE_COPY);
        if (copyObjectRequest.isReplaceMetadata()) {
            objectMetadata.getAllMetadata().remove(iHeaders.requestIdHeader());
            objectMetadata.getAllMetadata().remove(iHeaders.requestId2Header());
            for (Map.Entry<String, Object> entry : objectMetadata.getAllMetadata().entrySet()) {
                String key = entry.getKey();
                if (ServiceUtils.isValid(key)) {
                    String trim = key.trim();
                    if (!Constants.ALLOWED_REQUEST_HTTP_HEADER_METADATA_NAMES.contains(trim.toLowerCase())) {
                        hashMap.put(trim, entry.getValue() == null ? "" : entry.getValue().toString());
                    }
                }
            }
        }
        setBaseHeaderFromMetadata(copyObjectRequest.getBucketName(), hashMap, objectMetadata);
        if (objectMetadata.getObjectStorageClass() != null) {
            putHeader(hashMap, iHeaders.storageClassHeader(), iConvertor.transStorageClass(objectMetadata.getObjectStorageClass()));
        }
        if (objectMetadata.getWebSiteRedirectLocation() != null) {
            putHeader(hashMap, iHeaders.websiteRedirectLocationHeader(), objectMetadata.getWebSiteRedirectLocation());
        }
        if (copyObjectRequest.getSuccessRedirectLocation() != null) {
            putHeader(hashMap, iHeaders.successRedirectLocationHeader(), copyObjectRequest.getSuccessRedirectLocation());
        }
        transRequestPaymentHeaders(copyObjectRequest, hashMap, iHeaders);
        transExtensionPermissions(copyObjectRequest, hashMap);
        transSseHeaders(copyObjectRequest, hashMap, iHeaders);
        transSseCSourceHeaders(copyObjectRequest.getSseCHeaderSource(), hashMap, iHeaders);
        transConditionCopyHeaders(copyObjectRequest, hashMap, iHeaders);
        String str = RestUtils.encodeUrlString(copyObjectRequest.getSourceBucketName()) + "/" + RestUtils.encodeUrlString(copyObjectRequest.getSourceObjectKey());
        if (ServiceUtils.isValid(copyObjectRequest.getVersionId())) {
            str = str + "?versionId=" + copyObjectRequest.getVersionId().trim();
        }
        putHeader(hashMap, iHeaders.copySourceHeader(), str);
        return new AbstractRequestConvertor.TransResult(hashMap);
    }

    public AbstractRequestConvertor.TransResult transCopyPartRequest(CopyPartRequest copyPartRequest) throws ServiceException {
        HashMap hashMap = new HashMap();
        hashMap.put(Constants.ObsRequestParams.PART_NUMBER, String.valueOf(copyPartRequest.getPartNumber()));
        hashMap.put(Constants.ObsRequestParams.UPLOAD_ID, copyPartRequest.getUploadId());
        HashMap hashMap2 = new HashMap();
        IHeaders iHeaders = getIHeaders(copyPartRequest.getBucketName());
        String str = RestUtils.encodeUrlString(copyPartRequest.getSourceBucketName()) + "/" + RestUtils.encodeUrlString(copyPartRequest.getSourceObjectKey());
        if (ServiceUtils.isValid(copyPartRequest.getVersionId())) {
            str = str + "?versionId=" + copyPartRequest.getVersionId().trim();
        }
        putHeader(hashMap2, iHeaders.copySourceHeader(), str);
        if (copyPartRequest.getByteRangeStart() != null) {
            putHeader(hashMap2, iHeaders.copySourceRangeHeader(), String.format("bytes=%s-%s", copyPartRequest.getByteRangeStart(), copyPartRequest.getByteRangeEnd() != null ? String.valueOf(copyPartRequest.getByteRangeEnd()) : ""));
        }
        transRequestPaymentHeaders(copyPartRequest, hashMap2, iHeaders);
        transSseCHeaders(copyPartRequest.getSseCHeaderDestination(), hashMap2, iHeaders);
        transSseCSourceHeaders(copyPartRequest.getSseCHeaderSource(), hashMap2, iHeaders);
        return new AbstractRequestConvertor.TransResult(hashMap2, hashMap, null);
    }

    public AbstractRequestConvertor.TransResult transCreateBucketRequest(CreateBucketRequest createBucketRequest) throws ServiceException {
        HashMap hashMap = new HashMap();
        IConvertor iConvertor = getIConvertor(createBucketRequest.getBucketName());
        if (createBucketRequest.getBucketStorageClass() != null) {
            putHeader(hashMap, getIHeaders(createBucketRequest.getBucketName()).defaultStorageClassHeader(), iConvertor.transStorageClass(createBucketRequest.getBucketStorageClass()));
        }
        if (createBucketRequest.getEpid() != null) {
            putHeader(hashMap, getIHeaders(createBucketRequest.getBucketName()).epidHeader(), createBucketRequest.getEpid());
        }
        if (createBucketRequest instanceof NewBucketRequest) {
            putHeader(hashMap, getIHeaders(createBucketRequest.getBucketName()).fsFileInterfaceHeader(), "Enabled");
        }
        if (createBucketRequest.getBucketType() != null && BucketTypeEnum.PFS == createBucketRequest.getBucketType()) {
            putHeader(hashMap, getIHeaders(createBucketRequest.getBucketName()).fsFileInterfaceHeader(), "Enabled");
        }
        if (createBucketRequest.getAvailableZone() != null) {
            putHeader(hashMap, getIHeaders(createBucketRequest.getBucketName()).azRedundancyHeader(), createBucketRequest.getAvailableZone().getCode());
        }
        Set<ExtensionBucketPermissionEnum> allGrantPermissions = createBucketRequest.getAllGrantPermissions();
        if (!allGrantPermissions.isEmpty()) {
            for (ExtensionBucketPermissionEnum extensionBucketPermissionEnum : allGrantPermissions) {
                Set<String> domainIdsByGrantPermission = createBucketRequest.getDomainIdsByGrantPermission(extensionBucketPermissionEnum);
                ArrayList arrayList = new ArrayList(domainIdsByGrantPermission.size());
                Iterator<String> it = domainIdsByGrantPermission.iterator();
                while (it.hasNext()) {
                    arrayList.add("id=" + it.next());
                }
                putHeader(hashMap, getHeaderByMethodName(createBucketRequest.getBucketName(), extensionBucketPermissionEnum.getCode()), ServiceUtils.join(arrayList, ","));
            }
        }
        if (createBucketRequest.getExtensionHeaderMap() != null) {
            for (Map.Entry<String, String> entry : createBucketRequest.getExtensionHeaderMap().entrySet()) {
                putHeader(hashMap, entry.getKey(), entry.getValue());
            }
        }
        hashMap.put("Content-Type", Mimetypes.MIMETYPE_XML);
        AbstractRequestConvertor.TransResult transResult = new AbstractRequestConvertor.TransResult(hashMap);
        if (ServiceUtils.isValid(createBucketRequest.getLocation())) {
            String transBucketLoction = iConvertor.transBucketLoction(createBucketRequest.getLocation());
            hashMap.put("Content-Length", String.valueOf(transBucketLoction.length()));
            transResult.setBody(createRequestBody(Mimetypes.MIMETYPE_XML, transBucketLoction));
        }
        return transResult;
    }

    public void transExtensionPermissions(PutObjectBasicRequest putObjectBasicRequest, Map<String, String> map) {
        Set<ExtensionObjectPermissionEnum> allGrantPermissions = putObjectBasicRequest.getAllGrantPermissions();
        if (allGrantPermissions.isEmpty()) {
            return;
        }
        for (ExtensionObjectPermissionEnum extensionObjectPermissionEnum : allGrantPermissions) {
            Set<String> domainIdsByGrantPermission = putObjectBasicRequest.getDomainIdsByGrantPermission(extensionObjectPermissionEnum);
            ArrayList arrayList = new ArrayList(domainIdsByGrantPermission.size());
            Iterator<String> it = domainIdsByGrantPermission.iterator();
            while (it.hasNext()) {
                arrayList.add("id=" + it.next());
            }
            putHeader(map, getHeaderByMethodName(putObjectBasicRequest.getBucketName(), extensionObjectPermissionEnum.getCode()), ServiceUtils.join(arrayList, ","));
        }
    }

    public void transGetObjectParams(GetObjectRequest getObjectRequest, Map<String, String> map) {
        if (getObjectRequest.getReplaceMetadata() != null) {
            if (ServiceUtils.isValid(getObjectRequest.getReplaceMetadata().getCacheControl())) {
                map.put(Constants.ObsRequestParams.RESPONSE_CACHE_CONTROL, getObjectRequest.getReplaceMetadata().getCacheControl());
            }
            if (ServiceUtils.isValid(getObjectRequest.getReplaceMetadata().getContentDisposition())) {
                map.put(Constants.ObsRequestParams.RESPONSE_CONTENT_DISPOSITION, getObjectRequest.getReplaceMetadata().getContentDisposition());
            }
            if (ServiceUtils.isValid(getObjectRequest.getReplaceMetadata().getContentEncoding())) {
                map.put(Constants.ObsRequestParams.RESPONSE_CONTENT_ENCODING, getObjectRequest.getReplaceMetadata().getContentEncoding());
            }
            if (ServiceUtils.isValid(getObjectRequest.getReplaceMetadata().getContentLanguage())) {
                map.put(Constants.ObsRequestParams.RESPONSE_CONTENT_LANGUAGE, getObjectRequest.getReplaceMetadata().getContentLanguage());
            }
            if (ServiceUtils.isValid(getObjectRequest.getReplaceMetadata().getContentType())) {
                map.put(Constants.ObsRequestParams.RESPONSE_CONTENT_TYPE, getObjectRequest.getReplaceMetadata().getContentType());
            }
            if (ServiceUtils.isValid(getObjectRequest.getReplaceMetadata().getExpires())) {
                map.put(Constants.ObsRequestParams.RESPONSE_EXPIRES, getObjectRequest.getReplaceMetadata().getExpires());
            }
        }
        if (ServiceUtils.isValid(getObjectRequest.getImageProcess())) {
            map.put(Constants.ObsRequestParams.X_IMAGE_PROCESS, getObjectRequest.getImageProcess());
        }
        if (getObjectRequest.getVersionId() != null) {
            map.put(Constants.ObsRequestParams.VERSION_ID, getObjectRequest.getVersionId());
        }
        if (getObjectRequest.getCacheOption() != null) {
            map.put(Constants.ObsRequestParams.X_CACHE_CONTROL, getObjectRequest.getCacheOption().getCode() + ", ttl=" + getObjectRequest.getTtl());
        }
    }

    public AbstractRequestConvertor.TransResult transGetObjectRequest(GetObjectRequest getObjectRequest) throws ServiceException {
        HashMap hashMap = new HashMap();
        transSseCHeaders(getObjectRequest.getSseCHeader(), hashMap, getIHeaders(getObjectRequest.getBucketName()));
        transConditionGetObjectHeaders(getObjectRequest, hashMap);
        transRequestPaymentHeaders(getObjectRequest, hashMap, getIHeaders(getObjectRequest.getBucketName()));
        transRangeHeader(getObjectRequest, hashMap);
        HashMap hashMap2 = new HashMap();
        transGetObjectParams(getObjectRequest, hashMap2);
        return new AbstractRequestConvertor.TransResult(hashMap, hashMap2, null);
    }

    public AbstractRequestConvertor.TransResult transInitiateMultipartUploadRequest(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws ServiceException {
        HashMap hashMap = new HashMap();
        IHeaders iHeaders = getIHeaders(initiateMultipartUploadRequest.getBucketName());
        IConvertor iConvertor = getIConvertor(initiateMultipartUploadRequest.getBucketName());
        ObjectMetadata objectMetadata = initiateMultipartUploadRequest.getMetadata() == null ? new ObjectMetadata() : initiateMultipartUploadRequest.getMetadata();
        selectAllowedHeader(hashMap, objectMetadata);
        if (objectMetadata.getObjectStorageClass() != null) {
            putHeader(hashMap, iHeaders.storageClassHeader(), iConvertor.transStorageClass(objectMetadata.getObjectStorageClass()));
        }
        if (ServiceUtils.isValid(objectMetadata.getWebSiteRedirectLocation())) {
            putHeader(hashMap, iHeaders.websiteRedirectLocationHeader(), objectMetadata.getWebSiteRedirectLocation());
        }
        if (ServiceUtils.isValid(initiateMultipartUploadRequest.getSuccessRedirectLocation())) {
            putHeader(hashMap, iHeaders.successRedirectLocationHeader(), initiateMultipartUploadRequest.getSuccessRedirectLocation());
        }
        setBaseHeaderFromMetadata(initiateMultipartUploadRequest.getBucketName(), hashMap, objectMetadata);
        transRequestPaymentHeaders(initiateMultipartUploadRequest, hashMap, iHeaders);
        transExtensionPermissions(initiateMultipartUploadRequest, hashMap);
        transSseHeaders(initiateMultipartUploadRequest, hashMap, iHeaders);
        Object value = objectMetadata.getContentType() == null ? objectMetadata.getValue("Content-Type") : objectMetadata.getContentType();
        if (value == null) {
            value = Mimetypes.getInstance().getMimetype(initiateMultipartUploadRequest.getObjectKey());
        }
        hashMap.put("Content-Type", value.toString().trim());
        HashMap hashMap2 = new HashMap();
        hashMap2.put(SpecialParamEnum.UPLOADS.getOriginalStringCode(), "");
        if (initiateMultipartUploadRequest.getEncodingType() != null) {
            hashMap2.put(Constants.ObsRequestParams.ENCODING_TYPE, initiateMultipartUploadRequest.getEncodingType());
        }
        return new AbstractRequestConvertor.TransResult(hashMap, hashMap2, null);
    }

    public AbstractRequestConvertor.TransResult transListContentSummaryRequest(ListContentSummaryRequest listContentSummaryRequest) {
        HashMap hashMap = new HashMap();
        if (listContentSummaryRequest.getPrefix() != null) {
            hashMap.put(Constants.ObsRequestParams.PREFIX, listContentSummaryRequest.getPrefix());
        }
        if (listContentSummaryRequest.getDelimiter() != null) {
            hashMap.put("delimiter", listContentSummaryRequest.getDelimiter());
        }
        if (listContentSummaryRequest.getMaxKeys() > 0) {
            hashMap.put(Constants.ObsRequestParams.MAX_KEYS, String.valueOf(listContentSummaryRequest.getMaxKeys()));
        }
        if (listContentSummaryRequest.getMarker() != null) {
            hashMap.put(Constants.ObsRequestParams.MARKER, listContentSummaryRequest.getMarker());
        }
        hashMap.put(SpecialParamEnum.LISTCONTENTSUMMARY.getOriginalStringCode(), "");
        HashMap hashMap2 = new HashMap();
        transRequestPaymentHeaders(listContentSummaryRequest, hashMap2, getIHeaders(listContentSummaryRequest.getBucketName()));
        if (listContentSummaryRequest.getListTimeout() > 0) {
            putHeader(hashMap2, getIHeaders(listContentSummaryRequest.getBucketName()).listTimeoutHeader(), String.valueOf(listContentSummaryRequest.getListTimeout()));
        }
        return new AbstractRequestConvertor.TransResult(hashMap2, hashMap, null);
    }

    public AbstractRequestConvertor.TransResult transListObjectsRequest(ListObjectsRequest listObjectsRequest) {
        HashMap hashMap = new HashMap();
        if (listObjectsRequest.getPrefix() != null) {
            hashMap.put(Constants.ObsRequestParams.PREFIX, listObjectsRequest.getPrefix());
        }
        if (listObjectsRequest.getDelimiter() != null) {
            hashMap.put("delimiter", listObjectsRequest.getDelimiter());
        }
        if (listObjectsRequest.getMaxKeys() > 0) {
            hashMap.put(Constants.ObsRequestParams.MAX_KEYS, String.valueOf(listObjectsRequest.getMaxKeys()));
        }
        if (listObjectsRequest.getMarker() != null) {
            hashMap.put(Constants.ObsRequestParams.MARKER, listObjectsRequest.getMarker());
        }
        if (listObjectsRequest.getEncodingType() != null) {
            hashMap.put(Constants.ObsRequestParams.ENCODING_TYPE, listObjectsRequest.getEncodingType());
        }
        HashMap hashMap2 = new HashMap();
        transRequestPaymentHeaders(listObjectsRequest, hashMap2, getIHeaders(listObjectsRequest.getBucketName()));
        if (listObjectsRequest.getListTimeout() > 0) {
            putHeader(hashMap2, getIHeaders(listObjectsRequest.getBucketName()).listTimeoutHeader(), String.valueOf(listObjectsRequest.getListTimeout()));
        }
        return new AbstractRequestConvertor.TransResult(hashMap2, hashMap, null);
    }

    public AbstractRequestConvertor.TransResult transListVersionsRequest(ListVersionsRequest listVersionsRequest) {
        HashMap hashMap = new HashMap();
        hashMap.put(SpecialParamEnum.VERSIONS.getOriginalStringCode(), "");
        if (listVersionsRequest.getPrefix() != null) {
            hashMap.put(Constants.ObsRequestParams.PREFIX, listVersionsRequest.getPrefix());
        }
        if (listVersionsRequest.getDelimiter() != null) {
            hashMap.put("delimiter", listVersionsRequest.getDelimiter());
        }
        if (listVersionsRequest.getMaxKeys() > 0) {
            hashMap.put(Constants.ObsRequestParams.MAX_KEYS, String.valueOf(listVersionsRequest.getMaxKeys()));
        }
        if (listVersionsRequest.getKeyMarker() != null) {
            hashMap.put(Constants.ObsRequestParams.KEY_MARKER, listVersionsRequest.getKeyMarker());
        }
        if (listVersionsRequest.getVersionIdMarker() != null) {
            hashMap.put(Constants.ObsRequestParams.VERSION_ID_MARKER, listVersionsRequest.getVersionIdMarker());
        }
        if (listVersionsRequest.getEncodingType() != null) {
            hashMap.put(Constants.ObsRequestParams.ENCODING_TYPE, listVersionsRequest.getEncodingType());
        }
        HashMap hashMap2 = new HashMap();
        if (listVersionsRequest.getListTimeout() > 0) {
            putHeader(hashMap2, getIHeaders(listVersionsRequest.getBucketName()).listTimeoutHeader(), String.valueOf(listVersionsRequest.getListTimeout()));
        }
        transRequestPaymentHeaders(listVersionsRequest, hashMap2, getIHeaders(listVersionsRequest.getBucketName()));
        return new AbstractRequestConvertor.TransResult(hashMap2, hashMap, null);
    }

    public AbstractRequestConvertor.TransResult transModifyObjectRequest(ModifyObjectRequest modifyObjectRequest) throws ServiceException {
        AbstractRequestConvertor.TransResult transPutObjectRequest = transPutObjectRequest(modifyObjectRequest);
        if (modifyObjectRequest.getPosition() > 0) {
            HashMap hashMap = new HashMap();
            hashMap.put(SpecialParamEnum.MODIFY.getOriginalStringCode(), "");
            hashMap.put("position", String.valueOf(modifyObjectRequest.getPosition()));
            transPutObjectRequest.setParams(hashMap);
        }
        return transPutObjectRequest;
    }

    public AbstractRequestConvertor.TransResult transPutObjectRequest(PutObjectRequest putObjectRequest) throws ServiceException {
        HashMap hashMap = new HashMap();
        IHeaders iHeaders = getIHeaders(putObjectRequest.getBucketName());
        ObjectMetadata objectMetadata = putObjectRequest.getMetadata() == null ? new ObjectMetadata() : putObjectRequest.getMetadata();
        setBaseHeaderFromMetadata(putObjectRequest.getBucketName(), hashMap, objectMetadata);
        if (putObjectRequest.getExpires() >= 0) {
            putHeader(hashMap, iHeaders.expiresHeader(), String.valueOf(putObjectRequest.getExpires()));
        }
        if (putObjectRequest.getSuccessRedirectLocation() != null) {
            putHeader(hashMap, iHeaders.successRedirectLocationHeader(), putObjectRequest.getSuccessRedirectLocation());
        }
        transRequestPaymentHeaders(putObjectRequest, hashMap, iHeaders);
        transExtensionPermissions(putObjectRequest, hashMap);
        transSseHeaders(putObjectRequest, hashMap, iHeaders);
        Object value = objectMetadata.getContentType() == null ? objectMetadata.getValue("Content-Type") : objectMetadata.getContentType();
        if (value == null) {
            value = Mimetypes.getInstance().getMimetype(putObjectRequest.getObjectKey());
        }
        Object contentLength = objectMetadata.getContentLength();
        if (contentLength == null) {
            contentLength = objectMetadata.getValue("Content-Length");
        }
        long parseLong = contentLength == null ? -1L : Long.parseLong(contentLength.toString());
        if (putObjectRequest.getFile() != null) {
            if (Mimetypes.MIMETYPE_OCTET_STREAM.equals(value)) {
                value = Mimetypes.getInstance().getMimetype(putObjectRequest.getFile());
            }
            Object obj = value;
            long length = putObjectRequest.getFile().length();
            try {
                putObjectRequest.setInput(new FileInputStream(putObjectRequest.getFile()));
                parseLong = getContentLengthFromFile(putObjectRequest, parseLong, length);
                value = obj;
            } catch (FileNotFoundException unused) {
                throw new IllegalArgumentException("File doesnot exist");
            }
        }
        String trim = value.toString().trim();
        hashMap.put("Content-Type", trim);
        if (parseLong > -1) {
            putHeader(hashMap, "Content-Length", String.valueOf(parseLong));
        }
        if (putObjectRequest.getInput() != null && putObjectRequest.getProgressListener() != null) {
            putObjectRequest.setInput(new ProgressInputStream(putObjectRequest.getInput(), new SimpleProgressManager(parseLong, 0L, putObjectRequest.getProgressListener(), putObjectRequest.getProgressInterval() > 0 ? putObjectRequest.getProgressInterval() : 102400L)));
        }
        return new AbstractRequestConvertor.TransResult(hashMap, putObjectRequest.getInput() == null ? null : new RepeatableRequestEntity(putObjectRequest.getInput(), trim, parseLong, this.obsProperties));
    }

    public void transRangeHeader(GetObjectRequest getObjectRequest, Map<String, String> map) {
        String str;
        String str2;
        if (getObjectRequest.getRangeStart() != null) {
            ServiceUtils.assertParameterNotNegative(getObjectRequest.getRangeStart().longValue(), "start range should not be negative.");
            str = String.valueOf(getObjectRequest.getRangeStart());
        } else {
            str = "";
        }
        if (getObjectRequest.getRangeEnd() != null) {
            ServiceUtils.assertParameterNotNegative(getObjectRequest.getRangeEnd().longValue(), "end range should not be negative.");
            str2 = String.valueOf(getObjectRequest.getRangeEnd());
        } else {
            str2 = "";
        }
        if (getObjectRequest.getRangeStart() != null && getObjectRequest.getRangeEnd() != null && getObjectRequest.getRangeStart().longValue() > getObjectRequest.getRangeEnd().longValue()) {
            throw new IllegalArgumentException("start must be less than end.");
        }
        if ("".equals(str) && "".equals(str2)) {
            return;
        }
        map.put("Range", String.format("bytes=%s-%s", str, str2));
    }

    public RestoreObjectRequest.RestoreObjectStatus transRestoreObjectResultToRestoreObjectStatus(RestoreObjectResult restoreObjectResult) {
        RestoreObjectRequest.RestoreObjectStatus valueOf = RestoreObjectRequest.RestoreObjectStatus.valueOf(restoreObjectResult.getStatusCode());
        valueOf.setResponseHeaders(restoreObjectResult.getResponseHeaders());
        valueOf.setStatusCode(restoreObjectResult.getStatusCode());
        return valueOf;
    }

    public AbstractRequestConvertor.TransResult transSetObjectMetadataRequest(SetObjectMetadataRequest setObjectMetadataRequest) throws ServiceException {
        HashMap hashMap = new HashMap();
        IHeaders iHeaders = getIHeaders(setObjectMetadataRequest.getBucketName());
        IConvertor iConvertor = getIConvertor(setObjectMetadataRequest.getBucketName());
        Iterator<Map.Entry<String, String>> it = setObjectMetadataRequest.getAllUserMetadata().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            if (ServiceUtils.isValid(key)) {
                hashMap.put(key.trim(), next.getValue() != null ? next.getValue() : "");
            }
        }
        if (setObjectMetadataRequest.getObjectStorageClass() != null) {
            putHeader(hashMap, iHeaders.storageClassHeader(), iConvertor.transStorageClass(setObjectMetadataRequest.getObjectStorageClass()));
        }
        if (setObjectMetadataRequest.getWebSiteRedirectLocation() != null) {
            putHeader(hashMap, iHeaders.websiteRedirectLocationHeader(), setObjectMetadataRequest.getWebSiteRedirectLocation());
        }
        if (setObjectMetadataRequest.getContentDisposition() != null) {
            putHeader(hashMap, "Content-Disposition", setObjectMetadataRequest.getContentDisposition());
        }
        if (setObjectMetadataRequest.getContentEncoding() != null) {
            putHeader(hashMap, "Content-Encoding", setObjectMetadataRequest.getContentEncoding());
        }
        if (setObjectMetadataRequest.getContentLanguage() != null) {
            putHeader(hashMap, "Content-Language", setObjectMetadataRequest.getContentLanguage());
        }
        if (setObjectMetadataRequest.getContentType() != null) {
            putHeader(hashMap, "Content-Type", setObjectMetadataRequest.getContentType());
        }
        if (setObjectMetadataRequest.getCacheControl() != null) {
            putHeader(hashMap, "Cache-Control", setObjectMetadataRequest.getCacheControl());
        }
        if (setObjectMetadataRequest.getExpires() != null) {
            putHeader(hashMap, "Expires", setObjectMetadataRequest.getExpires());
        }
        transRequestPaymentHeaders(setObjectMetadataRequest, hashMap, iHeaders);
        putHeader(hashMap, iHeaders.metadataDirectiveHeader(), setObjectMetadataRequest.isRemoveUnset() ? Constants.DERECTIVE_REPLACE : Constants.DERECTIVE_REPLACE_NEW);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(SpecialParamEnum.METADATA.getOriginalStringCode(), "");
        if (setObjectMetadataRequest.getVersionId() != null) {
            hashMap2.put(Constants.ObsRequestParams.VERSION_ID, setObjectMetadataRequest.getVersionId());
        }
        return new AbstractRequestConvertor.TransResult(hashMap, hashMap2, null);
    }

    public void transSseCHeaders(SseCHeader sseCHeader, Map<String, String> map, IHeaders iHeaders) throws ServiceException {
        if (sseCHeader == null) {
            return;
        }
        putHeader(map, iHeaders.sseCHeader(), ServiceUtils.toValid(sseCHeader.getSSEAlgorithm().getCode()));
        if (sseCHeader.getSseCKeyBase64() != null) {
            try {
                putHeader(map, iHeaders.sseCKeyHeader(), sseCHeader.getSseCKeyBase64());
                putHeader(map, iHeaders.sseCKeyMd5Header(), ServiceUtils.toBase64(ServiceUtils.computeMD5Hash(ServiceUtils.fromBase64(sseCHeader.getSseCKeyBase64()))));
                return;
            } catch (IOException e) {
                throw new IllegalStateException("fail to read sseCkey", e);
            } catch (NoSuchAlgorithmException e2) {
                throw new IllegalStateException("fail to read sseCkey", e2);
            }
        }
        if (sseCHeader.getSseCKey() == null || sseCHeader.getSseCKey().length <= 0) {
            return;
        }
        try {
            byte[] sseCKey = sseCHeader.getSseCKey();
            putHeader(map, iHeaders.sseCKeyHeader(), ServiceUtils.toBase64(sseCKey));
            putHeader(map, iHeaders.sseCKeyMd5Header(), ServiceUtils.toBase64(ServiceUtils.computeMD5Hash(sseCKey)));
        } catch (IOException e3) {
            throw new IllegalStateException("fail to read sseCkey", e3);
        } catch (NoSuchAlgorithmException e4) {
            throw new IllegalStateException("fail to read sseCkey", e4);
        }
    }

    public void transSseCSourceHeaders(SseCHeader sseCHeader, Map<String, String> map, IHeaders iHeaders) throws ServiceException {
        if (sseCHeader != null) {
            putHeader(map, iHeaders.copySourceSseCHeader(), ServiceUtils.toValid(sseCHeader.getSSEAlgorithm().getCode()));
            if (sseCHeader.getSseCKeyBase64() != null) {
                try {
                    putHeader(map, iHeaders.copySourceSseCKeyHeader(), sseCHeader.getSseCKeyBase64());
                    putHeader(map, iHeaders.copySourceSseCKeyMd5Header(), ServiceUtils.toBase64(ServiceUtils.computeMD5Hash(ServiceUtils.fromBase64(sseCHeader.getSseCKeyBase64()))));
                    return;
                } catch (IOException e) {
                    throw new IllegalStateException("fail to read sseCkey", e);
                } catch (NoSuchAlgorithmException e2) {
                    throw new IllegalStateException("fail to read sseCkey", e2);
                }
            }
            if (sseCHeader.getSseCKey() == null || sseCHeader.getSseCKey().length <= 0) {
                return;
            }
            try {
                byte[] sseCKey = sseCHeader.getSseCKey();
                putHeader(map, iHeaders.copySourceSseCKeyHeader(), ServiceUtils.toBase64(sseCKey));
                putHeader(map, iHeaders.copySourceSseCKeyMd5Header(), ServiceUtils.toBase64(ServiceUtils.computeMD5Hash(sseCKey)));
            } catch (IOException e3) {
                throw new IllegalStateException("fail to read sseCkey", e3);
            } catch (NoSuchAlgorithmException e4) {
                throw new IllegalStateException("fail to read sseCkey", e4);
            }
        }
    }

    public void transSseHeaders(PutObjectBasicRequest putObjectBasicRequest, Map<String, String> map, IHeaders iHeaders) throws ServiceException {
        if (putObjectBasicRequest.getSseCHeader() != null) {
            transSseCHeaders(putObjectBasicRequest.getSseCHeader(), map, iHeaders);
        } else if (putObjectBasicRequest.getSseKmsHeader() != null) {
            transSseKmsHeaders(putObjectBasicRequest.getSseKmsHeader(), map, iHeaders, putObjectBasicRequest.getBucketName());
        }
    }

    public void transSseKmsHeaders(SseKmsHeader sseKmsHeader, Map<String, String> map, IHeaders iHeaders, String str) {
        String code;
        if (sseKmsHeader == null) {
            return;
        }
        if (getProviderCredentials().getLocalAuthType(str) != AuthTypeEnum.OBS) {
            code = "aws:" + sseKmsHeader.getSSEAlgorithm().getCode();
        } else {
            code = sseKmsHeader.getSSEAlgorithm().getCode();
        }
        putHeader(map, iHeaders.sseKmsHeader(), ServiceUtils.toValid(code));
        if (ServiceUtils.isValid(sseKmsHeader.getKmsKeyId())) {
            putHeader(map, iHeaders.sseKmsKeyHeader(), sseKmsHeader.getKmsKeyId());
        }
        if (ServiceUtils.isValid(sseKmsHeader.getProjectId())) {
            putHeader(map, iHeaders.sseKmsProjectIdHeader(), sseKmsHeader.getProjectId());
        }
    }

    public AbstractRequestConvertor.TransResult transUploadPartRequest(UploadPartRequest uploadPartRequest) throws ServiceException {
        long longValue;
        HashMap hashMap = new HashMap();
        hashMap.put(Constants.ObsRequestParams.PART_NUMBER, String.valueOf(uploadPartRequest.getPartNumber()));
        hashMap.put(Constants.ObsRequestParams.UPLOAD_ID, uploadPartRequest.getUploadId());
        HashMap hashMap2 = new HashMap();
        IHeaders iHeaders = getIHeaders(uploadPartRequest.getBucketName());
        if (ServiceUtils.isValid(uploadPartRequest.getContentMd5())) {
            hashMap2.put("Content-MD5", uploadPartRequest.getContentMd5().trim());
        }
        transRequestPaymentHeaders(uploadPartRequest, hashMap2, iHeaders);
        transSseCHeaders(uploadPartRequest.getSseCHeader(), hashMap2, iHeaders);
        if (uploadPartRequest.getFile() != null) {
            long length = uploadPartRequest.getFile().length();
            long offset = (uploadPartRequest.getOffset() < 0 || uploadPartRequest.getOffset() >= length) ? 0L : uploadPartRequest.getOffset();
            longValue = (uploadPartRequest.getPartSize() == null || uploadPartRequest.getPartSize().longValue() <= 0 || uploadPartRequest.getPartSize().longValue() > length - offset) ? length - offset : uploadPartRequest.getPartSize().longValue();
            try {
                if (uploadPartRequest.isAttachMd5() && !ServiceUtils.isValid(uploadPartRequest.getContentMd5())) {
                    hashMap2.put("Content-MD5", ServiceUtils.toBase64(ServiceUtils.computeMD5Hash(new FileInputStream(uploadPartRequest.getFile()), longValue, offset)));
                }
                uploadPartRequest.setInput(new FileInputStream(uploadPartRequest.getFile()));
                long skip = uploadPartRequest.getInput().skip(offset);
                ILogger iLogger = log;
                if (iLogger.isDebugEnabled()) {
                    iLogger.debug((CharSequence) ("Skip " + skip + " bytes; offset : " + offset));
                }
            } catch (Exception e) {
                ServiceUtils.closeStream(uploadPartRequest.getInput());
                throw new ServiceException(e);
            }
        } else {
            longValue = (uploadPartRequest.getInput() == null || uploadPartRequest.getPartSize() == null || uploadPartRequest.getPartSize().longValue() <= 0) ? -1L : uploadPartRequest.getPartSize().longValue();
        }
        if (uploadPartRequest.getInput() != null && uploadPartRequest.getProgressListener() != null) {
            uploadPartRequest.setInput(new ProgressInputStream(uploadPartRequest.getInput(), new SimpleProgressManager(longValue, 0L, uploadPartRequest.getProgressListener(), uploadPartRequest.getProgressInterval() > 0 ? uploadPartRequest.getProgressInterval() : 102400L)));
        }
        String mimetype = Mimetypes.getInstance().getMimetype(uploadPartRequest.getObjectKey());
        hashMap2.put("Content-Type", mimetype);
        if (longValue > -1) {
            putHeader(hashMap2, "Content-Length", String.valueOf(longValue));
        }
        return new AbstractRequestConvertor.TransResult(hashMap2, hashMap, uploadPartRequest.getInput() == null ? null : new RepeatableRequestEntity(uploadPartRequest.getInput(), mimetype, longValue, this.obsProperties));
    }

    public AbstractRequestConvertor.TransResult transWriteFileRequest(WriteFileRequest writeFileRequest) throws ServiceException {
        AbstractRequestConvertor.TransResult transPutObjectRequest = transPutObjectRequest(writeFileRequest);
        if (writeFileRequest.getPosition() > 0) {
            HashMap hashMap = new HashMap();
            hashMap.put(SpecialParamEnum.MODIFY.getOriginalStringCode(), "");
            hashMap.put("position", String.valueOf(writeFileRequest.getPosition()));
            transPutObjectRequest.setParams(hashMap);
        }
        return transPutObjectRequest;
    }
}
