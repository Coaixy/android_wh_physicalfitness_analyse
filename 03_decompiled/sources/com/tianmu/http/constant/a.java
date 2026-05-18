package com.tianmu.http.constant;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f11156a;
    private String b;
    private String c;
    private long d;
    private long e;
    private boolean f;
    private HostnameVerifier g;
    private SSLSocketFactory h;

    public a(String str, String str2, String str3, long j, long j2, boolean z) {
        this.f11156a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public long c() {
        return this.d;
    }

    public String d() {
        return this.f11156a;
    }

    public HostnameVerifier e() {
        return this.g;
    }

    public long f() {
        return this.e;
    }

    public SSLSocketFactory g() {
        return this.h;
    }

    public boolean h() {
        return this.f;
    }

    public void a(long j) {
        this.d = j;
    }

    public void b(long j) {
        this.e = j;
    }

    public void a(HostnameVerifier hostnameVerifier) {
        this.g = hostnameVerifier;
    }

    public void a(SSLSocketFactory sSLSocketFactory) {
        this.h = sSLSocketFactory;
    }
}
