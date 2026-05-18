package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GetObjectAclRequest extends BaseObjectRequest {
    private String versionId;

    public GetObjectAclRequest() {
        this.httpMethod = HttpMethodEnum.GET;
    }

    @Override // com.obs.services.model.BaseObjectRequest
    public String getObjectKey() {
        return this.objectKey;
    }

    public String getVersionId() {
        return this.versionId;
    }

    @Override // com.obs.services.model.BaseObjectRequest
    public void setObjectKey(String str) {
        this.objectKey = str;
    }

    public void setVersionId(String str) {
        this.versionId = str;
    }

    @Override // com.obs.services.model.BaseObjectRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "AbortMultipartUploadRequest [bucketName=" + this.bucketName + ", objectKey=" + this.objectKey + ", versionId=" + this.versionId + "]";
    }

    public GetObjectAclRequest(String str, String str2, String str3) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
        this.objectKey = str2;
        this.versionId = str3;
    }
}
