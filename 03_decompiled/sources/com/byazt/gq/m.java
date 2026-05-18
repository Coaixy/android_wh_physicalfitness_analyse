package com.byazt.gq;

import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.jg.mi;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 277, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class m {
    public static final Executor k = new com.byazt.yo.k(0, Integer.MAX_VALUE, 20, TimeUnit.SECONDS, new SynchronousQueue(), com.byazt.jj.l.st("OkHttp ConnectionPool", true));
    public static final /* synthetic */ boolean l = true;
    public long dm;
    public int eb;
    public boolean ix;
    public final Runnable lg;
    public final Deque<com.byazt.jg.l> m;
    public List<String> mi;
    public long re;
    public final com.byazt.jg.k st;

    public m() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    private boolean l(com.byazt.jg.l lVar) {
        try {
            List<String> list = this.mi;
            if (list != null && !list.isEmpty() && lVar.st() != null && lVar.st().st() != null && lVar.st().st().st() != null && lVar.st().st().st().mi() != null) {
                String mi = lVar.st().st().st().mi();
                if (!TextUtils.isEmpty(mi)) {
                    if (this.mi.contains(mi)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean ix(com.byazt.jg.l lVar) {
        if (!l && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (lVar.st || this.eb == 0) {
            this.m.remove(lVar);
            return true;
        }
        notifyAll();
        return false;
    }

    public void st(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.containsKey("max_idle_cnt")) {
                    int i = bundle.getInt("max_idle_cnt");
                    if (i <= 5) {
                        i = this.eb;
                    }
                    this.eb = i;
                }
                if (bundle.containsKey("max_idle_time")) {
                    long j = bundle.getLong("max_idle_time");
                    this.re = j > 5 ? TimeUnit.MINUTES.toNanos(j) : this.re;
                }
                if (bundle.containsKey("white_hosts") && bundle.containsKey("white_extra_idle_time")) {
                    this.mi = bundle.getStringArrayList("white_hosts");
                    long j2 = bundle.getLong("white_extra_idle_time");
                    this.dm = j2 > 0 ? TimeUnit.MINUTES.toNanos(j2) : 0L;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public m(int i, long j, TimeUnit timeUnit) {
        this.lg = new Runnable() { // from class: com.byazt.gq.m.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long st = m.this.st(System.nanoTime());
                    if (st == -1) {
                        return;
                    }
                    if (st > 0) {
                        long j2 = st / 1000000;
                        long j3 = st - (1000000 * j2);
                        synchronized (m.this) {
                            try {
                                m.this.wait(j2, (int) j3);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        };
        this.m = new ArrayDeque();
        this.st = new com.byazt.jg.k();
        this.eb = i;
        this.re = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: ".concat(String.valueOf(j)));
        }
    }

    public com.byazt.jg.l st(st stVar, com.byazt.jg.mi miVar, wy wyVar) {
        if (!l && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.byazt.jg.l lVar : this.m) {
            if (lVar.st(stVar, wyVar)) {
                if (miVar != null) {
                    miVar.st(lVar, true);
                }
                return lVar;
            }
        }
        return null;
    }

    public Socket st(st stVar, com.byazt.jg.mi miVar) {
        if (!l && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.byazt.jg.l lVar : this.m) {
            if (lVar.st(stVar, null) && lVar.eb() && lVar != miVar.ix()) {
                return miVar.st(lVar);
            }
        }
        return null;
    }

    public void st(com.byazt.jg.l lVar) {
        if (!l && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.ix) {
            this.ix = true;
            k.execute(this.lg);
        }
        this.m.add(lVar);
    }

    public long st(long j) {
        try {
            synchronized (this) {
                try {
                    com.byazt.jg.l lVar = null;
                    long j2 = Long.MIN_VALUE;
                    int i = 0;
                    int i2 = 0;
                    for (com.byazt.jg.l lVar2 : this.m) {
                        if (st(lVar2, j) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j3 = j - lVar2.eb;
                            com.byazt.jg.l lVar3 = lVar;
                            if (this.dm > 0 && l(lVar2)) {
                                j3 -= this.dm;
                            }
                            if (j3 > j2) {
                                lVar = lVar2;
                                j2 = j3;
                            } else {
                                lVar = lVar3;
                            }
                        }
                    }
                    com.byazt.jg.l lVar4 = lVar;
                    long j4 = this.re;
                    if (j2 < j4 && i <= this.eb) {
                        if (i > 0) {
                            return j4 - j2;
                        }
                        if (i2 > 0) {
                            return j4;
                        }
                        this.ix = false;
                        com.byazt.hd.ax.st("ConnectionPool", "cleanup: ");
                        return -1L;
                    }
                    this.m.remove(lVar4);
                    com.byazt.jj.l.st(lVar4.l());
                    return 0L;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (OutOfMemoryError unused) {
            return this.re;
        }
    }

    private int st(com.byazt.jg.l lVar, long j) {
        List<Reference<com.byazt.jg.mi>> list = lVar.k;
        int i = 0;
        while (i < list.size()) {
            Reference<com.byazt.jg.mi> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                com.byazt.wt.eb.ix().st("A connection to " + lVar.st().st().st() + " was leaked. Did you forget to close a response body?", ((mi.st) reference).st);
                list.remove(i);
                lVar.st = true;
                if (list.isEmpty()) {
                    lVar.eb = j - this.re;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
