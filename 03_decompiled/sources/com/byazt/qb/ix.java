package com.byazt.qb;

import com.byazt.hv.jf;
import com.byazt.iv.f;
import com.byazt.iv.g;
import com.byazt.mr.e;
import com.byazt.nf.m;
import com.byazt.tmb.zw;
import com.byazt.xo.dm;
import com.byazt.xo.mi;

@com.byazt.od.st(st = {0, 1, 964, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.rg.st {
    public mi st = new mi();

    private void ix(final com.byazt.xo.ix ixVar, final com.byazt.zk.l<dm, mi> lVar) {
        if (ixVar == null || lVar == null) {
            return;
        }
        this.st.ix(ixVar.t());
        this.st.st(ixVar.ix());
        if (jf.ix().dm(ixVar.dm()) == 4) {
            dm dmVar = new dm(ixVar.ix(), ixVar.t());
            dmVar.st(false);
            dmVar.st(ixVar.st());
            dmVar.st(ixVar.l());
            lVar.ix(dmVar);
            return;
        }
        com.byazt.yi.ix k = ixVar.k();
        if (k == null) {
            this.st.ix(2);
            this.st.st("image request fail");
            this.st.st(false);
            lVar.st(this.st);
            return;
        }
        com.byazt.uk.st.st("Splash_FullLink", "加载图片素材 " + ixVar.ix().kr());
        g.st(k, ixVar.eb(), ixVar.re(), new g.st() { // from class: com.byazt.qb.ix.1
            @Override // com.byazt.iv.g.st
            public void st(com.byazt.tp.ix ixVar2, e eVar) {
                dm dmVar2 = new dm(ixVar2, ixVar.ix(), ixVar.t());
                dmVar2.st(false);
                dmVar2.st(ixVar.st());
                dmVar2.eb(ixVar.l());
                if (eVar != null) {
                    dmVar2.st(eVar.getHeaders());
                    dmVar2.ix(eVar.isLocal());
                    dmVar2.ix(f.st(eVar.getHeaders()));
                    if (eVar.getHttpTime() != null) {
                        dmVar2.ix(eVar.getHttpTime().getFirstFrameTime());
                        dmVar2.l(eVar.getHttpTime().getStartRequestTime());
                        dmVar2.k(eVar.getHttpTime().getEndRequestTime());
                    }
                }
                lVar.ix(dmVar2);
            }

            @Override // com.byazt.iv.g.st
            public void st() {
                ix.this.st.ix(2);
                ix.this.st.st("load image fail");
                ix.this.st.st(false);
                lVar.st(ix.this.st);
            }
        }, m.eb(), 4, new com.byazt.mr.g() { // from class: com.byazt.qb.ix.2
            @Override // com.byazt.mr.g
            public void onStep(int i, Object obj) {
                if (i == 3 && ix.this.st(ixVar)) {
                    dm dmVar2 = new dm(ixVar.ix(), ixVar.t());
                    dmVar2.st(false);
                    dmVar2.st(ixVar.st());
                    dmVar2.st(ixVar.l());
                    dmVar2.k(true);
                    dmVar2.ix(false);
                    lVar.l(dmVar2);
                }
            }
        }, true);
    }

    @Override // com.byazt.rg.st
    public void st(com.byazt.xo.ix ixVar, com.byazt.zk.l<dm, mi> lVar) {
        ix(ixVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(com.byazt.xo.ix ixVar) {
        zw ix;
        if (ixVar == null || (ix = ixVar.ix()) == null) {
            return false;
        }
        int uj = ix.uj();
        return uj == 3 || uj == 4;
    }
}
