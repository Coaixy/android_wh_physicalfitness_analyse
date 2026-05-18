package com.opos.cmn.biz.requeststatistic.cache;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private volatile long f7341a;
    public final String b;
    public final long c;

    public c(long j, String str, long j2) {
        this.f7341a = -1L;
        this.f7341a = j;
        this.b = str;
        this.c = j2;
    }

    public long a() {
        return this.f7341a;
    }

    public c(String str, long j) {
        this.f7341a = -1L;
        this.b = str;
        this.c = j;
    }

    public void a(long j) {
        this.f7341a = j;
    }
}
