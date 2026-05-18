package com.byazt.vs;

import android.util.Pair;
import com.byazt.vs.st;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 965, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements st {
    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        interfaceC0299st.st((String) null);
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        String q = st.q().q();
        if (com.byazt.oo.st.st().ix()) {
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(q) + "请求过于频繁，触发了熔断机制");
            st(st, 840043);
            st.st(new com.byazt.irm.st(840043, com.byazt.rc.st.st(840043)));
            return;
        }
        com.byazt.np.ix sl = st.sl();
        if (sl != null && sl.sl()) {
            if (!com.byazt.pk.t.st().dm(String.valueOf(q))) {
                com.byazt.orw.ix.ix("TMe", "广告位 请求触发次数拦截............");
                Pair<String, String> re = com.byazt.pk.t.st().re(q);
                com.byazt.irm.ix ixVar = new com.byazt.irm.ix(840041, com.byazt.rc.st.st(840041), re != null ? (String) re.second : "", re != null ? (String) re.first : "");
                st(st, ixVar.st);
                st.st(ixVar);
                return;
            }
            if (!com.byazt.pk.t.st().l(String.valueOf(q)) && !st.p()) {
                com.byazt.orw.ix.ix("TMe", "广告位 请求触发时间间隔拦截............");
                com.byazt.pk.lg eb = com.byazt.pk.t.st().eb(String.valueOf(q));
                String st2 = com.byazt.rc.st.st(840042);
                StringBuilder sb = new StringBuilder();
                sb.append(com.byazt.pk.t.st().st(q));
                com.byazt.irm.l lVar = new com.byazt.irm.l(840042, st2, sb.toString(), eb != null ? eb.m() : "");
                st(st, lVar.st);
                st.st(lVar);
                return;
            }
        }
        interfaceC0299st.st(interfaceC0299st.st());
    }

    private void st(com.byazt.qjd.ix ixVar, int i) {
        com.byazt.vmi.re.st(ixVar.q(), (String) null, !ixVar.p(), ixVar.vr().st, i, (Map<String, Object>) null);
    }
}
