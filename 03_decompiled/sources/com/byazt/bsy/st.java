package com.byazt.bsy;

@com.byazt.od.st(st = {0, 1, 1465, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public String eb;
    public double ix;
    public double k;
    public double l;
    public String m;
    public int re;
    public double st;
    public String v;
    public int mi = 0;
    public int dm = 0;
    public int lg = 0;

    public st(double d, double d2, double d3, double d4, int i, String str) {
        this.st = d;
        this.ix = d2;
        this.l = d3;
        this.k = d4;
        this.eb = str;
        this.re = i;
    }

    private boolean eb() {
        return st(this.ix, this.k);
    }

    private boolean k() {
        return st(this.st, this.l);
    }

    public double ix() {
        return this.st;
    }

    public double l() {
        return this.ix;
    }

    public boolean st() {
        return k();
    }

    public String toString() {
        return "adnName = " + this.m + " adnRit = " + this.v + ", send = " + this.mi + ", fill = " + this.dm + ", show = " + this.lg + " localSsr = " + this.st + ", serviceSsr = " + this.l + ", localSrr = " + this.ix + ", serviceSrr = " + this.k + ", opt = " + this.eb + ", condition = " + this.re + ", compareBehaviorSsr = " + k() + ", compareBehaviorSrr = " + eb() + ", checkBehaviorRule = " + st();
    }

    private boolean st(double d, double d2) {
        String str = this.eb;
        str.hashCode();
        switch (str) {
            case "1":
                if (d > d2) {
                }
                break;
            case "2":
                if (d < d2) {
                }
                break;
            case "3":
                if (d >= d2) {
                }
                break;
            case "4":
                if (d <= d2) {
                }
                break;
            case "5":
                if (d == d2) {
                }
                break;
        }
        return true;
    }

    public void ix(int i) {
        this.dm = i;
    }

    public void l(int i) {
        this.lg = i;
    }

    public void ix(String str) {
        this.v = str;
    }

    public void st(int i) {
        this.mi = i;
    }

    public void st(String str) {
        this.m = str;
    }
}
