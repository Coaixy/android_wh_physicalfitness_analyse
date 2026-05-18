package com.byazt.qo;

import com.byazt.hv.jf;
import com.byazt.iv.x;
import com.byazt.tmb.ja;
import com.byazt.tmb.y;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import com.byazt.ve.ix;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 76, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends eb<com.byazt.vi.ix> {
    public st(com.byazt.sz.ix ixVar) {
        super(ixVar);
    }

    @Override // com.byazt.qo.eb
    public /* synthetic */ void ix(com.byazt.cy.ix ixVar, List list, com.byazt.vi.ix ixVar2) {
        st(ixVar, (List<zw>) list, ixVar2);
    }

    @Override // com.byazt.qo.eb
    public boolean st() {
        return false;
    }

    @Override // com.byazt.ve.ix
    public void st(com.byazt.cy.ix ixVar, List<zw> list, ix.st<com.byazt.vi.ix> stVar) {
        com.byazt.vi.ix ixVar2 = new com.byazt.vi.ix(jf.getContext(), list.get(0), ixVar);
        if (stVar != null) {
            stVar.st(ixVar2);
        }
    }

    @Override // com.byazt.qo.eb
    public boolean st(com.byazt.tmb.st stVar) {
        List<zw> ix;
        if (stVar != null && (ix = stVar.ix()) != null) {
            zw zwVar = ix.get(0);
            if (z.st(zwVar)) {
                return zwVar.ef().l() != 1;
            }
            if (y.ix(st(), zwVar, false) && y.k(zwVar) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.qo.eb
    public void st(com.byazt.vi.ix ixVar) {
        ixVar.st(1);
    }

    public void st(com.byazt.cy.ix ixVar, List<zw> list, com.byazt.vi.ix ixVar2) {
        zw zwVar = list.get(0);
        if (zwVar.sn() <= 0) {
            ixVar2.st(System.currentTimeMillis() + 10500000);
        } else {
            ixVar2.st(zwVar.sn() * 1000);
        }
        if (com.byazt.sqp.st.st(zwVar) || x.l(zwVar) || ja.st(zwVar) || !zwVar.pg()) {
            return;
        }
        ixVar2.re();
    }
}
