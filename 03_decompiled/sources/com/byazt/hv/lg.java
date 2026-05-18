package com.byazt.hv;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 26, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public com.byazt.aji.eb eb;
    public final zw ix;
    public com.byazt.aji.re k;
    public com.byazt.sv.l l;
    public String mi;
    public View re;
    public final Context st;

    public lg(Context context, zw zwVar, View view, String str) {
        this.mi = "rewarded_video";
        this.ix = zwVar;
        this.st = context;
        this.re = view;
        if (TextUtils.isEmpty(str)) {
            this.mi = uh.ix(uh.v(zwVar));
        } else {
            this.mi = str;
        }
        if (zwVar.hb() == 4) {
            this.l = com.byazt.ln.dm.st(context, zwVar, this.mi);
        }
        String str2 = this.mi;
        com.byazt.aji.re reVar = new com.byazt.aji.re(context, zwVar, str2, uh.l(str2));
        this.k = reVar;
        reVar.st(this.re);
        ((com.byazt.sn.st) this.k.st(com.byazt.sn.st.class)).st(this.l);
        String str3 = this.mi;
        com.byazt.aji.eb ebVar = new com.byazt.aji.eb(context, zwVar, str3, uh.l(str3));
        this.eb = ebVar;
        ebVar.st(this.re);
        ((com.byazt.sn.st) this.eb.st(com.byazt.sn.st.class)).st(this.l);
    }

    public void st(int i, com.byazt.tmb.x xVar) {
        com.byazt.aji.eb ebVar;
        if (i == -1 || xVar == null) {
            return;
        }
        com.byazt.tmb.m mVar = new com.byazt.tmb.m();
        mVar.st(xVar.st);
        mVar.ix(xVar.ix);
        mVar.l(xVar.l);
        mVar.k(xVar.k);
        mVar.ix(xVar.ek);
        mVar.st(xVar.iy);
        if (i != 1) {
            if (i == 2 && (ebVar = this.eb) != null) {
                ebVar.st(xVar);
                this.eb.st(mVar);
                this.eb.st(this.re, mVar);
                return;
            }
            return;
        }
        com.byazt.aji.re reVar = this.k;
        if (reVar != null) {
            reVar.st(xVar);
            this.k.st(mVar);
            this.k.st(this.re, mVar);
        }
    }
}
