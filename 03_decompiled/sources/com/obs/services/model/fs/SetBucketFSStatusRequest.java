package com.obs.services.model.fs;

import com.obs.services.model.BaseBucketRequest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketFSStatusRequest extends BaseBucketRequest {
    private FSStatusEnum status;

    public SetBucketFSStatusRequest() {
    }

    public FSStatusEnum getStatus() {
        return this.status;
    }

    public void setStatus(FSStatusEnum fSStatusEnum) {
        this.status = fSStatusEnum;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketFSStatusRequest [status=" + this.status + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }

    public SetBucketFSStatusRequest(String str, FSStatusEnum fSStatusEnum) {
        this.bucketName = str;
        setStatus(fSStatusEnum);
    }
}
