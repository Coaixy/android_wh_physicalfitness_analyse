package com.obs.services.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TemporarySignatureResponse {
    private Map<String, String> actualSignedRequestHeaders;
    private String signedUrl;

    public TemporarySignatureResponse(String str) {
        this.signedUrl = str;
    }

    public Map<String, String> getActualSignedRequestHeaders() {
        if (this.actualSignedRequestHeaders == null) {
            this.actualSignedRequestHeaders = new HashMap();
        }
        return this.actualSignedRequestHeaders;
    }

    public String getSignedUrl() {
        return this.signedUrl;
    }

    public String toString() {
        return "TemporarySignatureResponse [signedUrl=" + this.signedUrl + ", actualSignedRequestHeaders=" + this.actualSignedRequestHeaders + "]";
    }
}
