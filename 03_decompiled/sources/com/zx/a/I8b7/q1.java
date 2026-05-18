package com.zx.a.I8b7;

import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class q1 {

    /* renamed from: a, reason: collision with root package name */
    public y1 f12695a;
    public z2 b;
    public boolean c;

    public final class a implements Runnable {
        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r4 = this;
                r0 = 0
                throw r0     // Catch: java.lang.Throwable -> L2
            L2:
                r1 = move-exception
                java.lang.Exception r2 = new java.lang.Exception     // Catch: java.lang.Throwable -> L11
                java.lang.String r3 = r1.getMessage()     // Catch: java.lang.Throwable -> L11
                java.lang.Throwable r1 = r1.getCause()     // Catch: java.lang.Throwable -> L11
                r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L11
                throw r0     // Catch: java.lang.Throwable -> L11
            L11:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.q1.a.run():void");
        }
    }

    public q1(z2 z2Var, y1 y1Var) {
        this.b = z2Var;
        this.f12695a = y1Var;
    }

    public b2 a() throws Exception {
        synchronized (this) {
            if (this.c) {
                throw new IllegalStateException("Already Executed");
            }
            this.c = true;
        }
        try {
            e0 e0Var = this.b.f12741a;
            synchronized (e0Var) {
                e0Var.d.add(this);
            }
            return b();
        } finally {
            e0 e0Var2 = this.b.f12741a;
            e0Var2.a(e0Var2.d, this, false);
        }
    }

    public b2 b() throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.b);
        this.f12695a.getClass();
        arrayList.add(new h());
        arrayList.add(new v(this.b));
        arrayList.add(new p());
        y1 y1Var = this.f12695a;
        if (arrayList.size() <= 0) {
            throw new AssertionError();
        }
        r1 r1Var = new r1(arrayList, null, 1, y1Var);
        u0 u0Var = (u0) arrayList.get(0);
        b2 a2 = u0Var.a(r1Var);
        if (a2 == null) {
            throw new NullPointerException("interceptor " + u0Var + " returned null");
        }
        if (a2.e != null) {
            return a2;
        }
        throw new IllegalStateException("interceptor " + u0Var + " returned a response with no body");
    }
}
