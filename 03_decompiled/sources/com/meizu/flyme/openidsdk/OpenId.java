package com.meizu.flyme.openidsdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class OpenId {
    public int code;
    public long expiredTime;
    public String type;
    public String value;

    public OpenId(String str) {
        this.type = str;
    }

    public native boolean isValid();

    public native void setDataExpired();

    public native void updateCode(int i);

    public native void updateExpiredTime(long j);

    public native void updateValue(String str);
}
