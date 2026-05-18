package com.byazt.cs;

import com.byazt.cft.mi;
import com.byazt.uc.ax;
import com.byazt.uc.eb;
import com.byazt.uc.ek;
import com.byazt.uc.re;
import com.byazt.ys.iy;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 417, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements ax {
    public com.byazt.wf.ix ix;
    public mi l;
    public com.byazt.esl.l st;

    public ix(mi miVar, com.byazt.esl.l lVar, com.byazt.wf.ix ixVar) {
        this.st = lVar;
        this.ix = ixVar;
        this.l = miVar;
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
        mi miVar = this.l;
        if (miVar != null && (sl = miVar.sl()) != null) {
            for (com.byazt.rc.l lVar : sl) {
                if (lVar != null) {
                    arrayList.add(new re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.k> ix() {
        List<com.byazt.rc.ix> m;
        ArrayList arrayList = new ArrayList();
        mi miVar = this.l;
        if (miVar != null && (m = miVar.m()) != null) {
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
        return (this.st == null || !com.byazt.cm.ix.ix().qj()) ? new eb() : new re(com.byazt.ys.ax.st(this.ix, this.st, false));
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> l() {
        List<com.byazt.rc.l> v;
        ArrayList arrayList = new ArrayList();
        mi miVar = this.l;
        if (miVar != null && (v = miVar.v()) != null) {
            for (com.byazt.rc.l lVar : v) {
                if (lVar != null) {
                    arrayList.add(new re(lVar));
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
        return (lVar == null || !lVar.an() || iy.st()) ? new eb() : new re(com.byazt.ys.ax.st(this.ix, this.st, true));
    }

    @Override // com.byazt.uc.ax
    public void st(ek ekVar) {
    }

    @Override // com.byazt.bg.l
    public boolean st() {
        if (this.st == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.st);
        com.byazt.vmi.re.st(arrayList, (List<com.byazt.esl.l>) null, (List<com.byazt.esl.l>) null, this.ix, 0);
        com.byazt.wf.ix ixVar = this.ix;
        if (ixVar != null) {
            return this.st.vr(ixVar.q());
        }
        return false;
    }

    @Override // com.byazt.uc.ax
    public void st(boolean z) {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            lVar.k(z);
        }
    }
}
