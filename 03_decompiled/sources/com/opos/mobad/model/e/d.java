package com.opos.mobad.model.e;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends m {

    /* renamed from: a, reason: collision with root package name */
    private l f8536a = new l();
    private long b = SystemClock.elapsedRealtime();

    public d a() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8536a.a("1", String.valueOf(j));
        return this;
    }

    public d b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8536a.a("2", String.valueOf(j));
        return this;
    }

    public d c() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8536a.a("3", String.valueOf(j));
        return this;
    }

    public d d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8536a.a("4", String.valueOf(j));
        return this;
    }

    public d e() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8536a.a("5", String.valueOf(j));
        return this;
    }

    public String f() {
        return com.opos.cmn.i.o.a(this.f8536a.a());
    }
}
