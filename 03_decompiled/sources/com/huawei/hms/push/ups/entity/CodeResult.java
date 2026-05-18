package com.huawei.hms.push.ups.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class CodeResult {

    /* renamed from: a, reason: collision with root package name */
    private int f5668a;
    private String b;

    public CodeResult() {
    }

    public String getReason() {
        return this.b;
    }

    public int getReturnCode() {
        return this.f5668a;
    }

    public void setReason(String str) {
        this.b = str;
    }

    public void setReturnCode(int i) {
        this.f5668a = i;
    }

    public CodeResult(int i) {
        this.f5668a = i;
    }

    public CodeResult(int i, String str) {
        this.f5668a = i;
        this.b = str;
    }
}
