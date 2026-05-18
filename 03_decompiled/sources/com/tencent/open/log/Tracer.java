package com.tencent.open.log;

import com.tencent.open.log.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class Tracer {

    /* renamed from: a, reason: collision with root package name */
    private volatile int f10045a;
    private volatile boolean b;
    private g c;

    public Tracer() {
        this(c.f10048a, true, g.f10051a);
    }

    public void a(int i, Thread thread, long j, String str, String str2, Throwable th) {
        if (d() && d.a.a(this.f10045a, i)) {
            doTrace(i, thread, j, str, str2, th);
        }
    }

    public boolean d() {
        return this.b;
    }

    public abstract void doTrace(int i, Thread thread, long j, String str, String str2, Throwable th);

    public g e() {
        return this.c;
    }

    public Tracer(int i, boolean z, g gVar) {
        this.f10045a = c.f10048a;
        this.b = true;
        this.c = g.f10051a;
        a(i);
        a(z);
        a(gVar);
    }

    public void a(int i) {
        this.f10045a = i;
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void a(g gVar) {
        this.c = gVar;
    }
}
