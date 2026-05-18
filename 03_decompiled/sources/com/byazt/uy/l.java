package com.byazt.uy;

import com.byazt.hb.re;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 1456, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public int eb;
    public final int k;
    public final com.byazt.zrg.st mi;
    public final re re;
    public int st = 0;
    public int ix = 0;
    public int l = 1000;

    public l(boolean z, zw zwVar, re reVar, com.byazt.zrg.st stVar) {
        this.re = reVar;
        this.mi = stVar;
        this.k = z ? jf.ix().k(uh.sl(zwVar)) : jf.ix().eb(uh.sl(zwVar));
    }

    public void dm() {
        this.ix++;
    }

    public int eb() {
        return this.st;
    }

    public int ix() {
        return this.eb;
    }

    public int k() {
        return this.mi.by();
    }

    public int l() {
        return this.k;
    }

    public int lg() {
        return this.l;
    }

    public void mi() {
        this.st++;
    }

    public int re() {
        return this.ix;
    }

    public long st() {
        return this.re.z();
    }

    public void ix(int i) {
        this.ix = i;
    }

    public void l(int i) {
        this.l = i;
    }

    public void st(int i) {
        this.eb += i;
    }
}
