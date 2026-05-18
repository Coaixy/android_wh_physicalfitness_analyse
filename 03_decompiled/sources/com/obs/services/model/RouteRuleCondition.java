package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RouteRuleCondition {
    private String httpErrorCodeReturnedEquals;
    private String keyPrefixEquals;

    public String getHttpErrorCodeReturnedEquals() {
        return this.httpErrorCodeReturnedEquals;
    }

    public String getKeyPrefixEquals() {
        return this.keyPrefixEquals;
    }

    public void setHttpErrorCodeReturnedEquals(String str) {
        this.httpErrorCodeReturnedEquals = str;
    }

    public void setKeyPrefixEquals(String str) {
        this.keyPrefixEquals = str;
    }

    public String toString() {
        return "RouteRuleCondition [keyPrefixEquals=" + this.keyPrefixEquals + ", httpErrorCodeReturnedEquals=" + this.httpErrorCodeReturnedEquals + "]";
    }
}
