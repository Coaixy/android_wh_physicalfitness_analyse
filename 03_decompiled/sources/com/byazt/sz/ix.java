package com.byazt.sz;

import com.byazt.hv.jf;
import com.byazt.tmb.dm;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 766, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public com.byazt.uv.st eb;
    public com.byazt.cz.eb ix;
    public com.byazt.uv.st k;
    public int l = -2;
    public int st;

    public ix(int i) {
        this.st = i;
        k();
    }

    private void k() {
        int i = this.st;
        if (i == 1) {
            this.eb = new com.byazt.ve.k(this, i);
            this.k = new com.byazt.ll.ix(this);
            return;
        }
        switch (i) {
            case 5:
                this.eb = new com.byazt.ve.k(this, i);
                this.k = new com.byazt.ce.ix(this);
                break;
            case 6:
                this.k = new com.byazt.jd.ix(this);
                break;
            case 7:
                this.k = new com.byazt.qo.re(this);
                break;
            case 8:
                this.k = new com.byazt.qo.st(this);
                break;
            case 9:
                this.eb = new com.byazt.ve.k(this, i);
                this.k = new com.byazt.sf.ix(this);
                break;
        }
    }

    private int l() {
        dm.l st = st();
        if (st == null) {
            return -2;
        }
        if (st.mi() && jf.ix().ww()) {
            return st.k();
        }
        return -1;
    }

    public com.byazt.cz.eb ix() {
        int l = l();
        com.byazt.cz.eb ebVar = this.ix;
        if (ebVar != null && l == this.l) {
            return ebVar;
        }
        if (l == -1) {
            this.ix = new com.byazt.cz.ix(this.st);
        } else if (l == 0) {
            this.ix = new com.byazt.cz.st(this.st);
        } else if (l == 1) {
            this.ix = new com.byazt.cz.k(this.st);
        } else if (l != 3) {
            this.ix = st.ix(this.st);
        } else {
            this.ix = new com.byazt.cz.l(this.st);
        }
        this.l = l;
        return this.ix;
    }

    public boolean st(zw zwVar) {
        return com.byazt.qd.ix.st().l(zwVar) != 3;
    }

    public dm.l st() {
        return dm.st(this.st);
    }

    public com.byazt.uv.st st(boolean z) {
        com.byazt.uv.st stVar;
        return (!z || (stVar = this.eb) == null) ? this.k : stVar;
    }
}
