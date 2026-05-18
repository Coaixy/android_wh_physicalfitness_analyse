package com.opos.mobad.g.a;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o<T> implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private volatile T f8334a;
    private a<T> b;
    private volatile long c = Long.MAX_VALUE;

    public interface a<T> {
        void a(T t);
    }

    public o(a<T> aVar) {
        this.b = aVar;
    }

    public void a() {
        this.c = Long.MAX_VALUE;
        this.f8334a = null;
    }

    public void b() {
        com.opos.mobad.service.c.b(this);
        this.f8334a = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        a<T> aVar;
        if (SystemClock.uptimeMillis() >= this.c && (aVar = this.b) != null) {
            aVar.a(this.f8334a);
        }
    }

    public void a(long j, T t) {
        long max = Math.max(0L, j);
        this.c = SystemClock.uptimeMillis() + max;
        this.f8334a = t;
        com.opos.mobad.service.c.a(this, max);
    }
}
