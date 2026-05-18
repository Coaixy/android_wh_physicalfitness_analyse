package com.byazt.cft;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.api.SplashAd;
import com.byazt.ys.ax;
import com.byazt.ys.iy;
import com.byazt.ys.jf;
import com.byazt.ys.q;
import com.byazt.ys.x;
import com.byazt.ys.z;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 37, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ix implements com.byazt.xvd.st {
    public com.byazt.pll.ix ax;
    public SoftReference<Context> dm;
    public String eb;
    public com.byazt.esl.l k;
    public com.byazt.qjd.ix l;
    public com.byazt.per.re lg;
    public com.byazt.np.ix mi;
    public com.byazt.wf.ix re;
    public com.byazt.bru.ix t;
    public boolean m = false;
    public int v = 0;
    public volatile boolean sl = false;
    public final Comparator<com.byazt.np.m> st = new Comparator<com.byazt.np.m>() { // from class: com.byazt.cft.ix.1
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(com.byazt.np.m mVar, com.byazt.np.m mVar2) {
            int x;
            int x2;
            if (mVar.x() == mVar2.x()) {
                x = mVar.c();
                x2 = mVar2.c();
            } else {
                x = mVar.x();
                x2 = mVar2.x();
            }
            return x - x2;
        }
    };
    public final Comparator<com.byazt.np.m> ek = new Comparator<com.byazt.np.m>() { // from class: com.byazt.cft.ix.2
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(com.byazt.np.m mVar, com.byazt.np.m mVar2) {
            if (mVar.p() > mVar2.p()) {
                return -1;
            }
            return mVar.p() < mVar2.p() ? 1 : 0;
        }
    };

    public ix(Context context) {
        this.dm = new SoftReference<>(context);
    }

    @DungeonFlag
    private void k(com.byazt.esl.l lVar) {
        HashMap hashMap;
        if (lVar == null || this.re == null) {
            return;
        }
        if (TextUtils.equals(lVar.ds(), "xiaomi")) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("ecpm", Long.valueOf((long) lVar.w()));
            lVar.ix(hashMap2);
            return;
        }
        if (this.re.mp()) {
            if (lVar.hu() || lVar.wd() || lVar.co()) {
                if (TextUtils.equals(lVar.ds(), "baidu")) {
                    hashMap = new HashMap();
                    if (com.byazt.cm.ix.ix().o()) {
                        com.byazt.esl.l l = l(lVar);
                        hashMap.put("ecpm", Integer.valueOf(l != null ? (int) l.w() : 0));
                        hashMap.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                        hashMap.put("ad_t", 7);
                        hashMap.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        hashMap.put("bid_t", 3);
                    } else if (com.byazt.cm.ix.ix().aa()) {
                        com.byazt.esl.l l2 = l(lVar);
                        int w = l2 != null ? (int) l2.w() : 0;
                        int w2 = (int) lVar.w();
                        int nextInt = new SecureRandom().nextInt(21) + 10;
                        com.byazt.orw.ix.ix("TTMediationSDK", "-------baidu_bid_win firstAdEcpm = " + w2 + " secondAdEcpm =" + w + " randomNumber = " + nextInt);
                        hashMap.put("ecpm", Integer.valueOf(Math.max(w2 - nextInt, w)));
                        hashMap.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                        hashMap.put("ad_t", 7);
                        hashMap.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        hashMap.put("bid_t", 4);
                    } else {
                        hashMap.put("ecpm", 0);
                        hashMap.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                        hashMap.put("ad_t", 7);
                        hashMap.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        hashMap.put("bid_t", 4);
                    }
                } else if (TextUtils.equals(lVar.ds(), MediationConstant.ADN_KS)) {
                    hashMap = new HashMap();
                    if (com.byazt.cm.ix.ix().n()) {
                        com.byazt.esl.l l3 = l(lVar);
                        hashMap.put("bidEcpm", Double.valueOf(lVar.w()));
                        hashMap.put("lossBidEcpm", Double.valueOf(l3 != null ? l3.w() : 0.0d));
                    } else {
                        hashMap.put("bidEcpm", 0);
                        hashMap.put("lossBidEcpm", 0);
                    }
                } else {
                    hashMap = null;
                }
                lVar.ix(hashMap);
            }
        }
    }

    private com.byazt.esl.l l(com.byazt.esl.l lVar) {
        LinkedList<com.byazt.esl.l> linkedList = new LinkedList();
        com.byazt.qjd.ix ixVar = this.l;
        if (ixVar != null) {
            if (ixVar.m() != null && this.l.m().size() != 0) {
                linkedList.addAll(this.l.m());
            }
            if (this.l.dm() != null && this.l.dm().size() != 0) {
                linkedList.addAll(this.l.dm());
            }
            if (this.l.mi() != null && this.l.mi().size() != 0) {
                linkedList.addAll(this.l.mi());
            }
        }
        com.byazt.esl.l lVar2 = null;
        if (linkedList.size() != 0 && lVar != null) {
            double d = Double.MIN_NORMAL;
            for (com.byazt.esl.l lVar3 : linkedList) {
                if (lVar3.w() < lVar.w() && lVar3.w() > d) {
                    d = lVar3.w();
                    lVar2 = lVar3;
                }
            }
        }
        return lVar2;
    }

    public List<com.byazt.np.m> ax() {
        com.byazt.np.ix ixVar = this.mi;
        if (ixVar == null || ixVar.oj() == null || this.mi.oj().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.byazt.np.m mVar : this.mi.oj()) {
            if (mVar != null && mVar.q() == 100) {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.xvd.st
    public void dm() {
    }

    public com.byazt.rc.l e() {
        List<com.byazt.esl.l> g;
        com.byazt.wf.ix ixVar = this.re;
        if ((ixVar != null && !ixVar.ja() && !com.byazt.cm.ix.ix().qj()) || (g = this.l.g()) == null || g.size() == 0) {
            return null;
        }
        return ax.st(this.re, g.get(0), false);
    }

    public com.byazt.rc.l ek() {
        if (this.k == null || iy.st()) {
            return null;
        }
        return ax.st(this.re, this.k, true);
    }

    public Map<String, Object> f() {
        com.byazt.esl.l lVar = this.k;
        Map<String, Object> z = lVar != null ? lVar.z() : null;
        if (z == null) {
            z = l(this.eb);
        }
        com.byazt.esl.l lVar2 = this.k;
        if (lVar2 != null && lVar2.jz() != null) {
            z.putAll(this.k.jz());
        }
        if (iy.st()) {
            String st = iy.st(ax.st(this.re, this.k, true));
            if (!TextUtils.isEmpty(st)) {
                z.put("get_show_ecpm_info", st);
            }
        }
        return z;
    }

    public com.byazt.wf.ix g() {
        return this.re;
    }

    @Override // com.byazt.xvd.st
    public void ix(@NonNull com.byazt.rc.st stVar) {
    }

    public int iy() {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            return lVar.aa();
        }
        return -1;
    }

    public com.byazt.vs.mi lg() {
        com.byazt.orw.ix.ix("TTMediationSDK", "ad load start.....");
        if (com.byazt.cm.ix.ix().ut()) {
            com.byazt.vmi.re.st((com.byazt.esl.l) null, this.l.q(), q.st(), 3);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.byazt.vs.v());
        arrayList.add(new com.byazt.vs.sl());
        arrayList.add(new com.byazt.vs.eb());
        arrayList.add(new com.byazt.vs.l());
        arrayList.add(new com.byazt.vs.t());
        arrayList.add(new com.byazt.vs.re());
        arrayList.add(new com.byazt.vs.dm());
        arrayList.add(new com.byazt.vs.ix());
        arrayList.add(new com.byazt.vs.k());
        com.byazt.vs.mi miVar = new com.byazt.vs.mi(arrayList);
        miVar.st(this.l);
        return miVar;
    }

    public List<com.byazt.rc.ix> m() {
        return this.l.c();
    }

    @Override // com.byazt.xvd.st
    public void mi() {
    }

    public int q() {
        com.byazt.wf.ix ixVar = this.re;
        if (ixVar != null) {
            return ixVar.eb();
        }
        return 0;
    }

    public List<com.byazt.rc.l> sl() {
        if (!com.byazt.cm.ix.ix().qj()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.byazt.esl.l lVar : this.l.g()) {
            if (lVar != null) {
                arrayList.add(ax.st(this.re, lVar, false));
            }
        }
        return arrayList;
    }

    @Override // com.byazt.xvd.st
    public void st(@Nullable String str) {
    }

    public boolean t() {
        boolean l = x.l(com.byazt.cm.ix.getContext());
        boolean ix = x.ix(com.byazt.cm.ix.getContext());
        com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(this.eb) + "setting 下发是否为弱网执行：" + com.byazt.cm.ix.ix().t() + "，当前网络环境：2G-type=" + l + ",3G-type=" + ix);
        if (com.byazt.cm.ix.ix().t()) {
            return l || ix;
        }
        return false;
    }

    public List<com.byazt.rc.l> v() {
        if (!com.byazt.cm.ix.ix().qj()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<com.byazt.esl.l> it = this.l.m().iterator();
        while (it.hasNext()) {
            com.byazt.esl.l next = it.next();
            if (next != null) {
                arrayList.add(ax.st(this.re, next, false));
            }
        }
        return arrayList;
    }

    public static int ix(String str) {
        if (!com.byazt.pk.t.st().dm(str)) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==--: 命中展示频次");
            return 840041;
        }
        if (com.byazt.pk.t.st().l(str)) {
            return 0;
        }
        com.byazt.orw.ix.st("TTMediationSDK", "--==--: 命中展示间隔");
        return 840042;
    }

    @Override // com.byazt.xvd.st
    public void st(@Nullable List<com.byazt.esl.l> list, @Nullable com.byazt.rc.st stVar) {
    }

    public void st(com.byazt.wf.ix ixVar) {
        com.byazt.qjd.ix st = com.byazt.qjd.ix.st(this.dm, ixVar, this);
        this.l = st;
        com.byazt.wf.ix q = st.q();
        this.re = q;
        this.eb = q.q();
        this.l.z().put("allow_show_close_btn", Boolean.valueOf(ixVar.e()));
        this.mi = this.l.sl();
    }

    public HashMap<String, com.byazt.esl.l> ix(List<com.byazt.esl.l> list) {
        HashMap<String, com.byazt.esl.l> hashMap = new HashMap<>();
        if (list != null && list.size() > 0) {
            for (com.byazt.esl.l lVar : list) {
                if (lVar != null) {
                    hashMap.put(lVar.oy(), lVar);
                }
            }
        }
        return hashMap;
    }

    public void st() {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.f();
        }
        this.l.by();
        this.lg = null;
    }

    public void ix(com.byazt.esl.l lVar) {
        com.byazt.wf.ix ixVar = this.re;
        int dm = lVar.dm(ixVar != null ? ixVar.st() : null);
        lVar.lg(3);
        lVar.m(dm);
    }

    public void st(com.byazt.esl.l lVar) {
        if (com.byazt.cm.ix.ix().ut()) {
            com.byazt.vmi.re.st(lVar, this.re, q.st(), 2);
        }
    }

    private com.byazt.esl.l l(List<com.byazt.esl.l> list) {
        com.byazt.esl.l lVar = null;
        if (list != null && list.size() != 0) {
            if (list.size() == 1) {
                return list.get(0);
            }
            double d = Double.MIN_NORMAL;
            for (com.byazt.esl.l lVar2 : list) {
                if (lVar2.w() > d) {
                    d = lVar2.w();
                    lVar = lVar2;
                }
            }
        }
        return lVar;
    }

    public List<com.byazt.np.m> ix() {
        boolean z;
        List<com.byazt.np.m> arrayList = new ArrayList<>();
        com.byazt.qjd.ix ixVar = this.l;
        if (ixVar == null || this.mi == null || ixVar.re()) {
            return arrayList;
        }
        Map<Integer, List<com.byazt.np.m>> gi = this.mi.gi();
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : gi.keySet()) {
            if (num != null) {
                arrayList2.add(num);
            }
        }
        com.byazt.oo.ix.st(arrayList2);
        int i = 0;
        if (arrayList2.size() > 0) {
            int i2 = 0;
            z = false;
            while (i < arrayList2.size()) {
                Integer num2 = (Integer) arrayList2.get(i);
                if (num2 != null) {
                    int intValue = num2.intValue();
                    if (intValue == -100) {
                        i2 = 1;
                    }
                    if (intValue < -100) {
                        z = true;
                    }
                    if (gi.get(num2) != null) {
                        arrayList.addAll(gi.get(num2));
                    }
                }
                i++;
            }
            i = i2;
        } else {
            z = false;
        }
        if (i == 0 && this.mi.mp() && !z.ix(this.l.m())) {
            Iterator<com.byazt.esl.l> it = this.l.m().iterator();
            while (it.hasNext()) {
                com.byazt.esl.l next = it.next();
                if (this.mi != null && (next.hu() || next.wd())) {
                    com.byazt.np.m re = this.mi.re(next.oy());
                    if (re != null) {
                        arrayList.add(re);
                    }
                }
            }
        }
        if (!z) {
            List<com.byazt.np.m> ax = ax();
            if (!z.st(ax)) {
                arrayList.addAll(ax);
            }
        }
        Iterator<com.byazt.np.m> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                it2.remove();
            }
        }
        if (!this.mi.wy() && !this.mi.mp()) {
            Collections.sort(arrayList, this.st);
            return arrayList;
        }
        return k(arrayList);
    }

    @DungeonFlag
    public void st(List<com.byazt.esl.l> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.byazt.ajx.st.st(this.re, this.mi, list, this.l.m());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k((com.byazt.esl.l) it.next());
        }
        if (this.l.m().size() == 0) {
            return;
        }
        ArrayList<com.byazt.esl.l> arrayList2 = new ArrayList();
        arrayList2.addAll(this.l.m());
        com.byazt.esl.l l = l(list);
        for (com.byazt.esl.l lVar : arrayList2) {
            Iterator<com.byazt.esl.l> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    st(l, lVar, 1);
                    break;
                }
                com.byazt.esl.l next = it2.next();
                if (next == null || lVar == null || next != lVar) {
                }
            }
        }
    }

    public static Map<String, Object> l(String str) {
        jf jfVar = new jf();
        jfVar.put(MediationConstant.KEY_GM_PRIME_RIT, str);
        return jfVar;
    }

    @DungeonFlag
    public void st(com.byazt.esl.l lVar, com.byazt.esl.l lVar2, int i) {
        if (lVar2 == null || this.re == null || i <= 0) {
            return;
        }
        if (TextUtils.equals(lVar2.ds(), "xiaomi")) {
            HashMap hashMap = new HashMap();
            hashMap.put("ecpm", Long.valueOf(lVar != null ? (long) lVar.w() : 0L));
            hashMap.put("reason", "其他");
            hashMap.put("adn_id", 1);
            lVar2.st(hashMap);
            return;
        }
        if (this.re.mp()) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(MediationConstant.BIDDING_LOSE_REASON, com.byazt.lf.ix.st(i));
            hashMap2.put("bidding_lose_reason_NUM", Integer.valueOf(i));
            if (TextUtils.equals(lVar2.ds(), "baidu")) {
                if (com.byazt.cm.ix.ix().o()) {
                    hashMap2.put("ecpm", Integer.valueOf(lVar != null ? (int) lVar.w() : 0));
                    hashMap2.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                    hashMap2.put("ad_t", 7);
                    hashMap2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    hashMap2.put("bid_t", 3);
                    hashMap2.put("reason", 203);
                    hashMap2.put("is_s", 1);
                    hashMap2.put("is_c", 2);
                } else if (com.byazt.cm.ix.ix().aa()) {
                    hashMap2.put("ecpm", Integer.valueOf(lVar != null ? (int) lVar.w() : 0));
                    hashMap2.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                    hashMap2.put("ad_t", 7);
                    hashMap2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    hashMap2.put("bid_t", 4);
                    hashMap2.put("reason", 203);
                    hashMap2.put("is_s", 1);
                    hashMap2.put("is_c", 2);
                } else {
                    hashMap2.put("ecpm", 0);
                    hashMap2.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                    hashMap2.put("ad_t", 7);
                    hashMap2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    hashMap2.put("bid_t", 4);
                    hashMap2.put("reason", 203);
                    hashMap2.put("is_s", 1);
                    hashMap2.put("is_c", 2);
                }
            } else if (TextUtils.equals(lVar2.ds(), MediationConstant.ADN_KS)) {
                if (com.byazt.cm.ix.ix().n()) {
                    hashMap2.put("failureCode", 2);
                    hashMap2.put("bidEcpm", Double.valueOf(lVar != null ? lVar.w() : 0.0d));
                    hashMap2.put("adType", 2);
                    hashMap2.put(MediationConstant.KEY_ADN_NAME, "other");
                } else {
                    hashMap2.put("failureCode", 0);
                    hashMap2.put("bidEcpm", 0);
                    hashMap2.put("adType", 2);
                    hashMap2.put(MediationConstant.KEY_ADN_NAME, "other");
                }
            }
            lVar2.st(hashMap2);
        }
    }

    private List<com.byazt.np.m> k(List<com.byazt.np.m> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.byazt.np.m> it = list.iterator();
        while (it.hasNext()) {
            com.byazt.np.m next = it.next();
            if (next.mp()) {
                it.remove();
                arrayList2.add(next);
            } else if (next.ab() || next.y() || next.wy()) {
                it.remove();
                com.byazt.np.m mVar = new com.byazt.np.m();
                mVar.eb(next.f());
                mVar.m(next.q());
                mVar.l(next.ek());
                mVar.k(next.dm());
                mVar.st(next.mi());
                mVar.v(next.x());
                mVar.sl(next.c());
                mVar.lg(next.t());
                StringBuilder sb = new StringBuilder();
                sb.append(next.p());
                mVar.re(sb.toString());
                mVar.ix(next.ax());
                mVar.mi(next.dw());
                mVar.dm(next.gi());
                mVar.st(next.qj());
                com.byazt.esl.l st = st(mVar);
                if (st != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(st.el());
                    mVar.re(sb2.toString());
                }
                arrayList.add(mVar);
            }
        }
        list.addAll(arrayList);
        Collections.sort(list, this.ek);
        Collections.sort(arrayList2, this.st);
        list.addAll(0, arrayList2);
        return list;
    }

    private com.byazt.esl.l st(com.byazt.np.m mVar) {
        if (mVar == null) {
            return null;
        }
        String f = mVar.f();
        String l = mVar.qj() != null ? mVar.qj().l() : null;
        if (TextUtils.isEmpty(f)) {
            return null;
        }
        Iterator<com.byazt.esl.l> it = this.l.mi().iterator();
        while (it.hasNext()) {
            com.byazt.esl.l next = it.next();
            if (next != null && f.equals(next.oy())) {
                return next;
            }
        }
        Iterator<com.byazt.esl.l> it2 = this.l.dm().iterator();
        while (it2.hasNext()) {
            com.byazt.esl.l next2 = it2.next();
            if (next2 != null && f.equals(next2.oy())) {
                return next2;
            }
        }
        Iterator<com.byazt.esl.l> it3 = this.l.m().iterator();
        while (it3.hasNext()) {
            com.byazt.esl.l next3 = it3.next();
            if (next3 != null) {
                if (next3.co() && !TextUtils.isEmpty(l) && !TextUtils.isEmpty(next3.j())) {
                    if (f.equals(next3.oy()) && l.equals(next3.j())) {
                        return next3;
                    }
                } else if (f.equals(next3.oy())) {
                    return next3;
                }
            }
        }
        return null;
    }

    public void st(com.byazt.bru.ix ixVar) {
        this.t = ixVar;
    }

    public void st(com.byazt.pll.ix ixVar) {
        this.ax = ixVar;
    }
}
