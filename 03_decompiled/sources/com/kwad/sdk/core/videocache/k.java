package com.kwad.sdk.core.videocache;

import com.kwad.sdk.utils.az;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
class k {
    private volatile Thread aZA;
    private final m aZv;
    private final com.kwad.sdk.core.videocache.a aZw;
    private volatile boolean nm;
    private final Object aZx = new Object();
    private final Object aZy = new Object();
    private volatile int aZB = -1;
    private final AtomicInteger aZz = new AtomicInteger();

    public class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            k.this.Pa();
        }

        public /* synthetic */ a(k kVar, byte b) {
            this();
        }
    }

    public k(m mVar, com.kwad.sdk.core.videocache.a aVar) {
        this.aZv = (m) az.checkNotNull(mVar);
        this.aZw = (com.kwad.sdk.core.videocache.a) az.checkNotNull(aVar);
    }

    private void OX() {
        int i = this.aZz.get();
        if (i <= 0) {
            return;
        }
        this.aZz.set(0);
        throw new ProxyCacheException("Error reading source " + i + " times");
    }

    private synchronized void OY() {
        try {
            byte b = 0;
            boolean z = (this.aZA == null || this.aZA.getState() == Thread.State.TERMINATED) ? false : true;
            if (!this.nm && !this.aZw.isCompleted() && !z) {
                this.aZA = new Thread(new a(this, b), "Source reader for " + this.aZv);
                this.aZA.start();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void OZ() {
        synchronized (this.aZx) {
            try {
                try {
                    this.aZx.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        r2 = r2 + r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Pa() {
        /*
            r8 = this;
            r0 = -1
            r2 = 0
            com.kwad.sdk.core.videocache.a r4 = r8.aZw     // Catch: java.lang.Throwable -> L41
            long r2 = r4.OL()     // Catch: java.lang.Throwable -> L41
            com.kwad.sdk.core.videocache.m r4 = r8.aZv     // Catch: java.lang.Throwable -> L41
            r4.aM(r2)     // Catch: java.lang.Throwable -> L41
            com.kwad.sdk.core.videocache.m r4 = r8.aZv     // Catch: java.lang.Throwable -> L41
            long r0 = r4.length()     // Catch: java.lang.Throwable -> L41
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L41
        L19:
            com.kwad.sdk.core.videocache.m r5 = r8.aZv     // Catch: java.lang.Throwable -> L41
            int r5 = r5.read(r4)     // Catch: java.lang.Throwable -> L41
            r6 = -1
            if (r5 == r6) goto L45
            java.lang.Object r6 = r8.aZy     // Catch: java.lang.Throwable -> L41
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L41
            boolean r7 = r8.isStopped()     // Catch: java.lang.Throwable -> L33
            if (r7 == 0) goto L35
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
        L2c:
            r8.Pc()
            r8.j(r2, r0)
            return
        L33:
            r4 = move-exception
            goto L43
        L35:
            com.kwad.sdk.core.videocache.a r7 = r8.aZw     // Catch: java.lang.Throwable -> L33
            r7.d(r4, r5)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            long r5 = (long) r5
            long r2 = r2 + r5
            r8.j(r2, r0)     // Catch: java.lang.Throwable -> L41
            goto L19
        L41:
            r4 = move-exception
            goto L4c
        L43:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            throw r4     // Catch: java.lang.Throwable -> L41
        L45:
            r8.tryComplete()     // Catch: java.lang.Throwable -> L41
            r8.Pb()     // Catch: java.lang.Throwable -> L41
            goto L2c
        L4c:
            java.util.concurrent.atomic.AtomicInteger r5 = r8.aZz     // Catch: java.lang.Throwable -> L55
            r5.incrementAndGet()     // Catch: java.lang.Throwable -> L55
            onError(r4)     // Catch: java.lang.Throwable -> L55
            goto L2c
        L55:
            r4 = move-exception
            r8.Pc()
            r8.j(r2, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.sdk.core.videocache.k.Pa():void");
    }

    private void Pb() {
        this.aZB = 100;
        eC(this.aZB);
    }

    private void Pc() {
        try {
            this.aZv.close();
        } catch (ProxyCacheException e) {
            onError(new ProxyCacheException("Error closing source " + this.aZv, e));
        }
    }

    private boolean isStopped() {
        return Thread.currentThread().isInterrupted() || this.nm;
    }

    private void j(long j, long j2) {
        k(j, j2);
        synchronized (this.aZx) {
            this.aZx.notifyAll();
        }
    }

    private void k(long j, long j2) {
        int i = j2 == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.aZB;
        if (j2 >= 0 && z) {
            eC(i);
        }
        this.aZB = i;
    }

    private static void onError(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            com.kwad.sdk.core.d.c.d("ProxyCache", "ProxyCache is interrupted");
        } else {
            com.kwad.sdk.core.d.c.e("ProxyCache", "ProxyCache error");
        }
    }

    private void tryComplete() {
        synchronized (this.aZy) {
            try {
                if (!isStopped() && this.aZw.OL() == this.aZv.length()) {
                    this.aZw.complete();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void eC(int i) {
    }

    public final void shutdown() {
        synchronized (this.aZy) {
            try {
                com.kwad.sdk.core.d.c.d("ProxyCache", "Shutdown proxy for " + this.aZv);
                try {
                    this.nm = true;
                    if (this.aZA != null) {
                        this.aZA.interrupt();
                    }
                    this.aZw.close();
                } catch (ProxyCacheException e) {
                    onError(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int a(byte[] bArr, long j, int i) {
        l.b(bArr, j, 1024);
        while (!this.aZw.isCompleted() && this.aZw.OL() < 1024 + j && !this.nm) {
            OY();
            OZ();
            OX();
        }
        int a2 = this.aZw.a(bArr, j, 1024);
        if (this.aZw.isCompleted() && this.aZB != 100) {
            this.aZB = 100;
            eC(100);
        }
        return a2;
    }
}
