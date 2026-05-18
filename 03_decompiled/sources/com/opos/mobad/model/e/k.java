package com.opos.mobad.model.e;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k extends m {
    private boolean d = true;

    /* renamed from: a, reason: collision with root package name */
    private final l f8540a = new l();
    private long b = SystemClock.elapsedRealtime();
    private long c = 0;

    private void d(boolean z) {
        if (z) {
            return;
        }
        this.d = false;
    }

    public void a(boolean z) {
        d(z);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8540a.a("6", String.valueOf(j));
        this.c += j;
    }

    public long b() {
        return this.c;
    }

    public String c() {
        return com.opos.cmn.i.o.a(this.f8540a.a());
    }

    public boolean a() {
        return this.d;
    }

    public void b(boolean z) {
        d(z);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8540a.a("7", String.valueOf(j));
        this.c += j;
    }

    public void c(boolean z) {
        d(z);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        this.f8540a.a("8", String.valueOf(j));
        this.c += j;
    }
}
