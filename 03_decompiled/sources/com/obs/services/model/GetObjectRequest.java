package com.obs.services.model;

import com.obs.services.internal.utils.ServiceUtils;
import java.util.Date;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GetObjectRequest extends GetObjectMetadataRequest {
    private boolean autoUnzipResponse;
    private CacheOptionEnum cacheOption;
    private String ifMatchTag;
    private Date ifModifiedSince;
    private String ifNoneMatchTag;
    private Date ifUnmodifiedSince;
    private String imageProcess;
    private long progressInterval;
    private ProgressListener progressListener;
    private Long rangeEnd;
    private Long rangeStart;
    private ObjectRepleaceMetadata replaceMetadata;
    private Map<String, String> requestParameters;
    private long ttl;

    public GetObjectRequest() {
        this.httpMethod = HttpMethodEnum.GET;
        this.progressInterval = 102400L;
        this.autoUnzipResponse = false;
    }

    public CacheOptionEnum getCacheOption() {
        return this.cacheOption;
    }

    public String getIfMatchTag() {
        return this.ifMatchTag;
    }

    public Date getIfModifiedSince() {
        return ServiceUtils.cloneDateIgnoreNull(this.ifModifiedSince);
    }

    public String getIfNoneMatchTag() {
        return this.ifNoneMatchTag;
    }

    public Date getIfUnmodifiedSince() {
        return ServiceUtils.cloneDateIgnoreNull(this.ifUnmodifiedSince);
    }

    public String getImageProcess() {
        return this.imageProcess;
    }

    public long getProgressInterval() {
        return this.progressInterval;
    }

    public ProgressListener getProgressListener() {
        return this.progressListener;
    }

    public Long getRangeEnd() {
        return this.rangeEnd;
    }

    public Long getRangeStart() {
        return this.rangeStart;
    }

    public ObjectRepleaceMetadata getReplaceMetadata() {
        return this.replaceMetadata;
    }

    public Map<String, String> getRequestParameters() {
        return this.requestParameters;
    }

    @Override // com.obs.services.model.GetObjectMetadataRequest
    public SseCHeader getSseCHeader() {
        return this.sseCHeader;
    }

    public long getTtl() {
        return this.ttl;
    }

    @Override // com.obs.services.model.GetObjectMetadataRequest
    public String getVersionId() {
        return this.versionId;
    }

    public boolean isAutoUnzipResponse() {
        return this.autoUnzipResponse;
    }

    @Override // com.obs.services.model.BaseObjectRequest
    public boolean isEncodeHeaders() {
        return this.encodeHeaders;
    }

    public void setAutoUnzipResponse(boolean z) {
        this.autoUnzipResponse = z;
    }

    public void setCacheOption(CacheOptionEnum cacheOptionEnum) {
        this.cacheOption = cacheOptionEnum;
    }

    public void setIfMatchTag(String str) {
        this.ifMatchTag = str;
    }

    public void setIfModifiedSince(Date date) {
        this.ifModifiedSince = ServiceUtils.cloneDateIgnoreNull(date);
    }

    public void setIfNoneMatchTag(String str) {
        this.ifNoneMatchTag = str;
    }

    public void setIfUnmodifiedSince(Date date) {
        this.ifUnmodifiedSince = ServiceUtils.cloneDateIgnoreNull(date);
    }

    public void setImageProcess(String str) {
        this.imageProcess = str;
    }

    @Override // com.obs.services.model.BaseObjectRequest
    public void setIsEncodeHeaders(boolean z) {
        this.encodeHeaders = z;
    }

    public void setProgressInterval(long j) {
        this.progressInterval = j;
    }

    public void setProgressListener(ProgressListener progressListener) {
        this.progressListener = progressListener;
    }

    public void setRangeEnd(Long l) {
        this.rangeEnd = l;
    }

    public void setRangeStart(Long l) {
        this.rangeStart = l;
    }

    public void setReplaceMetadata(ObjectRepleaceMetadata objectRepleaceMetadata) {
        this.replaceMetadata = objectRepleaceMetadata;
    }

    public void setRequestParameters(Map<String, String> map) {
        this.requestParameters = map;
    }

    @Override // com.obs.services.model.GetObjectMetadataRequest
    public void setSseCHeader(SseCHeader sseCHeader) {
        this.sseCHeader = sseCHeader;
    }

    public void setTtl(long j) {
        if (j < 0 || j > 259200) {
            j = 86400;
        }
        this.ttl = j;
    }

    @Override // com.obs.services.model.GetObjectMetadataRequest
    public void setVersionId(String str) {
        this.versionId = str;
    }

    @Override // com.obs.services.model.GetObjectMetadataRequest, com.obs.services.model.BaseObjectRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "GetObjectRequest [bucketName=" + this.bucketName + ", objectKey=" + this.objectKey + ", rangeStart=" + this.rangeStart + ", rangeEnd=" + this.rangeEnd + ", versionId=" + this.versionId + ", replaceMetadata=" + this.replaceMetadata + ", isEncodeHeaders=" + this.encodeHeaders + ", sseCHeader=" + this.sseCHeader + ", ifModifiedSince=" + this.ifModifiedSince + ", ifUnmodifiedSince=" + this.ifUnmodifiedSince + ", ifMatchTag=" + this.ifMatchTag + ", ifNoneMatchTag=" + this.ifNoneMatchTag + ", imageProcess=" + this.imageProcess + ", autoUnzipResponse=" + this.autoUnzipResponse + "]";
    }

    public GetObjectRequest(String str, String str2) {
        this.httpMethod = HttpMethodEnum.GET;
        this.progressInterval = 102400L;
        this.autoUnzipResponse = false;
        this.bucketName = str;
        this.objectKey = str2;
    }

    public GetObjectRequest(String str, String str2, String str3) {
        this.httpMethod = HttpMethodEnum.GET;
        this.progressInterval = 102400L;
        this.autoUnzipResponse = false;
        this.bucketName = str;
        this.objectKey = str2;
        this.versionId = str3;
    }
}
