package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketVersioningRequest extends BaseBucketRequest {
    private VersioningStatusEnum status;

    public SetBucketVersioningRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public VersioningStatusEnum getStatus() {
        return this.status;
    }

    public void setStatus(VersioningStatusEnum versioningStatusEnum) {
        this.status = versioningStatusEnum;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketVersioningRequest [status=" + this.status + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }

    public SetBucketVersioningRequest(String str, VersioningStatusEnum versioningStatusEnum) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.status = versioningStatusEnum;
    }
}
