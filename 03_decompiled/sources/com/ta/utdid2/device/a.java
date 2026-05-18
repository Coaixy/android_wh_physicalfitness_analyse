package com.ta.utdid2.device;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private String d = "";
    private String e = "";
    private String f = "";
    private String g = "";

    /* renamed from: a, reason: collision with root package name */
    private long f9853a = 0;
    private long b = 0;

    public void a(long j) {
        this.b = j;
    }

    public void b(long j) {
        this.f9853a = j;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.f = str;
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.g;
    }

    public String getDeviceId() {
        return this.f;
    }

    public String getImsi() {
        return this.e;
    }

    public long a() {
        return this.f9853a;
    }

    public void b(String str) {
        this.d = str;
    }

    public void e(String str) {
        this.g = str;
    }
}
