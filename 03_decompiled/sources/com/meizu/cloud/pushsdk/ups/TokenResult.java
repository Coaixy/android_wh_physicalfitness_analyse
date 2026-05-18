package com.meizu.cloud.pushsdk.ups;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TokenResult {
    private boolean mFirstRequest;
    private String mMessage;
    private boolean mResult;
    private String mReturnCode;
    private String mToken;

    public TokenResult(boolean z, boolean z2, String str, String str2, String str3) {
        this.mResult = z;
        this.mFirstRequest = z2;
        this.mToken = str;
        this.mReturnCode = str2;
        this.mMessage = str3;
    }

    public boolean getFirstRequest() {
        return this.mFirstRequest;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public boolean getResult() {
        return this.mResult;
    }

    public String getReturnCode() {
        return this.mReturnCode;
    }

    public String getToken() {
        return this.mToken;
    }

    public String toString() {
        return "TokenResult { result=" + this.mResult + ", firstRequest=" + this.mFirstRequest + ", token=" + this.mToken + ", returnCode=" + this.mReturnCode + ", message=" + this.mMessage + " }";
    }
}
