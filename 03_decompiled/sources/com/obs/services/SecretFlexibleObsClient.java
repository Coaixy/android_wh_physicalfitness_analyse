package com.obs.services;

import com.obs.services.exception.ObsException;
import com.obs.services.model.AbortMultipartUploadRequest;
import com.obs.services.model.AccessControlList;
import com.obs.services.model.CompleteMultipartUploadRequest;
import com.obs.services.model.CompleteMultipartUploadResult;
import com.obs.services.model.CopyObjectRequest;
import com.obs.services.model.CopyObjectResult;
import com.obs.services.model.CopyPartRequest;
import com.obs.services.model.CopyPartResult;
import com.obs.services.model.DeleteObjectsRequest;
import com.obs.services.model.DeleteObjectsResult;
import com.obs.services.model.GetObjectMetadataRequest;
import com.obs.services.model.GetObjectRequest;
import com.obs.services.model.HeaderResponse;
import com.obs.services.model.InitiateMultipartUploadRequest;
import com.obs.services.model.InitiateMultipartUploadResult;
import com.obs.services.model.ListMultipartUploadsRequest;
import com.obs.services.model.ListObjectsRequest;
import com.obs.services.model.ListPartsRequest;
import com.obs.services.model.ListPartsResult;
import com.obs.services.model.ListVersionsRequest;
import com.obs.services.model.ListVersionsResult;
import com.obs.services.model.MultipartUploadListing;
import com.obs.services.model.ObjectListing;
import com.obs.services.model.ObjectMetadata;
import com.obs.services.model.ObsObject;
import com.obs.services.model.OptionsInfoRequest;
import com.obs.services.model.OptionsInfoResult;
import com.obs.services.model.PutObjectRequest;
import com.obs.services.model.PutObjectResult;
import com.obs.services.model.RestoreObjectRequest;
import com.obs.services.model.UploadPartRequest;
import com.obs.services.model.UploadPartResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SecretFlexibleObsClient extends SecretFlexibleBucketObsClient {
    public SecretFlexibleObsClient(ObsConfiguration obsConfiguration) {
        this("", "", obsConfiguration);
    }

    public HeaderResponse abortMultipartUpload(AbortMultipartUploadRequest abortMultipartUploadRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(abortMultipartUploadRequest.getBucketName(), str, str2);
        try {
            return super.abortMultipartUpload(abortMultipartUploadRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest completeMultipartUploadRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(completeMultipartUploadRequest.getBucketName(), str, str2);
        try {
            return super.completeMultipartUpload(completeMultipartUploadRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public CopyObjectResult copyObject(CopyObjectRequest copyObjectRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(copyObjectRequest.getBucketName(), str, str2);
        try {
            return super.copyObject(copyObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public CopyPartResult copyPart(CopyPartRequest copyPartRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(copyPartRequest.getSourceBucketName(), str, str2);
        try {
            return super.copyPart(copyPartRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public HeaderResponse deleteObject(String str, String str2, String str3, String str4, String str5) throws ObsException {
        setContextProviderCredentials(str, str4, str5);
        try {
            return super.deleteObject(str, str2, str3);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public DeleteObjectsResult deleteObjects(DeleteObjectsRequest deleteObjectsRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(deleteObjectsRequest.getBucketName(), str, str2);
        try {
            return super.deleteObjects(deleteObjectsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ObsObject getObject(GetObjectRequest getObjectRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(getObjectRequest.getBucketName(), str, str2);
        try {
            return super.getObject(getObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public AccessControlList getObjectAcl(String str, String str2, String str3, String str4, String str5) throws ObsException {
        setContextProviderCredentials(str, str4, str5);
        try {
            return super.getObjectAcl(str, str2, str3);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ObjectMetadata getObjectMetadata(GetObjectMetadataRequest getObjectMetadataRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(getObjectMetadataRequest.getBucketName(), str, str2);
        try {
            return super.getObjectMetadata(getObjectMetadataRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest initiateMultipartUploadRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(initiateMultipartUploadRequest.getBucketName(), str, str2);
        try {
            return super.initiateMultipartUpload(initiateMultipartUploadRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public MultipartUploadListing listMultipartUploads(ListMultipartUploadsRequest listMultipartUploadsRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(listMultipartUploadsRequest.getBucketName(), str, str2);
        try {
            return super.listMultipartUploads(listMultipartUploadsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ObjectListing listObjects(ListObjectsRequest listObjectsRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(listObjectsRequest.getBucketName(), str, str2);
        try {
            return super.listObjects(listObjectsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListPartsResult listParts(ListPartsRequest listPartsRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(listPartsRequest.getBucketName(), str, str2);
        try {
            return super.listParts(listPartsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    @Deprecated
    public ListVersionsResult listVersions(String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8) throws ObsException {
        setContextProviderCredentials(str, str7, str8);
        try {
            return super.listVersions(str, str2, str3, str4, str5, j, str6);
        } finally {
            clearContextProviderCredentials();
        }
    }

    @Deprecated
    public OptionsInfoResult optionsObject(String str, String str2, OptionsInfoRequest optionsInfoRequest, String str3, String str4) throws ObsException {
        setContextProviderCredentials(str, str3, str4);
        try {
            return super.optionsObject(str, str2, optionsInfoRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public PutObjectResult putObject(PutObjectRequest putObjectRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(putObjectRequest.getBucketName(), str, str2);
        try {
            return super.putObject(putObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public RestoreObjectRequest.RestoreObjectStatus restoreObject(RestoreObjectRequest restoreObjectRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(restoreObjectRequest.getBucketName(), str, str2);
        try {
            return super.restoreObject(restoreObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    @Deprecated
    public HeaderResponse setObjectAcl(String str, String str2, String str3, AccessControlList accessControlList, String str4, String str5, String str6) throws ObsException {
        setContextProviderCredentials(str, str5, str6);
        try {
            return super.setObjectAcl(str, str2, str3, accessControlList, str4);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public UploadPartResult uploadPart(UploadPartRequest uploadPartRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(uploadPartRequest.getBucketName(), str, str2);
        try {
            return super.uploadPart(uploadPartRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public SecretFlexibleObsClient(String str) {
        this("", "", str);
    }

    public SecretFlexibleObsClient(String str, String str2, ObsConfiguration obsConfiguration) {
        super(str, str2, obsConfiguration);
    }

    public SecretFlexibleObsClient(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    public SecretFlexibleObsClient(String str, String str2, String str3, ObsConfiguration obsConfiguration) {
        super(str, str2, str3, obsConfiguration);
    }

    public HeaderResponse abortMultipartUpload(AbortMultipartUploadRequest abortMultipartUploadRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(abortMultipartUploadRequest.getBucketName(), str, str2, str3);
        try {
            return super.abortMultipartUpload(abortMultipartUploadRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest completeMultipartUploadRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(completeMultipartUploadRequest.getBucketName(), str, str2, str3);
        try {
            return super.completeMultipartUpload(completeMultipartUploadRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public CopyObjectResult copyObject(CopyObjectRequest copyObjectRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(copyObjectRequest.getBucketName(), str, str2, str3);
        try {
            return super.copyObject(copyObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public CopyPartResult copyPart(CopyPartRequest copyPartRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(copyPartRequest.getSourceBucketName(), str, str2, str3);
        try {
            return super.copyPart(copyPartRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public HeaderResponse deleteObject(String str, String str2, String str3, String str4, String str5, String str6) throws ObsException {
        setContextProviderCredentials(str, str4, str5, str6);
        try {
            return super.deleteObject(str, str2, str3);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public DeleteObjectsResult deleteObjects(DeleteObjectsRequest deleteObjectsRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(deleteObjectsRequest.getBucketName(), str, str2, str3);
        try {
            return super.deleteObjects(deleteObjectsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ObsObject getObject(GetObjectRequest getObjectRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(getObjectRequest.getBucketName(), str, str2, str3);
        try {
            return super.getObject(getObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public AccessControlList getObjectAcl(String str, String str2, String str3, String str4, String str5, String str6) throws ObsException {
        setContextProviderCredentials(str, str4, str5, str6);
        try {
            return super.getObjectAcl(str, str2, str3);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ObjectMetadata getObjectMetadata(GetObjectMetadataRequest getObjectMetadataRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(getObjectMetadataRequest.getBucketName(), str, str2, str3);
        try {
            return super.getObjectMetadata(getObjectMetadataRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest initiateMultipartUploadRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(initiateMultipartUploadRequest.getBucketName(), str, str2, str3);
        try {
            return super.initiateMultipartUpload(initiateMultipartUploadRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public MultipartUploadListing listMultipartUploads(ListMultipartUploadsRequest listMultipartUploadsRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(listMultipartUploadsRequest.getBucketName(), str, str2, str3);
        try {
            return super.listMultipartUploads(listMultipartUploadsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ObjectListing listObjects(ListObjectsRequest listObjectsRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(listObjectsRequest.getBucketName(), str, str2, str3);
        try {
            return super.listObjects(listObjectsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListPartsResult listParts(ListPartsRequest listPartsRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(listPartsRequest.getBucketName(), str, str2, str3);
        try {
            return super.listParts(listPartsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    @Deprecated
    public ListVersionsResult listVersions(String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8, String str9) throws ObsException {
        setContextProviderCredentials(str, str7, str8, str9);
        try {
            return super.listVersions(str, str2, str3, str4, str5, j, str6);
        } finally {
            clearContextProviderCredentials();
        }
    }

    @Deprecated
    public OptionsInfoResult optionsObject(String str, String str2, OptionsInfoRequest optionsInfoRequest, String str3, String str4, String str5) throws ObsException {
        setContextProviderCredentials(str, str3, str4, str5);
        try {
            return super.optionsObject(str, str2, optionsInfoRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public PutObjectResult putObject(PutObjectRequest putObjectRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(putObjectRequest.getBucketName(), str, str2, str3);
        try {
            return super.putObject(putObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public RestoreObjectRequest.RestoreObjectStatus restoreObject(RestoreObjectRequest restoreObjectRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(restoreObjectRequest.getBucketName(), str, str2, str3);
        try {
            return super.restoreObject(restoreObjectRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    @Deprecated
    public HeaderResponse setObjectAcl(String str, String str2, String str3, AccessControlList accessControlList, String str4, String str5, String str6, String str7) throws ObsException {
        setContextProviderCredentials(str, str5, str6, str7);
        try {
            return super.setObjectAcl(str, str2, str3, accessControlList, str4);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public UploadPartResult uploadPart(UploadPartRequest uploadPartRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(uploadPartRequest.getBucketName(), str, str2, str3);
        try {
            return super.uploadPart(uploadPartRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public SecretFlexibleObsClient(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
    }

    public HeaderResponse deleteObject(String str, String str2, String str3, String str4) throws ObsException {
        setContextProviderCredentials(str, str3, str4);
        try {
            return super.deleteObject(str, str2);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public AccessControlList getObjectAcl(String str, String str2, String str3, String str4) throws ObsException {
        setContextProviderCredentials(str, str3, str4);
        try {
            return super.getObjectAcl(str, str2);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListVersionsResult listVersions(ListVersionsRequest listVersionsRequest, String str, String str2) throws ObsException {
        setContextProviderCredentials(listVersionsRequest.getBucketName(), str, str2);
        try {
            return super.listVersions(listVersionsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public HeaderResponse setObjectAcl(String str, String str2, AccessControlList accessControlList, String str3, String str4) throws ObsException {
        setContextProviderCredentials(str, str3, str4);
        try {
            return super.setObjectAcl(str, str2, accessControlList);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListVersionsResult listVersions(ListVersionsRequest listVersionsRequest, String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(listVersionsRequest.getBucketName(), str, str2, str3);
        try {
            return super.listVersions(listVersionsRequest);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public HeaderResponse setObjectAcl(String str, String str2, AccessControlList accessControlList, String str3, String str4, String str5) throws ObsException {
        setContextProviderCredentials(str, str4, str5);
        try {
            return super.setObjectAcl(str, str2, accessControlList, str3);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListVersionsResult listVersions(String str, String str2, String str3) throws ObsException {
        setContextProviderCredentials(str, str2, str3);
        try {
            return super.listVersions(str);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public HeaderResponse setObjectAcl(String str, String str2, AccessControlList accessControlList, String str3, String str4, String str5, String str6) throws ObsException {
        setContextProviderCredentials(str, str4, str5, str6);
        try {
            return super.setObjectAcl(str, str2, accessControlList, str3);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListVersionsResult listVersions(String str, String str2, String str3, String str4) throws ObsException {
        setContextProviderCredentials(str, str2, str3, str4);
        try {
            return super.listVersions(str);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListVersionsResult listVersions(String str, long j, String str2, String str3) throws ObsException {
        setContextProviderCredentials(str, str2, str3);
        try {
            return super.listVersions(str, j);
        } finally {
            clearContextProviderCredentials();
        }
    }

    public ListVersionsResult listVersions(String str, long j, String str2, String str3, String str4) throws ObsException {
        setContextProviderCredentials(str, str2, str3, str4);
        try {
            return super.listVersions(str, j);
        } finally {
            clearContextProviderCredentials();
        }
    }
}
