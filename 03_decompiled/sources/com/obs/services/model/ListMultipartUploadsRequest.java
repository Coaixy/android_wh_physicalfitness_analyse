package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ListMultipartUploadsRequest extends GenericRequest {
    private String delimiter;
    private String encodingType;
    private String keyMarker;
    private Integer maxUploads;
    private String prefix;
    private String uploadIdMarker;

    public ListMultipartUploadsRequest() {
        this.httpMethod = HttpMethodEnum.GET;
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getEncodingType() {
        return this.encodingType;
    }

    public String getKeyMarker() {
        return this.keyMarker;
    }

    public Integer getMaxUploads() {
        return this.maxUploads;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getUploadIdMarker() {
        return this.uploadIdMarker;
    }

    public void setDelimiter(String str) {
        this.delimiter = str;
    }

    public void setEncodingType(String str) {
        this.encodingType = str;
    }

    public void setKeyMarker(String str) {
        this.keyMarker = str;
    }

    public void setMaxUploads(Integer num) {
        this.maxUploads = num;
    }

    public void setPrefix(String str) {
        this.prefix = str;
    }

    public void setUploadIdMarker(String str) {
        this.uploadIdMarker = str;
    }

    @Override // com.obs.services.model.GenericRequest
    public String toString() {
        return "ListMultipartUploadsRequest [bucketName=" + this.bucketName + ", prefix=" + this.prefix + ", delimiter=" + this.delimiter + ", maxUploads=" + this.maxUploads + ", keyMarker=" + this.keyMarker + ", uploadIdMarker=" + this.uploadIdMarker + ", encodingType=" + this.encodingType + "]";
    }

    public ListMultipartUploadsRequest(String str) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
    }

    public ListMultipartUploadsRequest(String str, Integer num) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
        this.maxUploads = num;
    }

    public ListMultipartUploadsRequest(String str, String str2, String str3, Integer num, String str4, String str5) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
        this.maxUploads = num;
        this.prefix = str2;
        this.delimiter = str3;
        this.keyMarker = str4;
        this.uploadIdMarker = str5;
    }

    public ListMultipartUploadsRequest(String str, String str2, String str3, Integer num, String str4, String str5, String str6) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
        this.maxUploads = num;
        this.prefix = str2;
        this.delimiter = str3;
        this.keyMarker = str4;
        this.uploadIdMarker = str5;
        this.encodingType = str6;
    }
}
