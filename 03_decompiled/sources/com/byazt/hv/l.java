package com.byazt.hv;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.baidu.mobads.sdk.api.AdSettings;
import com.byazt.iv.j;
import com.byazt.iv.uh;
import com.byazt.nt.PluginConstants;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.qq.e.comm.managers.status.SDKStatus;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l implements Function<SparseArray<Object>, Object> {
    public static Boolean ix;
    public static AtomicBoolean re;
    public static int st;
    public com.byazt.zx.mi mi;
    public final ab l = new ab();
    public volatile boolean k = false;
    public AtomicBoolean eb = new AtomicBoolean(false);

    public l(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER)) {
            return;
        }
        Serializable serializable = bundle.getSerializable(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER);
        if (serializable instanceof Function) {
            com.byazt.zng.l.st().st((Function<SparseArray<Object>, Object>) serializable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String dm() {
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            try {
                Class.forName("com.bytedance.android.NativeAdManager");
                return MediationConstant.ADN_UNITY;
            } catch (Throwable unused) {
                return "unity_pure";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean mi() {
        if (ix == null) {
            try {
                Class.forName("kotlin.Result");
                ix = Boolean.TRUE;
            } catch (Throwable unused) {
                ix = Boolean.FALSE;
            }
        }
        return ix.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int re() {
        if (st == 0) {
            try {
                try {
                    Class.forName("androidx.core.content.FileProvider");
                    st = 1;
                } catch (Throwable unused) {
                    st = -1;
                }
            } catch (Throwable unused2) {
                Class.forName("androidx.core.content.FileProvider");
                st = 2;
            }
        }
        return st;
    }

    public Map<String, Object> l() {
        com.byazt.zx.mi miVar = this.mi;
        if (miVar == null) {
            return null;
        }
        return miVar.st();
    }

    public ab ix() {
        return this.l;
    }

    private void ix(@ForbidWrapParam com.byazt.cy.st stVar) {
        if (dm.iy().jz()) {
            com.byazt.nj.ix.st(stVar);
        }
    }

    private static void st(com.byazt.cy.st stVar, boolean z) {
        if (st(stVar)) {
            com.byazt.br.l.l(1, z ? "1" : "0");
            st(stVar.v());
            com.byazt.br.l.ix(2, stVar.st());
            try {
                Thread.currentThread().getContextClassLoader().loadClass("com.bytedance.sdk.openadsdk.core.GlobalInfo");
                com.byazt.br.l.l(2, "0");
            } catch (Exception unused) {
                com.byazt.br.l.l(2, "1");
            }
            com.byazt.br.l.ix(0, z.eb);
        }
    }

    private void ix(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            Boolean bool = (Boolean) pluginValueSet.objectValue(14, Boolean.class);
            if (bool != null) {
                z.l = bool.booleanValue();
            }
        } catch (Exception unused) {
        }
    }

    private void ix(@ForbidWrapParam com.byazt.cy.st stVar, @ForbidWrapParam PluginValueSet pluginValueSet) {
        if (stVar == null) {
            return;
        }
        String ix2 = stVar.ix();
        if (ix2 == null || ix2.isEmpty()) {
            ix2 = com.byazt.pv.st.ix(jf.getContext());
        }
        dm.iy().st((Function<SparseArray<Object>, Object>) pluginValueSet.objectValue(16, Function.class));
        dm.iy().k(ix2);
        dm.iy().l(stVar.st());
        dm.iy().l(stVar.l());
        dm.iy().eb(stVar.k());
        dm.iy().re(stVar.eb());
        dm.iy().ix(stVar.re());
        dm.iy().eb(stVar.ax());
        dm.iy().k(stVar.mi());
        dm.iy().st(stVar.lg());
        dm.iy().dm(stVar.e());
        dm.iy().st(stVar.v());
        if (z.k >= 5500) {
            dm.iy().k(stVar.t());
            dm.iy().st(stVar.sl());
        } else {
            dm.iy().k(pluginValueSet.intValue(7));
            dm.iy().st(pluginValueSet.intValue(8));
        }
        if (st(stVar)) {
            com.byazt.hd.ax.ix();
            com.byazt.br.l.ix();
            com.byazt.vej.st.st(2);
        }
    }

    private static void st(com.byazt.cy.k kVar) {
        String str;
        String str2;
        String str3;
        if (kVar == null || kVar.t()) {
            kVar = dm.st;
        }
        com.byazt.br.l.l(19, kVar.t() ? "1" : "0");
        com.byazt.br.l.l(7, String.valueOf(kVar.st() ? 1 : 0));
        com.byazt.cy.l lg = kVar.lg();
        String str4 = "";
        if (lg == null) {
            str = "";
        } else {
            str = lg.st() + "," + lg.ix();
        }
        com.byazt.br.l.l(8, str);
        com.byazt.br.l.l(9, String.valueOf(kVar.l() ? 1 : 0));
        String m = kVar.m();
        if (m == null) {
            str2 = "";
        } else {
            str2 = m.trim();
        }
        com.byazt.br.l.l(10, str2);
        com.byazt.br.l.l(11, String.valueOf(kVar.k() ? 1 : 0));
        com.byazt.br.l.l(12, String.valueOf(kVar.eb() ? 1 : 0));
        com.byazt.br.l.l(17, String.valueOf(kVar.ix() ? 1 : 0));
        if (z.k >= 4600) {
            com.byazt.br.l.l(22, String.valueOf(kVar.re() ? 1 : 0));
        }
        if (z.k >= 7000) {
            com.byazt.br.l.l(24, String.valueOf(kVar.dm() ? 1 : 0));
        }
        String v = kVar.v();
        if (v == null) {
            str3 = "";
        } else {
            str3 = v.trim();
        }
        com.byazt.br.l.l(18, str3);
        try {
            if (kVar.sl() != null) {
                str4 = kVar.sl().trim();
            }
            com.byazt.br.l.l(13, str4);
        } catch (Exception unused) {
            com.byazt.hd.ax.l("Get oaid from controller failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(@ForbidWrapParam final Context context, final long j, final long j2, final long j3, final p pVar, final boolean z, final com.byazt.cy.st stVar, final String str, final int i, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final com.byazt.kl.mi miVar) {
        q.l();
        if (jf.ix().uj()) {
            com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.hv.l.6
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    boolean jf = dm.iy().jf();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", j);
                    jSONObject.put("is_async", z);
                    jSONObject.put("is_multi_process", stVar.m());
                    jSONObject.put("is_debug", l.st(stVar));
                    jSONObject.put("is_activate_init", jf);
                    jSONObject.put("is_plugin", z.st());
                    jSONObject.put("has_kotlin", l.mi());
                    jSONObject.put("use_mediation", stVar.e());
                    jSONObject.put("is_androidx", l.re());
                    jSONObject.put("host_abi", com.byazt.tg.ix.st());
                    jSONObject.put("minSdkVersion", uh.l(context));
                    jSONObject.put("targetSdkVersion", uh.ix(context));
                    jSONObject.put("ttvideo_plugin_config", true);
                    jSONObject.put("ttvideo_can_use", z.eb());
                    jSONObject.put("is_keva_init_success", com.byazt.iv.vr.ix());
                    jSONObject.put(CrashHianalyticsData.THREAD_NAME, str);
                    jSONObject.put("thread_priority", i);
                    jSONObject.put("is_boost", com.byazt.kb.st.k());
                    jSONObject.put("opt_config", String.valueOf(miVar));
                    jSONObject.put("page_size", com.byazt.iv.qj.c());
                    jSONObject.put("j_fun", Function.class.getName());
                    dm.iy().ix(false);
                    Object objectValue = pluginValueSet.objectValue(9, Object.class);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("main_cost", j);
                    jSONObject2.put("callback_cost", j2);
                    jSONObject2.put("total_cost", j3);
                    if (objectValue != null) {
                        jSONObject2.put("plugin", objectValue);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    pVar.st(jSONObject3, 20L);
                    jSONObject2.put("init", jSONObject3);
                    jSONObject.put("cost", jSONObject2);
                    if (!stVar.e()) {
                        try {
                            Object invoke = AdSettings.class.getMethod("getSDKVersion", null).invoke(null, null);
                            if (invoke instanceof String) {
                                jSONObject.put("baidu_version", invoke);
                            }
                        } catch (Throwable unused) {
                        }
                        try {
                            Object invoke2 = SDKStatus.class.getMethod("getIntegrationSDKVersion", null).invoke(null, null);
                            if (invoke2 instanceof String) {
                                jSONObject.put("gdt_version", invoke2);
                            }
                        } catch (Throwable unused2) {
                        }
                        try {
                            Object invoke3 = Class.forName("com.kwad.sdk.api.KsAdSDK").getMethod("getSDKVersion", null).invoke(null, null);
                            if (invoke3 instanceof String) {
                                jSONObject.put("ks_version", invoke3);
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    Object dm = l.this.dm();
                    if (dm != null) {
                        jSONObject.put("develop_type", dm);
                    }
                    com.byazt.ir.ix ix2 = com.byazt.ir.ix.ix().st("pangle_sdk_init").ix(jSONObject.toString());
                    StringBuilder sb = new StringBuilder();
                    sb.append(j2);
                    return ix2.eb(sb.toString());
                }
            }, "pangle_sdk_init");
        }
    }

    public static boolean st(com.byazt.cy.st stVar) {
        AtomicBoolean atomicBoolean = re;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        boolean z = stVar.dm() && com.byazt.iv.lg.st();
        re = new AtomicBoolean(z);
        return z;
    }

    public boolean st() {
        return this.k;
    }

    public void st(final Context context, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final com.byazt.ls.l lVar) {
        com.byazt.ls.l lVar2;
        SparseArray<Object> sparseArray;
        long elapsedRealtime;
        String name;
        int priority;
        try {
            if (pluginValueSet != null) {
                try {
                    sparseArray = pluginValueSet.sparseArray();
                } catch (Throwable th) {
                    th = th;
                    lVar2 = lVar;
                    st(lVar2, th);
                    st(new com.byazt.cy.st(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>()), this.k);
                    return;
                }
            } else {
                sparseArray = new SparseArray<>();
            }
            final com.byazt.cy.st stVar = new com.byazt.cy.st(sparseArray);
            jf.st(context);
            try {
                elapsedRealtime = pluginValueSet.longValue(1, SystemClock.elapsedRealtime());
            } catch (Exception unused) {
                elapsedRealtime = SystemClock.elapsedRealtime();
            }
            if (elapsedRealtime == 0) {
                elapsedRealtime = SystemClock.elapsedRealtime();
            }
            final long j = elapsedRealtime;
            final p st2 = p.st("duration");
            Thread currentThread = Thread.currentThread();
            try {
                name = pluginValueSet.stringValue(2, currentThread.getName());
            } catch (Exception unused2) {
                name = currentThread.getName();
            }
            final String str = name;
            try {
                priority = pluginValueSet.intValue(3, currentThread.getPriority());
            } catch (Exception unused3) {
                priority = currentThread.getPriority();
            }
            final int i = priority;
            ix(pluginValueSet);
            if (this.k) {
                st(lVar);
                return;
            }
            dm.iy().ek();
            st(stVar, pluginValueSet);
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            st(pluginValueSet);
            st2.st("init_thread_cost", SystemClock.elapsedRealtime() - elapsedRealtime2);
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (z.l) {
                com.byazt.zx.l.st("m_s");
                com.byazt.zx.l.st("device_info");
                com.byazt.zx.l.st("adapter_dex");
            }
            st2.st("init_autoservice_cost", SystemClock.elapsedRealtime() - elapsedRealtime3);
            final long elapsedRealtime4 = SystemClock.elapsedRealtime() - j;
            st2.ix("sync_cost");
            com.byazt.id.v.ix.sl().execute(new Runnable() { // from class: com.byazt.hv.l.1
                @Override // java.lang.Runnable
                public void run() {
                    st2.ix("async_wait_cost");
                    if (l.this.st(context, stVar, lVar, st2)) {
                        st2.ix("async_done_cost");
                        long elapsedRealtime5 = SystemClock.elapsedRealtime() - j;
                        st2.st();
                        l.this.st(context, elapsedRealtime4, elapsedRealtime5, SystemClock.elapsedRealtime() - j, st2, true, stVar, str, i, pluginValueSet, jf.ix().we());
                    }
                }
            });
            com.byazt.id.mi.st(-1);
            com.byazt.zy.ix.st();
            com.byazt.id.mi.ix(new com.byazt.id.lg("init Async") { // from class: com.byazt.hv.l.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (l.this.eb.get()) {
                            return;
                        }
                        l.this.eb.set(true);
                        re.st();
                        com.byazt.iv.sl.l();
                        com.byazt.mw.st.st(false);
                        com.byazt.hmk.ix.st(context);
                        com.byazt.hmk.ix.ix();
                        com.byazt.pfb.st.st().registerReceiver(context);
                        com.byazt.ox.l.eb().re();
                    } catch (Throwable th2) {
                        com.byazt.hd.ax.ix("Init sync exception: ".concat(String.valueOf(th2)));
                    }
                }
            });
            q.st = true;
        } catch (Throwable th2) {
            th = th2;
            lVar2 = lVar;
        }
    }

    private void st(@ForbidWrapParam com.byazt.ls.l lVar, Throwable th) {
        if (lVar != null) {
            r2 = th != null ? th.getMessage() : null;
            if (r2 == null) {
                r2 = "init error";
            }
            lVar.st(1, com.byazt.kz.eb.st().st(false).st(4000).st(r2).ix());
            com.byazt.hd.ax.l("TTAdSdk", " init fail, msg = ", r2);
        }
        if (z.k < 7300) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("message", r2);
                Boolean bool = Boolean.TRUE;
                jSONObject.putOpt("is_plugin", bool);
                jSONObject.putOpt("api", bool);
                jSONObject.putOpt("install_version", 7421);
                jSONObject.putOpt("code", 4000);
                com.byazt.vl.ax.st().st("init", jSONObject, th);
            } catch (Throwable unused) {
            }
        }
        this.k = false;
    }

    private void st(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            com.byazt.oz.st.st();
        } catch (Exception unused) {
        }
    }

    private void st(com.byazt.ls.l lVar) {
        com.byazt.eb.st.st();
        if (lVar != null) {
            lVar.st(8001, com.byazt.kz.eb.st().st(true).st(com.byazt.kz.k.st().st(20, com.byazt.id.v.ix.lg()).st(23, l()).ix()).ix());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(@ForbidWrapParam Context context, @ForbidWrapParam com.byazt.cy.st stVar, @ForbidWrapParam com.byazt.ls.l lVar, p pVar) {
        if (this.k) {
            st(lVar);
            return false;
        }
        try {
        } catch (Throwable th) {
            st(lVar, th);
        }
        if (com.byazt.kb.st.l()) {
            st(lVar, new Exception("load maparmor fail"));
            return false;
        }
        st(context, stVar, pVar);
        this.k = true;
        ix(stVar);
        st(context, stVar);
        pVar.ix("async_init_cost");
        com.byazt.ze.st ix2 = com.byazt.iv.dw.ix();
        if (ix2 != null) {
            ix2.initPglCryptUtils();
        }
        pVar.ix("armor_load_cost");
        com.byazt.hd.ax.k("TTAdSdk", "Init done finish: 7421");
        st(lVar);
        st(stVar, this.k);
        return true;
    }

    private void st(@ForbidWrapParam Context context, @ForbidWrapParam com.byazt.cy.st stVar, p pVar) {
        try {
            if (st(stVar)) {
                com.byazt.iv.jf.st();
                com.byazt.k.l.st();
                com.byazt.kf.st.st();
                com.byazt.br.l.ix();
            }
        } catch (Throwable unused) {
        }
        pVar.ix("debug_set_cost");
        com.byazt.zq.k.st(context);
        pVar.ix("web_dir_cost");
        com.byazt.jt.st.st((ThreadPoolExecutor) com.byazt.id.mi.st());
        pVar.ix("thread_pool_cost");
        com.byazt.fo.ix.st(stVar.m());
        if (stVar.m()) {
            com.byazt.zq.ix.st();
            dm.iy().mp();
        } else {
            com.byazt.zq.ix.ix();
        }
        pVar.ix("multi_cost");
        com.byazt.fo.ix.st(context, null);
        com.byazt.x.st.st(context);
        pVar.ix("video_config_cost");
        q.eb();
        pVar.ix("dyna_init_cost");
        com.byazt.iv.dw.l();
        pVar.ix("armor_init_cost");
    }

    private void st(@ForbidWrapParam com.byazt.cy.st stVar, @ForbidWrapParam PluginValueSet pluginValueSet) {
        ix(stVar, pluginValueSet);
        q.k();
        com.byazt.vl.ix.ix();
        try {
            com.byazt.gx.eb.st();
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        if (stVar.m()) {
            com.byazt.iv.vr.st();
        }
        com.byazt.eb.l.st().st(stVar.m());
    }

    private void st(@ForbidWrapParam final Context context, @ForbidWrapParam final com.byazt.cy.st stVar) {
        com.byazt.id.mi.st(new com.byazt.id.lg("init sync") { // from class: com.byazt.hv.l.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.byazt.ln.lg.eb();
                    com.byazt.kl.v ix2 = jf.ix();
                    if (!ix2.za()) {
                        synchronized (ix2) {
                            try {
                                if (!ix2.za()) {
                                    ix2.st();
                                }
                            } finally {
                            }
                        }
                    }
                    l.this.st(stVar.m(), context, true, 10000L);
                    com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.hv.l.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (dm.iy().wy()) {
                                return;
                            }
                            com.byazt.hmk.ix.l();
                        }
                    }, com.igexin.push.config.c.l);
                    com.byazt.fo.ix.st(com.byazt.xn.eb.st().ix().re());
                    com.byazt.vl.ix.st(context, stVar.m());
                    com.byazt.ln.ix.l();
                    y.l();
                    com.byazt.hh.eb.st();
                    com.byazt.x.st.st(com.byazt.nf.m.st(0));
                    if (ix2.iy()) {
                        final com.byazt.us.st st2 = com.byazt.nf.m.st(1);
                        com.byazt.id.mi.ix(new com.byazt.id.lg("preloadTTVideo") { // from class: com.byazt.hv.l.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                com.byazt.hi.ix.st().preloadTTVideo(context, st2.getOtherCacheDir(), 52428800, com.byazt.nf.m.ix(), com.byazt.nf.m.l(), l.st(stVar));
                            }
                        });
                    }
                    com.byazt.iv.sl.v();
                    q.st(context);
                    com.byazt.id.mi.st(true);
                    com.byazt.id.mi.st(new com.byazt.gl.st());
                    com.byazt.on.ix.st();
                    com.byazt.iv.sl.st(context);
                    com.byazt.zy.ix.l(context);
                    com.byazt.iv.sl.re(context);
                    com.byazt.zm.k.st(context);
                    if (Build.VERSION.SDK_INT >= 29) {
                        try {
                            com.byazt.hd.jf.st();
                            com.byazt.hd.e.st(new com.byazt.nf.eb());
                        } catch (Exception unused) {
                        }
                    }
                    com.byazt.iv.ek.st();
                    com.byazt.iv.lg.st(stVar);
                    com.byazt.iv.dw.st();
                    com.byazt.khm.st.st().st(context);
                    j.st();
                    com.byazt.nu.ix.st();
                } catch (Throwable th) {
                    com.byazt.hd.ax.ix("TTAdSdk", "Unexpected asyn init error: ".concat(String.valueOf(th)));
                }
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final boolean z, @ForbidWrapParam final Context context, final boolean z2, long j) {
        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.hv.l.4
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.qd.ix.st();
                if (!z) {
                    com.byazt.kl.dm.st(jf.ix()).l();
                } else if (com.byazt.hd.q.st(context)) {
                    com.byazt.kl.dm.st(jf.ix()).l();
                    com.byazt.hd.ax.st("TTAdSdk", "Load setting in main process");
                }
                if (z2) {
                    com.byazt.vl.ix.k();
                }
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(@ForbidWrapParam final Context context, final long j, final long j2, final long j3, final p pVar, final boolean z, final com.byazt.cy.st stVar, final String str, final int i, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final com.byazt.kl.mi miVar) {
        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.hv.l.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    l.this.ix(context, j, j2, j3, pVar, z, stVar, str, i, pluginValueSet, miVar);
                } catch (Throwable unused) {
                }
            }
        }, 5000L);
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix2 = com.byazt.n.st.st(sparseArray).ix();
        switch (ix2.intValue(-99999987)) {
            case -999002:
                return Boolean.valueOf(st());
            case -999001:
                st((Context) ix2.objectValue(-998000, Context.class), ix2, new com.byazt.ls.l((Function) ix2.objectValue(15, Function.class)));
                return null;
            case -999000:
                return this.l;
            default:
                return null;
        }
    }
}
