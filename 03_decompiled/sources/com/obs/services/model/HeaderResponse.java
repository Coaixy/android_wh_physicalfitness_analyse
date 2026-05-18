package com.obs.services.model;

import com.obs.services.internal.Constants;
import com.obs.services.internal.service.InternalHeaderResponse;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class HeaderResponse extends InternalHeaderResponse {
    public Map<String, Object> getOriginalHeaders() {
        if (this.originalHeaders == null) {
            this.originalHeaders = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        return this.originalHeaders;
    }

    public String getRequestId() {
        Object obj = getResponseHeaders().get(Constants.REQUEST_ID_HEADER);
        return obj == null ? "" : obj.toString();
    }

    public Map<String, Object> getResponseHeaders() {
        if (this.responseHeaders == null) {
            this.responseHeaders = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        return this.responseHeaders;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String toString() {
        return "HeaderResponse [responseHeaders=" + this.responseHeaders + ", statusCode=" + this.statusCode + "]";
    }
}
