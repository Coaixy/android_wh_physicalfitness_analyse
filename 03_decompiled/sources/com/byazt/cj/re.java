package com.byazt.cj;

import com.byazt.cj.st;
import com.byazt.np.m;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 884, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements st {
    @Override // com.byazt.cj.st
    public void st(st.InterfaceC0136st interfaceC0136st) {
        List<com.byazt.hxk.mi> st;
        m dm = interfaceC0136st.st().dm();
        com.byazt.wf.ix q = interfaceC0136st.ix().q();
        if (dm != null) {
            String f = dm.f();
            if (dm.g() && com.byazt.jkx.st.st().k(q.q(), f, q.eb())) {
                com.byazt.orw.ix.ix("TTMediationSDK", "--==-- 广告复用，模式：" + com.byazt.jkx.st.st().eb(q.q(), f, q.eb()));
                int st2 = com.byazt.jkx.st.st().st(f, q, true);
                interfaceC0136st.st().l(st2);
                if (st2 == 3) {
                    interfaceC0136st.st().st(2);
                    if (st(interfaceC0136st.ix(), interfaceC0136st.st(), q, f, dm, 2)) {
                        return;
                    }
                } else if (st2 == 2 && (st = com.byazt.jkx.st.st().st(f, q, q.eb())) != null && st.size() > 0) {
                    interfaceC0136st.st().ix(st.get(0).st.dm(q.st()));
                }
            }
        }
        interfaceC0136st.st(this);
    }

    private boolean st(com.byazt.qjd.ix ixVar, com.byazt.rq.ix ixVar2, com.byazt.wf.ix ixVar3, String str, m mVar, int i) {
        com.byazt.jkx.st.st().st(ixVar3.q(), str, mVar, i);
        List<com.byazt.hxk.mi> st = com.byazt.jkx.st.st().st(str, ixVar3, ixVar3.eb());
        if (st == null || st.size() <= 0) {
            return false;
        }
        int dm = st.get(0).st.dm(ixVar3.st());
        com.byazt.vmi.re.st(mVar, ixVar3, com.byazt.jkx.st.st().st(str), !ixVar.p(), 1, i, 3, dm, (com.byazt.rc.st) null, -1L, false, false);
        ArrayList arrayList = new ArrayList();
        for (com.byazt.hxk.mi miVar : st) {
            miVar.st.lg(3);
            miVar.st.m(dm);
            miVar.st.l(false);
            miVar.st.ix(false);
            com.byazt.fcy.re.st(miVar.st, ixVar3.q(), str);
            arrayList.add(miVar.st);
        }
        com.byazt.vmi.re.st(st.get(0).st, 0, "adn cache命中", 0L, ixVar3, i, arrayList.size(), 2, (String) null, 0L, -1L);
        ixVar2.st(arrayList, mVar);
        return true;
    }
}
