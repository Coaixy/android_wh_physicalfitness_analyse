package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ListBucketsRequest {
    private BucketTypeEnum bucketType;
    private boolean queryLocation = true;

    public BucketTypeEnum getBucketType() {
        return this.bucketType;
    }

    public boolean isQueryLocation() {
        return this.queryLocation;
    }

    public void setBucketType(BucketTypeEnum bucketTypeEnum) {
        this.bucketType = bucketTypeEnum;
    }

    public void setQueryLocation(boolean z) {
        this.queryLocation = z;
    }

    public String toString() {
        return "ListBucketsRequest [queryLocation=" + this.queryLocation + "]";
    }
}
