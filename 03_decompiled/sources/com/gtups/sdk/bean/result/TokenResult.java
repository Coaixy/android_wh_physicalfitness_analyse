package com.gtups.sdk.bean.result;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class TokenResult extends UPSResult {
    private String token;

    public TokenResult() {
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public TokenResult(int i, String str) {
        super(i, str);
    }
}
