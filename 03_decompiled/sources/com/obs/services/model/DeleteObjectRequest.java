package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DeleteObjectRequest extends BaseObjectRequest {
    private String versionId;

    public DeleteObjectRequest() {
        this.httpMethod = HttpMethodEnum.DELETE;
    }

    public String getVersionId() {
        return this.versionId;
    }

    public void setVersionId(String str) {
        this.versionId = str;
    }

    @Override // com.obs.services.model.BaseObjectRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "AbortMultipartUploadRequest [bucketName=" + this.bucketName + ", objectKey=" + this.objectKey + ", versionId=" + this.versionId + "]";
    }

    public DeleteObjectRequest(String str) {
        this.httpMethod = HttpMethodEnum.DELETE;
        this.bucketName = str;
    }

    public DeleteObjectRequest(String str, String str2) {
        this.httpMethod = HttpMethodEnum.DELETE;
        this.bucketName = str;
        this.objectKey = str2;
    }

    public DeleteObjectRequest(String str, String str2, String str3) {
        this.httpMethod = HttpMethodEnum.DELETE;
        this.bucketName = str;
        this.objectKey = str2;
        this.versionId = str3;
    }
}
