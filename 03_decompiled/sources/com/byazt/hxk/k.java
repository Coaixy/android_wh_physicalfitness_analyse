package com.byazt.hxk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.mjm.t;
import com.byazt.np.m;
import com.byazt.ys.qj;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DELAY_BUFFERING_UPDATE, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.cwz.st {
    public static volatile k st;
    public int sl;
    public int t;
    public List<String> v;
    public final Map<String, Integer> ix = new HashMap();
    public final Map<String, Long> l = new HashMap();
    public final Map<String, com.byazt.wf.ix> k = new HashMap();
    public final Map<String, ConcurrentHashMap<String, List<mi>>> eb = new HashMap();
    public final Map<String, Map<String, com.byazt.rc.st>> re = new HashMap();
    public final Map<String, Boolean> mi = new HashMap();
    public final Map<String, com.byazt.hxk.ix> dm = new HashMap();
    public boolean lg = false;
    public int m = 20;

    public interface ix {
        void st(boolean z);
    }

    public interface l {
        void st(String str, boolean z, int i, List<com.byazt.esl.l> list);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DELAY_BUFFERING_UPDATE, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public class st {
        public int dm;
        public final List<t> eb;
        public final Activity ix;
        public final int k;
        public final int l;
        public int mi;
        public final ix re;

        public st(Activity activity, List<t> list, int i, int i2, ix ixVar) {
            this.ix = activity;
            this.eb = list;
            this.l = i;
            this.k = i2;
            this.re = ixVar;
            this.mi = list.size();
            this.dm = list.size();
        }

        public static /* synthetic */ int ix(st stVar) {
            int i = stVar.mi;
            stVar.mi = i - 1;
            return i;
        }

        public static /* synthetic */ int l(st stVar) {
            int i = stVar.dm;
            stVar.dm = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st() {
            t remove;
            for (int i = 0; i < this.l; i++) {
                if (this.eb.size() > 0 && (remove = this.eb.remove(0)) != null) {
                    com.byazt.wf.ix st = remove.st();
                    String str = remove.ix().get(0);
                    if (st == null) {
                        com.byazt.orw.ix.st("TTMediationSDK", "预加载preload传入的GMAdSlotBase为空，广告位：".concat(String.valueOf(str)));
                    } else if (st.f() == 1) {
                        com.byazt.orw.ix.st("TTMediationSDK", "预加载preload传入的GMAdSlotBase为banner类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else if (st.f() == 2) {
                        com.byazt.orw.ix.st("TTMediationSDK", "预加载preload传入的GMAdSlotBase为插屏类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else if (st.f() == 9) {
                        com.byazt.orw.ix.st("TTMediationSDK", "预加载preload传入的GMAdSlotBase为Draw类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else {
                        k.this.st(str, st);
                        st.k(str);
                        com.byazt.np.ix st2 = com.byazt.jyd.k.st().st(str, 0, 101);
                        if (st2 != null) {
                            st.mi(st2.by());
                        } else if (st.f() == 8) {
                            st.mi(10);
                        }
                        k.this.st(this.ix, str, 5, 0, new l() { // from class: com.byazt.hxk.k.st.1
                            @Override // com.byazt.hxk.k.l
                            public void st(String str2, boolean z, int i2, List<com.byazt.esl.l> list) {
                                st.ix(st.this);
                                if (!z) {
                                    st.l(st.this);
                                }
                                com.byazt.orw.ix.st("TTMediationSDK", "--==-- pendingLoadNum: " + st.this.mi);
                                if (st.this.mi > 0 || st.this.re == null) {
                                    return;
                                }
                                st.this.re.st(st.this.dm <= 0);
                            }
                        });
                    }
                }
            }
            if (this.eb.size() > 0) {
                com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.hxk.k.st.2
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.st();
                    }
                }, this.k * 1000);
            }
        }
    }

    private k() {
    }

    public static long eb(String str) {
        String ix2 = qj.st((String) null, com.byazt.cm.ix.getContext()).ix("preload_rit_ts");
        try {
            if (!TextUtils.isEmpty(ix2)) {
                return new JSONObject(ix2).optLong(str, -1L);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return -1L;
    }

    private static void re(String str) {
        qj st2 = qj.st((String) null, com.byazt.cm.ix.getContext());
        String ix2 = st2.ix("preload_rit_ts");
        try {
            JSONObject jSONObject = TextUtils.isEmpty(ix2) ? new JSONObject() : new JSONObject(ix2);
            jSONObject.put(str, System.currentTimeMillis());
            st2.st("preload_rit_ts", jSONObject.toString());
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public List<mi> k(String str) {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<String, List<mi>> concurrentHashMap = this.eb.get(str);
        if (concurrentHashMap != null) {
            Iterator<String> it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                List<mi> list = concurrentHashMap.get(it.next());
                if (list != null && list.size() > 0) {
                    arrayList.addAll(list);
                }
            }
        }
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        Map<String, com.byazt.rc.st> map = this.re.get(str);
        if (map != null) {
            map.clear();
        }
        return arrayList;
    }

    public boolean l(String str, int i) {
        int ix2 = ix(str, i);
        return ix2 == 2 || ix2 == 3 || ix2 == 4;
    }

    public com.byazt.hxk.ix l(String str) {
        return this.dm.get(str);
    }

    public int ix(String str, int i) {
        Integer num;
        if (i == 2 || (num = this.ix.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public int l() {
        return this.sl;
    }

    public static k st() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public com.byazt.wf.ix ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.k.get(str);
    }

    private void ix(String str, com.byazt.wf.ix ixVar) {
        ConcurrentHashMap<String, List<mi>> concurrentHashMap = this.eb.get(str);
        if (concurrentHashMap != null) {
            for (String str2 : concurrentHashMap.keySet()) {
                List<mi> list = concurrentHashMap.get(str2);
                if (list != null && list.size() > 0 && list.get(0) != null) {
                    mi miVar = list.get(0);
                    if (st(miVar, miVar.k(), ixVar, "聚合预缓存") != -1) {
                        concurrentHashMap.remove(str2);
                    }
                }
            }
        }
    }

    public int k() {
        return this.t;
    }

    public void st(String str, int i) {
        this.ix.put(str, Integer.valueOf(i));
    }

    public void st(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.l.put(str, Long.valueOf(j));
    }

    public void ix(final Context context, final String str, final int i) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.hxk.k.2
            @Override // java.lang.Runnable
            public void run() {
                k.this.st(context, str, 4, i, (l) null);
            }
        });
    }

    public Long st(String str) {
        return this.l.get(str);
    }

    public List<String> ix() {
        return this.v;
    }

    public void st(String str, com.byazt.wf.ix ixVar) {
        if (ixVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.k.put(str, ixVar);
    }

    public void st(String str, mi miVar) {
        if (st(str) == null || st(str).longValue() == miVar.st()) {
            ConcurrentHashMap<String, List<mi>> concurrentHashMap = this.eb.get(str);
            String oy = miVar.st.oy();
            if (TextUtils.isEmpty(oy)) {
                return;
            }
            if (concurrentHashMap == null) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.add(miVar);
                ConcurrentHashMap<String, List<mi>> concurrentHashMap2 = new ConcurrentHashMap<>();
                concurrentHashMap2.put(oy, copyOnWriteArrayList);
                this.eb.put(str, concurrentHashMap2);
                return;
            }
            List<mi> list = concurrentHashMap.get(oy);
            if (list == null) {
                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                copyOnWriteArrayList2.add(miVar);
                concurrentHashMap.put(oy, copyOnWriteArrayList2);
                return;
            }
            list.add(miVar);
        }
    }

    public boolean st(String str, com.byazt.wf.ix ixVar, String str2) {
        boolean z;
        this.mi.put(str, Boolean.FALSE);
        com.byazt.hxk.ix ixVar2 = this.dm.get(str);
        if (ixVar2 == null) {
            return false;
        }
        List<m> ix2 = ixVar2.ix();
        if (com.byazt.orw.ix.ix()) {
            for (m mVar : ix2) {
                com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "waterfall: " + mVar.ek() + ", loadSort: " + mVar.x() + ", showSort: " + mVar.c() + ", eCpm: " + mVar.p());
            }
        }
        boolean[] zArr = {true};
        String st2 = st(ix2, str, ixVar, ixVar2, zArr);
        ix(str, ixVar);
        ConcurrentHashMap<String, List<mi>> concurrentHashMap = this.eb.get(str);
        if (concurrentHashMap != null) {
            for (int i = 0; i < ix2.size(); i++) {
                List<mi> list = concurrentHashMap.get(ix2.get(i).f());
                if (list != null && list.size() > 0) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (st2 != null) {
            if (z) {
                com.byazt.vmi.re.st(this.k.get(str), st2);
            } else {
                ixVar.ix(3);
                if (zArr[0]) {
                    ixVar.ix(1);
                }
                com.byazt.vmi.re.st(ixVar, st2);
            }
        }
        return z;
    }

    private String st(List<m> list, String str, com.byazt.wf.ix ixVar, com.byazt.hxk.ix ixVar2, boolean[] zArr) {
        List<mi> list2;
        if (list.size() <= 0) {
            return null;
        }
        ConcurrentHashMap<String, List<mi>> concurrentHashMap = this.eb.get(str);
        if (concurrentHashMap != null && (list2 = concurrentHashMap.get(list.get(0).f())) != null && list2.size() > 0 && list2.get(0) != null) {
            mi miVar = list2.get(0);
            if (st(miVar, miVar.k(), ixVar, "聚合预请求") == -1) {
                com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "--==-- 命中最优广告： " + miVar.st.px() + ", loadSort: " + miVar.st.eg() + ", showSort: " + miVar.st.qk());
                return null;
            }
        }
        List<com.byazt.hxk.st> st2 = st(list, str, concurrentHashMap, ixVar, ixVar2, zArr);
        if (st2.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < st2.size(); i++) {
                sb.append(st2.get(i).st());
                if (i == st2.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(",");
                }
            }
            try {
                String jSONArray = new JSONArray(sb.toString()).toString();
                com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "adCannotUseInfo: " + jSONArray);
                return jSONArray;
            } catch (JSONException e) {
                com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return null;
    }

    private List<com.byazt.hxk.st> st(List<m> list, String str, Map<String, List<mi>> map, com.byazt.wf.ix ixVar, com.byazt.hxk.ix ixVar2, boolean[] zArr) {
        com.byazt.esl.l lVar;
        List<mi> list2;
        ArrayList arrayList = new ArrayList();
        int e_ = ixVar2.e_();
        for (int i = 0; i < list.size() && i < e_; i++) {
            String f = list.get(i).f();
            com.byazt.hxk.st stVar = new com.byazt.hxk.st();
            stVar.ix(f);
            stVar.eb(list.get(i).c());
            stVar.k(list.get(i).x());
            mi miVar = (map == null || (list2 = map.get(f)) == null || list2.size() <= 0) ? null : list2.get(0);
            if (miVar != null && (lVar = miVar.st) != null) {
                stVar.st(lVar.ja() ? 1 : 0);
                zArr[0] = false;
                int st2 = st(miVar, this.k.get(str), ixVar, "预缓存");
                if (st2 != -1) {
                    stVar.ix(st2);
                    arrayList.add(stVar);
                }
            } else {
                Map<String, com.byazt.rc.st> map2 = this.re.get(str);
                com.byazt.rc.st stVar2 = map2 != null ? map2.get(f) : null;
                if (stVar2 != null) {
                    stVar.ix(3);
                    stVar.l(stVar2.l);
                    stVar.st(stVar2.k);
                } else {
                    stVar.ix(4);
                }
                arrayList.add(stVar);
            }
        }
        return arrayList;
    }

    public void st(final Context context, final String str, final int i) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.hxk.k.1
            @Override // java.lang.Runnable
            public void run() {
                k.this.st(context, str, 2, i, (l) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Context context, String str, int i, int i2, l lVar) {
        int ix2 = ix(str, i2);
        if (!l(str, i2)) {
            com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "--==-- 配置未开启预加载缓存，req_type: " + ix2);
            if (lVar != null) {
                lVar.st(str, false, 0, null);
                return;
            }
            return;
        }
        Boolean bool = this.mi.get(str);
        if (bool != null && bool.booleanValue()) {
            com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "--==-- 已发起过预缓存，还未使用掉，此次不发起");
            if (lVar != null) {
                lVar.st(str, true, 0, null);
                return;
            }
            return;
        }
        com.byazt.wf.ix ixVar = this.k.get(str);
        if (ixVar == null) {
            com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "--==-- 预缓存取消，adslot为null，rit：" + str);
            return;
        }
        com.byazt.wf.ix ixVar2 = new com.byazt.wf.ix(ixVar);
        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(str) + "--==-- 预缓存开始请求, req_type: " + ix2);
        com.byazt.hxk.ix st2 = eb.st(context, str, ixVar2.f());
        this.dm.put(str, st2);
        this.mi.put(str, Boolean.TRUE);
        ixVar2.k(str);
        ixVar2.ix(i);
        ixVar2.eb(3);
        st2.st(context, ixVar2, lVar);
        re(str);
    }

    public void st(int i) {
        this.m = i;
    }

    public void st(final Activity activity, final List<t> list, final int i, final int i2) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.hxk.k.3
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.lg) {
                    com.byazt.orw.ix.st("TTMediationSDK", "注意：预加载preload只能调用一次");
                    return;
                }
                if (activity == null) {
                    com.byazt.orw.ix.st("TTMediationSDK", "预加载preload传入的activity不能是null");
                    return;
                }
                List list2 = list;
                if (list2 == null || list2.size() <= 0) {
                    com.byazt.orw.ix.st("TTMediationSDK", "预加载preload传入的requestInfos不能是null或者size为0");
                    return;
                }
                k.this.lg = true;
                k.this.sl = i;
                k.this.t = i2;
                k.this.v = new ArrayList();
                for (t tVar : list) {
                    if (tVar != null && tVar.ix() != null) {
                        k.this.v.addAll(tVar.ix());
                    }
                }
                int i3 = i;
                int i4 = (i3 <= 0 || i3 > 20) ? 2 : i3;
                int i5 = i2;
                int i6 = (i5 <= 0 || i5 > 10) ? 2 : i5;
                List st2 = k.this.st((List<t>) list);
                if (st2.isEmpty()) {
                    return;
                }
                k.this.new st(activity, st2, i4, i6, new ix() { // from class: com.byazt.hxk.k.3.1
                    @Override // com.byazt.hxk.k.ix
                    public void st(boolean z) {
                        if (z) {
                            return;
                        }
                        com.byazt.az.eb.k().st(k.this.eb);
                    }
                }).st();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<t> st(List<t> list) {
        ArrayList arrayList = new ArrayList();
        int i = this.m;
        HashSet hashSet = new HashSet();
        for (t tVar : list) {
            if (arrayList.size() >= i) {
                break;
            }
            if (tVar != null && tVar.ix() != null) {
                for (String str : tVar.ix()) {
                    if (arrayList.size() < i) {
                        if (!TextUtils.isEmpty(str) && !hashSet.contains(str)) {
                            hashSet.add(str);
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(str);
                            arrayList.add(new t(tVar.st(), arrayList2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public void st(Context context, String str, int i, com.byazt.wf.ix ixVar, com.byazt.esl.l lVar, l lVar2) {
        com.byazt.hxk.l st2 = re.st(i, context, str, ixVar == null ? 0 : ixVar.f());
        if (st2 != null) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 预缓存补充请求发起 reqType: " + i);
            st2.st(ixVar, lVar, lVar2);
        }
    }
}
