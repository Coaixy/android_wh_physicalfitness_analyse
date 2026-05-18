package com.byazt.cj;

import com.byazt.cj.st;
import com.byazt.np.m;

@com.byazt.od.st(st = {0, 1, 884, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements st {
    @Override // com.byazt.cj.st
    public void st(st.InterfaceC0136st interfaceC0136st) {
        com.byazt.rq.ix st = interfaceC0136st.st();
        com.byazt.qjd.ix ix = interfaceC0136st.ix();
        m dm = st.dm();
        if (dm != null) {
            interfaceC0136st.st(this);
            return;
        }
        com.byazt.rc.st stVar = new com.byazt.rc.st(840040, com.byazt.rc.st.st(840040));
        stVar.st("is_dex_adapter", Integer.valueOf(st.j() ? 1 : 0));
        com.byazt.vmi.re.st(dm, ix.q(), "", st.eb(), 2, st.l(), st.mi(), st.re(), stVar, -1L, ix.vr().eb, false);
        com.byazt.vmi.re.st(stVar, ix.q(), dm, st.l(), st.mi(), st.re(), "", 0L, (String) null, (String) null, (String) null, 0L);
        st.st(stVar, dm);
    }
}
