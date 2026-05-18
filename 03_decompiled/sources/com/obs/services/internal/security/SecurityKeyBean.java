package com.obs.services.internal.security;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.umeng.analytics.pro.bm;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SecurityKeyBean {

    @JsonProperty(bm.Q)
    private String accessKey;

    @JsonProperty("expires_at")
    private String expiresDate;

    @JsonProperty("secret")
    private String secretKey;

    @JsonProperty("securitytoken")
    private String securityToken;

    public String getAccessKey() {
        return this.accessKey;
    }

    public String getExpiresDate() {
        return this.expiresDate;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getSecurityToken() {
        return this.securityToken;
    }

    public void setAccessKey(String str) {
        this.accessKey = str;
    }

    public void setExpiresDate(String str) {
        this.expiresDate = str;
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
    }

    public void setSecurityToken(String str) {
        this.securityToken = str;
    }
}
