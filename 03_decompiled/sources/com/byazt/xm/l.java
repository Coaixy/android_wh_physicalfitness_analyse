package com.byazt.xm;

import android.content.Context;

@com.byazt.od.st(st = {0, 1, 204, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.bg.eb {
    public com.byazt.nk.st ix;
    public st k;
    public com.byazt.ym.k l;
    public com.byazt.cft.dm st;

    public l(Context context, com.byazt.nk.st stVar, com.byazt.ym.k kVar) {
        this.ix = stVar;
        if (stVar != null) {
            this.st = new com.byazt.cft.dm(context);
            this.l = kVar;
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        this.st.st(new com.byazt.wf.ix(8, this.ix.wy()), new com.byazt.rnh.ix() { // from class: com.byazt.xm.l.1
            @Override // com.byazt.rnh.ix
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

            @Override // com.byazt.rnh.ix
            public void st(com.byazt.rc.st stVar) {
                if (stVar == null || l.this.l == null) {
                    return;
                }
                l.this.l.st(stVar.st, stVar.ix);
            }

            @Override // com.byazt.rnh.ix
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
