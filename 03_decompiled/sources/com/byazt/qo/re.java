package com.byazt.qo;

import com.byazt.hv.jf;
import com.byazt.iv.x;
import com.byazt.tmb.ja;
import com.byazt.tmb.y;
import com.byazt.tmb.zw;
import com.byazt.ve.ix;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 76, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends eb<com.byazt.vi.l> {
    public re(com.byazt.sz.ix ixVar) {
        super(ixVar);
    }

    @Override // com.byazt.qo.eb
    public /* synthetic */ void ix(com.byazt.cy.ix ixVar, List list, com.byazt.vi.l lVar) {
        st(ixVar, (List<zw>) list, lVar);
    }

    @Override // com.byazt.qo.eb
    public boolean st() {
        return true;
    }

    @Override // com.byazt.ve.ix
    public void st(com.byazt.cy.ix ixVar, List<zw> list, ix.st<com.byazt.vi.l> stVar) {
        com.byazt.vi.l lVar = new com.byazt.vi.l(jf.getContext(), list.get(0), ixVar);
        if (stVar != null) {
            stVar.st(lVar);
        }
    }

    @Override // com.byazt.qo.eb
    public boolean st(com.byazt.tmb.st stVar) {
        List<zw> ix;
        if (stVar != null && (ix = stVar.ix()) != null) {
            zw zwVar = ix.get(0);
            if (y.ix(st(), zwVar, false) && y.k(zwVar) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.qo.eb
    public void st(com.byazt.vi.l lVar) {
        lVar.l(1);
    }

    public void st(com.byazt.cy.ix ixVar, List<zw> list, com.byazt.vi.l lVar) {
        zw zwVar = list.get(0);
        if (zwVar.sn() <= 0) {
            lVar.st(System.currentTimeMillis() + 10500000);
        } else {
            lVar.st(zwVar.sn() * 1000);
        }
        if (com.byazt.sqp.st.st(zwVar) || x.l(zwVar) || ja.st(zwVar) || !zwVar.pg()) {
            return;
        }
        lVar.re();
    }
}
