package com.byazt.fq;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.fq.lg;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 268, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class l {
    public ViewGroup ix;
    public lg.st k;
    public zw l;
    public Context st;

    public void ix() {
        lg.st stVar = this.k;
        if (stVar != null) {
            stVar.ix();
        }
    }

    public abstract String st();

    public abstract void st(com.byazt.rv.st stVar);

    public void st(boolean z) {
    }

    public void st(Context context, ViewGroup viewGroup, zw zwVar) {
        this.st = context;
        this.ix = viewGroup;
        this.l = zwVar;
    }

    public void st(com.byazt.sq.k kVar, lg.st stVar) {
        com.byazt.zc.k.l(this.l, "splash_ad", st());
        this.ix.setVisibility(0);
        this.k = stVar;
    }
}
