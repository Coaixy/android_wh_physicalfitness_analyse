package com.obs.services.model;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketMetadataInfoRequest extends OptionsInfoRequest {
    private List<String> requestHeaders;

    public BucketMetadataInfoRequest() {
        this.httpMethod = HttpMethodEnum.HEAD;
    }

    @Override // com.obs.services.model.GenericRequest
    public String getBucketName() {
        return this.bucketName;
    }

    @Override // com.obs.services.model.GenericRequest
    public void setBucketName(String str) {
        this.bucketName = str;
    }

    @Override // com.obs.services.model.OptionsInfoRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "BucketMetadataInfoRequest [bucketName=" + this.bucketName + ", requestHeaders=" + this.requestHeaders + "]";
    }

    public BucketMetadataInfoRequest(String str) {
        super(str);
        this.httpMethod = HttpMethodEnum.HEAD;
    }

    public BucketMetadataInfoRequest(String str, String str2, List<String> list) {
        this.httpMethod = HttpMethodEnum.HEAD;
        this.bucketName = str;
        setOrigin(str2);
        this.requestHeaders = list;
    }
}
