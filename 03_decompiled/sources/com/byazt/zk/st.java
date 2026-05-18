package com.byazt.zk;

import com.byazt.xo.lg;
import com.byazt.xo.mi;

@com.byazt.od.st(st = {0, 1, 775, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public com.byazt.xo.l ix;
    public com.byazt.uj.ix k;
    public k<lg, mi> l;
    public com.byazt.wb.ix st;

    public st(com.byazt.xo.l lVar, k<lg, mi> kVar, com.byazt.yd.st stVar) {
        if (lVar == null || kVar == null) {
            return;
        }
        this.ix = lVar;
        this.l = kVar;
        com.byazt.wb.ix ixVar = new com.byazt.wb.ix(lVar.getContext(), lVar.mi(), lVar.re(), this.ix.dm(), lVar, kVar, stVar);
        this.st = ixVar;
        this.k = ixVar;
    }

    public void ix() {
        com.byazt.wb.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(this.ix, this.l);
        }
    }

    public void st(int i) {
        com.byazt.wb.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.l(i);
        }
    }

    public void st(re reVar) {
        com.byazt.xo.l lVar = this.ix;
        if (lVar == null || lVar.k == null || reVar == null) {
            return;
        }
        boolean st = reVar.st();
        this.ix.k.st(st);
        com.byazt.wb.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.ix(st);
        }
    }

    public com.byazt.uj.ix st() {
        return this.k;
    }
}
