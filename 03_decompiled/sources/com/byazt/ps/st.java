package com.byazt.ps;

import android.app.Activity;
import com.byazt.ps.ix;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 79, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends ix {
    public boolean eb;
    public int ix;
    public boolean k;
    public boolean l;
    public boolean re;
    public int st;

    public st(Activity activity, zw zwVar) {
        super(activity, zwVar);
    }

    public void ix(int i) {
        this.ix = i;
    }

    public void k(boolean z) {
        this.eb = z;
    }

    public void l(boolean z) {
        this.re = z;
    }

    public void st(int i) {
        this.st = i;
    }

    public st(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
    }

    public void ix(boolean z) {
        this.k = z;
    }

    public void st(boolean z) {
        this.l = z;
    }

    @Override // com.byazt.ps.ix
    public ix.st ix(m mVar) {
        t tVar = new t(this.dm, this.mi);
        tVar.ix(this.k);
        tVar.st(this.l);
        tVar.st(this.st);
        tVar.ix(this.ix);
        tVar.k(this.v);
        tVar.l(this.sl);
        tVar.st(this.e);
        tVar.ix(this.ek);
        tVar.l(this.re);
        tVar.k(this.eb);
        return tVar.ix(mVar);
    }
}
