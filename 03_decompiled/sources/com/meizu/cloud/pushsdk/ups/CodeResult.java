package com.meizu.cloud.pushsdk.ups;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CodeResult {
    private String mMessage;
    private String mReturnCode;
    private boolean mSwitch;
    private String mToken;

    public CodeResult(boolean z, String str, String str2, String str3) {
        this.mSwitch = z;
        this.mToken = str;
        this.mReturnCode = str2;
        this.mMessage = str3;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public String getReturnCode() {
        return this.mReturnCode;
    }

    public boolean getSwitch() {
        return this.mSwitch;
    }

    public String getToken() {
        return this.mToken;
    }

    public String toString() {
        return "CodeResult { switch=" + this.mSwitch + ", token=" + this.mToken + ", returnCode=" + this.mReturnCode + ", message=" + this.mMessage + " }";
    }
}
