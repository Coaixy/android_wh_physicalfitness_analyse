package com.byazt.hj;

import android.content.Context;
import android.view.View;
import com.byazt.bg.eb;
import com.byazt.cft.v;
import com.byazt.sx.k;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 980, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l implements eb {
    public final com.byazt.ykm.st ix;
    public boolean k;
    public v l;
    public final com.byazt.nk.st st;

    public l(Context context, com.byazt.nk.st stVar, com.byazt.ykm.st stVar2, boolean z) {
        this.st = stVar;
        this.ix = stVar2;
        this.k = z;
        if (stVar != null) {
            this.l = new v(context);
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        final com.byazt.ml.ix m;
        com.byazt.wf.ix ixVar = new com.byazt.wf.ix(1, this.st.wy());
        ixVar.st(this.k);
        com.byazt.nk.ix qj = this.st.qj();
        if (qj != null && (m = qj.m()) != null) {
            this.l.st(new k() { // from class: com.byazt.hj.l.1
                @Override // com.byazt.sx.k
                public View st(com.byazt.sx.l lVar) {
                    if (lVar != null) {
                        return m.st(new com.byazt.ykm.k(lVar));
                    }
                    return null;
                }
            });
        }
        this.l.st(ixVar, new com.byazt.sx.ix() { // from class: com.byazt.hj.l.2
            @Override // com.byazt.sx.ix
            public void st(com.byazt.rc.st stVar) {
                if (l.this.ix != null) {
                    l.this.ix.st(stVar.st, stVar.ix);
                }
            }

            @Override // com.byazt.sx.ix
            public void st() {
                if (l.this.ix != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new st(l.this.l));
                    l.this.ix.st(arrayList);
                }
            }
        });
    }
}
