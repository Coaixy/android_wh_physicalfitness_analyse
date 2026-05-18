package com.opos.mobad.g.a;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Runnable f8335a;
    private volatile long b = Long.MAX_VALUE;

    public p(Runnable runnable) {
        this.f8335a = runnable;
    }

    public void a() {
        this.b = Long.MAX_VALUE;
    }

    public void b() {
        com.opos.mobad.service.c.b(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable;
        if (SystemClock.uptimeMillis() >= this.b && (runnable = this.f8335a) != null) {
            runnable.run();
        }
    }

    public void a(long j) {
        long max = Math.max(0L, j);
        this.b = SystemClock.uptimeMillis() + max;
        com.opos.mobad.service.c.a(this, max);
    }
}
