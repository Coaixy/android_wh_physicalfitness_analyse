package com.byazt.vv;

import android.content.Context;
import com.byazt.gi.dm;
import com.byazt.gi.mi;
import com.byazt.hd.ax;
import com.yfanads.android.utils.YFAdsConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1274, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements eb {
    public List<com.byazt.gi.ix> ax = new ArrayList();
    public com.byazt.cu.st dm;
    public com.byazt.gi.st eb;
    public com.byazt.gi.re ix;
    public mi k;
    public com.byazt.gi.eb l;
    public com.byazt.cu.st lg;
    public com.byazt.cu.st m;
    public com.byazt.cu.st mi;
    public dm re;
    public com.byazt.cu.st sl;
    public com.byazt.gi.k st;
    public com.byazt.ul.eb t;
    public com.byazt.cu.st v;

    public k(com.byazt.ul.eb ebVar) {
        this.t = ebVar;
        Context context = ebVar.getContext();
        if (com.byazt.qp.st.st(ebVar)) {
            com.byazt.cu.st mi = this.t.mi();
            this.mi = mi;
            com.byazt.gi.k kVar = new com.byazt.gi.k(context, mi, this.t);
            this.st = kVar;
            this.ax.add(kVar);
        }
        if (com.byazt.qp.st.eb(ebVar)) {
            if (this.t.st() != null) {
                this.lg = this.t.st();
            } else {
                this.lg = this.t.dm();
            }
            com.byazt.gi.eb ebVar2 = new com.byazt.gi.eb(context, this.lg, this.t);
            this.l = ebVar2;
            this.ax.add(ebVar2);
        }
        if (com.byazt.qp.st.ix(ebVar)) {
            com.byazt.cu.st dm = this.t.dm();
            this.dm = dm;
            com.byazt.gi.re reVar = new com.byazt.gi.re(context, dm, this.t);
            this.ix = reVar;
            this.ax.add(reVar);
        }
        if (com.byazt.qp.st.l(ebVar)) {
            com.byazt.cu.st dm2 = this.t.dm();
            this.m = dm2;
            mi miVar = new mi(context, dm2, this.t);
            this.k = miVar;
            this.ax.add(miVar);
        }
        if (com.byazt.qp.st.k(ebVar)) {
            com.byazt.cu.st lg = this.t.lg();
            this.v = lg;
            com.byazt.gi.st stVar = new com.byazt.gi.st(context, lg, this.t);
            this.eb = stVar;
            this.ax.add(stVar);
        }
        if (com.byazt.qp.st.re(ebVar)) {
            com.byazt.cu.st re = this.t.re();
            this.sl = re;
            dm dmVar = new dm(context, re, this.t);
            this.re = dmVar;
            this.ax.add(dmVar);
        }
    }

    @Override // com.byazt.vv.eb
    public int ix() {
        int size = this.ax.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.ax.get(i2).eb();
        }
        return i;
    }

    @Override // com.byazt.vv.eb
    public int st() {
        return 0;
    }

    @Override // com.byazt.vv.eb
    public List<com.byazt.ul.ix> st(int i, com.byazt.ul.ix ixVar, boolean z, String str) {
        return null;
    }

    @Override // com.byazt.vv.eb
    public void st(com.byazt.ul.ix ixVar, int i, boolean z) {
        if (ixVar == null) {
            return;
        }
        try {
            ixVar.ix(System.currentTimeMillis());
            Iterator<com.byazt.gi.ix> it = this.ax.iterator();
            while (it.hasNext()) {
                it.next().ix(ixVar);
            }
        } catch (Throwable th) {
            ax.st(th);
            com.byazt.bw.ix.st(com.byazt.qp.ix.st.st(), 1, this.t);
        }
    }

    @Override // com.byazt.vv.eb
    public ix st(int i, List<com.byazt.ul.ix> list, int i2) {
        Iterator<com.byazt.gi.ix> it = this.ax.iterator();
        ix ixVar = null;
        while (it.hasNext()) {
            ixVar = it.next().st(i, list);
            if (ixVar.st()) {
                break;
            }
        }
        return ixVar;
    }

    public List<com.byazt.ul.ix> st(com.byazt.ul.ix ixVar, int i, int i2, boolean z) {
        Iterator<com.byazt.gi.ix> it = this.ax.iterator();
        while (it.hasNext()) {
            List<com.byazt.ul.ix> st = it.next().st(i2, i, ixVar, z);
            if (st != null && st.size() != 0) {
                return st;
            }
        }
        return null;
    }

    @Override // com.byazt.vv.eb
    public List<com.byazt.ul.ix> st(int i, com.byazt.ul.ix ixVar, boolean z, List<String> list) {
        Iterator<com.byazt.gi.ix> it = this.ax.iterator();
        while (it.hasNext()) {
            List<com.byazt.ul.ix> st = it.next().st(i, ixVar, z, list, YFAdsConst.REPORT_DB);
            if (st != null && st.size() != 0) {
                return st;
            }
        }
        return null;
    }

    @Override // com.byazt.vv.eb
    public boolean st(int i, String str, com.byazt.ul.ix ixVar) {
        Iterator<com.byazt.gi.ix> it = this.ax.iterator();
        while (it.hasNext()) {
            if (it.next().st(i, str, ixVar)) {
                return true;
            }
        }
        return false;
    }
}
