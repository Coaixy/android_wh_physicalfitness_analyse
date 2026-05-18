package com.byazt.cj;

import android.util.Pair;
import com.byazt.cj.st;
import com.byazt.np.m;
import com.byazt.pk.ax;
import com.byazt.pk.lg;
import com.byazt.pk.sl;
import com.byazt.pk.v;

@com.byazt.od.st(st = {0, 1, 884, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements st {
    @Override // com.byazt.cj.st
    public void st(st.InterfaceC0136st interfaceC0136st) {
        com.byazt.rc.st stVar;
        com.byazt.rq.ix st = interfaceC0136st.st();
        com.byazt.qjd.ix ix = interfaceC0136st.ix();
        m dm = st.dm();
        String q = ix.q().q();
        if (dm != null) {
            if (dm.k() && !v.st().l(q, dm.f())) {
                com.byazt.orw.ix.ix("TMe", "adn 请求触发次数拦截............");
                Pair<String, String> st2 = v.st().st(q, dm.f());
                com.byazt.rc.st ixVar = st2 != null ? new com.byazt.irm.ix(41041, com.byazt.rc.st.st(41041), (String) st2.second, (String) st2.first) : new com.byazt.rc.st(41041, com.byazt.rc.st.st(41041));
                com.byazt.vmi.re.st(dm, ix.q(), com.byazt.jkx.st.st().st(dm.f()), st.eb(), 2, st.l(), st.mi(), st.re(), ixVar, -1L, ix.vr().eb, false);
                com.byazt.vmi.re.st(ixVar, ix.q(), dm, st.l(), st.mi(), st.re(), com.byazt.jkx.st.st().st(dm.f()), 0L, (String) null, (String) null, (String) null, 0L);
                st.st(ixVar, dm);
                return;
            }
            if (dm.k() && !sl.st().l(q, dm.f())) {
                com.byazt.orw.ix.ix("TMe", "adn 请求触发时间间隔拦截............");
                lg k = sl.st().k(q, dm.f());
                if (k != null) {
                    String st3 = com.byazt.rc.st.st(41042);
                    StringBuilder sb = new StringBuilder();
                    sb.append(sl.st().st(q, dm.f()));
                    stVar = new com.byazt.irm.l(41042, st3, sb.toString(), k.m());
                } else {
                    stVar = new com.byazt.rc.st(41042, com.byazt.rc.st.st(41042));
                }
                com.byazt.rc.st stVar2 = stVar;
                com.byazt.vmi.re.st(dm, ix.q(), com.byazt.jkx.st.st().st(dm.f()), st.eb(), 2, st.l(), st.mi(), st.re(), stVar2, -1L, ix.vr().eb, false);
                com.byazt.vmi.re.st(stVar2, ix.q(), dm, st.l(), st.mi(), st.re(), com.byazt.jkx.st.st().st(dm.f()), 0L, (String) null, (String) null, (String) null, 0L);
                st.st(stVar2, dm);
                return;
            }
            if (ax.st().st(q, dm.iy())) {
                com.byazt.rc.st st4 = ax.st().st(q, dm.ek(), dm.f());
                if (st4 != null) {
                    com.byazt.orw.ix.ix("TMe", "adn 请求触发了rit级别的错误码拦截............");
                    com.byazt.vmi.re.st(dm, ix.q(), com.byazt.jkx.st.st().st(dm.f()), st.eb(), 2, st.l(), st.mi(), st.re(), st4, -1L, ix.vr().eb, false);
                    com.byazt.vmi.re.st(st4, ix.q(), dm, st.l(), st.mi(), st.re(), com.byazt.jkx.st.st().st(dm.f()), 0L, (String) null, (String) null, (String) null, 0L);
                    st.st(st4, dm);
                    return;
                }
            } else {
                com.byazt.rc.st st5 = com.byazt.pk.l.st().st(dm.ek(), dm.f());
                if (st5 != null) {
                    com.byazt.orw.ix.ix("TMe", "adn 请求触发了错误码拦截............");
                    com.byazt.vmi.re.st(dm, ix.q(), com.byazt.jkx.st.st().st(dm.f()), st.eb(), 2, st.l(), st.mi(), st.re(), st5, -1L, ix.vr().eb, false);
                    com.byazt.vmi.re.st(st5, ix.q(), dm, st.l(), st.mi(), st.re(), com.byazt.jkx.st.st().st(dm.f()), 0L, (String) null, (String) null, (String) null, 0L);
                    st.st(st5, dm);
                    return;
                }
            }
        }
        interfaceC0136st.st(this);
    }
}
