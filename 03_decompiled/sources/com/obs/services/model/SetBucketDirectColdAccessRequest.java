package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketDirectColdAccessRequest extends BaseBucketRequest {
    private BucketDirectColdAccess access;

    public SetBucketDirectColdAccessRequest(String str, BucketDirectColdAccess bucketDirectColdAccess) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.access = bucketDirectColdAccess;
    }

    public BucketDirectColdAccess getAccess() {
        return this.access;
    }

    public void setAccess(BucketDirectColdAccess bucketDirectColdAccess) {
        this.access = bucketDirectColdAccess;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketDirectColdAccessRequest [access=" + this.access + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }
}
