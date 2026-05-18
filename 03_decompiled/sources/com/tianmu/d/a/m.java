package com.tianmu.d.a;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class m {

    /* renamed from: a, reason: collision with root package name */
    private final p f10835a;
    private final com.tianmu.d.a.a b;
    private volatile Thread f;
    private volatile boolean g;
    private final Object c = new Object();
    private final Object d = new Object();
    private volatile int h = -1;
    private final AtomicInteger e = new AtomicInteger();

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final m f10836a;

        private b(m mVar) {
            this.f10836a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10836a.f();
        }
    }

    public m(p pVar, com.tianmu.d.a.a aVar) {
        this.f10835a = (p) l.a(pVar);
        this.b = (com.tianmu.d.a.a) l.a(aVar);
    }

    private void b() {
        int i = this.e.get();
        if (i < 1) {
            return;
        }
        this.e.set(0);
        throw new n("Error reading source " + i + " times");
    }

    private void c() {
        try {
            this.f10835a.close();
        } catch (n e) {
            a(new n("Error closing source " + this.f10835a, e));
        }
    }

    private boolean d() {
        return Thread.currentThread().isInterrupted() || this.g;
    }

    private void e() {
        this.h = 100;
        a(this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        r2 = r2 + r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f() {
        /*
            r8 = this;
            r0 = -1
            com.tianmu.d.a.a r2 = r8.b     // Catch: java.lang.Throwable -> L4a
            long r2 = r2.b()     // Catch: java.lang.Throwable -> L4a
            com.tianmu.d.a.p r4 = r8.f10835a     // Catch: java.lang.Throwable -> L41
            r4.a(r2)     // Catch: java.lang.Throwable -> L41
            com.tianmu.d.a.p r4 = r8.f10835a     // Catch: java.lang.Throwable -> L41
            long r0 = r4.a()     // Catch: java.lang.Throwable -> L41
            r4 = 8192(0x2000, float:1.148E-41)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L41
        L17:
            com.tianmu.d.a.p r5 = r8.f10835a     // Catch: java.lang.Throwable -> L41
            int r5 = r5.a(r4)     // Catch: java.lang.Throwable -> L41
            r6 = -1
            if (r5 == r6) goto L43
            java.lang.Object r6 = r8.d     // Catch: java.lang.Throwable -> L41
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L41
            boolean r7 = r8.d()     // Catch: java.lang.Throwable -> L31
            if (r7 == 0) goto L33
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L31
        L2a:
            r8.c()
            r8.b(r2, r0)
            goto L57
        L31:
            r4 = move-exception
            goto L3f
        L33:
            com.tianmu.d.a.a r7 = r8.b     // Catch: java.lang.Throwable -> L31
            r7.a(r4, r5)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L31
            long r5 = (long) r5
            long r2 = r2 + r5
            r8.b(r2, r0)     // Catch: java.lang.Throwable -> L41
            goto L17
        L3f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L31
            throw r4     // Catch: java.lang.Throwable -> L41
        L41:
            r4 = move-exception
            goto L4e
        L43:
            r8.h()     // Catch: java.lang.Throwable -> L41
            r8.e()     // Catch: java.lang.Throwable -> L41
            goto L2a
        L4a:
            r2 = move-exception
            r4 = r2
            r2 = 0
        L4e:
            java.util.concurrent.atomic.AtomicInteger r5 = r8.e     // Catch: java.lang.Throwable -> L58
            r5.incrementAndGet()     // Catch: java.lang.Throwable -> L58
            r8.a(r4)     // Catch: java.lang.Throwable -> L58
            goto L2a
        L57:
            return
        L58:
            r4 = move-exception
            r8.c()
            r8.b(r2, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.d.a.m.f():void");
    }

    private void g() {
        synchronized (this) {
            try {
                boolean z = (this.f == null || this.f.getState() == Thread.State.TERMINATED) ? false : true;
                if (!this.g && !this.b.c() && !z) {
                    this.f = new Thread(new b(), "Source reader for " + this.f10835a);
                    this.f.start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void h() {
        synchronized (this.d) {
            try {
                if (!d() && this.b.b() == this.f10835a.a()) {
                    this.b.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i() {
        synchronized (this.c) {
            try {
                try {
                    this.c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new n("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a(byte[] bArr, long j, int i) {
        o.a(bArr, j, i);
        while (!this.b.c() && this.b.b() < i + j && !this.g) {
            g();
            i();
            b();
        }
        int a2 = this.b.a(bArr, j, i);
        if (this.b.c() && this.h != 100) {
            this.h = 100;
            a(100);
        }
        return a2;
    }

    private void b(long j, long j2) {
        a(j, j2);
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    public void a() {
        synchronized (this.d) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("Shutdown proxy for ");
                sb.append(this.f10835a);
                try {
                    this.g = true;
                    if (this.f != null) {
                        this.f.interrupt();
                    }
                    this.b.close();
                } catch (n e) {
                    a(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i) {
        throw null;
    }

    public void a(long j, long j2) {
        int i = j2 == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.h;
        if (j2 >= 0 && z) {
            a(i);
        }
        this.h = i;
    }

    public final void a(Throwable th) {
        boolean z = th instanceof j;
    }
}
