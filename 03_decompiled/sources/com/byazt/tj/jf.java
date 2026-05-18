package com.byazt.tj;

import com.byazt.kx.q;
import com.byazt.pva.st;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class jf implements st.InterfaceC0251st, l {
    public final com.byazt.pva.st<?, Float> eb;
    public final boolean ix;
    public final q.st k;
    public final List<st.InterfaceC0251st> l = new ArrayList();
    public final com.byazt.pva.st<?, Float> mi;
    public final com.byazt.pva.st<?, Float> re;
    public final String st;

    public jf(com.byazt.gj.l lVar, com.byazt.kx.q qVar) {
        this.st = qVar.st();
        this.ix = qVar.eb();
        this.k = qVar.getType();
        com.byazt.pva.st<Float, Float> st = qVar.l().st();
        this.eb = st;
        com.byazt.pva.st<Float, Float> st2 = qVar.ix().st();
        this.re = st2;
        com.byazt.pva.st<Float, Float> st3 = qVar.k().st();
        this.mi = st3;
        lVar.st(st);
        lVar.st(st2);
        lVar.st(st3);
        st.st(this);
        st2.st(this);
        st3.st(this);
    }

    public boolean eb() {
        return this.ix;
    }

    public q.st getType() {
        return this.k;
    }

    public com.byazt.pva.st<?, Float> ix() {
        return this.eb;
    }

    public com.byazt.pva.st<?, Float> k() {
        return this.mi;
    }

    public com.byazt.pva.st<?, Float> l() {
        return this.re;
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        for (int i = 0; i < this.l.size(); i++) {
            this.l.get(i).st();
        }
    }

    public void st(st.InterfaceC0251st interfaceC0251st) {
        this.l.add(interfaceC0251st);
    }
}
