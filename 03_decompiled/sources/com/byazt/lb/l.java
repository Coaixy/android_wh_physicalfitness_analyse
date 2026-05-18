package com.byazt.lb;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.bg.eb;
import com.byazt.cft.sl;
import com.byazt.ym.mi;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 485, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements eb {
    public com.byazt.nk.st ix;
    public st k;
    public mi l;
    public sl st;

    public l(Context context, com.byazt.nk.st stVar, mi miVar) {
        this.ix = stVar;
        if (stVar != null) {
            this.st = new sl(context);
            this.l = miVar;
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        HashMap hashMap = new HashMap();
        String t = this.ix.t();
        if (!TextUtils.isEmpty(t)) {
            hashMap.put(MediationConstant.ADN_GDT, t);
        }
        this.st.st(new com.byazt.wf.ix(7, this.ix.wy()), new com.byazt.ihi.ix() { // from class: com.byazt.lb.l.1
            @Override // com.byazt.ihi.ix
            public void ix() {
                if (l.this.l != null) {
                    l.this.l.st();
                    if (l.this.k == null) {
                        l lVar = l.this;
                        lVar.k = new st(lVar.st);
                    }
                    l.this.l.ix(l.this.k);
                }
            }

            @Override // com.byazt.ihi.ix
            public void st(com.byazt.rc.st stVar) {
                if (stVar == null || l.this.l == null) {
                    return;
                }
                l.this.l.st(stVar.st, stVar.ix);
            }

            @Override // com.byazt.ihi.ix
            public void st() {
                if (l.this.l != null) {
                    if (l.this.k == null) {
                        l lVar = l.this;
                        lVar.k = new st(lVar.st);
                    }
                    l.this.l.st(l.this.k);
                }
            }
        });
    }
}
