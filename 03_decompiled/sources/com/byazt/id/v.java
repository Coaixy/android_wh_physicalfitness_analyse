package com.byazt.id;

import com.byazt.hd.ax;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 116, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public boolean c;
    public volatile boolean dw;
    public volatile ThreadPoolExecutor f;
    public volatile ScheduledExecutorService g;
    public volatile boolean gi;
    public int i;
    public com.byazt.pm.eb iy;
    public volatile boolean lg;
    public volatile ThreadPoolExecutor q;
    public com.byazt.pm.ix x;
    public static final int st = mi.st;
    public static final v ix = new v();
    public volatile boolean l = true;
    public long re = 5000;
    public long mi = SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
    public volatile boolean dm = true;
    public boolean m = true;
    public long v = 100;
    public long sl = 50;
    public long t = 1000;
    public long ax = 3000;
    public boolean ek = false;
    public volatile boolean e = true;
    public boolean jf = true;
    public boolean p = true;
    public volatile boolean qj = true;
    public volatile boolean z = true;
    public int k = Math.min(st, 4);
    public int eb = 50;

    private v() {
    }

    public boolean ax() {
        return this.dw;
    }

    public int dm() {
        return this.k;
    }

    public boolean e() {
        return this.qj && mi.eb();
    }

    public boolean eb() {
        return this.l;
    }

    public boolean ek() {
        return this.gi;
    }

    public long f() {
        return this.t;
    }

    public boolean g() {
        return this.ek;
    }

    public boolean ix(int i) {
        return (this.i & i) == i;
    }

    public long iy() {
        return this.sl;
    }

    public long k() {
        return this.v;
    }

    public com.byazt.pm.ix l() {
        return this.x;
    }

    public ThreadPoolExecutor lg() {
        if (this.f == null) {
            synchronized (this) {
                try {
                    if (this.f == null) {
                        this.f = new com.byazt.mq.k(this.k, this.eb, this.mi, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new m(10, "a") { // from class: com.byazt.id.v.1
                            @Override // com.byazt.id.m
                            public Thread st(ThreadGroup threadGroup, Runnable runnable, String str) {
                                return new Thread(threadGroup, runnable, str);
                            }
                        });
                    }
                } finally {
                }
            }
        }
        return this.f;
    }

    public ThreadPoolExecutor m() {
        if (this.q == null) {
            synchronized (this) {
                if (this.q == null) {
                    this.q = new com.byazt.mq.ix(this.k, this.eb, this.re, TimeUnit.MILLISECONDS, new m(10, "b") { // from class: com.byazt.id.v.2
                        @Override // com.byazt.id.m
                        public Thread st(ThreadGroup threadGroup, Runnable runnable, String str) {
                            return new Thread(threadGroup, runnable, str);
                        }
                    });
                    if (this.z) {
                        try {
                            this.q.allowCoreThreadTimeOut(true);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        return this.q;
    }

    public com.byazt.pm.eb mi() {
        if (this.iy == null) {
            this.iy = new com.byazt.pm.eb();
        }
        return this.iy;
    }

    public long q() {
        return this.ax;
    }

    public boolean re() {
        return this.c;
    }

    public ScheduledExecutorService sl() {
        if (this.g == null) {
            synchronized (this) {
                try {
                    if (this.g == null) {
                        this.g = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.byazt.id.v.3
                            @Override // java.util.concurrent.ThreadFactory
                            public Thread newThread(Runnable runnable) {
                                return new Thread(runnable, v.this.c ? "csj-p-wp" : "csj-wp");
                            }
                        }, com.byazt.yo.st.st);
                    }
                } finally {
                }
            }
        }
        return this.g;
    }

    public ThreadPoolExecutor t() {
        return this.lg ? m() : lg();
    }

    public int v() {
        return this.eb;
    }

    public void dm(boolean z) {
        if (this.dw) {
            return;
        }
        if (this.q != null) {
            this.q.allowCoreThreadTimeOut(z);
        }
        this.z = z;
    }

    public void eb(boolean z) {
        this.lg = z;
    }

    public boolean ix() {
        return this.jf;
    }

    public void k(boolean z) {
        this.c = z;
    }

    public void l(boolean z) {
        this.l = z;
    }

    public void re(boolean z) {
        this.dm = z;
    }

    public void st(int i) {
        this.i = i;
    }

    public void ix(boolean z) {
        this.jf = z;
    }

    public void k(int i) {
        this.eb = i;
        lg().setMaximumPoolSize(i);
        m().setMaximumPoolSize(i);
    }

    public void l(int i) {
        this.k = i;
        lg().setCorePoolSize(i);
        m().setCorePoolSize(i);
    }

    public boolean st() {
        return this.m;
    }

    public void ix(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor == null) {
            return;
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.f;
        this.f = threadPoolExecutor;
        if (threadPoolExecutor2 == null || threadPoolExecutor2 == threadPoolExecutor) {
            return;
        }
        ((com.byazt.mq.k) threadPoolExecutor2).l();
        eb.st(threadPoolExecutor, threadPoolExecutor2);
    }

    public void mi(boolean z) {
        if (z) {
            dm(false);
            mi.st(false);
        }
        this.dw = z;
    }

    public void st(boolean z) {
        this.m = z;
    }

    public void st(com.byazt.pm.ix ixVar) {
        this.x = ixVar;
    }

    public void k(long j) {
        this.ax = j;
    }

    public void l(long j) {
        this.t = j;
    }

    public void st(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor == null) {
            return;
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.q;
        this.q = threadPoolExecutor;
        if (threadPoolExecutor2 == null || threadPoolExecutor2 == threadPoolExecutor) {
            return;
        }
        eb.st(threadPoolExecutor, threadPoolExecutor2);
    }

    public void lg(boolean z) {
        this.ek = z;
    }

    public void ix(long j) {
        this.sl = j;
    }

    public void st(ScheduledExecutorService scheduledExecutorService) {
        if (scheduledExecutorService == null) {
            return;
        }
        final ScheduledExecutorService scheduledExecutorService2 = this.g;
        this.g = scheduledExecutorService;
        if (scheduledExecutorService2 == null || scheduledExecutorService2 == scheduledExecutorService) {
            return;
        }
        this.g.schedule(new Runnable() { // from class: com.byazt.id.v.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    scheduledExecutorService2.shutdown();
                } catch (Exception e) {
                    ax.l("ThreadCenter", e);
                }
            }
        }, 5000L, TimeUnit.MILLISECONDS);
    }

    public void st(long j) {
        this.re = j;
        m().setKeepAliveTime(j, TimeUnit.MILLISECONDS);
    }
}
