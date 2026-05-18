package com.byazt.rv;

import android.content.Context;
import android.view.View;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 725, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends k {
    public com.byazt.hmp.l eb;
    public final String ix;
    public int k;
    public final int l;
    public final zw st;

    public ix(Context context, zw zwVar, String str, int i) {
        super(context);
        this.k = 1;
        this.st = zwVar;
        this.ix = str;
        this.l = i;
        eb();
    }

    private void eb() {
        com.byazt.hmp.l st = this.dm.st(this.st, this.re, this, st());
        this.eb = st;
        st.st(this.mi);
        ((com.byazt.cbt.st) st(com.byazt.cbt.st.class)).st(this.ix);
        ((com.byazt.sn.st) st(com.byazt.sn.st.class)).st(this.ix);
        ((com.byazt.sn.st) st(com.byazt.sn.st.class)).st(this.l);
        if (st()) {
            ((com.byazt.sn.st) st(com.byazt.sn.st.class)).k(true);
        }
    }

    public m ix() {
        return this.mi;
    }

    public void k(int i) {
        this.mi.ix(i);
    }

    public void l(int i) {
        this.mi.l(i);
    }

    public boolean st() {
        return false;
    }

    public void ix(View view) {
        this.mi.st(view);
    }

    public void st(int i) {
        this.k = i;
        m mVar = this.mi;
        if (mVar != null) {
            mVar.st(i);
        }
    }

    public void ix(int i) {
        this.mi.k(i);
    }

    public void st(m mVar) {
        this.mi = mVar;
    }

    public void st(View view) {
        this.mi.ix(view);
    }

    @Override // com.byazt.rv.k
    public void st(View view, m mVar) {
        if (zw.eb(this.st)) {
            return;
        }
        ((com.byazt.sn.st) st(com.byazt.sn.st.class)).st(((com.byazt.cbt.st) st(com.byazt.cbt.st.class)).eb());
        this.eb.st(view);
        if (mVar == null) {
            mVar = new m();
        }
        this.eb.st(mVar);
        this.eb.st();
        zw.re(this.st);
    }
}
