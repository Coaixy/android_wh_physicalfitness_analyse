package com.obs.services.internal.service;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class InternalHeaderResponse {
    protected Map<String, Object> originalHeaders;
    protected Map<String, Object> responseHeaders;
    protected int statusCode;

    public void setOriginalHeaders(Map<String, Object> map) {
        this.originalHeaders = map;
    }

    public void setResponseHeaders(Map<String, Object> map) {
        this.responseHeaders = map;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }
}
