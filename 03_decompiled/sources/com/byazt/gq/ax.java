package com.byazt.gq;

import com.byazt.gq.c;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 277, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ax {
    public ExecutorService eb;
    public String k;
    public Runnable l;
    public int st = 64;
    public int ix = 5;
    public final Deque<c.st> re = new ArrayDeque();
    public final Deque<c.st> mi = new ArrayDeque();
    public final Deque<c> dm = new ArrayDeque();

    public ax() {
    }

    private void l() {
        if (this.mi.size() < this.st && !this.re.isEmpty()) {
            Iterator<c.st> it = this.re.iterator();
            while (it.hasNext()) {
                c.st next = it.next();
                if (l(next) < this.ix) {
                    it.remove();
                    this.mi.add(next);
                    if (next != null) {
                        next.ix();
                    }
                    st().execute(next);
                }
                if (this.mi.size() >= this.st) {
                    return;
                }
            }
        }
    }

    public synchronized void ix(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
        this.ix = i;
        l();
    }

    public synchronized ExecutorService st() {
        String str;
        try {
            if (this.eb == null) {
                String str2 = this.k;
                if (str2 != null && str2.length() != 0) {
                    str = this.k;
                    this.eb = new com.byazt.yo.k(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), com.byazt.jj.l.st(str, false));
                }
                str = "net";
                this.eb = new com.byazt.yo.k(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), com.byazt.jj.l.st(str, false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.eb;
    }

    public void ix(c.st stVar) {
        st(this.mi, stVar, true);
    }

    public synchronized void st(int i) {
        if (i > 0) {
            this.st = i;
            l();
        } else {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
    }

    public ax(String str) {
        this.k = str;
    }

    public void ix(c cVar) {
        st(this.dm, cVar, false);
    }

    public synchronized int ix() {
        return this.mi.size() + this.dm.size();
    }

    private int l(c.st stVar) {
        Iterator<c.st> it = this.mi.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().st().equals(stVar.st())) {
                i++;
            }
        }
        return i;
    }

    public synchronized void st(c.st stVar) {
        try {
            if (this.mi.size() < this.st && l(stVar) < this.ix) {
                this.mi.add(stVar);
                if (stVar != null) {
                    stVar.ix();
                }
                st().execute(stVar);
                return;
            }
            this.re.add(stVar);
        } catch (Throwable unused) {
        }
    }

    public synchronized void st(c cVar) {
        this.dm.add(cVar);
    }

    private <T> void st(Deque<T> deque, T t, boolean z) {
        int ix;
        Runnable runnable;
        synchronized (this) {
            try {
                if (deque.remove(t)) {
                    if (z) {
                        l();
                    }
                    ix = ix();
                    runnable = this.l;
                } else {
                    throw new AssertionError("Call wasn't in-flight!");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ix != 0 || runnable == null) {
            return;
        }
        runnable.run();
    }
}
