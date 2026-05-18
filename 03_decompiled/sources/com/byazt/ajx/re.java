package com.byazt.ajx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.sdk.util.f;
import com.byazt.ajx.k;
import com.byazt.lsm.st;
import com.byazt.np.dm;
import com.byazt.np.m;
import com.byazt.np.mi;
import com.byazt.ys.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 799, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements k {
    @Override // com.byazt.ajx.k
    public void st(Map<String, com.byazt.ag.st> map, Context context, final l lVar, @NonNull final k.st stVar) {
        if (lVar != null && lVar.st != null && lVar.k != null && !z.st(lVar.ix)) {
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(lVar.st.q()) + "开启server bidding网络请求......：");
            com.byazt.vmi.re.st(lVar.st, (JSONObject) null);
            final long currentTimeMillis = System.currentTimeMillis();
            final int[] iArr = {4};
            com.byazt.lsm.st.st().st(map, context, lVar.st, lVar.ix, lVar.l, lVar.k, lVar.eb, lVar.re, new st.InterfaceC0210st() { // from class: com.byazt.ajx.re.1
                @Override // com.byazt.lsm.st.InterfaceC0210st
                public void st(mi miVar) {
                    re reVar = re.this;
                    long j = currentTimeMillis;
                    l lVar2 = lVar;
                    reVar.st(j, lVar2.st, lVar2.k, iArr[0], miVar, stVar);
                }

                @Override // com.byazt.lsm.st.InterfaceC0210st
                public void st(com.byazt.rc.st stVar2) {
                    re.this.st(currentTimeMillis, iArr[0], stVar2, lVar.st, stVar);
                }
            });
            return;
        }
        stVar.st(null);
    }

    public void st(String str, final long j, final com.byazt.wf.ix ixVar, final com.byazt.np.ix ixVar2, @NonNull final k.st stVar) {
        com.byazt.lsm.st.st().st(str, new st.InterfaceC0210st() { // from class: com.byazt.ajx.re.2
            @Override // com.byazt.lsm.st.InterfaceC0210st
            public void st(mi miVar) {
                re.this.st(j, ixVar, ixVar2, 4, miVar, stVar);
            }

            @Override // com.byazt.lsm.st.InterfaceC0210st
            public void st(com.byazt.rc.st stVar2) {
                re.this.st(j, 4, stVar2, ixVar, stVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j, com.byazt.wf.ix ixVar, com.byazt.np.ix ixVar2, int i, mi miVar, k.st stVar) {
        int i2;
        ix ixVar3;
        int i3;
        m re;
        com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding网络请求响返回.............");
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (ixVar2 != null && miVar != null && !z.st(miVar.k())) {
            List<dm> k = miVar.k();
            ixVar3 = new ix();
            ixVar3.sl = miVar.st();
            ixVar3.t = miVar.ix();
            ixVar3.ax = miVar.l();
            ixVar3.v = miVar.mi();
            ixVar3.lg = k.size();
            ixVar3.st = miVar.lg();
            ixVar3.m = ixVar2.dm();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("winners : {");
            for (dm dmVar : k) {
                if (dmVar != null && (re = ixVar2.re(dmVar.mi())) != null) {
                    m eb = re.eb();
                    sb.append(" [ AdnName:" + eb.ek() + ",slotId:" + eb.f() + ",loadSort:" + eb.x() + ",showSort:" + eb.c() + "] ");
                    eb.st(dmVar);
                    arrayList.add(eb);
                }
            }
            sb.append(f.d);
            if (z.st(arrayList)) {
                i2 = z.st(miVar.lg()) ? i : 2;
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding网络请求响应失败......：数据有返回，但没有返回winner数据......");
            } else {
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding网络请求响应成功......：" + sb.toString());
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.addAll(arrayList);
                List<m> st = st(miVar.lg(), ixVar2, ixVar3);
                if (st != null && st.size() > 0) {
                    com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding网络请求响应成功......waterfall+server bidding物料......");
                    copyOnWriteArrayList.addAll(st);
                    i3 = 1;
                } else {
                    com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding网络请求响应成功......server bidding物料......");
                    i3 = 3;
                }
                ixVar3.ix = copyOnWriteArrayList;
                i2 = i3;
            }
        } else {
            i2 = (miVar == null || z.st(miVar.lg())) ? i : 2;
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding网络请求响应失败......没有返回serverBiddingModel相关数据");
            ixVar3 = null;
        }
        if (miVar != null) {
            String re2 = miVar.re();
            if (!TextUtils.isEmpty(re2)) {
                if (ixVar3 == null) {
                    ixVar3 = new ix();
                }
                ixVar3.k = re2;
            }
            if (miVar.dm()) {
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding发现config过期了，需要重新拉取配置......：");
                if (ixVar3 == null) {
                    ixVar3 = new ix();
                }
                ixVar3.l = true;
            }
            if (!z.st(miVar.eb())) {
                if (ixVar3 == null) {
                    ixVar3 = new ix();
                }
                ixVar3.eb = miVar.eb();
            }
        }
        if (ixVar3 == null) {
            ixVar3 = new ix();
        }
        ixVar3.re = i2;
        ixVar3.mi = currentTimeMillis;
        if (stVar != null) {
            stVar.st(ixVar3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j, int i, com.byazt.rc.st stVar, com.byazt.wf.ix ixVar, k.st stVar2) {
        int i2 = (stVar == null || stVar.st != -1) ? 5 : 4;
        com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar.q()) + "server bidding网络请求响应失败......onFail  result:" + i2);
        ix ixVar2 = new ix();
        ixVar2.re = i2;
        ixVar2.mi = System.currentTimeMillis() - j;
        ixVar2.dm = stVar;
        if (stVar2 != null) {
            stVar2.st(ixVar2);
        }
    }

    private List<m> st(List<m> list, com.byazt.np.ix ixVar, ix ixVar2) {
        List<m> oj;
        if (list == null || list.size() == 0 || ixVar == null) {
            return null;
        }
        boolean booleanValue = ixVar.mi().get("serverBidding_timeout") instanceof Boolean ? ((Boolean) ixVar.mi().get("serverBidding_timeout")).booleanValue() : false;
        if (ixVar.dm() == 4 && !booleanValue) {
            com.byazt.np.ix st = com.byazt.jyd.k.st().st(ixVar.ut(), ixVar.by(), 102);
            if (st == null) {
                return null;
            }
            oj = com.byazt.az.l.st(st, st.ut(), ixVar2 == null ? 0.0d : ixVar2.sl, ixVar2 != null ? ixVar2.ax : 0.0d);
            ixVar.mi().putAll(st.mi());
        } else {
            oj = ixVar.oj();
        }
        if (oj != null && oj.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (m mVar : oj) {
                Iterator<m> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        m next = it.next();
                        if (mVar != null && next != null && mVar.q() == 0 && !TextUtils.isEmpty(mVar.f()) && mVar.f().equals(next.f())) {
                            arrayList.add(mVar);
                            break;
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
