package com.obs.services.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class OptionsInfoRequest extends GenericRequest {
    private String origin;
    private List<String> requestHeaders;
    private List<String> requestMethod;

    public OptionsInfoRequest() {
        this.httpMethod = HttpMethodEnum.OPTIONS;
    }

    public String getOrigin() {
        return this.origin;
    }

    public List<String> getRequestHeaders() {
        if (this.requestHeaders == null) {
            this.requestHeaders = new ArrayList();
        }
        return this.requestHeaders;
    }

    public List<String> getRequestMethod() {
        if (this.requestMethod == null) {
            this.requestMethod = new ArrayList();
        }
        return this.requestMethod;
    }

    public void setOrigin(String str) {
        this.origin = str;
    }

    public void setRequestHeaders(List<String> list) {
        this.requestHeaders = list;
    }

    public void setRequestMethod(List<String> list) {
        this.requestMethod = list;
    }

    @Override // com.obs.services.model.GenericRequest
    public String toString() {
        return "OptionsInfoRequest [origin=" + this.origin + ", requestMethod=" + this.requestMethod + ", requestHeaders=" + this.requestHeaders + "]";
    }

    public OptionsInfoRequest(String str) {
        this.httpMethod = HttpMethodEnum.OPTIONS;
        this.bucketName = str;
    }
}
