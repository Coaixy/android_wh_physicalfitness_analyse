package com.byazt.eh;

import com.byazt.esl.l;
import com.byazt.hxk.mi;
import com.byazt.np.ix;
import com.byazt.np.m;
import com.byazt.orw.k;
import com.byazt.vmi.re;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1309, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static boolean ix(ix ixVar) {
        if (ixVar == null) {
            return false;
        }
        int by = ixVar.by();
        Map<String, Integer> px = com.byazt.cm.ix.ix().px();
        if (px == null) {
            return false;
        }
        Integer num = px.get(String.valueOf(by));
        if (num != null) {
            return num.intValue() == 1;
        }
        Integer num2 = px.get("-1");
        return num2 != null && num2.intValue() == 1;
    }

    public static boolean st(ix ixVar) {
        if (ixVar == null) {
            return false;
        }
        int by = ixVar.by();
        Map<String, Integer> sp = com.byazt.cm.ix.ix().sp();
        if (sp == null) {
            return false;
        }
        Integer num = sp.get(String.valueOf(by));
        if (num != null) {
            return num.intValue() == 1;
        }
        Integer num2 = sp.get("-1");
        return num2 != null && num2.intValue() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean st(com.byazt.qjd.ix r10, java.util.List<java.lang.Integer> r11, java.util.Map<java.lang.Integer, java.util.List<com.byazt.np.m>> r12) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.eh.st.st(com.byazt.qjd.ix, java.util.List, java.util.Map):boolean");
    }

    public static void st(com.byazt.qjd.ix ixVar, m mVar, int i) {
        if (ixVar == null || ixVar.q() == null || mVar == null) {
            return;
        }
        com.byazt.wf.ix q = ixVar.q();
        String q2 = q.q();
        com.byazt.orw.ix.ix("TTMediationSDK", k.st(q2) + "----------总超时后尝试从复用池中查找广告：id:" + mVar.f() + "   loadSort:" + mVar.x() + "  showSort:" + mVar.c() + "   adnName:" + mVar.ek());
        String f = mVar.f();
        if (mVar.g() && com.byazt.jkx.st.st().k(q2, f, q.eb()) && com.byazt.jkx.st.st().st(f, q, true) == 3) {
            com.byazt.orw.ix.ix("TTMediationSDK", k.st(q2) + "----------可复用：id:" + mVar.f() + "   loadSort:" + mVar.x() + "  showSort:" + mVar.c() + "   adnName:" + mVar.ek());
            com.byazt.jkx.st.st().st(q2, f, mVar, i);
            List<mi> st = com.byazt.jkx.st.st().st(f, q, q.eb());
            if (st == null || st.size() <= 0) {
                return;
            }
            int dm = st.get(0).st.dm(q.st());
            re.st(mVar, q, com.byazt.jkx.st.st().st(f), !ixVar.p(), 4, i, 3, dm, (com.byazt.rc.st) null, -1L, ixVar.ix(), true);
            ArrayList arrayList = new ArrayList();
            for (mi miVar : st) {
                miVar.st.lg(3);
                miVar.st.m(dm);
                miVar.st.l(ixVar.ix());
                miVar.st.ix(true);
                st(q2, miVar.st, f);
                arrayList.add(miVar.st);
            }
            re.st(st.get(0).st, 0, "adn cache命中", 0L, q, i, arrayList.size(), 4, (String) null, 0L, -1L);
            com.byazt.fcy.st.st(ixVar, arrayList, true);
            l lVar = arrayList.get(0);
            if (lVar.dv()) {
                ixVar.st(arrayList);
                for (l lVar2 : arrayList) {
                    com.byazt.orw.ix.st("TTMediationSDK", k.st(q2) + "复用池回溯成功...........回溯到了P层广告_当前P层广告缓存池数量：" + ixVar.mi().size() + ",slotId：" + lVar2.oy() + ",广告类型：" + lVar2.px() + ",loadSort=" + lVar2.eg() + ",showSort=" + lVar2.qk() + ",CPM=" + lVar2.w());
                }
                return;
            }
            if (lVar.nb()) {
                ixVar.st(arrayList);
                for (l lVar3 : arrayList) {
                    com.byazt.orw.ix.st("TTMediationSDK", k.st(q2) + "复用池回溯成功...........回溯到了普通层广告_当前普通广告缓存池数量：" + ixVar.dm().size() + ",slotId：" + lVar3.oy() + ",广告类型：" + lVar3.px() + ",loadSort=" + lVar3.eg() + ",showSort=" + lVar3.qk() + ",CPM=" + lVar3.w());
                }
            }
        }
    }

    private static void st(String str, l lVar, String str2) {
        m eb = com.byazt.jkx.st.st().eb(str, str2);
        if (lVar == null || eb == null) {
            return;
        }
        lVar.iy(eb.x());
        lVar.e(eb.c());
        lVar.ek(eb.ax());
        lVar.ek(eb.q());
        lVar.st(eb.p());
        lVar.eb(eb.re());
    }
}
