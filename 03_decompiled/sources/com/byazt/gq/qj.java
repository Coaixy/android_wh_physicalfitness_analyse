package com.byazt.gq;

@com.byazt.od.st(st = {0, 1, 277, 11})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class qj {
    public long eb;
    public long ix;
    public long k;
    public long l;
    public long mi;
    public long re;
    public long st = System.currentTimeMillis();

    public long dm() {
        return this.re;
    }

    public long eb() {
        return this.l;
    }

    public void ix() {
        this.k = System.currentTimeMillis();
    }

    public long k() {
        return this.st;
    }

    public void l() {
        this.eb = System.currentTimeMillis();
    }

    public long lg() {
        return this.mi;
    }

    public long m() {
        return this.ix;
    }

    public long mi() {
        return this.eb;
    }

    public long re() {
        return this.k;
    }

    public void st() {
        this.l = System.currentTimeMillis();
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.st + ", asyncCallExecTs=" + this.ix + ", requestStartExecTs=" + this.l + ", requestConnectStartTs=" + this.k + ", requestConnectFinishTs=" + this.eb + ", reqCallServerStartTs=" + this.re + ", reqCallServerFinishTs=" + this.mi + '}';
    }

    public void v() {
        this.ix = System.currentTimeMillis();
    }

    public void ix(long j) {
        this.mi = j;
    }

    public void st(long j) {
        this.re = j;
    }
}
