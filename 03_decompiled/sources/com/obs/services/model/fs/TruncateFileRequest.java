package com.obs.services.model.fs;

import com.obs.services.model.BaseObjectRequest;
import com.obs.services.model.HttpMethodEnum;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TruncateFileRequest extends BaseObjectRequest {
    private long newLength;

    public TruncateFileRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public long getNewLength() {
        return this.newLength;
    }

    public void setNewLength(long j) {
        this.newLength = j;
    }

    public TruncateFileRequest(String str, String str2, long j) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
        this.newLength = j;
    }
}
