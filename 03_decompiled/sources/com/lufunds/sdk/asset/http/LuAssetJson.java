package com.lufunds.sdk.asset.http;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LuAssetJson<T> {
    public String code;
    public String message;
    public T result;
    public String subcode;

    static {
        System.loadLibrary("nllvm1748336872893");
    }

    public native String getCode();

    public native String getMessage();

    public T getResult() {
        return this.result;
    }

    public native String getSubcode();

    public native void setCode(String str);

    public native void setMessage(String str);

    public void setResult(T t) {
        this.result = t;
    }

    public native void setSubcode(String str);

    public native String toString();
}
