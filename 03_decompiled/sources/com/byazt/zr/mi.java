package com.byazt.zr;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.idst.nui.FileUtil;
import com.alipay.sdk.app.statistic.b;
import com.byazt.hd.ax;
import com.byazt.hd.gi;
import com.byazt.hd.lg;
import com.byazt.hv.dm;
import com.byazt.hv.i;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.c;
import com.byazt.iv.v;
import com.byazt.kl.m;
import com.byazt.nf.sl;
import com.byazt.pw.BaseConstants;
import com.byazt.tg.eb;
import com.byazt.tg.l;
import com.byazt.tmb.px;
import com.byazt.tmb.tp;
import com.byazt.tmb.uh;
import com.byazt.tmb.zw;
import com.byazt.zc.st;
import com.byazt.zr.re;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 118, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends re {
    public volatile Set<String> m;
    public volatile com.byazt.tg.eb<Boolean> q;
    public final AtomicBoolean dm = new AtomicBoolean(false);
    public volatile com.byazt.hmk.k mi = null;
    public volatile int lg = -5;
    public volatile boolean v = false;
    public final long sl = System.currentTimeMillis();
    public volatile boolean t = false;
    public volatile boolean ax = false;
    public long ek = -1;
    public long e = -1;
    public long iy = -1;
    public boolean f = false;
    public final AtomicInteger g = new AtomicInteger(0);

    @com.byazt.od.st(st = {0, 1, 118, 120})
    /* renamed from: com.byazt.zr.mi$3, reason: invalid class name */
    public class AnonymousClass3 implements l.ix {
        public AnonymousClass3() {
        }

        @Override // com.byazt.tg.l.ix
        public void st() throws Exception {
            if (mi.this.lg != -3) {
                return;
            }
            lg.l().postDelayed(new Runnable() { // from class: com.byazt.zr.mi.3.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.id.mi.ix(new com.byazt.id.lg("live pl retry") { // from class: com.byazt.zr.mi.3.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (mi.this.lg != -3) {
                                return;
                            }
                            mi.this.dm.set(false);
                            mi.this.st();
                        }
                    });
                }
            }, 10000L);
        }
    }

    public mi() {
        if (com.byazt.nf.mi.st()) {
            com.byazt.nf.mi.l(new Runnable() { // from class: com.byazt.zr.mi.1
                @Override // java.lang.Runnable
                public void run() {
                    mi.this.lg();
                }
            });
        } else {
            lg();
        }
    }

    private void ax() {
        Function<SparseArray<Object>, Object> an = dm.iy().an();
        if (an == null) {
            return;
        }
        a_((String) st(an, 8, String.class));
    }

    private Map e() {
        String ix;
        Map hashMap = new HashMap();
        hashMap.put("app_name", jf.getContext().getPackageName());
        tp wd = jf.ix().wd();
        if (wd != null) {
            hashMap.put(b.ap, wd.l());
            hashMap.put("p_secret", wd.k());
            hashMap.put("g_appid", String.valueOf(wd.ix()));
        }
        hashMap.put("channel", "csj_channel");
        hashMap.put("debug", Boolean.valueOf(ax.l()));
        hashMap.put("ec_host_appid", "1371");
        HashMap hashMap2 = new HashMap();
        if (!dm.iy().dm()) {
            hashMap2.put("enable_init_oaid", "false");
        }
        if (!dm.iy().ax()) {
            hashMap2.put("can_use_ip", "false");
        }
        if (!dm.iy().eb()) {
            hashMap2.put("can_use_sensor", "false");
        }
        if (dm.iy().m()) {
            String l = v.l(false);
            if (!com.byazt.kb.st.l() || TextUtils.isEmpty(l)) {
                ix = c.ix(this.mi);
            } else {
                hashMap2.remove("enable_init_oaid");
                ix = c.ix(l);
            }
            if (!TextUtils.isEmpty(ix)) {
                hashMap2.put("oaid_object", ix);
            }
        }
        com.byazt.kl.ix io2 = jf.ix().io();
        if (io2 != null) {
            boolean st = io2.st();
            ax.st("TTLiveSDkBridge", "INIT_SUB_PROCESS=", Boolean.valueOf(st));
            hashMap.put("sub_process", Boolean.valueOf(st));
        }
        hashMap.put("c_control", dm.iy().f());
        com.byazt.kl.ix io3 = jf.ix().io();
        if (io3 != null) {
            JSONObject l2 = io3.l();
            if (l2 != null) {
                Iterator<String> keys = l2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap2.put(next, String.valueOf(l2.opt(next)));
                }
                hashMap.put("live_tob_init_extra", hashMap2);
            } else {
                st(hashMap, hashMap2);
            }
        } else {
            st(hashMap, hashMap2);
        }
        return hashMap;
    }

    private boolean ek() {
        try {
            if (z.k >= 7000) {
                int parseInt = Integer.parseInt(this.eb.replaceAll("\\.", ""));
                if (parseInt == 0) {
                    parseInt = sl.l("com.byted.live.lite");
                }
                if (parseInt <= 211413) {
                    return false;
                }
            }
        } catch (Exception unused) {
        }
        com.byazt.kl.v ix = jf.ix();
        tp wd = ix.wd();
        int ix2 = dm.iy().dw().ix();
        return (wd == null || !wd.eb() || !ix.eo() || ix2 == 4 || ix2 == 5) ? false : true;
    }

    private void f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("init_max_count", Integer.valueOf(m.ix()));
            jSONObject.put(Constant.MAP_KEY_UUID, v.f());
            jSONObject.putOpt("has_install", Boolean.valueOf(this.f));
            jSONObject.put("retry_count", this.g.get());
        } catch (JSONException unused) {
        }
        com.byazt.vl.ax.st().eb(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iy() {
        Object ix = ix("getLiveSdkConfig");
        if (ix == null || !(ix instanceof JSONObject)) {
            return;
        }
        this.l = (JSONObject) ix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        ax();
        dm.iy().st("com.byted.live.lite", l(sl.ix("com.byted.live.lite")), this.eb, null);
        if (jf.ix().eo()) {
            m();
            this.ek = com.byazt.hv.ix.st().get("live_last_init_time", 0L);
        } else {
            this.lg = -4;
            ax.ix("TTLiveSDkBridge", "forbiddom init live");
        }
    }

    private void m() {
        if (this.t) {
            ax.st("TTLiveSDkBridge", "tryLoad saas hasLoaded");
            return;
        }
        if (sl()) {
            this.t = true;
            lg.l().postDelayed(new Runnable() { // from class: com.byazt.zr.mi.2
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.id.mi.ix(new com.byazt.id.lg("doInitLive") { // from class: com.byazt.zr.mi.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            mi.this.t();
                        }
                    });
                }
            }, v());
        } else {
            ax.st("TTLiveSDkBridge", "tryLoad saas failed mHasSaasMetaClicked = " + this.v);
        }
    }

    private void q() {
        if (m.k() && this.q != null) {
            this.q.l();
        }
    }

    private boolean sl() {
        if (dm.iy().m() && this.mi == null) {
            return false;
        }
        com.byazt.kl.ix io2 = jf.ix().io();
        if (io2 != null) {
            if (io2.eb()) {
                return this.v;
            }
            return true;
        }
        if (com.byazt.kl.k.ix) {
            return this.v;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        Object apply;
        ax.st("TTLiveSDkBridge", "doInitLive");
        this.iy = SystemClock.elapsedRealtime();
        if (this.st == null) {
            this.st = dm.iy().re(2);
        }
        boolean z = false;
        if (this.st != null) {
            this.st.apply(com.byazt.kz.k.st().st(9).st(Void.class).st(0, new com.byazt.qyb.st(this)).ix());
        } else {
            ax.ix("TTLiveSDkBridge", "No bridge for live");
        }
        Function<SparseArray<Object>, Object> an = dm.iy().an();
        if (an != null && (apply = an.apply(com.byazt.kz.k.st().st(6).st(Boolean.class).st(0, "com.byted.live.lite").ix())) != null) {
            z = ((Boolean) apply).booleanValue();
        }
        if (z && this.lg != 2) {
            this.lg = 1;
        }
        com.byazt.br.l.l(21, ix() > 0 ? "1" : "0");
        com.byazt.br.l.l(20, ix() == 2 ? "1" : "0");
    }

    private long v() {
        com.byazt.kl.ix io2 = jf.ix().io();
        long j = com.byazt.kl.k.st;
        if (io2 != null) {
            j = io2.ix();
        }
        if (System.currentTimeMillis() - this.sl > j) {
            return 0L;
        }
        return j;
    }

    @Override // com.byazt.zr.k
    public JSONObject dm() {
        return this.l;
    }

    @Override // com.byazt.zr.k
    public boolean re() {
        return this.lg == 2;
    }

    private String l(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
            }
        }
        return sb.toString();
    }

    @Override // com.byazt.zr.k
    public int eb() {
        Object ix;
        return (this.st == null || !re() || (ix = ix("hasAuthenticated")) == null || !(ix instanceof Boolean)) ? false : ((Boolean) ix).booleanValue() ? 2 : 1;
    }

    @Override // com.byazt.zr.k
    public int ix() {
        return this.lg;
    }

    @Override // com.byazt.zr.k
    public void k() {
        if (this.st == null || !re()) {
            return;
        }
        ix("warmingUpBeforeEnter");
    }

    private Object ix(String str) {
        if (this.lg != 2) {
            ax.ix("TTLiveSDkBridge", "callSimpleExpandMethod " + str + " failed for plugin state = " + this.lg);
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("expand_method_name", str);
        if (this.st != null) {
            return this.st.apply(com.byazt.kz.k.st().st(7).st(Void.class).st(0, hashMap).ix());
        }
        return null;
    }

    private <T> T st(Function<SparseArray<Object>, Object> function, int i, Class<T> cls) {
        T t = (T) function.apply(com.byazt.kz.k.st().st(i).st((Class<?>) cls).st(0, "com.byted.live.lite").ix());
        if (t != null) {
            return t;
        }
        return null;
    }

    private boolean k(String str) {
        if (str.startsWith("csj_saas")) {
            return true;
        }
        if (this.m == null) {
            this.m = new HashSet(11);
            this.m.add("saas_easyplayable");
            this.m.add("real_auth_status");
            this.m.add("live_panel");
            this.m.add("live_exit");
            this.m.add("mnpl_user_close");
            this.m.add("clickarea");
            this.m.add("enterSection");
            this.m.add("mini_playable_real_show");
            this.m.add("mnpl_user_close");
            this.m.add("mnpl_sdk_lifecycle_status");
        }
        return this.m.contains(str);
    }

    private boolean eb(zw zwVar) {
        JSONObject iz = zwVar.iz();
        if (iz == null) {
            return false;
        }
        if (iz.optInt("landing_type", 0) != 4 && TextUtils.isEmpty(zwVar.ld())) {
            return com.byazt.ie.st.st(zwVar);
        }
        return true;
    }

    @Override // com.byazt.zr.st, com.byazt.zr.k
    public void st() {
        if (m.k() && this.dm.get()) {
            if (this.lg != -3) {
                return;
            }
        } else if (this.dm.get()) {
            ax.ix("TTLiveSDkBridge", "already init!");
            return;
        }
        if (m.k()) {
            if (!this.ax) {
                ax.ix("TTLiveSDkBridge", "plugin not Load! " + this.lg);
                return;
            }
        } else if (this.lg != 5) {
            ax.ix("TTLiveSDkBridge", "plugin not Load! " + this.lg);
            return;
        }
        if (this.lg == 2) {
            ax.ix("TTLiveSDkBridge", "init started or successed:" + this.lg);
            return;
        }
        if (!ek()) {
            ax.ix("TTLiveSDkBridge", "init live failed！ not valid env！");
            return;
        }
        if (!com.byazt.ie.ix.l(this.eb)) {
            com.byazt.ie.ix.k(this.eb);
            return;
        }
        this.f = sl.mi("com.byted.live.lite");
        this.e = SystemClock.elapsedRealtime();
        this.dm.set(true);
        com.byazt.ie.ix.st(this.eb);
        this.lg = 4;
        if (this.st != null) {
            ax.st("TTLiveSDkBridge", "liveSDkBridge init invoke 5500");
            this.st.apply(com.byazt.kz.k.st().st(5).st(Void.class).st(0, e()).ix());
            this.g.incrementAndGet();
            f();
        }
        com.byazt.ie.ix.ix(this.eb);
    }

    private void l(String str) {
        if (m.k() && !TextUtils.isEmpty(str)) {
            if (str.contains("UnknownHostException") || str.contains("SocketException")) {
                if (gi.st(jf.getContext(), 0L) == 0) {
                    com.byazt.tg.l.st().st(new AnonymousClass3());
                } else if (this.q == null) {
                    this.q = new eb.st(new Callable<Boolean>() { // from class: com.byazt.zr.mi.4
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // java.util.concurrent.Callable
                        public Boolean call() throws Exception {
                            com.byazt.id.mi.ix(new com.byazt.id.lg("live pl retry") { // from class: com.byazt.zr.mi.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    mi.this.dm.set(false);
                                    mi.this.st();
                                }
                            });
                            return Boolean.FALSE;
                        }
                    }).st(10000L).st(m.ix()).st();
                    this.q.ix();
                }
            }
        }
    }

    private JSONObject ix(int i, String str) {
        uh vn;
        JSONArray dm;
        if (this.re != null && this.re.get() != null) {
            zw zwVar = this.re.get();
            if (TextUtils.equals(zwVar.db(), str) && (vn = zwVar.vn()) != null && (dm = vn.dm()) != null && dm.length() != 0) {
                int length = dm.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject optJSONObject = dm.optJSONObject(i2);
                    if (optJSONObject.optInt("type") == i) {
                        return optJSONObject;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.byazt.zr.st, com.byazt.zr.k
    public void k(zw zwVar) {
        if (zwVar == null || this.v || !eb(zwVar)) {
            return;
        }
        this.v = true;
        lg();
    }

    public void l(Map<String, String> map) {
        com.byazt.pll.ix ixVar = (com.byazt.pll.ix) i.st(this.k, com.byazt.pll.ix.class);
        if (ixVar == null) {
            return;
        }
        ixVar.st(4, map);
    }

    public void ix(Map<String, String> map) {
        com.byazt.pll.ix ixVar;
        if (map == null || map.size() == 0) {
            return;
        }
        String str = map.get("type");
        String str2 = map.get("status");
        String str3 = map.get("open_uid");
        String str4 = map.get("task_key");
        if ("1".equals(str2) && !TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = ix(Integer.parseInt(str), str4).optJSONObject(BaseConstants.EVENT_LABEL_EXTRA);
                if (optJSONObject == null) {
                    return;
                }
                String optString = optJSONObject.optString(br.f.L);
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(optString);
                if (TextUtils.isEmpty(jSONObject.optString("name")) || (ixVar = (com.byazt.pll.ix) i.st(this.k, com.byazt.pll.ix.class)) == null) {
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("open_uid", str3);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, jSONObject.opt(next));
                }
                ixVar.st(3, hashMap);
                return;
            } catch (Exception e) {
                ax.ix("TTLiveSDkBridge", "onTaskFinish parse extra error", e);
                return;
            }
        }
        ax.ix("TTLiveSDkBridge", "onTaskFinish status is :" + str2);
    }

    @Override // com.byazt.zr.st, com.byazt.zr.k
    public long l() {
        return this.ek;
    }

    private void st(Map map, Map<String, Object> map2) {
        map2.put("allow_apm_init", com.byazt.kl.k.l);
        map2.put("allow_npth_init", com.byazt.kl.k.k);
        map2.put("allow_vlog_init", com.byazt.kl.k.eb);
        map2.put("sec_init_use_thread", com.byazt.kl.k.re);
        map.put("live_tob_init_extra", map2);
    }

    public void st(int i, String str, boolean z, boolean z2) {
        int i2 = this.lg;
        this.lg = i;
        if (i == -3) {
            if (!z && this.lg != i2) {
                st(str, z2, false);
            }
            l(str);
            return;
        }
        if (i == 5) {
            this.ax = true;
            return;
        }
        if (i == 1) {
            com.byazt.br.l.l(21, "1");
            return;
        }
        if (i != 2) {
            return;
        }
        q();
        this.ek = SystemClock.elapsedRealtime();
        if (!z && this.lg != i2) {
            st(str, z2, true);
        }
        com.byazt.br.l.l(21, "1");
        com.byazt.br.l.l(20, "1");
        ax();
        iy();
        com.byazt.hv.ix.st().put("live_last_init_time", this.ek);
    }

    private void st(String str, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("msg", str);
            jSONObject.putOpt("has_install", Boolean.valueOf(this.f));
            jSONObject.putOpt("fake_init", Boolean.valueOf(z));
            long elapsedRealtime = SystemClock.elapsedRealtime();
            jSONObject.putOpt("init_cost", Long.valueOf(elapsedRealtime - this.e));
            jSONObject.putOpt("cost", Long.valueOf(elapsedRealtime - this.iy));
            jSONObject.putOpt("success", Boolean.valueOf(z2));
            jSONObject.putOpt("init_max_count", Integer.valueOf(m.ix()));
            jSONObject.put(Constant.MAP_KEY_UUID, v.f());
            jSONObject.put("retry_count", this.g.get());
        } catch (JSONException unused) {
        }
        com.byazt.vl.ax.st().k(jSONObject);
    }

    public void st(boolean z, String str) {
        String str2;
        com.byazt.pll.ix ixVar;
        com.byazt.nf.mi.st(new com.byazt.id.lg("getLiveSdk") { // from class: com.byazt.zr.mi.5
            @Override // java.lang.Runnable
            public void run() {
                mi.this.iy();
            }
        });
        if (this.re != null && this.re.get() != null) {
            com.byazt.zc.k.st(z ? 2 : 1, this.ix != null ? this.ix : "", this.re.get());
        }
        if (!z || (str2 = this.k) == null || (ixVar = (com.byazt.pll.ix) i.st(str2, com.byazt.pll.ix.class)) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("open_uid", str);
        ixVar.st(1, hashMap);
        st(10002, this.k);
    }

    private JSONObject st(int i, String str) {
        JSONObject ix = ix(i, str);
        if (ix != null) {
            try {
                ix.putOpt("status", 1);
            } catch (JSONException unused) {
            }
            zw zwVar = this.re.get();
            if (zwVar != null) {
                com.byazt.ga.st.st(str, zwVar.yj() + BundleUtil.UNDERLINE_TAG + i);
            }
        }
        return ix;
    }

    public void st(Map<String, String> map) {
        String str = map.get("label");
        final String str2 = map.get("req_id");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!k(str)) {
            ax.ix("TTLiveSDkBridge", "not valid label " + str);
            return;
        }
        zw zwVar = this.re != null ? this.re.get() : null;
        final String str3 = map.get(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
        com.byazt.ao.st stVar = new com.byazt.ao.st() { // from class: com.byazt.zr.mi.6
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(str3);
                jSONObject2.put("req_id", str2);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        };
        if (zwVar != null) {
            com.byazt.zc.k.st(zwVar, this.ix, str, stVar);
            String kr2 = zwVar.kr();
            if (TextUtils.equals(kr2, str2)) {
                return;
            }
            st(str2, str, "mate req is " + kr2);
            return;
        }
        new st.C0327st().st(this.ix).ix(str).st(stVar);
        st(str2, str, TTAdConstant.MATE_IS_NULL_MSG);
    }

    private void st(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("req_id", str);
            jSONObject.putOpt("label", str2);
            jSONObject.putOpt("mesage", str3);
        } catch (JSONException unused) {
        }
        com.byazt.vl.ax.st().st("reportPangleEvent", jSONObject, (Throwable) null);
    }

    @Override // com.byazt.zr.re, com.byazt.zr.k
    public int st(final zw zwVar, final l lVar, final String str) {
        if (zwVar == null) {
            return 0;
        }
        final String s = zwVar.s();
        if (TextUtils.isEmpty(s)) {
            return 0;
        }
        if (this.lg != 2) {
            return -1;
        }
        this.ix = str;
        this.re = new SoftReference<>(zwVar);
        px np = zwVar.np();
        if (2 != eb() && np != null) {
            boolean z = np.k() == 1;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final long currentTimeMillis = System.currentTimeMillis();
            final boolean z2 = z;
            if (st(zwVar, new re.st() { // from class: com.byazt.zr.mi.7
                @Override // com.byazt.zr.re.st
                public void st(boolean z3) {
                    boolean z4;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        mi.this.st(zwVar, lVar, s, z3, z2, str, 1);
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    com.byazt.vl.ax.st().st(zwVar, System.currentTimeMillis() - currentTimeMillis, z3, z4);
                }
            }, true)) {
                long eb = np.eb();
                if (eb <= 0) {
                    return 2;
                }
                final boolean z3 = z;
                lg.ix().postDelayed(new Runnable() { // from class: com.byazt.zr.mi.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (atomicBoolean.compareAndSet(false, true)) {
                            mi.this.st(zwVar, lVar, s, false, z3, str, 2);
                        }
                    }
                }, eb);
                return 2;
            }
        }
        int st = st(s);
        st(st, zwVar, false, 0);
        return st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(zw zwVar, l lVar, String str, boolean z, boolean z2, String str2, int i) {
        int st = st(str);
        ax.st("TTLiveSDkBridge", "auth result:" + z + ", schema handle:" + st);
        st(st, zwVar, z, i);
        if (st != 1) {
            if (lVar != null) {
                lVar.st(st);
            }
        } else {
            if (z || !z2) {
                return;
            }
            new com.byazt.pt.st().st(str2).st(jf.getContext(), zwVar);
        }
    }

    private void st(int i, zw zwVar, boolean z, int i2) {
        if (zwVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("handle_result", Integer.valueOf(i));
            jSONObject.put("req_id", zwVar.kr());
            jSONObject.put("auth", z);
            px np = zwVar.np();
            if (np != null) {
                jSONObject.put("saas_info", np.st());
            }
            jSONObject.put("status", i2);
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, zwVar.oe());
            jSONObject.put("ec_scheme", zwVar.s());
        } catch (Exception unused) {
        }
        com.byazt.vl.ax.st().ix(jSONObject);
    }

    @Override // com.byazt.zr.k
    public void st(com.byazt.hmk.k kVar) {
        this.mi = kVar;
        lg();
    }
}
