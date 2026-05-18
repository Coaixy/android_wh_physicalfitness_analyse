package com.byazt.vs;

import com.byazt.vs.st;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 965, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements st {
    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        interfaceC0299st.st((String) null);
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        st.t().st(0);
        int l = st.q().l();
        List<com.byazt.np.m> list = st.sl().gi().get(0);
        JSONObject jSONObject = new JSONObject();
        String st2 = com.byazt.lsm.st.st().st(st.jf(), st.getContext(), st.q(), list, st.sl(), l, !st.p(), jSONObject);
        com.byazt.vmi.re.st(st.q(), jSONObject);
        st.st(st2);
    }
}
