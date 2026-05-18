package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketEncryptionRequest extends BaseBucketRequest {
    private BucketEncryption bucketEncryption;

    public SetBucketEncryptionRequest(String str, BucketEncryption bucketEncryption) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.bucketEncryption = bucketEncryption;
    }

    public BucketEncryption getBucketEncryption() {
        return this.bucketEncryption;
    }

    public void setBucketEncryption(BucketEncryption bucketEncryption) {
        this.bucketEncryption = bucketEncryption;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketEncryptionRequest [bucketEncryption=" + this.bucketEncryption + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }
}
