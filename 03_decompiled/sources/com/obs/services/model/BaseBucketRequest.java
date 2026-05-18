package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BaseBucketRequest extends GenericRequest {
    public BaseBucketRequest() {
    }

    @Override // com.obs.services.model.GenericRequest
    public String toString() {
        return "BaseBucketRequest [bucketName=" + this.bucketName + ", isRequesterPays()=" + isRequesterPays() + "]";
    }

    public BaseBucketRequest(String str) {
        this.bucketName = str;
    }
}
