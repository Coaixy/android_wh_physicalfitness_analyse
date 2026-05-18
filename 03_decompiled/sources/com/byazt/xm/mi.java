package com.byazt.xm;

import android.content.Context;

@com.byazt.od.st(st = {0, 1, 204, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements com.byazt.bg.eb {
    public com.byazt.nk.st ix;
    public eb k;
    public com.byazt.ym.k l;
    public com.byazt.cft.st st;

    public mi(Context context, com.byazt.nk.st stVar, com.byazt.ym.k kVar) {
        this.ix = stVar;
        if (stVar != null) {
            this.st = new com.byazt.cft.st(context);
            this.l = kVar;
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        this.st.st(new com.byazt.wf.ix(10, this.ix.wy()), new com.byazt.gst.ix() { // from class: com.byazt.xm.mi.1
            @Override // com.byazt.gst.ix
            public void ix() {
                if (mi.this.l != null) {
                    mi.this.l.st();
                    if (mi.this.k == null) {
                        mi miVar = mi.this;
                        miVar.k = new eb(miVar.st);
                    }
                    mi.this.l.ix(mi.this.k);
                }
            }

            @Override // com.byazt.gst.ix
            public void st(com.byazt.rc.st stVar) {
                if (stVar == null || mi.this.l == null) {
                    return;
                }
                mi.this.l.st(stVar.st, stVar.ix);
            }

            @Override // com.byazt.gst.ix
            public void st() {
                if (mi.this.l != null) {
                    if (mi.this.k == null) {
                        mi miVar = mi.this;
                        miVar.k = new eb(miVar.st);
                    }
                    mi.this.l.st(mi.this.k);
                }
            }
        });
    }
}
