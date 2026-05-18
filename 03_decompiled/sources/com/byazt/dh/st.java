package com.byazt.dh;

import com.byazt.uc.dm;
import com.byazt.uc.mi;
import com.byazt.yq.re;
import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1991, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends re {
    public l st;

    public st(l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.yq.l
    public com.byazt.yq.st dm() {
        l lVar = this.st;
        return lVar != null ? new mi(lVar.k()) : new mi(null);
    }

    @Override // com.byazt.yq.l
    public boolean eb() {
        l lVar = this.st;
        if (lVar != null) {
            return lVar.st();
        }
        return false;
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
        l lVar = this.st;
        return lVar != null ? new mi(lVar.re()) : new mi(null);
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

    @Override // com.byazt.yq.re
    public void st() {
        l lVar = this.st;
        if (lVar != null) {
            lVar.mi();
        }
    }
}
