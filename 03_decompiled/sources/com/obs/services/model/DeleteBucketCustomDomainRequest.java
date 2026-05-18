package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DeleteBucketCustomDomainRequest extends BaseBucketRequest {
    private String domainName;

    public DeleteBucketCustomDomainRequest() {
        this.httpMethod = HttpMethodEnum.DELETE;
    }

    public String getDomainName() {
        return this.domainName;
    }

    public void setDomainName(String str) {
        this.domainName = str;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "DeleteBucketCustomDomainRequest [domainName=" + this.domainName + ", bucketName=" + getBucketName() + "]";
    }

    public DeleteBucketCustomDomainRequest(String str, String str2) {
        this.httpMethod = HttpMethodEnum.DELETE;
        this.bucketName = str;
        this.domainName = str2;
    }
}
