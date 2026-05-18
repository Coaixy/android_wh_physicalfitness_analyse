package com.byazt.uc;

import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1298, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends com.byazt.yq.eb {
    public ax st;

    public m(ax axVar) {
        this.st = axVar;
    }

    @Override // com.byazt.yq.l
    public com.byazt.yq.st dm() {
        ax axVar = this.st;
        return axVar != null ? new mi(axVar.k()) : new mi(null);
    }

    @Override // com.byazt.yq.l
    public boolean eb() {
        ax axVar = this.st;
        if (axVar != null) {
            return axVar.st();
        }
        return true;
    }

    @Override // com.byazt.yq.eb
    public void ix() {
        ax axVar = this.st;
        if (axVar != null) {
            axVar.lg();
        }
    }

    @Override // com.byazt.yq.eb
    public boolean k() {
        ax axVar = this.st;
        if (axVar != null) {
            return axVar.dm();
        }
        return false;
    }

    @Override // com.byazt.yq.eb
    public void l() {
        ax axVar = this.st;
        if (axVar != null) {
            axVar.m();
        }
    }

    @Override // com.byazt.yq.l
    public List<com.byazt.yq.st> lg() {
        if (this.st == null) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < this.st.eb().size(); i++) {
            linkedList.add(new mi(this.st.eb().get(i)));
        }
        return linkedList;
    }

    @Override // com.byazt.yq.l
    public com.byazt.yq.st m() {
        ax axVar = this.st;
        return axVar != null ? new mi(axVar.re()) : new mi(null);
    }

    @Override // com.byazt.yq.l
    public List<com.byazt.yq.st> mi() {
        if (this.st == null) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < this.st.l().size(); i++) {
            linkedList.add(new mi(this.st.l().get(i)));
        }
        return linkedList;
    }

    @Override // com.byazt.yq.l
    public List<com.byazt.yq.ix> re() {
        if (this.st == null) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < this.st.ix().size(); i++) {
            linkedList.add(new dm(this.st.ix().get(i)));
        }
        return linkedList;
    }

    @Override // com.byazt.yq.eb
    public boolean st() {
        ax axVar = this.st;
        if (axVar != null) {
            return axVar.mi();
        }
        return false;
    }

    @Override // com.byazt.yq.eb
    public void st(boolean z) {
        ax axVar = this.st;
        if (axVar != null) {
            axVar.st(z);
        }
    }

    @Override // com.byazt.yq.eb
    public void st(final com.byazt.ml.re reVar) {
        ax axVar = this.st;
        if (axVar != null) {
            axVar.st(new ek() { // from class: com.byazt.uc.m.1
                @Override // com.byazt.uc.ek
                public void st() {
                    com.byazt.ml.re reVar2 = reVar;
                    if (reVar2 != null) {
                        reVar2.st();
                    }
                }
            });
        }
    }
}
