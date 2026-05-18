package com.yfanads.android.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class InitBean {
    public String addKey;
    public String appId;
    public String appSecret;
    public String wxAppId;

    public InitBean() {
    }

    public String toString() {
        return "InitBean{appId='" + this.appId + "', addKey='" + this.addKey + "', wxAppId='" + this.wxAppId + "', appSecret='" + this.appSecret + "'}";
    }

    public InitBean(String str, String str2, String str3, String str4) {
        this.appId = str;
        this.addKey = str2;
        this.wxAppId = str3;
        this.appSecret = str4;
    }
}
