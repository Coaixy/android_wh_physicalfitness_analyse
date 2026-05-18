package com.opos.mobad.f.a;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.opos.mobad.f.a.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h implements Runnable {
    private static Handler c = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    private Runnable f8225a;
    private volatile long b = Long.MAX_VALUE;
    private int d;

    public h(d.a aVar) {
        this.d = aVar.a();
    }

    public void a(Runnable runnable) {
        a(runnable, 0L);
    }

    public int b() {
        return this.d;
    }

    public void c() {
        this.b = Long.MAX_VALUE;
    }

    public void d() {
        c.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable;
        if (SystemClock.elapsedRealtime() >= this.b && (runnable = this.f8225a) != null) {
            runnable.run();
            this.f8225a = null;
        }
    }

    public void a(Runnable runnable, long j) {
        if (this.f8225a != null) {
            com.opos.cmn.an.f.a.b("TimeoutController", "start but is running");
            return;
        }
        this.f8225a = runnable;
        long max = Math.max(0L, j);
        this.b = SystemClock.elapsedRealtime() + max;
        c.postDelayed(this, max);
    }

    public boolean a() {
        return this.f8225a != null;
    }
}
