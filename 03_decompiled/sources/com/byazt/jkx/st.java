package com.byazt.jkx;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.ag.ix;
import com.byazt.esl.l;
import com.byazt.hd.ax;
import com.byazt.hxk.mi;
import com.byazt.mjm.v;
import com.byazt.np.lg;
import com.byazt.np.m;
import com.byazt.orw.eb;
import com.byazt.vmi.re;
import com.byazt.ys.qj;
import com.byazt.ys.wy;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;

@com.byazt.od.st(st = {0, 1, 2108, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.cwz.st {
    public static volatile st dm;
    public final String[] st = {MediationConstant.ADN_UNITY, MediationConstant.ADN_KS};
    public final Map<String, Integer> ix = new HashMap();
    public final Map<String, Integer> l = new HashMap();
    public final Map<String, CopyOnWriteArrayList<mi>> k = new ConcurrentHashMap();
    public final Map<String, m> eb = new HashMap();
    public final Map<String, String> re = new HashMap();
    public final Map<String, Integer> mi = new HashMap();
    public final Comparator<mi> lg = new Comparator<mi>() { // from class: com.byazt.jkx.st.4
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(mi miVar, mi miVar2) {
            l lVar;
            if (miVar == null || miVar2 == null || (lVar = miVar.st) == null || miVar2.st == null) {
                return 0;
            }
            return ((int) lVar.nh()) - ((int) miVar2.st.nh());
        }
    };

    @com.byazt.od.st(st = {0, 1, 2108, 230})
    /* renamed from: com.byazt.jkx.st$st, reason: collision with other inner class name */
    public class C0196st implements ix {
        public com.byazt.rq.ix eb;
        public m k;
        public final com.byazt.wf.ix l;
        public long mi = System.currentTimeMillis();
        public lg re;
        public int st;

        public C0196st(com.byazt.wf.ix ixVar, m mVar, com.byazt.rq.ix ixVar2, lg lgVar, int i) {
            this.l = ixVar;
            this.k = mVar;
            this.eb = ixVar2;
            this.st = i;
            this.re = lgVar;
        }

        @Override // com.byazt.ag.ix
        public void st(l lVar, String str) {
        }

        @Override // com.byazt.ag.ix
        public void st(List<l> list) {
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (l lVar : list) {
                if (lVar != null) {
                    m mVar = this.k;
                    com.byazt.fcy.l.st(lVar, this.l, this.eb, this.re, mVar != null ? st.this.st(mVar.f()) : "");
                    lVar.st(SystemClock.elapsedRealtime());
                    arrayList.add(new mi(lVar, 0L, this.l));
                }
            }
            if (arrayList.size() > 0) {
                l lVar2 = ((mi) arrayList.get(0)).st;
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求广告load成功 --- " + lVar2.px() + ", adType: " + com.byazt.esl.st.st(lVar2.h(), lVar2.tp()) + ", adnSlotId: " + lVar2.oy() + ", ad个数: " + arrayList.size());
                st.this.st(lVar2.oy(), (List<mi>) arrayList, false);
            }
            re.st(list.get(0), 20000, "load success", System.currentTimeMillis() - this.mi, this.l, this.st, list.size(), 0, (String) null, -1L, -1L);
        }

        @Override // com.byazt.ag.ix
        public void st(com.byazt.rc.st stVar) {
            if (stVar != null && this.k != null) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求广告load失败 --- " + this.k.iy() + ", " + this.k.f() + ", " + com.byazt.esl.st.st(this.k.t(), this.k.re()) + ", errCode: " + stVar.l + ",msg=" + stVar.k);
                stVar.st("is_dex_adapter", Integer.valueOf(this.eb.j() ? 1 : 0));
            }
            re.st(stVar, this.l, this.k, this.st, 4, 1, st.st().st(this.k.f()), System.currentTimeMillis() - this.mi, (String) null, (String) null, (String) null, 0L);
        }

        @Override // com.byazt.ag.ix
        public void st(List<l> list, com.byazt.rc.st stVar) {
            if (list == null || list.size() <= 0) {
                return;
            }
            for (l lVar : list) {
                m mVar = this.k;
                com.byazt.fcy.l.st(lVar, this.l, this.eb, this.re, mVar != null ? st.this.st(mVar.f()) : "");
                lVar.lg(true);
            }
            l lVar2 = list.get(0);
            if (lVar2 != null) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求广告cache成功 --- " + lVar2.px() + ", adType: " + com.byazt.esl.st.st(lVar2.h(), lVar2.tp()) + ", adnSlotId: " + lVar2.oy() + ", ad个数: " + list.size());
            }
            re.st(this.l, lVar2, this.k);
        }
    }

    private st() {
    }

    public int eb(String str, String str2, int i) {
        if (i == 2) {
            return 0;
        }
        Integer num = this.ix.get(str + BundleUtil.UNDERLINE_TAG + str2);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public void ix() {
        eb.st(new Runnable() { // from class: com.byazt.jkx.st.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                int i2;
                String str;
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用lowMemory，start clean");
                int i3 = 0;
                int i4 = 0;
                for (Map.Entry entry : st.this.k.entrySet()) {
                    List<mi> list = (List) entry.getValue();
                    if (list != null && list.size() > 0) {
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理前, 缓存总数: " + list.size());
                        int i5 = 1;
                        int i6 = 0;
                        for (mi miVar : list) {
                            if (miVar != null && miVar.st != null) {
                                if (miVar.k() != null) {
                                    str = miVar.k().q();
                                    i2 = miVar.k().p();
                                } else {
                                    i2 = i5;
                                    str = "";
                                }
                                if (miVar.st.ja() || !miVar.st.vr(str)) {
                                    list.remove(miVar);
                                    i6++;
                                }
                                i5 = i2;
                            }
                        }
                        if (list.size() > i5) {
                            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理无效广告后仍需清理，缓存总数: " + list.size() + "，adCount: " + i5 + ", invalidCnt: " + i6);
                            i = 0;
                            for (mi miVar2 : list) {
                                if (list.size() <= i5) {
                                    break;
                                }
                                list.remove(miVar2);
                                i++;
                            }
                        } else {
                            i = 0;
                        }
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理后，缓存总数: " + list.size() + ", adCount: " + i5 + ", invalidCnt: " + i6 + ", foceCleanCnt：" + i);
                        i3 += i6;
                        i4 += i;
                    }
                    qj.st(i3, i4);
                }
            }
        });
    }

    public boolean k(String str, String str2, int i) {
        if (i == 2) {
            return false;
        }
        Integer num = this.ix.get(str + BundleUtil.UNDERLINE_TAG + str2);
        return num != null && (num.intValue() == 1 || num.intValue() == 2);
    }

    public void l(String str, String str2, int i) {
        this.ix.put(str + BundleUtil.UNDERLINE_TAG + str2, Integer.valueOf(i));
    }

    public void re(String str, String str2, int i) {
        this.l.put(str + BundleUtil.UNDERLINE_TAG + str2, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, List<mi>> ix(List<l> list, String str, com.byazt.wf.ix ixVar, int i, l lVar) {
        HashMap hashMap = new HashMap();
        for (l lVar2 : list) {
            if (lVar2 != null && lVar2 != lVar) {
                lVar2.st(false);
            }
            if (lVar2 != null && lVar2 != lVar && eb(str, lVar2.oy(), i) == 2 && lVar2.vr(str) && !lVar2.ja()) {
                List list2 = (List) hashMap.get(lVar2.oy());
                if (list2 == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new mi(lVar2, 0L, ixVar));
                    hashMap.put(lVar2.oy(), arrayList);
                } else {
                    list2.add(new mi(lVar2, 0L, ixVar));
                }
            }
        }
        return hashMap;
    }

    public boolean l(String str, String str2) {
        Integer num = this.l.get(str + BundleUtil.UNDERLINE_TAG + str2);
        return num != null && num.intValue() == 1;
    }

    public m eb(String str, String str2) {
        return this.eb.get(str + BundleUtil.UNDERLINE_TAG + str2);
    }

    public void k(String str, String str2) {
        this.re.put(str, str2);
    }

    public static st st() {
        if (dm == null) {
            synchronized (st.class) {
                try {
                    if (dm == null) {
                        dm = new st();
                    }
                } finally {
                }
            }
        }
        return dm;
    }

    public void l() {
        this.k.clear();
    }

    public void st(String str, String str2, m mVar, int i) {
        if (mVar != null) {
            this.eb.put(str + BundleUtil.UNDERLINE_TAG + str2, mVar);
        }
        this.mi.put(str2, Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int ix(String str, com.byazt.wf.ix ixVar, boolean z) {
        boolean z2;
        int i;
        CopyOnWriteArrayList<mi> copyOnWriteArrayList = this.k.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            String q = ixVar != null ? ixVar.q() : "";
            ArrayList arrayList = new ArrayList();
            mi miVar = null;
            Object[] objArr = false;
            for (mi miVar2 : copyOnWriteArrayList) {
                Integer re = miVar2.st.re();
                int intValue = re != null ? re.intValue() : 0;
                if (intValue == 4) {
                    z2 = st(q, miVar2.st);
                } else {
                    z2 = intValue != 2;
                }
                if (!z2) {
                    if (com.byazt.cwz.st.st(miVar2.k(), ixVar, miVar2.st)) {
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:复用成功：--------" + miVar2.st.px() + ", adSlotId: " + str);
                        objArr = true;
                    } else {
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:AdSlot不符合 -------: " + miVar2.st.px() + ", adSlotId: " + str);
                        i = 6;
                    }
                } else {
                    copyOnWriteArrayList.remove(miVar2);
                    com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:广告过期了 -------: " + miVar2.st.px() + ", adSlotId: " + str);
                    i = 5;
                }
                if (miVar == null) {
                    miVar = miVar2;
                }
                com.byazt.hxk.st stVar = new com.byazt.hxk.st();
                stVar.k(miVar2.st.eg());
                stVar.eb(miVar2.st.qk());
                stVar.ix(miVar2.st.oy());
                stVar.ix(i);
                stVar.st(miVar2.st.ja() ? 1 : 0);
                arrayList.add(stVar);
            }
            if (objArr == true) {
                return 3;
            }
            if (z && miVar != null) {
                re.st(ixVar, miVar.st, st(arrayList));
            }
            return 2;
        }
        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:当前没有广告缓存 -------adnSlotId: " + str);
        return 1;
    }

    public String st(String str) {
        return this.re.get(str);
    }

    public void st(final String str, final com.byazt.wf.ix ixVar, final Map<String, Object> map, final boolean z, final v vVar, final lg lgVar, final Context context) {
        eb.st(new Runnable() { // from class: com.byazt.jkx.st.2
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                String str3;
                mi miVar;
                List<mi> list = (List) st.this.k.get(str);
                ArrayList arrayList = new ArrayList();
                if (list != null && list.size() > 0) {
                    for (mi miVar2 : list) {
                        if (miVar2 != null && miVar2.st.ja()) {
                            list.remove(miVar2);
                            arrayList.add(miVar2);
                        }
                    }
                }
                boolean z2 = false;
                if (com.byazt.orw.ix.ix()) {
                    if (arrayList.size() <= 0 || (miVar = (mi) arrayList.get(0)) == null) {
                        str2 = "";
                        str3 = str2;
                    } else {
                        str3 = com.byazt.esl.st.st(miVar.st.h(), miVar.st.tp());
                        str2 = miVar.st.px();
                    }
                    StringBuilder sb = new StringBuilder("--==-- 广告复用:show时缓存移除 -----：");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str3);
                    sb.append(", ");
                    sb.append(str);
                    sb.append(arrayList.size() > 0 ? ", size: " + arrayList.size() : "移除广告数为0");
                    com.byazt.orw.ix.st("TTMediationSDK", sb.toString());
                }
                com.byazt.wf.ix ixVar2 = ixVar;
                String q = ixVar2 != null ? ixVar2.q() : "";
                com.byazt.wf.ix ixVar3 = ixVar;
                int f = ixVar3 != null ? ixVar3.f() : 0;
                com.byazt.wf.ix ixVar4 = ixVar;
                boolean z3 = ixVar4 == null || ixVar4.f() == 1;
                if (!com.byazt.cm.ix.ix().st(q, str, f) && z) {
                    z2 = true;
                }
                if (!ixVar.ja() && z2 && !z3 && st.this.l(q, str)) {
                    st.this.st(str, ixVar, (Map<String, Object>) map, context, vVar, lgVar);
                    return;
                }
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求取消，因为：已发起waterfall预加载，或feed多广告，或未开启adn预加载，或是banner轮播 --: " + str);
            }
        });
    }

    public void st(final List<l> list, final String str, final com.byazt.wf.ix ixVar, final int i, final l lVar) {
        if (list == null || list.isEmpty() || ixVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        eb.st(new Runnable() { // from class: com.byazt.jkx.st.3
            @Override // java.lang.Runnable
            public void run() {
                for (Map.Entry entry : st.this.ix(list, str, ixVar, i, lVar).entrySet()) {
                    String str2 = (String) entry.getKey();
                    List<mi> list2 = (List) entry.getValue();
                    if (!TextUtils.isEmpty(str2) && list2 != null && list2.size() > 0) {
                        st.this.st(str2, list2, true);
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用，show后放回复用池：adnSlotId:" + str2 + ", 个数：" + list2.size());
                    }
                }
            }
        });
    }

    public void st(String str, List<mi> list, boolean z) {
        if (list == null || list.size() <= 0) {
            return;
        }
        CopyOnWriteArrayList<mi> copyOnWriteArrayList = this.k.get(str);
        if (copyOnWriteArrayList != null) {
            for (mi miVar : list) {
                if (!st(copyOnWriteArrayList, miVar)) {
                    copyOnWriteArrayList.add(miVar);
                }
            }
        } else {
            this.k.put(str, new CopyOnWriteArrayList<>(list));
        }
        if (z) {
            wy.st(this.k.get(str), this.lg);
        }
    }

    private boolean st(List<mi> list, mi miVar) {
        for (mi miVar2 : list) {
            if (miVar2 != null && miVar != null && miVar2.st == miVar.st) {
                return true;
            }
        }
        return false;
    }

    public synchronized List<mi> st(String str, com.byazt.wf.ix ixVar, int i) {
        try {
            CopyOnWriteArrayList<mi> copyOnWriteArrayList = this.k.get(str);
            if (copyOnWriteArrayList == null) {
                return null;
            }
            int p = ixVar != null ? ixVar.p() : 1;
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            if (ixVar != null) {
                str2 = ixVar.q();
            }
            int eb = eb(str2, str, i);
            if (eb == 1) {
                for (int i2 = 0; arrayList.size() < p && i2 < copyOnWriteArrayList.size(); i2++) {
                    if (!copyOnWriteArrayList.get(i2).l() && com.byazt.cwz.st.st(copyOnWriteArrayList.get(i2).k(), ixVar, copyOnWriteArrayList.get(i2).st)) {
                        arrayList.add(copyOnWriteArrayList.get(i2));
                    }
                }
                for (int i3 = 0; arrayList.size() < p && i3 < copyOnWriteArrayList.size(); i3++) {
                    if (copyOnWriteArrayList.get(i3).l() && com.byazt.cwz.st.st(copyOnWriteArrayList.get(i3).k(), ixVar, copyOnWriteArrayList.get(i3).st)) {
                        arrayList.add(copyOnWriteArrayList.get(i3));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((mi) it.next()).st(true);
                }
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 复用模式1，不从复用池移除，获取缓存: " + str + ", " + arrayList.size());
            } else if (eb == 2) {
                for (mi miVar : copyOnWriteArrayList) {
                    if (arrayList.size() >= p) {
                        break;
                    }
                    if (miVar.mi() && miVar.st != null) {
                        com.byazt.orw.ix.ix("TTMediationSDK", "--==-- 复用模式2，广告：" + miVar.ix() + "  adnName:" + miVar.st.ds() + " showSort:" + miVar.st.qk() + " 暂不可用， 已经被使用中...");
                    }
                    if (com.byazt.cwz.st.st(miVar.k(), ixVar, miVar.st) && !miVar.mi()) {
                        copyOnWriteArrayList.remove(miVar);
                        arrayList.add(miVar);
                    }
                }
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 复用模式2，从复用池移除，获取缓存: " + str + ", " + arrayList.size());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((mi) it2.next()).ix(true);
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int ix(String str) {
        CopyOnWriteArrayList<mi> copyOnWriteArrayList = this.k.get(str);
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return 0;
        }
        return copyOnWriteArrayList.size();
    }

    public synchronized int st(String str, com.byazt.wf.ix ixVar, boolean z) {
        String q;
        if (ixVar != null) {
            try {
                q = ixVar.q();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            q = "";
        }
        if (ix(q, str) == 0) {
            return ix(str, ixVar, z);
        }
        CopyOnWriteArrayList<mi> copyOnWriteArrayList = this.k.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            mi miVar = null;
            ArrayList arrayList = z ? new ArrayList() : null;
            boolean z2 = false;
            for (mi miVar2 : copyOnWriteArrayList) {
                int st = st(miVar2, miVar2.k(), ixVar, "广告复用");
                if (st == -1) {
                    z2 = true;
                } else {
                    if (st != 6) {
                        copyOnWriteArrayList.remove(miVar2);
                    }
                    if (z) {
                        if (miVar == null) {
                            miVar = miVar2;
                        }
                        com.byazt.hxk.st stVar = new com.byazt.hxk.st();
                        stVar.k(miVar2.st.eg());
                        stVar.eb(miVar2.st.qk());
                        stVar.ix(miVar2.st.oy());
                        stVar.ix(st);
                        stVar.st(miVar2.st.ja() ? 1 : 0);
                        arrayList.add(stVar);
                    }
                }
            }
            if (z2) {
                return 3;
            }
            if (z && miVar != null) {
                re.st(ixVar, miVar.st, st(arrayList));
            }
            return 2;
        }
        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:当前没有广告缓存 -------adnSlotId: " + str);
        return 1;
    }

    private String st(List<com.byazt.hxk.st> list) {
        if (list.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).st());
                if (i == list.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(",");
                }
            }
            try {
                return new JSONArray(sb.toString()).toString();
            } catch (JSONException e) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用：adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return list.size() > 0 ? "json error" : HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, com.byazt.wf.ix ixVar, Map<String, Object> map, Context context, v vVar, lg lgVar) {
        String st;
        if (ixVar == null) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求取消，adSlot为空 -------: " + str);
            return;
        }
        if (context == null) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求取消，context为null -------: " + str);
            return;
        }
        m eb = eb(ixVar.q(), str);
        if (eb != null) {
            try {
                st = com.byazt.oo.l.st(eb.mi(), com.byazt.oo.l.st(eb.ek()), com.byazt.esl.st.st(eb.t(), eb.re()));
            } catch (Throwable th) {
                ax.st(th);
            }
            if (TextUtils.isEmpty(st) && com.byazt.oo.l.ix(st) && eb != null) {
                for (String str2 : this.st) {
                    if (TextUtils.equals(str2, eb.ek())) {
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求取消，" + str2 + "为单例模式 -------: " + str);
                        return;
                    }
                }
                int intValue = this.mi.get(str) != null ? this.mi.get(str).intValue() : -1;
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求开始 -------: " + str);
                com.byazt.rq.ix st2 = com.byazt.rq.ix.st(eb, (com.byazt.xa.st) null);
                st2.l(4);
                st2.ix(1);
                com.byazt.ag.st st3 = com.byazt.fcy.l.st(st2, ixVar, new C0196st(ixVar, eb, st2, lgVar, intValue));
                if (st3 != null) {
                    if (!com.byazt.pk.v.st().l(ixVar.q(), eb.f())) {
                        com.byazt.orw.ix.st("TMe", "adn 代码位预请求触发次数拦截............");
                        Pair<String, String> st4 = com.byazt.pk.v.st().st(ixVar.q(), eb.f());
                        if (st4 != null) {
                            com.byazt.irm.ix ixVar2 = new com.byazt.irm.ix(41041, com.byazt.rc.st.st(41041), (String) st4.second, (String) st4.first);
                            re.st(eb, ixVar, st().st(eb.f()), true, 2, intValue, 4, 1, (com.byazt.rc.st) ixVar2, -1L, false, false);
                            re.st(ixVar2, ixVar, eb, intValue, 4, 1, st().st(eb.f()), 0L, (String) null, (String) null, (String) null, 0L);
                            return;
                        }
                        return;
                    }
                    re.st(eb, ixVar, st().st(eb.f()), st2.eb(), 3, st2.l(), 4, 1, (com.byazt.rc.st) null, st2.k(), false, false);
                    st3.st(context, st2, ixVar, com.byazt.fcy.l.st(st2, ixVar, map));
                    com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求已发完 -------: " + str);
                    return;
                }
                re.st(eb, ixVar, 4, 1);
                return;
            }
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求取消，className或wfcBean为空, className: " + st + ", wfcBean: " + eb + ", adnSlotId: " + str);
        }
        st = null;
        if (TextUtils.isEmpty(st)) {
        }
        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告复用:show时预请求取消，className或wfcBean为空, className: " + st + ", wfcBean: " + eb + ", adnSlotId: " + str);
    }
}
