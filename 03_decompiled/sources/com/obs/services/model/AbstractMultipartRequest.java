package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AbstractMultipartRequest extends BaseObjectRequest {
    protected String uploadId;

    public AbstractMultipartRequest() {
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public AbstractMultipartRequest(String str) {
        this.bucketName = str;
    }
}
