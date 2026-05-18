package com.byazt.uaa;

@com.byazt.od.st(st = {0, 1, 266, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public String dm;
    public int eb;
    public long lg;
    public int mi;
    public int re;
    public int st;
    public long ix = 0;
    public long l = 0;
    public long k = 0;
    public final long m = 30;

    public long dm() {
        return this.l;
    }

    public long eb() {
        return 28L;
    }

    public long ix() {
        long j = this.l;
        return j > 0 ? j : this.k;
    }

    public long k() {
        return this.eb + 30 + this.mi;
    }

    public long l() {
        return k() + ix();
    }

    public long lg() {
        return this.k;
    }

    public int m() {
        return this.eb;
    }

    public long mi() {
        return this.ix;
    }

    public int re() {
        return this.mi;
    }

    public String sl() {
        return this.dm;
    }

    public int st() {
        return this.st;
    }

    public long t() {
        return this.lg;
    }

    public int v() {
        return this.re;
    }

    public void k(int i) {
        this.re = i;
    }

    public void l(long j) {
        this.k = j;
    }

    public void st(int i) {
        this.st = i;
    }

    public void ix(int i) {
        this.mi = i;
    }

    public void k(long j) {
        this.lg = j;
    }

    public void l(int i) {
        this.eb = i;
    }

    public void st(long j) {
        this.ix = j;
    }

    public void ix(long j) {
        this.l = j;
    }

    public void st(String str) {
        this.dm = str;
    }
}
