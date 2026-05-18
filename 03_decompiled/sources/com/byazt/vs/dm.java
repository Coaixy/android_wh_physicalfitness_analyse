package com.byazt.vs;

import com.byazt.hxk.k;
import com.byazt.vs.st;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 965, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements st {
    public int st = 0;

    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        interfaceC0299st.st((String) null);
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        String ut = interfaceC0299st.st().sl().ut();
        com.byazt.wf.ix q = interfaceC0299st.st().q();
        boolean p = interfaceC0299st.st().p();
        if (com.byazt.hxk.k.st().l(ut, q.eb())) {
            boolean z = com.byazt.hxk.k.st().st(ut) == null;
            if (!p && !z && st(ut, q, interfaceC0299st.st())) {
                interfaceC0299st.st().l(true);
                st(q, ut, interfaceC0299st.st().sl(), interfaceC0299st.st());
                return;
            }
            com.byazt.hxk.k.st().st(ut, q);
        }
        interfaceC0299st.st(interfaceC0299st.st());
    }

    private boolean st(String str, com.byazt.wf.ix ixVar, com.byazt.qjd.ix ixVar2) {
        List<com.byazt.hxk.mi> k;
        com.byazt.np.ix sl = ixVar2.sl();
        if (com.byazt.hxk.k.st().st(str, ixVar, sl != null ? sl.jz() : null) && (k = com.byazt.hxk.k.st().k(str)) != null && k.size() > 0) {
            for (com.byazt.hxk.mi miVar : k) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(miVar.st);
                ixVar2.st(arrayList);
            }
            if (ixVar2.mi().size() > 0 || ixVar2.m().size() > 0 || ixVar2.dm().size() > 0) {
                com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(str) + "--==-- hit cache!!! -----");
                return true;
            }
        }
        com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(str) + "--==-- not hit cache!!! -----");
        return false;
    }

    private void st(com.byazt.wf.ix ixVar, String str, com.byazt.np.ix ixVar2, final com.byazt.qjd.ix ixVar3) {
        com.byazt.wf.ix ix = com.byazt.hxk.k.st().ix(str);
        if (ix != null) {
            ixVar.st(ix.st());
            ixVar.ix(ix.l());
        }
        com.byazt.hxk.k.st().st(str, ixVar);
        com.byazt.vmi.re.st(ixVar3.q(), ixVar2.jz(), !ixVar3.p(), ixVar3.vr().st, 0, (Map<String, Object>) null);
        com.byazt.esl.l lVar = null;
        com.byazt.fcy.st.st(ixVar3, null, false);
        com.byazt.hxk.ix l = com.byazt.hxk.k.st().l(str);
        if (l != null) {
            ixVar3.st(l.k() != null ? l.k().vr() : null);
            ixVar3.st(l.l());
        }
        final int ix2 = com.byazt.hxk.k.st().ix(str, ixVar.eb());
        if (ix2 == 2) {
            this.st = 1;
            ixVar3.st(1);
            ixVar3.k();
            return;
        }
        if (ix2 != 3 && ix2 != 4) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==-- 预缓存reqType错误：reqType = ".concat(String.valueOf(ix2)));
            return;
        }
        long eb = com.byazt.hxk.k.eb(str);
        long currentTimeMillis = System.currentTimeMillis() - eb;
        if (eb != -1 && currentTimeMillis < ixVar2.re()) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==-- 预缓存补充请求无需发起，时间间隔不够，interval：" + currentTimeMillis + ", config interval: " + ixVar2.re());
            this.st = 3;
            ixVar3.st(3);
            ixVar3.k();
            return;
        }
        List<com.byazt.esl.l> g = ixVar3.g();
        if (g != null && g.size() > 0) {
            lVar = g.get(0);
        }
        com.byazt.esl.l lVar2 = lVar;
        final double st = st(str, ixVar.f());
        if (lVar2 == null || lVar2.dv() || lVar2.w() >= st) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==-- 预缓存补充请求无需发起，已经命中最优");
            this.st = 4;
            ixVar3.st(4);
            ixVar3.k();
            return;
        }
        com.byazt.hxk.k.st().st(ixVar3.getContext(), str, ix2, ixVar, lVar2, new k.l() { // from class: com.byazt.vs.dm.1
            @Override // com.byazt.hxk.k.l
            public void st(String str2, boolean z, int i, List<com.byazt.esl.l> list) {
                dm.this.st(str2, z, i, list, ix2, st, ixVar3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, boolean z, int i, List<com.byazt.esl.l> list, int i2, double d, com.byazt.qjd.ix ixVar) {
        if (z) {
            if (i2 == 4) {
                com.byazt.esl.l lVar = (list == null || list.size() <= 0) ? null : list.get(0);
                if (lVar != null && lVar.w() >= d) {
                    this.st = 6;
                } else {
                    this.st = 7;
                }
            } else if (i2 == 3) {
                this.st = 5;
            }
        } else if (i == 10003) {
            this.st = 9;
        } else if (i == 10086) {
            this.st = 8;
        }
        ixVar.st(this.st);
        ixVar.st(list);
        com.byazt.orw.ix.ix("TTMediationSDK", "--==-- 预缓存补充请求结束，对外给出回调");
        ixVar.k();
    }

    private double st(String str, int i) {
        com.byazt.np.ix st = com.byazt.jyd.k.st().st(str, i, 102);
        double d = 0.0d;
        if (st == null) {
            return 0.0d;
        }
        for (com.byazt.np.m mVar : st.oj()) {
            if (mVar.ut() && mVar.p() > d) {
                d = mVar.p();
            }
        }
        return d;
    }
}
