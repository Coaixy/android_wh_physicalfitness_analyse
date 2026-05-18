package com.byazt.xm;

import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 204, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.dh.l {
    public com.byazt.cft.dm st;

    public ix(com.byazt.cft.dm dmVar) {
        this.st = dmVar;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> eb() {
        List<com.byazt.rc.l> sl;
        ArrayList arrayList = new ArrayList();
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null && (sl = dmVar.sl()) != null) {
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
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null && (m = dmVar.m()) != null) {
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
        com.byazt.cft.dm dmVar = this.st;
        return dmVar != null ? new com.byazt.uc.re(dmVar.e()) : new com.byazt.uc.eb();
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> l() {
        List<com.byazt.rc.l> v;
        ArrayList arrayList = new ArrayList();
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null && (v = dmVar.v()) != null) {
            for (com.byazt.rc.l lVar : v) {
                if (lVar != null) {
                    arrayList.add(new com.byazt.uc.re(lVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.dh.l
    public void mi() {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            dmVar.st();
        }
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix re() {
        com.byazt.cft.dm dmVar = this.st;
        return dmVar != null ? new com.byazt.uc.re(dmVar.ek()) : new com.byazt.uc.eb();
    }

    @Override // com.byazt.bg.l
    public boolean st() {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            return dmVar.gi();
        }
        return false;
    }
}
