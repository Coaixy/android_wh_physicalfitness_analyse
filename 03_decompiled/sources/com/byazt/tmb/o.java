package com.byazt.tmb;

@com.byazt.od.st(st = {0, 1, 167, 179})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class o {
    public int ix;
    public int l;
    public int st;

    private int k() {
        return com.byazt.iv.tp.k(com.byazt.hv.jf.getContext(), com.byazt.iv.tp.eb(com.byazt.hv.jf.getContext()));
    }

    public int ix() {
        return this.ix;
    }

    public int l() {
        return this.l;
    }

    public int st() {
        return this.st;
    }

    public void ix(int i) {
        if (i > 0 && i < k()) {
            this.ix = i;
            return;
        }
        int i2 = this.st;
        if (i2 == 1) {
            this.ix = 90;
        } else if (i2 == 2) {
            this.ix = 150;
        }
    }

    public void l(int i) {
        if (i > 0 && i < k()) {
            this.l = i;
            return;
        }
        int i2 = this.st;
        if (i2 == 1) {
            this.l = 90;
        } else if (i2 == 2) {
            this.l = 150;
        }
    }

    public void st(int i) {
        if (i != 1 && i != 2) {
            i = 0;
        }
        this.st = i;
    }
}
