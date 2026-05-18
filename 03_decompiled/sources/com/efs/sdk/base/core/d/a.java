package com.efs.sdk.base.core.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f4079a;
    public byte b;
    public int c = 0;
    public String d = "none";
    public int e = 1;
    long f = 0;
    int g = 1;

    public a(String str, byte b) {
        this.b = (byte) 2;
        this.f4079a = str;
        if (b <= 0 || 3 < b) {
            throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int) b)));
        }
        this.b = b;
    }
}
