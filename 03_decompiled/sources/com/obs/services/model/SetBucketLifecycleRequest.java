package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketLifecycleRequest extends BaseBucketRequest {
    private LifecycleConfiguration lifecycleConfig;

    public SetBucketLifecycleRequest(String str, LifecycleConfiguration lifecycleConfiguration) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.lifecycleConfig = lifecycleConfiguration;
    }

    public LifecycleConfiguration getLifecycleConfig() {
        return this.lifecycleConfig;
    }

    public void setLifecycleConfig(LifecycleConfiguration lifecycleConfiguration) {
        this.lifecycleConfig = lifecycleConfiguration;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketLifecycleRequest [lifecycleConfig=" + this.lifecycleConfig + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }
}
