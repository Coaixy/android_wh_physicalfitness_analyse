package com.byazt.gn;

import com.byazt.hv.x;

@com.byazt.od.st(st = {0, 1, 45, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements x.ix {
    public int ix;
    public x.ix st;

    public st(x.ix ixVar) {
        this.st = ixVar;
    }

    public void st(int i) {
        this.ix = i;
    }

    @Override // com.byazt.hv.x.ix
    public void st(int i, String str, com.byazt.tmb.ix ixVar) {
        x.ix ixVar2 = this.st;
        if (ixVar2 != null) {
            ixVar2.st(i, str, ixVar);
        }
    }

    @Override // com.byazt.hv.x.ix
    public void st(final com.byazt.tmb.st stVar, final com.byazt.tmb.ix ixVar) {
        com.byazt.ln.st.st(stVar);
        int i = this.ix;
        boolean z = i == 3 || i == 4;
        if (z && (com.byazt.eb.eb.st().sl() & 1) == 1) {
            x.ix ixVar2 = this.st;
            if (ixVar2 != null) {
                ixVar2.st(stVar, ixVar);
                return;
            }
            return;
        }
        if (this.st != null) {
            Runnable runnable = new Runnable() { // from class: com.byazt.gn.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.st.st(stVar, ixVar);
                }
            };
            if (z) {
                com.byazt.nf.mi.st(runnable);
            } else {
                com.byazt.nf.mi.ix(runnable);
            }
        }
    }
}
