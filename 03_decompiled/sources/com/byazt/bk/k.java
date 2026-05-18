package com.byazt.bk;

@com.byazt.od.st(st = {0, 1, 182, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public final int ix;
    public int k;
    public double l = -1.0d;
    public final double st;

    public k(double d) {
        this.st = d;
        this.ix = d == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(1.0d / d);
    }

    public void st(double d) {
        double d2 = 1.0d - this.st;
        int i = this.k;
        if (i > this.ix) {
            this.l = Math.exp((d2 * Math.log(this.l)) + (this.st * Math.log(d)));
        } else if (i > 0) {
            double d3 = (d2 * i) / (i + 1.0d);
            this.l = Math.exp((d3 * Math.log(this.l)) + ((1.0d - d3) * Math.log(d)));
        } else {
            this.l = d;
        }
        this.k++;
    }

    public double st() {
        return this.l;
    }
}
