package com.byazt.se;

import com.bytedance.component.sdk.annotation.CallSuper;

@com.byazt.od.st(st = {0, 1, 512, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k<P, R> extends com.byazt.se.ix<P, R> {
    public st ix;
    public re l;
    public boolean st = true;

    public interface ix {
        k st();
    }

    public interface st {
        void st(Object obj);

        void st(Throwable th);
    }

    private boolean mi() {
        if (this.st) {
            return true;
        }
        lg.st(new IllegalStateException("Jsb async call already finished: " + st() + ", hashcode: " + hashCode()));
        return false;
    }

    @CallSuper
    public void eb() {
        this.st = false;
        this.l = null;
    }

    public abstract void k();

    public final void l() {
        st((Throwable) null);
    }

    public void re() {
        k();
        eb();
    }

    @Override // com.byazt.se.ix
    public /* bridge */ /* synthetic */ String st() {
        return super.st();
    }

    public abstract void st(P p, re reVar) throws Exception;

    public final void st(R r) {
        if (mi()) {
            this.ix.st(r);
            eb();
        }
    }

    public final void st(Throwable th) {
        if (mi()) {
            this.ix.st(th);
            eb();
        }
    }

    public void st(P p, re reVar, st stVar) throws Exception {
        this.l = reVar;
        this.ix = stVar;
        st(p, reVar);
    }
}
