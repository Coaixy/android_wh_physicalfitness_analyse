package com.byazt.zr;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hv.dm;
import com.byazt.hv.i;
import com.byazt.iv.ut;
import com.byazt.tmb.an;
import com.byazt.tmb.px;
import com.byazt.tmb.zw;
import com.byazt.zc.lg;
import com.bytedance.android.metrics.EnterFromMerge;
import com.bytedance.android.metrics.EnterMethod;
import com.huawei.hms.framework.common.BundleUtil;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 118, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class re extends com.byazt.zr.st {
    public String eb;
    public String k;
    public volatile SoftReference<zw> re;

    public interface st {
        void st(boolean z);
    }

    private int eb(zw zwVar) {
        String kj = zwVar.kj();
        Integer num = (Integer) i.st(zwVar.db(), Integer.class);
        if ((num != null && num.intValue() > 0) || TextUtils.isEmpty(kj)) {
            return 0;
        }
        try {
            return new JSONObject(kj).optInt("auth_reward_gold");
        } catch (Throwable th) {
            ax.l("TTLiveSDkBridge", th);
            return 0;
        }
    }

    public static String ix(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
                return EnterMethod.LIVE_CELL.lowerName();
            case 5:
                return EnterMethod.LIVE_CARD.lowerName();
            default:
                return EnterMethod.NO_VALUE.lowerName();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011c A[Catch: Exception -> 0x0102, TryCatch #10 {Exception -> 0x0102, blocks: (B:52:0x00f8, B:54:0x011c, B:56:0x0126), top: B:51:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0326 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0206 A[Catch: Exception -> 0x025a, TryCatch #5 {Exception -> 0x025a, blocks: (B:71:0x01df, B:73:0x0206, B:74:0x025c, B:76:0x028b, B:77:0x028e, B:79:0x029a, B:80:0x02a0), top: B:70:0x01df }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028b A[Catch: Exception -> 0x025a, TryCatch #5 {Exception -> 0x025a, blocks: (B:71:0x01df, B:73:0x0206, B:74:0x025c, B:76:0x028b, B:77:0x028e, B:79:0x029a, B:80:0x02a0), top: B:70:0x01df }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029a A[Catch: Exception -> 0x025a, TryCatch #5 {Exception -> 0x025a, blocks: (B:71:0x01df, B:73:0x0206, B:74:0x025c, B:76:0x028b, B:77:0x028e, B:79:0x029a, B:80:0x02a0), top: B:70:0x01df }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.os.Bundle l(android.content.Context r24, com.byazt.tmb.zw r25, java.util.Map<java.lang.String, java.lang.Object> r26) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zr.re.l(android.content.Context, com.byazt.tmb.zw, java.util.Map):android.os.Bundle");
    }

    @Override // com.byazt.zr.st
    public void a_(String str) {
        this.eb = str;
    }

    @Override // com.byazt.zr.k
    @Deprecated
    public int b_(zw zwVar) {
        return 2;
    }

    @Override // com.byazt.zr.k
    public String mi() {
        return this.eb;
    }

    @Override // com.byazt.zr.k
    public int st(zw zwVar, l lVar, String str) {
        return -1;
    }

    @Override // com.byazt.zr.st
    public boolean x_() {
        return false;
    }

    @Override // com.byazt.zr.st, com.byazt.zr.k
    public void st(Function<SparseArray<Object>, Object> function) {
        super.st(function);
    }

    @Override // com.byazt.zr.k
    public int ix(Context context, zw zwVar, Map<String, Object> map) {
        Object obj;
        long longValue;
        if (map != null) {
            try {
                obj = map.get("reward_countdown");
            } catch (Exception e) {
                ax.ix("TTLiveSDkBridge", e.toString());
            }
            if (obj instanceof Long) {
                longValue = ((Long) obj).longValue();
                if (context != null || zwVar == null) {
                    return 5;
                }
                if (!(context instanceof Activity)) {
                    return 7;
                }
                if (!an.st(zwVar)) {
                    return 5;
                }
                if (longValue < 0) {
                    return 8;
                }
                if (an.ix(zwVar) == 1) {
                    return 9;
                }
                return st(context, zwVar, map);
            }
        }
        longValue = 0;
        if (context != null) {
        }
        return 5;
    }

    @Override // com.byazt.zr.k
    public int st(final Context context, final zw zwVar, final Map<String, Object> map) {
        String str;
        k(zwVar);
        if (!a_(zwVar)) {
            return 6;
        }
        ax.st("TTLiveSDkBridge", "openLive key:" + zwVar.db());
        if (map != null) {
            str = (String) map.get("event_tag");
        } else {
            str = "";
        }
        final String str2 = str;
        final int tj = zwVar.tj();
        if (!re()) {
            st(zwVar, str2, tj, 1, tj == 7 ? 1 : 2);
            return 1;
        }
        zwVar.um();
        if (this.st == null) {
            return 4;
        }
        this.ix = str2;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final long currentTimeMillis = System.currentTimeMillis();
        if (eb() != 2 ? st(zwVar, new st() { // from class: com.byazt.zr.re.1
            @Override // com.byazt.zr.re.st
            public void st(boolean z) {
                boolean z2;
                if (atomicBoolean.compareAndSet(false, true)) {
                    re reVar = re.this;
                    reVar.st(context, zwVar, tj, reVar.ix, (Map<String, Object>) map);
                    z2 = false;
                } else {
                    z2 = true;
                }
                com.byazt.vl.ax.st().st(zwVar, System.currentTimeMillis() - currentTimeMillis, z, z2);
            }
        }, true) : false) {
            px np = zwVar.np();
            if (np != null) {
                long eb = np.eb();
                if (eb > 0) {
                    lg.l().postDelayed(new Runnable() { // from class: com.byazt.zr.re.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                re.this.st(context, zwVar, tj, str2, (Map<String, Object>) map);
                            }
                        }
                    }, eb);
                }
                if (np.re() == 1 && dm.iy().k() != null) {
                    new com.byazt.zc.lg().st(new lg.st() { // from class: com.byazt.zr.re.3
                        @Override // com.byazt.zc.lg.st
                        public void st(boolean z) {
                        }

                        @Override // com.byazt.zc.lg.st
                        public void st(long j) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                re.this.st(context, zwVar, tj, str2, (Map<String, Object>) map);
                            }
                        }

                        @Override // com.byazt.zc.lg.st
                        public void st(String str3) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                re.this.st(context, zwVar, tj, str2, (Map<String, Object>) map);
                            }
                        }
                    });
                }
            }
            return 0;
        }
        return st(context, zwVar, tj, str2, map);
    }

    public boolean st(zw zwVar, final st stVar, boolean z) {
        px np;
        if (this.eb == null || (np = zwVar.np()) == null || np.l() == 0) {
            return false;
        }
        try {
            if (Integer.parseInt(this.eb.replaceAll("\\.", "")) < 211413) {
                return false;
            }
        } catch (Exception unused) {
        }
        int ix = np.ix();
        boolean z2 = ix > 0;
        if (z) {
            z2 = ix == 3;
        }
        if (z2) {
            this.re = new SoftReference<>(zwVar);
            if (st(new com.byazt.qyb.ix() { // from class: com.byazt.zr.re.4
                @Override // com.byazt.qyb.ix
                public void st(Object obj) {
                    if (obj instanceof Map) {
                        Map map = (Map) obj;
                        if (map.containsKey("code")) {
                            Object obj2 = map.get("code");
                            if (obj2 instanceof String) {
                                try {
                                    int parseInt = Integer.parseInt((String) obj2);
                                    r1 = parseInt == 1;
                                    ax.st("TTLiveSDkBridge", "requestDyAuth result:".concat(String.valueOf(parseInt)));
                                } catch (NumberFormatException unused2) {
                                }
                            }
                        }
                    }
                    stVar.st(r1);
                }
            }, ix == 3) == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int st(Context context, zw zwVar, int i, String str, Map<String, Object> map) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ax.st("TTLiveSDkBridge", "openLive key:" + zwVar.um());
        if (this.st != null) {
            i2 = 0;
            Object apply = this.st.apply(com.byazt.kz.k.st().st(0).st(Integer.class).st(0, new ut().st("context", context).st("bundle", l(context, zwVar, map))).ix());
            i3 = apply != null ? ((Integer) apply).intValue() : 0;
            this.ix = str;
            this.k = zwVar.db();
            if (i3 == 0) {
                this.re = new SoftReference<>(zwVar);
                int st2 = com.byazt.ie.l.st(map);
                if (st2 != 101 && st2 != 102) {
                    if (st(zwVar, st2)) {
                        i2 = l(zwVar);
                        i = 7;
                        if (i2 == 0) {
                            try {
                                new com.byazt.pt.st().st(str).st(context, zwVar);
                            } catch (Exception e) {
                                ax.st(e);
                            }
                        } else {
                            i6 = 2;
                            i5 = i6;
                            i4 = i;
                        }
                    }
                }
                i3 |= st2 << 8;
            } else {
                i2 = 3;
            }
            i6 = i;
            i5 = i6;
            i4 = i;
        } else {
            i2 = 1;
            i3 = 4;
            i4 = i;
            i5 = i4;
        }
        st(zwVar, str, i4, i5, i2);
        return i3;
    }

    private void st(JSONArray jSONArray, zw zwVar) {
        com.byazt.ga.st stVar;
        if (zwVar == null || jSONArray == null || (stVar = (com.byazt.ga.st) i.st(zwVar.db(), com.byazt.ga.st.class)) == null || stVar.ix.isEmpty()) {
            return;
        }
        String yj = zwVar.yj();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String optString = jSONObject.optString("type");
                if (stVar.ix.contains(yj + BundleUtil.UNDERLINE_TAG + optString)) {
                    jSONObject.put("status", 1);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String st(int i) {
        if (i == 7) {
            return EnterFromMerge.AD_UNION_EXCITATION.lowerName();
        }
        if (i == 8) {
            return EnterFromMerge.AD_UNION_INSERT.lowerName();
        }
        if (i == 5) {
            return EnterFromMerge.AD_UNION_FEED.lowerName();
        }
        if (i == 9) {
            return EnterFromMerge.AD_UNION_DRAW.lowerName();
        }
        if (i == 1) {
            return "ad_union_banner";
        }
        if (i == 3 || i == 4) {
            return "ad_union_topview";
        }
        if (i == 2) {
            return "ad_union_former_insert";
        }
        if (i == 6) {
            return "ad_union_patch";
        }
        return EnterFromMerge.NO_VALUE.lowerName();
    }

    @Override // com.byazt.zr.k
    public boolean st(zw zwVar) {
        return a_(zwVar);
    }

    @Override // com.byazt.zr.k
    public int st(String str) {
        if (TextUtils.isEmpty(str)) {
            return 15;
        }
        if (this.st == null) {
            return 12;
        }
        if (!re()) {
            return 11;
        }
        Object ds = dm.iy().ds();
        if (ds == null) {
            return 13;
        }
        try {
            Object apply = this.st.apply(com.byazt.kz.k.st().st(8).st(Boolean.class).st(0, new ut().st("context", ds).st("scheme_uri", str)).ix());
            return apply != null ? ((Boolean) apply).booleanValue() : false ? 1 : 10;
        } catch (Exception unused) {
            return 14;
        }
    }

    @Override // com.byazt.zr.k
    public int st(com.byazt.qyb.ix ixVar, boolean z) {
        if (this.st == null) {
            return 12;
        }
        if (!re()) {
            return 11;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("expand_method_name", "requestDyAuth");
        hashMap.put("expand_method_param", new Object[]{dm.iy().ds(), ixVar, Boolean.valueOf(z)});
        ax.st("TTLiveSDkBridge", "requestDyAuth:" + this.st.apply(com.byazt.kz.k.st().st(7).st(Void.class).st(0, hashMap).ix()) + ", syncAuth = " + z);
        return 1;
    }

    @Override // com.byazt.zr.st, com.byazt.zr.k
    public void st(String str, zw zwVar, long j) {
        com.byazt.sqp.st.st(str, zwVar, j);
    }

    @Override // com.byazt.zr.k
    public void st(String str, boolean z) {
        if (this.st != null && re()) {
            HashMap hashMap = new HashMap();
            hashMap.put("expand_method_name", str);
            hashMap.put("expand_method_param", new Object[]{Boolean.valueOf(z)});
            this.st.apply(com.byazt.kz.k.st().st(7).st(Void.class).st(0, hashMap).ix());
        }
    }
}
