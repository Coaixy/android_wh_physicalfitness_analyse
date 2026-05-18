package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GetObjectMetadataRequest extends BaseObjectRequest {
    protected SseCHeader sseCHeader;
    protected String versionId;

    public GetObjectMetadataRequest() {
        this.httpMethod = HttpMethodEnum.HEAD;
    }

    @Override // com.obs.services.model.BaseObjectRequest
    public String getObjectKey() {
        return this.objectKey;
    }

    public SseCHeader getSseCHeader() {
        return this.sseCHeader;
    }

    public String getVersionId() {
        return this.versionId;
    }

    @Override // com.obs.services.model.BaseObjectRequest
    public void setObjectKey(String str) {
        this.objectKey = str;
    }

    public void setSseCHeader(SseCHeader sseCHeader) {
        this.sseCHeader = sseCHeader;
    }

    public void setVersionId(String str) {
        this.versionId = str;
    }

    @Override // com.obs.services.model.BaseObjectRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "GetObjectMetadataRequest [bucketName=" + this.bucketName + ", objectKey=" + this.objectKey + ", versionId=, isEncodeHeaders=" + this.encodeHeaders + this.versionId + ", sseCHeader=" + this.sseCHeader + "]";
    }

    public GetObjectMetadataRequest(String str, String str2) {
        this.httpMethod = HttpMethodEnum.HEAD;
        this.bucketName = str;
        this.objectKey = str2;
    }

    public GetObjectMetadataRequest(String str, String str2, String str3) {
        this.httpMethod = HttpMethodEnum.HEAD;
        this.bucketName = str;
        this.objectKey = str2;
        this.versionId = str3;
    }
}
