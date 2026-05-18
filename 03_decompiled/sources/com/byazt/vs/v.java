package com.byazt.vs;

import com.byazt.vs.st;
import com.opos.acs.st.utils.ErrorContants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 965, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements st {
    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        interfaceC0299st.st((String) null);
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        com.byazt.wf.ix q = st.q();
        q.q();
        if (!q.ja()) {
            interfaceC0299st.st(interfaceC0299st.st());
            return;
        }
        String str = "TTMediationSDK";
        com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(q.q()) + "V2 公共缓存池广告请求......");
        String jz = st.sl() != null ? st.sl().jz() : null;
        boolean z = !st.p();
        if (!com.byazt.cm.ix.ix().re()) {
            com.byazt.dj.st.st(q, ErrorContants.NET_NO_CALLBACK);
            com.byazt.irm.st stVar = new com.byazt.irm.st(41007, com.byazt.rc.st.st(41007));
            com.byazt.vmi.re.st(q, jz, z, st.vr().st, stVar.st, (Map<String, Object>) null);
            st.st(stVar);
            return;
        }
        List<com.byazt.hxk.mi> st2 = com.byazt.dj.st.st().st(q);
        if (st2 == null || st2.isEmpty()) {
            com.byazt.dj.st.st(q, "-1");
            com.byazt.irm.st stVar2 = new com.byazt.irm.st(41008, com.byazt.rc.st.st(41008));
            com.byazt.vmi.re.st(q, jz, z, st.vr().st, stVar2.st, (Map<String, Object>) null);
            st.st(stVar2);
            return;
        }
        com.byazt.vmi.re.st(st2.get(0).st, q, st.sl(), 0L, st.vr().st, z, st2.size(), st.vr().eb, false);
        int size = st2.size() - 1;
        String str2 = null;
        while (size >= 0) {
            com.byazt.hxk.mi miVar = st2.get(size);
            com.byazt.esl.l lVar = miVar.st;
            lVar.st(miVar.re());
            lVar.ix(miVar.k() != null ? miVar.k().st() : null);
            if (size == 0) {
                str2 = miVar.re();
            }
            String str3 = str2;
            ArrayList arrayList = new ArrayList();
            arrayList.add(lVar);
            com.byazt.dj.st.st(q, miVar.re());
            com.byazt.vmi.re.st(com.byazt.cm.ix.ix().st(miVar.re(), q.f(), 102).re(lVar.oy()), q, com.byazt.jkx.st.st().st(lVar.oy()), true, 1, 0, 3, 3, null, -1L, false, false, miVar.k() != null ? miVar.k().st() : null);
            st.st(arrayList);
            com.byazt.vmi.re.st(lVar, 0, "adn cache命中", 0L, q, 0, arrayList.size(), 2, (String) null, 0L, -1L);
            size--;
            str2 = str3;
            st2 = st2;
            str = str;
        }
        com.byazt.dj.st.st(q, str2);
        com.byazt.orw.ix.ix(str, com.byazt.orw.k.st(q.q()) + "V2 resetAdLinkInfo......");
        com.byazt.vmi.re.st(q, jz, z, st.vr().st, 0, (Map<String, Object>) null);
        st.k();
    }
}
