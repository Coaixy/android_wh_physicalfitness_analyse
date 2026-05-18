package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ListObjectsRequest extends GenericRequest {
    private String delimiter;
    private String encodingType;
    private int listTimeout;
    private String marker;
    private int maxKeys;
    private String prefix;

    public ListObjectsRequest() {
        this.httpMethod = HttpMethodEnum.GET;
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getEncodingType() {
        return this.encodingType;
    }

    public int getListTimeout() {
        return this.listTimeout;
    }

    public String getMarker() {
        return this.marker;
    }

    public int getMaxKeys() {
        return this.maxKeys;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public void setDelimiter(String str) {
        this.delimiter = str;
    }

    public void setEncodingType(String str) {
        this.encodingType = str;
    }

    public void setListTimeout(int i) {
        this.listTimeout = i;
    }

    public void setMarker(String str) {
        this.marker = str;
    }

    public void setMaxKeys(int i) {
        this.maxKeys = i;
    }

    public void setPrefix(String str) {
        this.prefix = str;
    }

    @Override // com.obs.services.model.GenericRequest
    public String toString() {
        return "ListObjectsRequest [bucketName=" + this.bucketName + ", prefix=" + this.prefix + ", marker=" + this.marker + ", maxKeys=" + this.maxKeys + ", delimiter=" + this.delimiter + ", listTimeout=" + this.listTimeout + ", encodingType=" + this.encodingType + "]";
    }

    public ListObjectsRequest(String str) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
    }

    public ListObjectsRequest(String str, int i) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
        this.maxKeys = i;
    }

    public ListObjectsRequest(String str, String str2, String str3, String str4, int i) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
        this.maxKeys = i;
        this.marker = str3;
        this.prefix = str2;
        this.delimiter = str4;
    }

    public ListObjectsRequest(String str, String str2, String str3, String str4, int i, String str5) {
        this.httpMethod = HttpMethodEnum.GET;
        this.bucketName = str;
        this.maxKeys = i;
        this.marker = str3;
        this.delimiter = str4;
        this.prefix = str2;
        this.encodingType = str5;
    }
}
