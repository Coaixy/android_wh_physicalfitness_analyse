package com.byazt.hk;

import com.byazt.cft.lg;
import com.byazt.uc.ax;
import com.byazt.uc.ek;
import com.byazt.ys.iy;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1056, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l implements ax {
    public com.byazt.wf.ix ix;
    public lg l;
    public com.byazt.esl.l st;

    public l(lg lgVar, com.byazt.esl.l lVar, com.byazt.wf.ix ixVar) {
        this.st = lVar;
        this.ix = ixVar;
        this.l = lgVar;
    }

    @Override // com.byazt.uc.ax
    public boolean dm() {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            return lVar.o();
        }
        return false;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> eb() {
        List<com.byazt.rc.l> sl;
        ArrayList arrayList = new ArrayList();
        lg lgVar = this.l;
        if (lgVar != null && (sl = lgVar.sl()) != null) {
            for (com.byazt.rc.l lVar : sl) {
                if (lVar != null) {
                    arrayList.add(new com.byazt.uc.re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.k> ix() {
        List<com.byazt.rc.ix> m;
        ArrayList arrayList = new ArrayList();
        lg lgVar = this.l;
        if (lgVar != null && (m = lgVar.m()) != null) {
            for (com.byazt.rc.ix ixVar : m) {
                if (ixVar != null) {
                    arrayList.add(new com.byazt.uc.st(ixVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix k() {
        com.byazt.wf.ix ixVar;
        return (this.st == null || (ixVar = this.ix) == null) ? new com.byazt.uc.eb() : (ixVar.ja() || com.byazt.cm.ix.ix().qj()) ? new com.byazt.uc.re(com.byazt.ys.ax.st(this.ix, this.st, false)) : new com.byazt.uc.eb();
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> l() {
        List<com.byazt.rc.l> v;
        ArrayList arrayList = new ArrayList();
        lg lgVar = this.l;
        if (lgVar != null && (v = lgVar.v()) != null) {
            for (com.byazt.rc.l lVar : v) {
                if (lVar != null) {
                    arrayList.add(new com.byazt.uc.re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.uc.ax
    public void lg() {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            lVar.iy();
        }
    }

    @Override // com.byazt.uc.ax
    public void m() {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // com.byazt.uc.ax
    public boolean mi() {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            return lVar.g();
        }
        return false;
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix re() {
        com.byazt.esl.l lVar = this.st;
        return (lVar == null || !lVar.an() || iy.st()) ? new com.byazt.uc.eb() : new com.byazt.uc.re(com.byazt.ys.ax.st(this.ix, this.st, true));
    }

    @Override // com.byazt.bg.l
    public boolean st() {
        if (this.ix == null || this.st == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.st);
        com.byazt.vmi.re.st(arrayList, (List<com.byazt.esl.l>) null, (List<com.byazt.esl.l>) null, this.ix, 0);
        return this.st.vr(this.ix.q());
    }

    @Override // com.byazt.uc.ax
    public void st(boolean z) {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            lVar.k(z);
        }
    }

    @Override // com.byazt.uc.ax
    public void st(final ek ekVar) {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            lVar.st(new com.byazt.bru.eb() { // from class: com.byazt.hk.l.1
                @Override // com.byazt.bru.eb
                public void st() {
                    ek ekVar2 = ekVar;
                    if (ekVar2 != null) {
                        ekVar2.st();
                    }
                }
            });
        }
    }
}
