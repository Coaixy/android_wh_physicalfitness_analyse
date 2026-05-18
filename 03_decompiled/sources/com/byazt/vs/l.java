package com.byazt.vs;

import com.byazt.vs.st;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 965, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements st {
    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        interfaceC0299st.st((String) null);
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        com.byazt.wf.ix q = st.q();
        com.byazt.np.ix sl = st.sl();
        com.byazt.np.ix st2 = com.byazt.bsy.l.st(q, sl);
        if (st2 != null) {
            if (q.l() == 2 || q.l() == 4 || q.l() == 5) {
                com.byazt.hxk.k.st().st(q.q(), q);
            }
            sl = st2;
        }
        if (sl.oj() == null || sl.oj().size() == 0) {
            com.byazt.vmi.re.st(q, st.sl() != null ? st.sl().jz() : null, !st.p(), st.vr().st, 810085, (Map<String, Object>) null);
            st.st(new com.byazt.rc.st(810085, com.byazt.rc.st.st(810085)));
        } else {
            st.st(sl);
            interfaceC0299st.st(interfaceC0299st.st());
        }
    }
}
