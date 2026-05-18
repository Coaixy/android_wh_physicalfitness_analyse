package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketTaggingRequest extends BaseBucketRequest {
    private BucketTagInfo bucketTagInfo;

    public SetBucketTaggingRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public BucketTagInfo getBucketTagInfo() {
        return this.bucketTagInfo;
    }

    public void setBucketTagInfo(BucketTagInfo bucketTagInfo) {
        this.bucketTagInfo = bucketTagInfo;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketTaggingRequest [bucketTagInfo=" + this.bucketTagInfo + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }

    public SetBucketTaggingRequest(String str, BucketTagInfo bucketTagInfo) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.bucketTagInfo = bucketTagInfo;
    }
}
