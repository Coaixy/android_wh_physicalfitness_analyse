package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketCustomDomainRequest extends BaseBucketRequest {
    private String domainName;

    public SetBucketCustomDomainRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public String getDomainName() {
        return this.domainName;
    }

    public void setDomainName(String str) {
        this.domainName = str;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketCustomDomainRequest [domainName=" + this.domainName + ", bucketName=" + getBucketName() + "]";
    }

    public SetBucketCustomDomainRequest(String str, String str2) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.domainName = str2;
    }
}
