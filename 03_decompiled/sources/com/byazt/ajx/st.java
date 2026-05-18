package com.byazt.ajx;

import android.text.TextUtils;
import com.byazt.np.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 799, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static Map<String, C0105st> st = new ConcurrentHashMap();

    @com.byazt.od.st(st = {0, 1, 799, 230})
    /* renamed from: com.byazt.ajx.st$st, reason: collision with other inner class name */
    public static class C0105st {
        public String ix;
        public Map<String, String> k;
        public double l;
        public String st;

        public C0105st(String str, String str2, double d, Map<String, String> map) {
            this.st = str2;
            this.l = d;
            this.k = map;
            this.ix = str;
        }
    }

    public static void st(com.byazt.wf.ix ixVar, m mVar, Map<String, Object> map) {
        C0105st c0105st;
        if (ixVar == null || mVar == null || map == null || !mVar.wy() || !"baidu".equals(mVar.ek()) || (c0105st = st.get(ixVar.q())) == null) {
            return;
        }
        map.put(MediationConstant.BIDDING_WIN_ADN, c0105st.st);
        map.put(MediationConstant.BIDDING_WIN_PRICE, Double.valueOf(c0105st.l));
        boolean d = com.byazt.cm.ix.ix().d();
        map.put(MediationConstant.BIDDING_IS_OPEN_ECPM, Boolean.valueOf(d));
        if (d) {
            map.put(MediationConstant.BIDDING_REQUEST_ID_MAP, c0105st.k);
            map.put(MediationConstant.BIDDING_WIN_ADN_ID, c0105st.ix);
        }
    }

    public static void st(com.byazt.wf.ix ixVar, com.byazt.np.ix ixVar2, List<com.byazt.esl.l> list, List<com.byazt.esl.l> list2) {
        HashMap hashMap;
        com.byazt.esl.l lVar;
        if (ixVar == null || ixVar2 == null || list == null || list.size() == 0 || !ixVar.mp() || !st(ixVar2)) {
            return;
        }
        Iterator<com.byazt.esl.l> it = list.iterator();
        while (true) {
            hashMap = null;
            if (!it.hasNext()) {
                lVar = null;
                break;
            }
            lVar = it.next();
            if (lVar != null && "baidu".equals(lVar.px())) {
                break;
            }
        }
        if (lVar == null) {
            lVar = list.get(0);
        }
        if (lVar != null) {
            if (com.byazt.cm.ix.ix().d() && (list2 != null || list2.size() != 0)) {
                hashMap = new HashMap();
                for (com.byazt.esl.l lVar2 : list2) {
                    hashMap.put(lVar2.oy(), lVar2.fq());
                }
            }
            st.put(ixVar2.ut(), new C0105st(lVar.oy(), lVar.px(), lVar.w(), hashMap));
        }
    }

    private static boolean st(com.byazt.np.ix ixVar) {
        if (ixVar == null) {
            return false;
        }
        for (m mVar : ixVar.oj()) {
            if (TextUtils.equals(mVar.ek(), "baidu") && mVar.wy()) {
                return true;
            }
        }
        return false;
    }
}
