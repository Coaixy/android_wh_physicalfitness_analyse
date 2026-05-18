package com.byazt.cj;

import com.byazt.cj.st;
import com.byazt.fcy.eb;
import com.byazt.np.m;

@com.byazt.od.st(st = {0, 1, 884, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi implements st {
    @Override // com.byazt.cj.st
    public void st(st.InterfaceC0136st interfaceC0136st) {
        eb.st st;
        com.byazt.qjd.ix ix = interfaceC0136st.ix();
        com.byazt.rq.ix st2 = interfaceC0136st.st();
        if (ix != null && st2 != null) {
            com.byazt.wf.ix q = ix.q();
            m dm = st2.dm();
            if (q != null && dm != null && (st = com.byazt.fcy.eb.st(q, dm)) != null) {
                com.byazt.rc.st stVar = new com.byazt.rc.st(81018, st.st);
                stVar.st("is_dex_adapter", Integer.valueOf(st2.j() ? 1 : 0));
                com.byazt.vmi.re.st(dm, q, com.byazt.jkx.st.st().st(dm.f()), st2.eb(), 2, st2.l(), st2.mi(), st2.re(), stVar, -1L, false, false);
                com.byazt.vmi.re.st(stVar, q, dm, st2.l(), st2.mi(), st2.re(), com.byazt.jkx.st.st().st(dm.f()), 0L, (String) null, (String) null, (String) null, 0L);
                st2.st(stVar, dm);
                return;
            }
        }
        interfaceC0136st.st(this);
    }
}
