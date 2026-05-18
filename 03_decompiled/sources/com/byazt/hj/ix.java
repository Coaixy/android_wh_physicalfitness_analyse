package com.byazt.hj;

import com.byazt.bg.k;
import com.byazt.cft.v;
import com.byazt.uc.ax;
import com.byazt.uc.eb;
import com.byazt.uc.ek;
import com.byazt.uc.re;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 980, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix implements ax {
    public v st;

    public ix(v vVar) {
        this.st = vVar;
    }

    @Override // com.byazt.uc.ax
    public boolean dm() {
        return false;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> eb() {
        List<com.byazt.rc.l> v;
        ArrayList arrayList = new ArrayList();
        v vVar = this.st;
        if (vVar != null && (v = vVar.v()) != null) {
            for (com.byazt.rc.l lVar : v) {
                if (lVar != null) {
                    arrayList.add(new re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.bg.l
    public List<k> ix() {
        List<com.byazt.rc.ix> dm;
        ArrayList arrayList = new ArrayList();
        v vVar = this.st;
        if (vVar != null && (dm = vVar.dm()) != null) {
            for (com.byazt.rc.ix ixVar : dm) {
                if (ixVar != null) {
                    arrayList.add(new com.byazt.uc.st(ixVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix k() {
        v vVar = this.st;
        return vVar != null ? new re(vVar.m()) : new eb();
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> l() {
        List<com.byazt.rc.l> lg;
        ArrayList arrayList = new ArrayList();
        v vVar = this.st;
        if (vVar != null && (lg = vVar.lg()) != null) {
            for (com.byazt.rc.l lVar : lg) {
                if (lVar != null) {
                    arrayList.add(new re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.uc.ax
    public void lg() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st();
        }
    }

    @Override // com.byazt.uc.ax
    public void m() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.ix();
        }
    }

    @Override // com.byazt.uc.ax
    public boolean mi() {
        return false;
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix re() {
        v vVar = this.st;
        return vVar != null ? new re(vVar.sl()) : new eb();
    }

    @Override // com.byazt.uc.ax
    public void st(ek ekVar) {
    }

    @Override // com.byazt.uc.ax
    public void st(boolean z) {
    }

    @Override // com.byazt.bg.l
    public boolean st() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.k();
        }
        return false;
    }
}
