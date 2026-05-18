package com.igexin.c.a.d;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import com.igexin.push.d.c.n;
import com.igexin.push.g.o;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g extends BroadcastReceiver implements Comparator<f> {
    public static final long E = TimeUnit.SECONDS.toMillis(2);
    protected static final String F = "AlarmTaskSchedule.";
    protected static final String G = "AlarmTaskScheduleBak.";
    protected static final String H = "AlarmNioTaskSchedule.";
    public static final String h = "TaskService";
    public static final String i = "com.igexin.c.a.d.g";
    static final byte j = -1;
    static final byte k = 0;
    static final byte l = 1;
    static final byte m = 2;
    static final byte n = Byte.MIN_VALUE;
    static final byte o = 7;
    public PendingIntent A;
    public String B;
    volatile long C;
    public volatile boolean D;
    public boolean t;
    public PowerManager v;
    public AlarmManager w;
    public Intent x;
    public PendingIntent y;
    public Intent z;
    final ReentrantLock u = new ReentrantLock();
    public boolean I = false;
    final HashMap<Long, com.igexin.c.a.d.a.c> q = new HashMap<>(7);
    public final e<f> s = new e<>(this, this);
    final d r = new d();
    public final b p = new b();

    /* renamed from: com.igexin.c.a.d.g$1, reason: invalid class name */
    public class AnonymousClass1 extends IntentFilter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5984a;

        public AnonymousClass1(Context context) {
            this.f5984a = context;
            addAction(g.F + context.getPackageName());
            addAction(g.G + context.getPackageName());
            addAction("android.intent.action.SCREEN_OFF");
            addAction("android.intent.action.SCREEN_ON");
        }
    }

    public final class a {
        volatile int g;
        final ReentrantLock c = new ReentrantLock();

        /* renamed from: a, reason: collision with root package name */
        final BlockingQueue<f> f5985a = new SynchronousQueue();
        final HashMap<Integer, RunnableC0582a> b = new HashMap<>();
        volatile long e = TimeUnit.SECONDS.toNanos(60);
        volatile int f = 0;
        ThreadFactory d = new b();
        volatile int h = Integer.MAX_VALUE;

        /* renamed from: com.igexin.c.a.d.g$a$a, reason: collision with other inner class name */
        public final class RunnableC0582a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final BlockingQueue<f> f5986a = new LinkedBlockingQueue();
            f b;
            f c;
            volatile int d;
            volatile boolean e;

            public RunnableC0582a(f fVar) {
                this.b = fVar;
            }

            private void a() {
                this.f5986a.clear();
                this.c = null;
            }

            private f b() {
                f poll;
                while (this.d != 0) {
                    try {
                        poll = this.f5986a.poll(a.this.e, TimeUnit.NANOSECONDS);
                    } catch (InterruptedException e) {
                        com.igexin.c.a.c.a.a(e);
                    }
                    if (poll != null) {
                        return poll;
                    }
                    if (this.f5986a.isEmpty()) {
                        ReentrantLock reentrantLock = a.this.c;
                        reentrantLock.lock();
                        try {
                            if (this.f5986a.isEmpty()) {
                                a.this.b.remove(Integer.valueOf(this.d));
                                this.d = 0;
                                return null;
                            }
                        } finally {
                            reentrantLock.unlock();
                        }
                    } else {
                        continue;
                    }
                }
                return null;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z = true;
                while (z) {
                    try {
                        try {
                            f fVar = this.b;
                            this.b = null;
                            while (true) {
                                if (fVar == null) {
                                    fVar = b();
                                    if (fVar == null && (fVar = a.this.b()) == null) {
                                        z = a.this.a(this);
                                        if (!z) {
                                        }
                                    }
                                }
                                this.c = null;
                                if (this.d == 0) {
                                    this.d = fVar.C;
                                }
                                boolean z2 = true;
                                f fVar2 = fVar;
                                while (z2) {
                                    try {
                                        try {
                                            fVar2.b_();
                                            fVar2.o();
                                            if (!fVar2.v) {
                                                fVar2.d_();
                                            }
                                        } catch (Exception e) {
                                            com.igexin.c.a.c.a.a(e);
                                            com.igexin.c.a.c.a.a(g.h + e.toString(), new Object[0]);
                                            fVar2.v = true;
                                            fVar2.E = e;
                                            fVar2.p();
                                            fVar2.l();
                                            g.this.a((Object) fVar2);
                                            g.this.e();
                                            if (!fVar2.v) {
                                                fVar2.d_();
                                            }
                                            if (!fVar2.m && fVar2.p && fVar2.w != 0) {
                                            }
                                        }
                                    } catch (Throwable th) {
                                        if (!fVar2.v) {
                                            fVar2.d_();
                                        }
                                        if (fVar2.m || !fVar2.p || fVar2.w == 0) {
                                            throw th;
                                        }
                                    }
                                    if (!fVar2.m && fVar2.p && fVar2.w != 0) {
                                    }
                                    z2 = false;
                                    fVar2 = null;
                                }
                                this.c = fVar;
                                fVar = null;
                            }
                            throw th;
                        } catch (Exception e2) {
                            com.igexin.c.a.c.a.a(e2);
                            com.igexin.c.a.c.a.a("TaskService|Worker|run()|error" + e2.toString(), new Object[0]);
                            z = a.this.a(this);
                            if (!z) {
                                a();
                            }
                        }
                    } catch (Throwable th2) {
                        if (!a.this.a(this)) {
                            a();
                        }
                        throw th2;
                    }
                }
            }

            private void a(f fVar) {
                if (this.d == 0) {
                    this.d = fVar.C;
                }
                boolean z = true;
                while (z) {
                    try {
                        try {
                            fVar.b_();
                            fVar.o();
                            if (!fVar.v) {
                                fVar.d_();
                            }
                        } catch (Exception e) {
                            com.igexin.c.a.c.a.a(e);
                            com.igexin.c.a.c.a.a(g.h + e.toString(), new Object[0]);
                            fVar.v = true;
                            fVar.E = e;
                            fVar.p();
                            fVar.l();
                            g.this.a((Object) fVar);
                            g.this.e();
                            if (!fVar.v) {
                                fVar.d_();
                            }
                            if (!fVar.m && fVar.p && fVar.w != 0) {
                            }
                        }
                    } finally {
                    }
                    if (!fVar.m && fVar.p && fVar.w != 0) {
                    }
                    fVar = null;
                    z = false;
                }
            }
        }

        public final class b implements ThreadFactory {

            /* renamed from: a, reason: collision with root package name */
            final AtomicInteger f5987a = new AtomicInteger(0);

            public b() {
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "TS-pool-" + this.f5987a.incrementAndGet());
            }
        }

        public a() {
        }

        private void c(f fVar) {
            fVar.getClass();
            if (fVar.C != 0) {
                ReentrantLock reentrantLock = this.c;
                reentrantLock.lock();
                try {
                    RunnableC0582a runnableC0582a = this.b.get(Integer.valueOf(fVar.C));
                    if (runnableC0582a != null) {
                        runnableC0582a.f5986a.offer(fVar);
                        return;
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            if (this.g >= this.f || !a(fVar)) {
                if (!this.f5985a.offer(fVar)) {
                    b(fVar);
                } else if (this.g == 0) {
                    a();
                }
            }
        }

        private void d(f fVar) {
            if (this.g >= this.f || !a(fVar)) {
                if (!this.f5985a.offer(fVar)) {
                    b(fVar);
                } else if (this.g == 0) {
                    a();
                }
            }
        }

        private Thread e(f fVar) {
            int i;
            RunnableC0582a runnableC0582a = new RunnableC0582a(fVar);
            if (fVar != null && (i = fVar.C) != 0) {
                this.b.put(Integer.valueOf(i), runnableC0582a);
            }
            Thread newThread = this.d.newThread(runnableC0582a);
            if (newThread != null) {
                this.g++;
            }
            return newThread;
        }

        public final void a() {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                Thread thread = null;
                if (this.g < Math.max(this.f, 1) && !this.f5985a.isEmpty()) {
                    thread = e(null);
                }
                if (thread != null) {
                    thread.start();
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        public final f b() {
            f poll;
            while (true) {
                try {
                    poll = this.g > this.f ? this.f5985a.poll(this.e, TimeUnit.NANOSECONDS) : this.f5985a.take();
                } catch (InterruptedException e) {
                    com.igexin.c.a.c.a.a(e);
                }
                if (poll != null) {
                    return poll;
                }
                if (this.f5985a.isEmpty()) {
                    return null;
                }
            }
        }

        public final boolean a(f fVar) {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                Thread e = this.g < this.f ? e(fVar) : null;
                if (e == null) {
                    return false;
                }
                e.start();
                return true;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final boolean b(f fVar) {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                Thread e = this.g < this.h ? e(fVar) : null;
                if (e == null) {
                    return false;
                }
                e.start();
                return true;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final boolean a(RunnableC0582a runnableC0582a) {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                int i = this.g - 1;
                this.g = i;
                if (i == 0 && !this.f5985a.isEmpty()) {
                    Thread e = e(null);
                    if (e != null) {
                        e.start();
                    }
                } else if (!runnableC0582a.f5986a.isEmpty()) {
                    reentrantLock.unlock();
                    return true;
                }
                this.b.remove(Integer.valueOf(runnableC0582a.d));
                reentrantLock.unlock();
                return false;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final class b extends Thread {

        /* renamed from: a, reason: collision with root package name */
        volatile boolean f5988a = true;
        long b;
        long c;
        a d;

        public b() {
            setName("TS-processor");
        }

        private static void a() {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(13:6|(1:(4:(3:31|32|(2:35|20)(4:34|26|27|28))|10|11|(3:13|(2:18|19)(3:21|22|23)|20)(4:25|26|27|28)))(3:68|69|(5:78|79|(1:81)|82|(5:84|85|86|88|(4:112|113|114|115)(2:90|91))(1:122))(2:71|(4:75|76|77|28)))|36|37|38|(1:40)|41|(1:43)|46|10|11|(0)(0)|4) */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x0087, code lost:
        
            r4.b(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0081, code lost:
        
            if (r4.g != 0) goto L115;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x0083, code lost:
        
            r4.a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00e5, code lost:
        
            r4 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00e6, code lost:
        
            com.igexin.c.a.c.a.a(r4);
            com.igexin.c.a.c.a.a(com.igexin.c.a.d.g.h, r4.toString());
            com.igexin.c.a.c.a.a("TaskService|SERVICE_PROCESSING|error|" + r4.toString(), new java.lang.Object[0]);
            r5.v = true;
            r5.E = r4;
            r5.p();
            r5.l();
            r13.e.r.a(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0118, code lost:
        
            r13.e.f();
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x011f, code lost:
        
            if (r5.v == false) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0121, code lost:
        
            r5.d_();
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0126, code lost:
        
            if (r5.m == false) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x012a, code lost:
        
            if (r5.q == false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x006f, code lost:
        
            if (r4.g >= r4.f) goto L107;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0075, code lost:
        
            if (r4.a(r5) != false) goto L113;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x007d, code lost:
        
            if (r4.f5985a.offer(r5) == false) goto L110;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0145 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 392
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.igexin.c.a.d.g.b.run():void");
        }
    }

    public g() {
        f.H = this;
    }

    private static int a(f fVar, f fVar2) {
        if (fVar.w < fVar2.w) {
            return -1;
        }
        if (fVar.w > fVar2.w) {
            return 1;
        }
        int i2 = fVar.D;
        int i3 = fVar2.D;
        if (i2 > i3) {
            return -1;
        }
        if (i2 < i3) {
            return 1;
        }
        if (fVar.x < fVar2.x) {
            return -1;
        }
        if (fVar.x > fVar2.x) {
            return 1;
        }
        return fVar.hashCode() - fVar2.hashCode();
    }

    @TargetApi(19)
    private void b(long j2) {
        if (o.l()) {
            return;
        }
        com.igexin.c.a.c.a.a("setnioalarm|" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j2)), new Object[0]);
        if (j2 < 0) {
            j2 = System.currentTimeMillis() + E;
        }
        try {
            try {
                if (this.t) {
                    this.w.setExact(0, j2, this.A);
                } else {
                    this.w.setAndAllowWhileIdle(0, j2, this.y);
                }
            } catch (Exception unused) {
                this.w.set(0, j2, this.A);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(h, th.toString());
        }
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(f fVar, f fVar2) {
        f fVar3 = fVar;
        f fVar4 = fVar2;
        if (fVar3.w < fVar4.w) {
            return -1;
        }
        if (fVar3.w > fVar4.w) {
            return 1;
        }
        int i2 = fVar3.D;
        int i3 = fVar4.D;
        if (i2 > i3) {
            return -1;
        }
        if (i2 < i3) {
            return 1;
        }
        if (fVar3.x < fVar4.x) {
            return -1;
        }
        if (fVar3.x > fVar4.x) {
            return 1;
        }
        return fVar3.hashCode() - fVar4.hashCode();
    }

    public final void d() {
        try {
            PendingIntent pendingIntent = this.A;
            if (pendingIntent != null) {
                this.w.cancel(pendingIntent);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(h, th.toString());
        }
    }

    public final void e() {
        b bVar = this.p;
        if (bVar == null || bVar.isInterrupted()) {
            return;
        }
        this.p.interrupt();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        if (r4 < 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        ((com.igexin.c.a.d.f) r0).d_();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
    
        if (r4 < 0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0000 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            r8 = this;
        L0:
            com.igexin.c.a.d.d r0 = r8.r
            boolean r0 = r0.c()
            if (r0 != 0) goto Lcf
            com.igexin.c.a.d.d r0 = r8.r
            com.igexin.c.a.d.a.e r0 = r0.d()
            if (r0 != 0) goto L11
            return
        L11:
            r1 = 1
            r0.a(r1)
            java.util.concurrent.locks.ReentrantLock r1 = r8.u
            r1.lock()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            java.util.HashMap<java.lang.Long, com.igexin.c.a.d.a.c> r4 = r8.q     // Catch: java.lang.Throwable -> L42
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r4 != 0) goto L66
            long r4 = r0.k()     // Catch: java.lang.Throwable -> L42
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 == 0) goto L45
            java.util.HashMap<java.lang.Long, com.igexin.c.a.d.a.c> r6 = r8.q     // Catch: java.lang.Throwable -> L42
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r4 = r6.get(r4)     // Catch: java.lang.Throwable -> L42
            com.igexin.c.a.d.a.c r4 = (com.igexin.c.a.d.a.c) r4     // Catch: java.lang.Throwable -> L42
            if (r4 == 0) goto L66
            boolean r4 = a(r0, r4)     // Catch: java.lang.Throwable -> L42
            goto L67
        L42:
            r4 = move-exception
            r5 = r3
            goto L7b
        L45:
            java.util.HashMap<java.lang.Long, com.igexin.c.a.d.a.c> r4 = r8.q     // Catch: java.lang.Throwable -> L42
            java.util.Collection r4 = r4.values()     // Catch: java.lang.Throwable -> L42
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L42
            r5 = r3
        L50:
            boolean r6 = r4.hasNext()     // Catch: java.lang.Throwable -> L64
            if (r6 == 0) goto L62
            java.lang.Object r6 = r4.next()     // Catch: java.lang.Throwable -> L64
            com.igexin.c.a.d.a.c r6 = (com.igexin.c.a.d.a.c) r6     // Catch: java.lang.Throwable -> L64
            boolean r5 = a(r0, r6)     // Catch: java.lang.Throwable -> L64
            if (r5 == 0) goto L50
        L62:
            r4 = r5
            goto L67
        L64:
            r4 = move-exception
            goto L7b
        L66:
            r4 = r3
        L67:
            if (r4 != 0) goto L77
            int r4 = r0.c()
            if (r4 <= r2) goto L77
            if (r4 >= 0) goto L77
        L71:
            r2 = r0
            com.igexin.c.a.d.f r2 = (com.igexin.c.a.d.f) r2
            r2.d_()
        L77:
            r1.unlock()
            goto La9
        L7b:
            com.igexin.c.a.c.a.a(r4)     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r6 = "TaskService"
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> Lbb
            com.igexin.c.a.c.a.a(r6, r7)     // Catch: java.lang.Throwable -> Lbb
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r7 = "TaskService|"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lbb
            r6.append(r4)     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> Lbb
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lbb
            com.igexin.c.a.c.a.a(r4, r6)     // Catch: java.lang.Throwable -> Lbb
            if (r5 != 0) goto L77
            int r4 = r0.c()
            if (r4 <= r2) goto L77
            if (r4 >= 0) goto L77
            goto L71
        La9:
            boolean r0 = r0 instanceof com.igexin.push.d.c.k
            if (r0 == 0) goto L0
            com.igexin.c.a.d.d r0 = r8.r
            r0.b()
            java.lang.String r0 = "TaskService|queue -> secondRespQueue"
            java.lang.Object[] r1 = new java.lang.Object[r3]
            com.igexin.c.a.c.a.a(r0, r1)
            goto L0
        Lbb:
            r3 = move-exception
            if (r5 != 0) goto Lcb
            int r4 = r0.c()
            if (r4 <= r2) goto Lcb
            if (r4 >= 0) goto Lcb
            com.igexin.c.a.d.f r0 = (com.igexin.c.a.d.f) r0
            r0.d_()
        Lcb:
            r1.unlock()
            throw r3
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.c.a.d.g.f():void");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.D = true;
            com.igexin.c.a.c.a.a("screenoff", new Object[0]);
            if (this.s.g.get() > 0) {
                a(this.s.g.get());
                return;
            }
            return;
        }
        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            this.D = false;
            com.igexin.c.a.c.a.a("screenon", new Object[0]);
            return;
        }
        if (intent.getAction().startsWith(F) || intent.getAction().startsWith(G)) {
            Calendar.getInstance().getTime().toLocaleString();
            com.igexin.c.a.c.a.a("receivealarm|" + this.D, new Object[0]);
            e();
            return;
        }
        if (this.B.equals(intent.getAction())) {
            Calendar calendar = Calendar.getInstance();
            com.igexin.c.a.c.a.b(i, "CPU ON + NioAlarmReceiver:-> cTime; " + calendar.getTime().toLocaleString());
            try {
                com.igexin.c.a.c.a.a(h, " alarm time out #######");
                com.igexin.c.a.c.a.a("TaskService|alarm time out #######", new Object[0]);
                com.igexin.c.a.b.a.a.d.a().f();
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
        }
    }

    private void a() {
        try {
            PendingIntent pendingIntent = this.y;
            if (pendingIntent != null) {
                this.w.cancel(pendingIntent);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(h, th.toString());
        }
    }

    private boolean b() {
        e<f> eVar = this.s;
        if (eVar == null) {
            return false;
        }
        eVar.c.clear();
        return true;
    }

    private void a(int i2, TimeUnit timeUnit) {
        this.p.b = TimeUnit.MILLISECONDS.convert(i2, timeUnit);
    }

    @TargetApi(19)
    public final void a(long j2) {
        if (this.D) {
            com.igexin.c.a.c.a.a("setalarm|" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j2)), new Object[0]);
            if (j2 < 0) {
                j2 = System.currentTimeMillis() + E;
            }
            try {
                PendingIntent pendingIntent = this.y;
                if (pendingIntent != null) {
                    try {
                        if (this.t) {
                            this.w.setExact(0, j2, pendingIntent);
                        } else {
                            this.w.setAndAllowWhileIdle(0, j2, pendingIntent);
                        }
                    } catch (Throwable unused) {
                        this.w.set(0, j2, this.y);
                    }
                }
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(h, th.toString());
                com.igexin.c.a.c.a.a(h + th.toString(), new Object[0]);
            }
        }
    }

    private void a(Context context) {
        if (this.I) {
            return;
        }
        if (!o.l()) {
            this.v = (PowerManager) context.getSystemService("power");
            this.D = true;
            this.w = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    this.t = ((Boolean) AlarmManager.class.getDeclaredMethod("canScheduleExactAlarms", null).invoke(this.w, null)).booleanValue();
                } else {
                    this.t = true;
                }
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(context);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 33) {
                context.registerReceiver(this, anonymousClass1, com.igexin.push.core.e.ac, null, 4);
            } else {
                context.registerReceiver(this, anonymousClass1, com.igexin.push.core.e.ac, null);
            }
            this.B = H + context.getPackageName();
            if (i2 > 33) {
                context.registerReceiver(this, new IntentFilter(this.B), com.igexin.push.core.e.ac, null, 4);
            } else {
                context.registerReceiver(this, new IntentFilter(this.B), com.igexin.push.core.e.ac, null);
            }
            int i3 = (o.a(context) < 31 || i2 < 30) ? 134217728 : 201326592;
            this.x = new Intent(F + context.getPackageName());
            this.y = PendingIntent.getBroadcast(context, hashCode(), this.x, i3);
            hashCode();
            this.z = new Intent(this.B);
            this.A = PendingIntent.getBroadcast(context, hashCode() + 2, this.z, i3);
            hashCode();
        }
        this.p.start();
        try {
            Thread.yield();
        } catch (Throwable th2) {
            com.igexin.c.a.c.a.a(th2);
        }
        this.I = true;
    }

    public final boolean a(com.igexin.c.a.d.a.c cVar) {
        ReentrantLock reentrantLock = this.u;
        if (reentrantLock.tryLock()) {
            try {
                if (this.q.containsKey(Long.valueOf(cVar.g()))) {
                    return false;
                }
                this.q.put(Long.valueOf(cVar.g()), cVar);
                reentrantLock.unlock();
                return true;
            } catch (Throwable th) {
                try {
                    com.igexin.c.a.c.a.a(th);
                    com.igexin.c.a.c.a.a("TaskService|" + th.toString(), new Object[0]);
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
        return false;
    }

    private static boolean a(com.igexin.c.a.d.a.e eVar, com.igexin.c.a.d.a.c cVar) {
        int c = eVar.c();
        if (c <= Integer.MIN_VALUE || c >= 0) {
            if (c < 0 || c >= Integer.MAX_VALUE) {
                return false;
            }
            return cVar.a(eVar);
        }
        f fVar = (f) eVar;
        boolean a2 = fVar.v ? false : cVar.a(eVar);
        if (a2) {
            fVar.d_();
        }
        return a2;
    }

    private boolean a(f fVar) {
        e<f> eVar = this.s;
        return eVar != null && eVar.c(fVar);
    }

    public final boolean a(f fVar, boolean z) {
        fVar.getClass();
        int i2 = 0;
        if (fVar.q || fVar.m) {
            return false;
        }
        e<f> eVar = this.s;
        if ((fVar instanceof com.igexin.c.a.b.f) && (((com.igexin.c.a.b.f) fVar).d instanceof com.igexin.push.d.c.o)) {
            if (z) {
                i2 = Integer.MAX_VALUE;
            }
        } else if (z) {
            i2 = eVar.d.incrementAndGet();
        }
        fVar.D = i2;
        return eVar.a((e<f>) fVar);
    }

    private boolean a(f fVar, boolean z, int i2, long j2, byte b2, Object obj, com.igexin.c.a.d.a.d dVar, int i3, com.igexin.c.a.d.a.g gVar) {
        fVar.getClass();
        fVar.A = i2;
        fVar.a((int) b2);
        fVar.F = obj;
        fVar.O = dVar;
        fVar.a(j2, TimeUnit.MILLISECONDS);
        fVar.a(i3, gVar);
        return a(fVar, z);
    }

    public final boolean a(f fVar, boolean z, boolean z2) {
        fVar.getClass();
        boolean z3 = false;
        if (fVar.n) {
            return false;
        }
        if (!z || z2) {
            if (z2 && z) {
                z3 = true;
            }
            return a(fVar, z3);
        }
        fVar.d();
        try {
            try {
                fVar.b_();
                fVar.o();
                if (!fVar.v) {
                    fVar.d_();
                }
                return true;
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
                fVar.v = true;
                fVar.E = e;
                fVar.l();
                fVar.p();
                a((Object) fVar);
                e();
                if (!fVar.v) {
                    fVar.d_();
                }
                return false;
            }
        } catch (Throwable th) {
            if (!fVar.v) {
                fVar.d_();
            }
            throw th;
        }
    }

    private boolean a(Class cls) {
        e<f> eVar = this.s;
        return eVar != null && eVar.a(cls);
    }

    public final boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        obj.hashCode();
        try {
            if (obj instanceof n) {
                obj.hashCode();
            }
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
        }
        obj.hashCode();
        com.igexin.c.a.c.a.a("TaskService|responseQueue ++ task = " + obj.getClass().getName() + "@" + obj.hashCode(), new Object[0]);
        if (!(obj instanceof com.igexin.c.a.d.a.e)) {
            throw new ClassCastException("response Obj is not a TaskResult ");
        }
        com.igexin.c.a.d.a.e eVar = (com.igexin.c.a.d.a.e) obj;
        if (eVar.j()) {
            return false;
        }
        eVar.a(false);
        if ((obj instanceof com.igexin.push.d.b.a) || (obj instanceof com.igexin.push.d.b.b)) {
            this.r.a();
            com.igexin.c.a.c.a.a("TaskService|change to primaryQueue", new Object[0]);
        }
        this.r.a(eVar);
        return true;
    }
}
