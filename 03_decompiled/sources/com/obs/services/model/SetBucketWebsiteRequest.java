package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketWebsiteRequest extends BaseBucketRequest {
    private WebsiteConfiguration websiteConfig;

    public SetBucketWebsiteRequest(String str, WebsiteConfiguration websiteConfiguration) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.websiteConfig = websiteConfiguration;
    }

    public WebsiteConfiguration getWebsiteConfig() {
        return this.websiteConfig;
    }

    public void setWebsiteConfig(WebsiteConfiguration websiteConfiguration) {
        this.websiteConfig = websiteConfiguration;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketWebsiteRequest [websiteConfig=" + this.websiteConfig + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }
}
