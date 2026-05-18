package com.umeng.socialize;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SocializeException extends RuntimeException {
    private static final long b = 1;

    /* renamed from: a, reason: collision with root package name */
    protected int f11463a;
    private String c;

    public SocializeException(int i, String str) {
        super(str);
        this.f11463a = i;
        this.c = str;
    }

    public int getErrorCode() {
        return this.f11463a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.c;
    }

    public SocializeException(String str, Throwable th) {
        super(str, th);
        this.f11463a = 5000;
        this.c = str;
    }

    public SocializeException(String str) {
        super(str);
        this.f11463a = 5000;
        this.c = str;
    }
}
