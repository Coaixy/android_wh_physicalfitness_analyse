package com.byazt.fq;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.n;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.yfanads.android.libs.utils.DeviceUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 268, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public static volatile boolean st = false;

    public static void ix(n nVar, long j) {
        if (nVar == null) {
            return;
        }
        nVar.l(j);
    }

    public static void k(n nVar, long j) {
        if (nVar != null) {
            nVar.e(System.currentTimeMillis() - j);
        }
    }

    public static void l(n nVar, long j) {
        if (nVar == null) {
            return;
        }
        nVar.v(j);
    }

    public static void st(Context context, n nVar, zw zwVar, boolean z, long j) {
        if (context == null || zwVar == null || nVar == null || !jf.ix().uj()) {
            return;
        }
        boolean z2 = nVar.k() == 1;
        boolean z3 = nVar.dm() == 1;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("splash_load_type", nVar.st());
            jSONObject.put("server_load_type", nVar.ix());
            jSONObject.put("tmax_type", nVar.y());
            if (z) {
                jSONObject.put("splash_final_type", DeviceUtils.SP_NAME);
            } else {
                jSONObject.put("splash_final_type", "real_time_ad");
            }
            jSONObject.put("active_type", nVar.l());
            jSONObject.put("splash_creative_type", nVar.k());
            if (nVar.p() > 0) {
                if (nVar.p() == 22) {
                    jSONObject.put("check_cloud_error_code", nVar.qj());
                }
                jSONObject.put("splash_get_cache_error_code", nVar.p());
            }
            if (z2) {
                if (z3) {
                    jSONObject.put("cache_image_duration", nVar.mi());
                } else {
                    jSONObject.put("download_image_duration", nVar.re());
                    jSONObject.put("download_client_start_time", nVar.e());
                    jSONObject.put("download_net_time", nVar.iy());
                    jSONObject.put("download_client_end_time", nVar.f());
                    jSONObject.put("img_conttype", nVar.gi());
                    jSONObject.put("img_net_bframe_time", nVar.z());
                    jSONObject.put("img_net_aframe_time", nVar.ab());
                }
                if (!z) {
                    jSONObject.put("client_start_time", nVar.sl());
                    jSONObject.put("network_time", nVar.t());
                    jSONObject.put("sever_time", nVar.ax());
                    jSONObject.put("client_end_time", nVar.ek());
                }
                jSONObject.put("load_duration", nVar.eb());
                jSONObject.put("image_resolution", nVar.m());
                jSONObject.put("image_cachetype", nVar.dm());
                jSONObject.put("image_size", nVar.lg());
            }
            if (nVar.x() > 0) {
                jSONObject.put("real_user_duration", j - nVar.x());
            }
            jSONObject.put("sdk_parallel_load", 1);
            jSONObject.put("switch_thread_time", nVar.c());
            jSONObject.put("on_call_back_time", nVar.dw());
            jSONObject.put("load_suc_time", nVar.wy());
            jSONObject.put("is_boost", com.byazt.kb.st.k());
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.zc.k.st(zwVar, "splash_ad", "splash_ad_loadtime", j - nVar.g(), jSONObject);
    }

    public static void ix(zw zwVar, com.byazt.xo.k kVar) {
        if (zwVar == null || kVar == null || !jf.ix().uj()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_material_duration", kVar.k());
            jSONObject.put("load_resource_duration", kVar.eb());
            jSONObject.put("render_duration", kVar.re());
            jSONObject.put("ren_seq", kVar.ix());
            jSONObject.put("real_ren_seq", kVar.l());
            jSONObject.put("final_t", kVar.dm() ? DeviceUtils.SP_NAME : "real_time_ad");
            jSONObject.put("load_t", kVar.lg());
            jSONObject.put("meta_load_Optimization", zwVar.co());
            jSONObject.put("serial_render", kVar.m());
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.zc.k.l(zwVar, "splash_ad", "splash_total_duration", kVar.mi(), jSONObject);
    }

    public static void st(n nVar) {
        if (nVar == null) {
            return;
        }
        nVar.st(System.currentTimeMillis() - nVar.g());
    }

    public static void st(n nVar, n nVar2) {
        if (nVar == null || nVar2 == null) {
            return;
        }
        nVar.sl(System.currentTimeMillis());
        nVar2.sl(System.currentTimeMillis());
        if (q.l.get()) {
            nVar.l(0);
            nVar2.l(0);
            q.l.set(false);
        } else {
            nVar.l(1);
            nVar2.l(1);
        }
    }

    public static void st(n nVar, long j) {
        if (nVar == null) {
            return;
        }
        nVar.ix(j);
    }

    public static void st(n nVar, com.byazt.xo.dm dmVar) {
        if (nVar == null || dmVar == null) {
            return;
        }
        if (dmVar.eb()) {
            nVar.k(2);
        } else {
            nVar.k(1);
        }
    }

    public static void st(n nVar, boolean z) {
        if (nVar == null) {
            return;
        }
        if (z) {
            nVar.eb(1);
        } else {
            nVar.eb(2);
        }
    }

    public static void st(n nVar, com.byazt.tp.ix ixVar, Map<String, String> map) {
        if (ixVar == null || nVar == null) {
            return;
        }
        int ix = ixVar.ix();
        if (nVar.lg() == 0.0d) {
            nVar.st(ix / 1024.0f);
        }
        Bitmap st2 = ixVar.st();
        if (st2 != null && TextUtils.isEmpty(nVar.m())) {
            nVar.st(st2.getWidth() + "X" + st2.getHeight());
        }
        if (map == null || map.size() <= 0 || nVar.v() != null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (Exception unused) {
                }
            }
        }
        nVar.st(jSONObject);
    }

    public static void st(n nVar, com.byazt.xo.re reVar) {
        if (nVar == null || reVar == null) {
            return;
        }
        long re = reVar.re();
        long dm = reVar.dm();
        long mi = reVar.mi();
        long lg = reVar.lg();
        nVar.k(re);
        nVar.eb(mi);
        nVar.re(dm);
        nVar.mi(lg);
    }

    public static void st(zw zwVar, n nVar, com.byazt.xo.dm dmVar) {
        if (zwVar == null || nVar == null || dmVar == null || dmVar.eb() || nVar.dm() == 1 || !jf.ix().uj()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("image_size", nVar.lg());
            jSONObject.put("image_resolution", nVar.m());
            jSONObject.put("download_client_start_time", nVar.e());
            jSONObject.put("download_net_time", nVar.iy());
            jSONObject.put("download_client_end_time", nVar.f());
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.zc.k.st(zwVar, "splash_ad", "download_image_duration", System.currentTimeMillis() - nVar.q(), jSONObject);
    }

    public static void st(n nVar, com.byazt.xo.dm dmVar, long j) {
        if (nVar == null || dmVar == null) {
            return;
        }
        long mi = dmVar.mi();
        nVar.m(j - mi);
        nVar.g(dmVar.dm() - mi);
    }

    public static void st(boolean z, zw zwVar, com.byazt.cy.ix ixVar, final com.byazt.xo.mi miVar) {
        if (ixVar == null || miVar == null) {
            return;
        }
        final com.byazt.ir.ix st2 = st(ixVar, z ? 4 : 3, zwVar);
        if (st2 == null) {
            return;
        }
        com.byazt.vl.ax.st().l(new com.byazt.lvb.st() { // from class: com.byazt.fq.mi.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                int i;
                int i2;
                JSONObject jSONObject = new JSONObject();
                com.byazt.xo.mi miVar2 = com.byazt.xo.mi.this;
                if (miVar2 != null) {
                    i = miVar2.mi();
                    i2 = com.byazt.xo.mi.this.k();
                } else {
                    i = 1;
                    i2 = -1;
                }
                try {
                    jSONObject.put("if_have_cache", i);
                    jSONObject.put("if_have_rt_ads", i2);
                } catch (Throwable unused) {
                }
                return st2.ix(jSONObject.toString());
            }
        });
    }

    private static com.byazt.ir.ix st(com.byazt.cy.ix ixVar, int i, zw zwVar) {
        String str;
        String str2;
        String str3;
        if (zwVar != null) {
            str = zwVar.yj();
            str3 = zwVar.oe();
            str2 = uh.e(zwVar);
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = uh.lg();
        }
        com.byazt.ir.ix l = com.byazt.ir.ix.ix().re(str2).st(i).l(ixVar.k());
        if (str != null) {
            l.k(str);
        }
        if (str3 != null) {
            l.dm(str3);
        }
        return l;
    }

    public static void st(final com.byazt.cy.ix ixVar, final long j) {
        if (ixVar == null) {
            return;
        }
        com.byazt.vl.ax.st().st(new com.byazt.lvb.st() { // from class: com.byazt.fq.mi.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("publisher_timeout_control", j);
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st(3).l(ixVar.k()).re(uh.lg()).ix(jSONObject.toString());
            }
        });
    }

    public static void st(n nVar, com.byazt.xo.dm dmVar, long j, zw zwVar) {
        if (dmVar == null || nVar == null || zwVar == null) {
            return;
        }
        if (!dmVar.eb()) {
            dm.st(j, false, true, zwVar, 0L, "loadSuccess");
            if (!dmVar.re()) {
                st(nVar, SystemClock.elapsedRealtime() - j);
                com.byazt.zc.k.st(zwVar, "splash_ad", SystemClock.elapsedRealtime() - j);
            } else {
                ix(nVar, SystemClock.elapsedRealtime() - j);
            }
        }
        st(nVar, dmVar.re());
        st(nVar, dmVar.k(), dmVar.lg());
        st(nVar, dmVar, System.currentTimeMillis());
        st(nVar, dmVar.t());
    }

    public static void st(n nVar, String str) {
        if (nVar == null) {
            return;
        }
        nVar.ix(str);
    }

    public static void st(boolean z, zw zwVar, com.byazt.cy.ix ixVar, final boolean z2, final boolean z3) {
        if (zwVar == null || ixVar == null) {
            return;
        }
        final com.byazt.ir.ix st2 = st(ixVar, z ? 4 : 3, zwVar);
        if (st2 == null) {
            return;
        }
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.fq.mi.3
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!z3) {
                        jSONObject.put("image_CacheType", z2 ? 1 : 2);
                    }
                } catch (Throwable unused) {
                }
                return st2.ix(jSONObject.toString());
            }
        });
    }

    public static void st(boolean z, zw zwVar, com.byazt.cy.ix ixVar) {
        if (zwVar == null || ixVar == null) {
            return;
        }
        final com.byazt.ir.ix st2 = st(ixVar, z ? 4 : 3, zwVar);
        if (st2 == null) {
            return;
        }
        com.byazt.vl.ax.st().k(new com.byazt.lvb.st() { // from class: com.byazt.fq.mi.4
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.this;
            }
        });
    }

    public static void st(zw zwVar, com.byazt.xo.k kVar) {
        if (kVar == null || zwVar == null || !jf.ix().uj()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_control", kVar.st());
            jSONObject.put("render_sequence", kVar.ix());
            jSONObject.put("real_render_sequence", kVar.l());
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.zc.k.ix(zwVar, "splash_ad", "splash_render_duration", kVar.re(), jSONObject);
    }

    public static void st(zw zwVar, com.byazt.xo.k kVar, com.byazt.xo.lg lgVar) {
        if (zwVar == null || lgVar == null) {
            return;
        }
        if (a.st(zwVar) == 1) {
            com.byazt.uk.st.st("Splash_FullLink", "自渲染 ");
            kVar.l(99);
        } else if (lgVar.ix()) {
            com.byazt.uk.st.st("Splash_FullLink", "模版兜底 ");
            kVar.l(99);
        } else {
            int ix = a.ix(zwVar);
            com.byazt.uk.st.st("Splash_FullLink", "模版渲染 ".concat(String.valueOf(ix)));
            kVar.l(ix);
        }
    }

    public static void st(n nVar, n nVar2, rt rtVar, int i, int i2) {
        if (nVar == null || nVar2 == null) {
            return;
        }
        nVar.st(i);
        nVar.ix(i2);
        nVar.ek(rtVar.dm);
        nVar2.st(i);
        nVar2.ix(i2);
        nVar2.ek(rtVar.dm);
    }

    public static void st(n nVar, int i) {
        if (nVar == null || nVar.y() >= i) {
            return;
        }
        nVar.mi(i);
    }

    public static void st(int i, zw zwVar, String str, int i2) {
        if (i == 2) {
            if (st) {
                return;
            } else {
                st = true;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_type", i);
            if (i == 1) {
                jSONObject.put("show_cnt", i2);
            }
            com.byazt.zc.k.k(zwVar, str, jSONObject);
        } catch (JSONException unused) {
        }
    }
}
