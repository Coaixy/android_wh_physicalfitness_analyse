package com.byazt.xm;

import com.tencent.smtt.sdk.TbsListener;
import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 204, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends com.byazt.yq.k {
    public com.byazt.dh.l st;

    public dm(com.byazt.dh.l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.yq.l
    public com.byazt.yq.st dm() {
        com.byazt.dh.l lVar = this.st;
        return lVar != null ? new com.byazt.uc.mi(lVar.k()) : new com.byazt.uc.mi(null);
    }

    @Override // com.byazt.yq.l
    public boolean eb() {
        com.byazt.dh.l lVar = this.st;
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
            linkedList.add(new com.byazt.uc.mi(this.st.eb().get(i)));
        }
        return linkedList;
    }

    @Override // com.byazt.yq.l
    public com.byazt.yq.st m() {
        com.byazt.dh.l lVar = this.st;
        return lVar != null ? new com.byazt.uc.mi(lVar.re()) : new com.byazt.uc.mi(null);
    }

    @Override // com.byazt.yq.l
    public List<com.byazt.yq.st> mi() {
        if (this.st == null) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < this.st.l().size(); i++) {
            linkedList.add(new com.byazt.uc.mi(this.st.l().get(i)));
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
            linkedList.add(new com.byazt.uc.dm(this.st.ix().get(i)));
        }
        return linkedList;
    }

    @Override // com.byazt.yq.k
    public void st() {
        com.byazt.dh.l lVar = this.st;
        if (lVar != null) {
            lVar.mi();
        }
    }
}
