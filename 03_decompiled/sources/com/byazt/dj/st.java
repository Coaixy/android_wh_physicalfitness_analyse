package com.byazt.dj;

import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.byazt.cy.ix;
import com.byazt.esl.l;
import com.byazt.hxk.mi;
import com.byazt.wf.ix;
import com.byazt.ys.wy;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile st ix;
    public final Map<Integer, CopyOnWriteArrayList<mi>> st = new ConcurrentHashMap();
    public final Comparator<mi> l = new Comparator<mi>() { // from class: com.byazt.dj.st.1
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(mi miVar, mi miVar2) {
            l lVar;
            if (miVar != null && miVar2 != null && (lVar = miVar.st) != null && miVar2.st != null) {
                if (lVar.w() > miVar2.st.w()) {
                    return -1;
                }
                if (miVar.st.w() < miVar2.st.w()) {
                    return 1;
                }
                if (miVar.st.w() == miVar2.st.w() && miVar.st.tf() == 1) {
                    return -1;
                }
            }
            return 0;
        }
    };

    private st() {
    }

    private static boolean ix(List<l> list, l lVar) {
        for (l lVar2 : list) {
            if (lVar != null && lVar2 == lVar) {
                return true;
            }
        }
        return false;
    }

    public static st st() {
        if (ix == null) {
            synchronized (com.byazt.jkx.st.class) {
                try {
                    if (ix == null) {
                        ix = new st();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public synchronized void st(ix ixVar, List<l> list) {
        try {
            if (com.byazt.cm.ix.ix().re()) {
                if (ixVar == null) {
                    return;
                }
                if (ixVar.ja()) {
                    return;
                }
                StringBuilder sb = new StringBuilder("广告位：");
                sb.append(ixVar.q());
                sb.append("  type:");
                sb.append(ixVar.f());
                sb.append(" show后把二价广告放入公共缓存池 数量：");
                sb.append(list == null ? "没有二价" : Integer.valueOf(list.size()));
                com.byazt.orw.ix.k("TTMediationSDK", sb.toString());
                if (list != null && !list.isEmpty()) {
                    CopyOnWriteArrayList<mi> copyOnWriteArrayList = this.st.get(Integer.valueOf(ixVar.f()));
                    if (copyOnWriteArrayList == null) {
                        copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    }
                    for (l lVar : list) {
                        com.byazt.orw.ix.k("TTMediationSDK", "广告位：" + ixVar.q() + "  代码位：" + lVar.oy() + "   adnName:" + lVar.ds() + "  loadSort:" + lVar.eg() + "  showSort:" + lVar.qk() + "  ecpm:" + lVar.w());
                        if (!st(copyOnWriteArrayList, lVar)) {
                            copyOnWriteArrayList.add(new mi(lVar, 0L, ixVar));
                        }
                    }
                    Iterator<mi> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        mi next = it.next();
                        if (!next.eb()) {
                            copyOnWriteArrayList.remove(next);
                        }
                    }
                    wy.st(copyOnWriteArrayList, this.l);
                    while (3 < copyOnWriteArrayList.size()) {
                        copyOnWriteArrayList.remove(3);
                    }
                    com.byazt.orw.ix.k("TTMediationSDK", "广告位：" + ixVar.q() + "  type:" + ixVar.f() + "  公共缓存池二价广告的数量：" + copyOnWriteArrayList.size());
                    this.st.put(Integer.valueOf(ixVar.f()), copyOnWriteArrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized List<mi> st(ix ixVar) {
        if (ixVar == null) {
            return null;
        }
        try {
            CopyOnWriteArrayList<mi> copyOnWriteArrayList = this.st.get(Integer.valueOf(ixVar.f()));
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                int p = ixVar.f() == 5 ? ixVar.p() : 1;
                ArrayList arrayList = new ArrayList();
                for (mi miVar : copyOnWriteArrayList) {
                    if (arrayList.size() >= p) {
                        break;
                    }
                    if (miVar.mi() && miVar.st != null) {
                        com.byazt.orw.ix.ix("TTMediationSDK", "--==-- 公共缓存池，广告：" + miVar.ix() + "  adnName:" + miVar.st.ds() + " showSort:" + miVar.st.qk() + " 暂不可用， 已经被使用中...");
                    }
                    if (st(ixVar, miVar.k()) && miVar.eb() && !miVar.mi()) {
                        arrayList.add(miVar);
                        copyOnWriteArrayList.remove(miVar);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((mi) it.next()).ix(true);
                }
                return arrayList;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static List<l> st(ix ixVar, List<l> list, List<l> list2) {
        if (!com.byazt.cm.ix.ix().re() || ixVar == null || list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return null;
        }
        int p = ixVar.f() == 5 ? ixVar.p() : 1;
        ArrayList arrayList = new ArrayList();
        for (l lVar : list2) {
            if (!ix(list, lVar)) {
                if (arrayList.size() >= p) {
                    break;
                }
                if (!lVar.hp() && !lVar.co() && (!lVar.nb() || lVar.w() > 0.0d)) {
                    arrayList.add(lVar);
                }
            }
        }
        return arrayList;
    }

    private boolean st(List<mi> list, l lVar) {
        for (mi miVar : list) {
            if (miVar != null && lVar != null && miVar.st == lVar) {
                return true;
            }
        }
        return false;
    }

    private boolean st(ix ixVar, ix ixVar2) {
        if (ixVar == null || ixVar2 == null || ixVar.f() != ixVar2.f()) {
            return false;
        }
        if ((ixVar.f() == 7 || ixVar.f() == 10) && ixVar.z() == ixVar2.z()) {
            return true;
        }
        return (ixVar.f() == 1 || ixVar.f() == 5) && ixVar.jf() == ixVar2.jf() && ixVar.i() == ixVar2.i();
    }

    public static void st(ix ixVar, String str) {
        if (TextUtils.isEmpty(str) || ixVar == null) {
            return;
        }
        if (TextUtils.isEmpty(ixVar.m())) {
            ixVar.l(ixVar.q());
        }
        if (str.equals(ixVar.q())) {
            return;
        }
        ix.st stVar = new ix.st(new com.byazt.cy.ix(ixVar.vr()));
        stVar.k(str);
        ixVar.st(com.byazt.nk.st.st(stVar.st()));
    }
}
