package com.byazt.cvx;

import java.lang.ref.SoftReference;

@com.byazt.od.st(st = {0, 1, 294, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l<P, R> implements Runnable {
    public l<?, P> eb;
    public R ix;
    public SoftReference<st<P, R>> k;
    public int l;
    public l<R, ?> re;
    public P st;

    public interface st<PARAM, RESULT> {
        RESULT st(PARAM param);
    }

    private l(int i, st<P, R> stVar, P p) {
        this.l = i;
        this.k = new SoftReference<>(stVar);
        this.st = p;
    }

    private R ix() {
        return this.ix;
    }

    public static <P, R> l<P, R> st(st<P, R> stVar, P p) {
        return new l<>(2, stVar, p);
    }

    @Override // java.lang.Runnable
    public void run() {
        l<?, P> lVar;
        if (this.l == 0 && !t.ix()) {
            com.byazt.mk.dm.st().ix().post(this);
            return;
        }
        if (this.l == 1 && t.ix()) {
            com.byazt.mk.eb.st().st(this);
            return;
        }
        if (this.l == 2 && t.ix()) {
            com.byazt.mk.eb.st().ix(this);
            return;
        }
        if (this.st == null && (lVar = this.eb) != null) {
            this.st = lVar.ix();
        }
        st<P, R> stVar = this.k.get();
        if (stVar == null) {
            return;
        }
        this.ix = stVar.st(this.st);
        l<R, ?> lVar2 = this.re;
        if (lVar2 != null) {
            lVar2.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <NR> l<R, NR> st(int i, st<R, NR> stVar) {
        l lVar = (l<R, ?>) new l(i, stVar, null);
        this.re = lVar;
        lVar.eb = this;
        return lVar;
    }

    public <NR> l<R, NR> st(st<R, NR> stVar) {
        return st(0, stVar);
    }

    public void st() {
        l<?, P> lVar = this.eb;
        if (lVar != null) {
            lVar.st();
        } else {
            run();
        }
    }
}
