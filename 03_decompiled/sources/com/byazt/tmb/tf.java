package com.byazt.tmb;

@com.byazt.od.st(st = {0, 1, 167, 2073})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class tf {
    public int ix;
    public int l;
    public int st;
    public int k = 1;
    public int eb = 0;

    private int mi() {
        return com.byazt.iv.tp.k(com.byazt.hv.jf.getContext(), com.byazt.iv.tp.k(com.byazt.hv.jf.getContext()));
    }

    private int re() {
        return com.byazt.iv.tp.k(com.byazt.hv.jf.getContext(), com.byazt.iv.tp.eb(com.byazt.hv.jf.getContext()));
    }

    public int eb() {
        return this.eb;
    }

    public int ix() {
        return this.ix;
    }

    public int k() {
        return this.k == 2 ? 2 : 1;
    }

    public int l() {
        return this.l;
    }

    public int st() {
        return this.st;
    }

    public void eb(int i) {
        this.eb = i;
    }

    public void ix(int i) {
        if (i <= 0 || i >= mi()) {
            this.ix = 16;
        } else {
            this.ix = i;
        }
    }

    public void k(int i) {
        this.k = i;
    }

    public void l(int i) {
        if (i > 0 && i < re()) {
            this.l = i;
            return;
        }
        int i2 = this.st;
        if (i2 == 3 || i2 == 4) {
            this.l = 30;
        } else {
            this.l = 16;
        }
    }

    public void st(int i) {
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            this.st = i;
        } else {
            this.st = 2;
        }
    }

    public static boolean st(zw zwVar) {
        return (zwVar == null || zwVar.ed() == null || zwVar.ed().eb() != 1) ? false : true;
    }
}
