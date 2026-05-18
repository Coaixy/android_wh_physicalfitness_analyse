package com.obs.services.internal.security;

import com.obs.services.model.ISecurityKey;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BasicSecurityKey implements ISecurityKey {
    protected String accessKey;
    protected String secretKey;
    protected String securityToken;

    public BasicSecurityKey(String str, String str2) {
        this.accessKey = str;
        this.secretKey = str2;
    }

    @Override // com.obs.services.model.ISecurityKey
    public String getAccessKey() {
        return this.accessKey;
    }

    @Override // com.obs.services.model.ISecurityKey
    public String getSecretKey() {
        return this.secretKey;
    }

    @Override // com.obs.services.model.ISecurityKey
    public String getSecurityToken() {
        return this.securityToken;
    }

    public BasicSecurityKey(String str, String str2, String str3) {
        this(str, str2);
        this.securityToken = str3;
    }
}
