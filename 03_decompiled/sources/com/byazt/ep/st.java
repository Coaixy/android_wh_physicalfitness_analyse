package com.byazt.ep;

import com.byazt.sz.eb;
import com.byazt.tmb.dm;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 963, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st extends ix {
    public final AtomicBoolean ix;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean st;

    public st(eb ebVar, dm.l lVar) {
        super(ebVar);
        this.st = new AtomicBoolean(false);
        this.ix = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.eb = lVar;
    }

    public void ix() {
        com.byazt.sz.l lVar;
        if (this.l.get() && (lVar = this.mi) != null) {
            st(lVar, 2);
            return;
        }
        if (this.k.get()) {
            com.byazt.sz.l lVar2 = this.re;
            if (lVar2 != null) {
                st(lVar2, 1);
            } else {
                st((com.byazt.sz.l) null, 3);
            }
        }
    }

    @Override // com.byazt.ep.ix
    public void l() {
        this.k.set(true);
        ix();
    }

    public abstract void st();

    @Override // com.byazt.ep.ix
    public void st(int i, String str) {
        this.lg = i;
        this.m = str;
        this.k.set(true);
        ix();
    }

    private void st(com.byazt.sz.l lVar, int i) {
        if (this.st.compareAndSet(false, true)) {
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
    }

    @Override // com.byazt.ep.ix
    public void st(boolean z) {
        if (z) {
            this.l.set(true);
            ix();
        } else {
            this.ix.set(true);
            st();
        }
    }
}
