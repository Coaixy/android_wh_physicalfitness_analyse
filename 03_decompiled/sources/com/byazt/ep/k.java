package com.byazt.ep;

import com.byazt.hd.lg;
import com.byazt.sz.eb;
import com.byazt.tmb.dm;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 963, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends ix implements Runnable {
    public final AtomicBoolean ix;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean sl;
    public final AtomicBoolean st;

    public k(eb ebVar, dm.l lVar) {
        super(ebVar);
        this.st = new AtomicBoolean(false);
        this.ix = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.sl = new AtomicBoolean(false);
        this.eb = lVar;
    }

    private long k() {
        dm.l lVar = this.eb;
        if (lVar == null || lVar.re() <= 0) {
            return 10000L;
        }
        return this.eb.re();
    }

    public void ix() {
        com.byazt.sz.l lVar;
        if (!this.sl.get()) {
            if (this.st.get() && this.k.get()) {
                if (dm.st(this.v).st("forbid_realtime_use_cache", new dm.ix.st().st(-666).st()) || (lVar = this.mi) == null) {
                    return;
                }
                st(lVar, 2);
                return;
            }
            return;
        }
        lg.ix().removeCallbacks(this);
        com.byazt.sz.l lVar2 = this.re;
        if (lVar2 != null) {
            st(lVar2, 1);
            return;
        }
        if (this.k.get()) {
            if (this.l.get()) {
                if (this.eb.st("forbid_realtime_use_cache", new dm.ix.st().st(this.lg).st())) {
                    st((com.byazt.sz.l) null, 3);
                    return;
                }
            }
            com.byazt.sz.l lVar3 = this.mi;
            if (lVar3 != null) {
                st(lVar3, 2);
            } else {
                st((com.byazt.sz.l) null, 3);
            }
        }
    }

    @Override // com.byazt.ep.ix
    public void l() {
        this.sl.set(true);
        ix();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.st.set(true);
        ix();
    }

    @Override // com.byazt.ep.ix
    public void st(int i, String str) {
        this.lg = i;
        this.m = str;
        this.l.set(true);
        this.sl.set(true);
        ix();
    }

    public void st() {
        lg.ix().postDelayed(this, k());
    }

    private void st(com.byazt.sz.l lVar, int i) {
        com.byazt.sz.l lVar2;
        com.byazt.sz.l lVar3;
        if (this.ix.compareAndSet(false, true)) {
            this.v = i;
            if (i == 3) {
                eb ebVar = this.dm;
                if (ebVar != null) {
                    ebVar.st(this.lg, this.m);
                }
            } else if (lVar != null) {
                lVar.st();
            }
            if (i == 1 && (lVar3 = this.mi) != null) {
                lVar3.l();
            }
            if (i != 2 || (lVar2 = this.re) == null) {
                return;
            }
            lVar2.l();
            return;
        }
        if (i == this.v || lVar == null) {
            return;
        }
        lVar.l();
    }

    @Override // com.byazt.ep.ix
    public void st(boolean z) {
        this.k.set(true);
        ix();
    }
}
