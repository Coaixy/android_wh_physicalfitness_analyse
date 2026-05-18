package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketQuota extends HeaderResponse {
    private long bucketQuota;

    public BucketQuota() {
    }

    public long getBucketQuota() {
        return this.bucketQuota;
    }

    public void setBucketQuota(long j) {
        this.bucketQuota = j;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketQuota [bucketQuota=" + this.bucketQuota + "]";
    }

    public BucketQuota(long j) {
        this.bucketQuota = j;
    }
}
