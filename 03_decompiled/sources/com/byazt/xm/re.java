package com.byazt.xm;

import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 204, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements com.byazt.dh.l {
    public com.byazt.cft.st st;

    public re(com.byazt.cft.st stVar) {
        this.st = stVar;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> eb() {
        List<com.byazt.rc.l> sl;
        ArrayList arrayList = new ArrayList();
        com.byazt.cft.st stVar = this.st;
        if (stVar != null && (sl = stVar.sl()) != null) {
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
        com.byazt.cft.st stVar = this.st;
        if (stVar != null && (m = stVar.m()) != null) {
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
        com.byazt.cft.st stVar = this.st;
        return stVar != null ? new com.byazt.uc.re(stVar.e()) : new com.byazt.uc.eb();
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> l() {
        List<com.byazt.rc.l> v;
        ArrayList arrayList = new ArrayList();
        com.byazt.cft.st stVar = this.st;
        if (stVar != null && (v = stVar.v()) != null) {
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
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            stVar.st();
        }
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix re() {
        com.byazt.cft.st stVar = this.st;
        return stVar != null ? new com.byazt.uc.re(stVar.ek()) : new com.byazt.uc.eb();
    }

    @Override // com.byazt.bg.l
    public boolean st() {
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            return stVar.gi();
        }
        return false;
    }
}
