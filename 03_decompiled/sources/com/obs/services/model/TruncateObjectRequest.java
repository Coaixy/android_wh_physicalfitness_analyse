package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TruncateObjectRequest extends BaseObjectRequest {
    private long newLength;

    public TruncateObjectRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public long getNewLength() {
        return this.newLength;
    }

    public void setNewLength(long j) {
        this.newLength = j;
    }

    public TruncateObjectRequest(String str, String str2, long j) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
        this.newLength = j;
    }
}
