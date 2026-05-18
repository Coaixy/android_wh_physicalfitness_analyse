package com.byazt.qb;

import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.xo.eb;
import com.byazt.xo.mi;
import com.byazt.xo.re;

@com.byazt.od.st(st = {0, 1, 964, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public mi st = new mi();
    public int l = 3;
    public final x ix = jf.st();

    public void st(final eb ebVar, final com.byazt.zk.ix<re, mi> ixVar) {
        if (this.ix == null || ebVar == null) {
            return;
        }
        this.st.ix(false);
        this.ix.st(ebVar.k(), ebVar.eb(), this.l, new x.ix() { // from class: com.byazt.qb.l.1
            @Override // com.byazt.hv.x.ix
            public void st(int i, String str, com.byazt.tmb.ix ixVar2) {
                l.this.st.ix(i);
                l.this.st.l(ixVar2 != null ? ixVar2.l() : 0);
                if (TextUtils.isEmpty(str)) {
                    str = "load ad error";
                }
                l.this.st.st(str);
                ixVar.st(l.this.st);
            }

            @Override // com.byazt.hv.x.ix
            public void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar2) {
                if (stVar == null || stVar.ix() == null) {
                    l.this.st.ix(1);
                    l.this.st.st("no ad or material");
                    ixVar.st(l.this.st);
                    return;
                }
                re reVar = new re(stVar, false);
                reVar.ix(ixVar2.lg());
                reVar.l(ixVar2.m());
                reVar.k(ixVar2.v());
                reVar.eb(ixVar2.sl());
                reVar.st(ebVar.st());
                reVar.st(ebVar.l());
                ixVar.ix(reVar);
            }
        });
    }
}
