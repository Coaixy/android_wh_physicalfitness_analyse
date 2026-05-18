package com.byazt.ll;

import com.byazt.hv.jf;
import com.byazt.pnh.l;
import com.byazt.tmb.zw;
import com.byazt.ve.ix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1831, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.ve.ix<List<l>> {
    public ix(com.byazt.sz.ix ixVar) {
        super(ixVar);
    }

    @Override // com.byazt.ve.ix
    public /* bridge */ /* synthetic */ void st(com.byazt.cy.ix ixVar, List list, List<l> list2) {
        st2(ixVar, (List<zw>) list, list2);
    }

    @Override // com.byazt.ve.ix
    public void st(com.byazt.cy.ix ixVar, List<zw> list, ix.st<List<l>> stVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<zw> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new l(jf.getContext(), it.next(), 1, ixVar, false));
        }
        if (stVar != null) {
            stVar.st(arrayList);
        }
    }

    /* renamed from: st, reason: avoid collision after fix types in other method */
    public void st2(com.byazt.cy.ix ixVar, List<zw> list, List<l> list2) {
        for (int i = 0; i < list2.size(); i++) {
            zw zwVar = list.get(i);
            l lVar = list2.get(i);
            com.byazt.sz.ix ixVar2 = this.st;
            if (ixVar2 != null) {
                ixVar2.ix().st(ixVar, zwVar, (Object) lVar, false);
            }
        }
    }
}
