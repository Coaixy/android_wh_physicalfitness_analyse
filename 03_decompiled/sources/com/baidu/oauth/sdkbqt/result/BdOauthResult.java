package com.baidu.oauth.sdkbqt.result;

import com.baidu.oauth.sdkbqt.a.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class BdOauthResult extends OauthResult implements e {

    /* renamed from: a, reason: collision with root package name */
    private String f3696a;
    private String b;

    public String getCode() {
        return this.f3696a;
    }

    public String getState() {
        return this.b;
    }

    public void setCode(String str) {
        this.f3696a = str;
    }

    public void setState(String str) {
        this.b = str;
    }

    public String toString() {
        return "BdOauthResult: , code=" + this.f3696a + ", state = " + this.b + ", isDegrade = " + this.isDegrade + ", isVisibleAuth = " + this.isVisibleAuth + ", isInstallBdApp = " + this.isInstallBdApp + ", isPassNewVersion = " + this.isPassNewVersion + ", retCode = " + getResultCode() + ", retMsg = " + getResultMsg() + ", retSubCode = " + this.resultSubCode + ", retSubMsg = " + this.resultSubMsg + ", appVersion = " + this.appVersion + ", passSdkVersion = " + this.passSdkVersion + ", allowLaunchAuthApp = " + this.allowLaunchAuthApp + ", loginStateBeforeAuth = " + this.loginStateBeforeAuth + ", loginStateAfterAuth = " + this.loginStateAfterAuth;
    }
}
