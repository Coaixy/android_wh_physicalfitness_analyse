package com.byazt.ep;

import com.byazt.sz.eb;
import com.byazt.tmb.dm;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 963, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends ix {
    public final AtomicBoolean ix;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean sl;
    public final AtomicBoolean st;

    public l(eb ebVar, dm.l lVar) {
        super(ebVar);
        this.st = new AtomicBoolean(false);
        this.ix = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.sl = new AtomicBoolean(false);
        this.eb = lVar;
    }

    @Override // com.byazt.ep.ix
    public void l() {
        this.sl.set(true);
        st();
    }

    @Override // com.byazt.ep.ix
    public void st(int i, String str) {
        this.lg = i;
        this.m = str;
        this.ix.set(true);
        this.sl.set(true);
        st();
    }

    public void st() {
        com.byazt.sz.l lVar;
        if (this.k.get() && this.v != 2 && (lVar = this.mi) != null) {
            st(lVar, 2);
            return;
        }
        if (this.sl.get()) {
            com.byazt.sz.l lVar2 = this.re;
            if (lVar2 != null) {
                st(lVar2, 1);
            } else if (this.l.get()) {
                st((com.byazt.sz.l) null, 3);
            }
        }
    }

    private void st(com.byazt.sz.l lVar, int i) {
        if (!this.st.compareAndSet(false, true)) {
            if (lVar != null) {
                lVar.l();
                return;
            }
            return;
        }
        this.v = i;
        if (i != 3) {
            if (lVar != null) {
                lVar.st();
            }
        } else {
            eb ebVar = this.dm;
            if (ebVar != null) {
                ebVar.st(this.lg, this.m);
            }
        }
    }

    @Override // com.byazt.ep.ix
    public void st(boolean z) {
        if (z) {
            this.k.set(true);
            st();
        } else {
            this.l.set(true);
            st();
        }
    }
}
