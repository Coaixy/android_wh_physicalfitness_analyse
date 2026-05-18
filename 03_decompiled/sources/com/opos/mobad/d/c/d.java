package com.opos.mobad.d.c;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Runnable f8206a;
    private volatile long b = Long.MAX_VALUE;
    private Handler c;

    public d(Handler handler, Runnable runnable) {
        this.c = handler;
        this.f8206a = runnable;
    }

    public void a() {
        this.b = Long.MAX_VALUE;
    }

    public void b() {
        this.c.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis >= this.b) {
            Runnable runnable = this.f8206a;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        com.opos.cmn.an.f.a.b("", "run but outline:" + this.b + ",current:" + uptimeMillis);
    }

    public void a(long j) {
        long max = Math.max(0L, j);
        this.b = SystemClock.uptimeMillis() + max;
        this.c.postDelayed(this, max);
    }
}
