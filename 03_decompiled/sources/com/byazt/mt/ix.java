package com.byazt.mt;

import com.byazt.bg.k;
import com.byazt.cft.t;
import com.byazt.uc.eb;
import com.byazt.uc.re;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 872, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.dh.l {
    public t st;

    public ix(t tVar) {
        this.st = tVar;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> eb() {
        List<com.byazt.rc.l> sl;
        ArrayList arrayList = new ArrayList();
        t tVar = this.st;
        if (tVar != null && (sl = tVar.sl()) != null) {
            for (com.byazt.rc.l lVar : sl) {
                if (lVar != null) {
                    arrayList.add(new re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.bg.l
    public List<k> ix() {
        List<com.byazt.rc.ix> m;
        ArrayList arrayList = new ArrayList();
        t tVar = this.st;
        if (tVar != null && (m = tVar.m()) != null) {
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
        t tVar = this.st;
        return tVar != null ? new re(tVar.e()) : new eb();
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> l() {
        List<com.byazt.rc.l> v;
        ArrayList arrayList = new ArrayList();
        t tVar = this.st;
        if (tVar != null && (v = tVar.v()) != null) {
            for (com.byazt.rc.l lVar : v) {
                if (lVar != null) {
                    arrayList.add(new re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.dh.l
    public void mi() {
        t tVar = this.st;
        if (tVar != null) {
            tVar.st();
        }
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix re() {
        t tVar = this.st;
        return tVar != null ? new re(tVar.ek()) : new eb();
    }

    @Override // com.byazt.bg.l
    public boolean st() {
        t tVar = this.st;
        if (tVar != null) {
            return tVar.jf();
        }
        return false;
    }
}
