package com.heytap.mspsdk.exception;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MspSdkException extends RuntimeException {
    private int code;

    public MspSdkException(int i, String str) {
        super(str);
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "MspSdkException{code=" + this.code + ",message=" + super.toString() + '}';
    }

    public MspSdkException(String str, Throwable th, int i) {
        super(str, th);
        this.code = i;
    }
}
