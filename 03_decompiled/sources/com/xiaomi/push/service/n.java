package com.xiaomi.push.service;

import android.os.SystemClock;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private static long f12394a;
    private static long b;
    private static long c;

    /* renamed from: a, reason: collision with other field name */
    private final a f1027a;

    /* renamed from: a, reason: collision with other field name */
    private final c f1028a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final c f12395a;

        public a(c cVar) {
            this.f12395a = cVar;
        }

        public final void finalize() {
            try {
                synchronized (this.f12395a) {
                    this.f12395a.c = true;
                    this.f12395a.notify();
                }
            } finally {
                super.finalize();
            }
        }
    }

    public static abstract class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        protected int f12396a;

        public b(int i) {
            this.f12396a = i;
        }
    }

    public static final class c extends Thread {

        /* renamed from: b, reason: collision with other field name */
        private boolean f1031b;
        private boolean c;

        /* renamed from: a, reason: collision with root package name */
        private volatile long f12397a = 0;

        /* renamed from: a, reason: collision with other field name */
        private volatile boolean f1030a = false;
        private long b = 50;

        /* renamed from: a, reason: collision with other field name */
        private a f1029a = new a();

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private int f12398a;

            /* renamed from: a, reason: collision with other field name */
            private d[] f1032a;
            private int b;
            private int c;

            private a() {
                this.f12398a = 256;
                this.f1032a = new d[256];
                this.b = 0;
                this.c = 0;
            }

            private void c() {
                int i = this.b;
                int i2 = i - 1;
                int i3 = (i - 2) / 2;
                while (true) {
                    d[] dVarArr = this.f1032a;
                    d dVar = dVarArr[i2];
                    long j = dVar.f1033a;
                    d dVar2 = dVarArr[i3];
                    if (j >= dVar2.f1033a) {
                        return;
                    }
                    dVarArr[i2] = dVar2;
                    dVarArr[i3] = dVar;
                    i2 = i3;
                    i3 = (i3 - 1) / 2;
                }
            }

            public final void b() {
                int i = 0;
                while (i < this.b) {
                    if (this.f1032a[i].f1036a) {
                        this.c++;
                        b(i);
                        i--;
                    }
                    i++;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f1032a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            private void c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.b;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3) {
                        d[] dVarArr = this.f1032a;
                        if (dVarArr[i4].f1033a < dVarArr[i2].f1033a) {
                            i2 = i4;
                        }
                    }
                    d[] dVarArr2 = this.f1032a;
                    d dVar = dVarArr2[i];
                    long j = dVar.f1033a;
                    d dVar2 = dVarArr2[i2];
                    if (j < dVar2.f1033a) {
                        return;
                    }
                    dVarArr2[i] = dVar2;
                    dVarArr2[i2] = dVar;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }

            public final void b(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.b)) {
                    return;
                }
                d[] dVarArr = this.f1032a;
                int i3 = i2 - 1;
                this.b = i3;
                dVarArr[i] = dVarArr[i3];
                dVarArr[i3] = null;
                c(i);
            }

            public final d a() {
                return this.f1032a[0];
            }

            /* renamed from: a, reason: collision with other method in class */
            public final void m820a() {
                this.f1032a = new d[this.f12398a];
                this.b = 0;
            }

            public final void a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    d dVar = this.f1032a[i2];
                    if (dVar.f12399a == i) {
                        dVar.a();
                    }
                }
                b();
            }

            public final void a(int i, b bVar) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    d dVar = this.f1032a[i2];
                    if (dVar.f1034a == bVar) {
                        dVar.a();
                    }
                }
                b();
            }

            /* renamed from: a, reason: collision with other method in class */
            public final void m821a(d dVar) {
                d[] dVarArr = this.f1032a;
                int length = dVarArr.length;
                int i = this.b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f1032a = dVarArr2;
                }
                d[] dVarArr3 = this.f1032a;
                int i2 = this.b;
                this.b = i2 + 1;
                dVarArr3[i2] = dVar;
                c();
            }

            /* renamed from: a, reason: collision with other method in class */
            public final boolean m822a() {
                return this.b == 0;
            }

            /* renamed from: a, reason: collision with other method in class */
            public final boolean m823a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f1032a[i2].f12399a == i) {
                        return true;
                    }
                }
                return false;
            }
        }

        public c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
        
            r10.f12397a = android.os.SystemClock.uptimeMillis();
            r10.f1030a = true;
            r2.f1034a.run();
            r10.f1030a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00a8, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a9, code lost:
        
            r10.f1031b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
        
            throw r1;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 182
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.n.c.run():void");
        }

        public final synchronized void a() {
            this.f1031b = true;
            this.f1029a.m820a();
            notify();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(d dVar) {
            this.f1029a.m821a(dVar);
            notify();
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m819a() {
            return this.f1030a && SystemClock.uptimeMillis() - this.f12397a > 600000;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        int f12399a;

        /* renamed from: a, reason: collision with other field name */
        long f1033a;

        /* renamed from: a, reason: collision with other field name */
        b f1034a;

        /* renamed from: a, reason: collision with other field name */
        final Object f1035a = new Object();

        /* renamed from: a, reason: collision with other field name */
        boolean f1036a;
        private long b;

        public void a(long j) {
            synchronized (this.f1035a) {
                this.b = j;
            }
        }

        public boolean a() {
            boolean z;
            synchronized (this.f1035a) {
                try {
                    z = !this.f1036a && this.f1033a > 0;
                    this.f1036a = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }
    }

    static {
        long elapsedRealtime = SystemClock.elapsedRealtime() > 0 ? SystemClock.elapsedRealtime() : 0L;
        f12394a = elapsedRealtime;
        b = elapsedRealtime;
    }

    public n() {
        this(false);
    }

    public static synchronized long a() {
        long j;
        synchronized (n.class) {
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = b;
                if (elapsedRealtime > j2) {
                    f12394a += elapsedRealtime - j2;
                }
                b = elapsedRealtime;
                j = f12394a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    private static synchronized long b() {
        long j;
        synchronized (n.class) {
            j = c;
            c = 1 + j;
        }
        return j;
    }

    public n(String str) {
        this(str, false);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m814a() {
        com.xiaomi.channel.commonutils.logger.b.m131a("quit. finalizer:" + this.f1027a);
        this.f1028a.a();
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m817b() {
        synchronized (this.f1028a) {
            this.f1028a.f1029a.m820a();
        }
    }

    public n(String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        c cVar = new c(str, z);
        this.f1028a = cVar;
        this.f1027a = new a(cVar);
    }

    private void b(b bVar, long j) {
        synchronized (this.f1028a) {
            try {
                if (this.f1028a.f1031b) {
                    throw new IllegalStateException("Timer was canceled");
                }
                long a2 = j + a();
                if (a2 < 0) {
                    throw new IllegalArgumentException("Illegal delay to start the TimerTask: ".concat(String.valueOf(a2)));
                }
                d dVar = new d();
                dVar.f12399a = bVar.f12396a;
                dVar.f1034a = bVar;
                dVar.f1033a = a2;
                this.f1028a.a(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i) {
        synchronized (this.f1028a) {
            this.f1028a.f1029a.a(i);
        }
    }

    public n(boolean z) {
        this("Timer-" + b(), z);
    }

    public void a(int i, b bVar) {
        synchronized (this.f1028a) {
            this.f1028a.f1029a.a(i, bVar);
        }
    }

    public void a(b bVar) {
        if (com.xiaomi.channel.commonutils.logger.b.a() > 0 || Thread.currentThread() == this.f1028a) {
            bVar.run();
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    public void a(b bVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("delay < 0: ".concat(String.valueOf(j)));
        }
        b(bVar, j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m815a() {
        return this.f1028a.m819a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m816a(int i) {
        boolean m823a;
        synchronized (this.f1028a) {
            m823a = this.f1028a.f1029a.m823a(i);
        }
        return m823a;
    }
}
