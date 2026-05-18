package com.opos.mobad.q;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Runnable f8641a;
    private volatile long b = Long.MAX_VALUE;
    private Handler c;

    public p(Handler handler, Runnable runnable) {
        this.c = handler;
        this.f8641a = runnable;
    }

    public void a() {
        this.b = Long.MAX_VALUE;
    }

    public void b() {
        this.c.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable;
        if (SystemClock.uptimeMillis() >= this.b && (runnable = this.f8641a) != null) {
            runnable.run();
        }
    }

    public void a(long j) {
        long max = Math.max(0L, j);
        this.b = SystemClock.uptimeMillis() + max;
        this.c.postDelayed(this, max);
    }
}
