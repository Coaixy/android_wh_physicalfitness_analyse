package com.byazt.lb;

import com.byazt.bg.k;
import com.byazt.cft.sl;
import com.byazt.uc.eb;
import com.byazt.uc.re;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 485, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.dh.l {
    public sl st;

    public ix(sl slVar) {
        this.st = slVar;
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> eb() {
        List<com.byazt.rc.l> sl;
        ArrayList arrayList = new ArrayList();
        sl slVar = this.st;
        if (slVar != null && (sl = slVar.sl()) != null) {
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
        sl slVar = this.st;
        if (slVar != null && (m = slVar.m()) != null) {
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
        sl slVar = this.st;
        return slVar != null ? new re(slVar.e()) : new eb();
    }

    @Override // com.byazt.bg.l
    public List<com.byazt.bg.ix> l() {
        List<com.byazt.rc.l> v;
        ArrayList arrayList = new ArrayList();
        sl slVar = this.st;
        if (slVar != null && (v = slVar.v()) != null) {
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
        sl slVar = this.st;
        if (slVar != null) {
            slVar.st();
        }
    }

    @Override // com.byazt.bg.l
    public com.byazt.bg.ix re() {
        sl slVar = this.st;
        return slVar != null ? new re(slVar.ek()) : new eb();
    }

    @Override // com.byazt.bg.l
    public boolean st() {
        sl slVar = this.st;
        if (slVar != null) {
            return slVar.gi();
        }
        return false;
    }
}
