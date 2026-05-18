package com.byazt.hb;

import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.x;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 1490, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k {
    public eb eb;
    public final TTBaseVideoActivity ix;
    public ix k;
    public zw l;
    public boolean re = false;
    public boolean st;

    public k(TTBaseVideoActivity tTBaseVideoActivity) {
        this.ix = tTBaseVideoActivity;
    }

    public boolean eb() {
        if (x.l(this.l)) {
            return this.k.y();
        }
        return false;
    }

    public void ix() {
        if (x.ix(this.l)) {
            if (this.k.vr() || k()) {
                boolean z = !this.st;
                this.st = z;
                this.k.st(z);
            }
        }
    }

    public boolean k() {
        ix ixVar = this.k;
        if (ixVar != null) {
            return ixVar.ab();
        }
        return false;
    }

    public void l() {
        this.k.qj();
        this.eb.st(this.ix.an().au());
    }

    public boolean re() {
        return this.st;
    }

    public void st(ix ixVar, zw zwVar, String str, eb ebVar) {
        if (this.re) {
            return;
        }
        this.re = true;
        this.k = ixVar;
        this.l = zwVar;
        this.eb = ebVar;
    }

    public void ix(boolean z) {
        this.k.re(z);
    }

    public void st() {
        if (x.ix(this.l) && !this.k.vr()) {
            k();
        }
    }

    public void st(boolean z) {
        ix ixVar = this.k;
        if (ixVar != null && ixVar.z()) {
            this.st = z;
            this.eb.k(z);
            this.k.st(this.st);
        }
    }

    public void st(boolean z, boolean z2) {
        this.k.c();
        st(z);
        ix(z2);
    }

    public void st(int i, int i2) {
        this.k.ix(i, i2);
    }

    public void st(zw zwVar) {
        this.l = zwVar;
    }
}
