package com.byazt.jd;

import com.byazt.ce.k;
import com.byazt.hv.jf;
import com.byazt.tmb.zw;
import com.byazt.uj.m;
import com.byazt.ve.ix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1746, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.ve.ix<List<m>> {
    public ix(com.byazt.sz.ix ixVar) {
        super(ixVar);
    }

    @Override // com.byazt.ve.ix
    public /* bridge */ /* synthetic */ void st(com.byazt.cy.ix ixVar, List list, List<m> list2) {
        st2(ixVar, (List<zw>) list, list2);
    }

    @Override // com.byazt.ve.ix
    public void st(com.byazt.cy.ix ixVar, List<zw> list, ix.st<List<m>> stVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<zw> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new k(jf.getContext(), it.next(), 6, ixVar));
        }
        if (stVar != null) {
            stVar.st(arrayList);
        }
    }

    /* renamed from: st, reason: avoid collision after fix types in other method */
    public void st2(com.byazt.cy.ix ixVar, List<zw> list, List<m> list2) {
        for (int i = 0; i < list2.size(); i++) {
            zw zwVar = list.get(i);
            m mVar = list2.get(i);
            com.byazt.sz.ix ixVar2 = this.st;
            if (ixVar2 != null) {
                ixVar2.ix().st(ixVar, zwVar, (Object) mVar, false);
            }
        }
    }
}
