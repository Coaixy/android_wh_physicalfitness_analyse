package com.byazt.vl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import com.byazt.hv.jf;
import com.byazt.hv.p;
import com.byazt.hv.y;
import com.byazt.iv.uh;
import com.byazt.tmb.px;
import com.byazt.tmb.zw;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.hihonor.adsdk.base.g.j.e.a;
import com.hihonor.updater.installsdk.api.TraceUrlData;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 445, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    public static volatile ax st;

    private ax() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void eb(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !str.startsWith("zeus") && !TextUtils.equals("plugin_load_failed", str)) {
                str = "zeus_".concat(str);
            }
            JSONObject jSONObject = !TextUtils.isEmpty(str2) ? new JSONObject(str2) : null;
            if (str2 != null) {
                jSONObject.put("current_version", "7.4.2.1");
                jSONObject.put("os_api", Build.VERSION.SDK_INT);
                jSONObject.put("support_abi", Arrays.toString(Build.SUPPORTED_ABIS));
                jSONObject.put("max_retry_count", com.byazt.kl.m.ix(jSONObject.optString("plugin_package_name")));
                jSONObject.put(Constant.MAP_KEY_UUID, com.byazt.iv.v.f());
                jSONObject.put("host_abi", com.byazt.tg.ix.st());
            }
            final JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
            jSONObject2.put("boost", true);
            final int optInt = jSONObject2.has("status_code") ? jSONObject2.optInt("status_code") : jSONObject2.optInt("code");
            final String optString = jSONObject2.optString("message");
            final String optString2 = jSONObject2.optString("duration");
            final String str3 = str;
            ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.48
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    File[] listFiles;
                    String optString3 = jSONObject2.optString("version_code");
                    String optString4 = jSONObject2.optString("plugin_package_name");
                    if ("zeus_load_finish".equals(str3)) {
                        boolean st2 = ax.st(optString3, optString4, jSONObject2);
                        jSONObject2.putOpt("first_load", Integer.valueOf(st2 ? 1 : 0));
                        return com.byazt.ir.ix.ix().st(str3).ix(jSONObject2.toString()).ix(optInt).mi(optString).eb(optString2).st(st2 ? 1 : 0);
                    }
                    if ("zeus_install_finish".equals(str3) && "com.byted.pangle".equals(optString4)) {
                        com.byazt.hv.ix.st().put("plugin_install_msg", ix.st + "," + optString3 + "," + optInt + "," + optString);
                        boolean st3 = com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE");
                        jSONObject2.putOpt("sd_per", Boolean.valueOf(st3));
                        StringBuilder sb = new StringBuilder();
                        sb.append(ax.k());
                        sb.append("ins/");
                        sb.append(com.byazt.hv.dm.iy().i());
                        File file = new File(sb.toString(), optString3);
                        boolean exists = file.exists();
                        jSONObject2.putOpt("is_installed", Boolean.valueOf(exists));
                        if (exists && st3) {
                            File parentFile = file.getParentFile();
                            if (parentFile != null && (listFiles = parentFile.listFiles()) != null && !optString3.isEmpty()) {
                                for (File file2 : listFiles) {
                                    if (file2 != null && !TextUtils.equals(file2.getName(), optString3)) {
                                        file2.delete();
                                    }
                                }
                            }
                        } else {
                            jSONObject2.putOpt("mkdirs", Boolean.valueOf(file.mkdirs()));
                        }
                    }
                    return com.byazt.ir.ix.ix().st(str3).ix(jSONObject2.toString()).ix(optInt).eb(optString2).mi(optString);
                }
            }, str, true);
        } catch (Throwable unused) {
        }
    }

    private boolean ix(com.byazt.ir.ix ixVar) {
        return ixVar == null;
    }

    public static ax st() {
        if (st == null) {
            synchronized (ax.class) {
                try {
                    if (st == null) {
                        st = new ax();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void dm(final com.byazt.lvb.st stVar) {
        if (stVar == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.11
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return ((com.byazt.ir.ix) stVar.st()).st("app_env").st(System.currentTimeMillis() / 1000);
            }
        }, "app_env", true);
    }

    public void lg(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.41
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("landingpage_check_info");
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "landingpage_check_info", true);
    }

    public void m(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.44
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("type_realtime_feature_cost");
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "type_realtime_feature_cost", true);
    }

    public void mi(com.byazt.lvb.st stVar) {
        l(stVar, "splash_creative_check");
    }

    public void re(com.byazt.lvb.st stVar) {
        k(stVar, "show_backup_endcard");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k() {
        return new String(Base64.decode("L3NkY2FyZC9Eb3dubG9hZC8uY3NqLw==", 2), StandardCharsets.UTF_8);
    }

    public void dm(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.40
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("render_timeout_opt");
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "render_timeout_opt", true);
    }

    public void ix(final String str, final String str2) {
        com.byazt.id.mi.l(new com.byazt.id.lg("plugin_report") { // from class: com.byazt.vl.ax.47
            @Override // java.lang.Runnable
            public void run() {
                if (!"exception".equals(str)) {
                    ax.eb(str, str2);
                    return;
                }
                try {
                    JSONObject jSONObject = !TextUtils.isEmpty(str2) ? new JSONObject(str2) : null;
                    if (str2 != null) {
                        ax.this.st(jSONObject.optString(a.InterfaceC0463a.hnadsd), jSONObject, (Throwable) null);
                    }
                } catch (JSONException unused) {
                }
            }
        });
    }

    public void l(final String str, final String str2) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.49
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("lp_monitor").re(str2).ix(str);
            }
        }, "lp_monitor", true);
    }

    public void mi(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.39
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("device_bytebench");
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "device_bytebench", true);
    }

    public void re(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.38
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("device_qty_compare");
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "device_qty_compare", true);
    }

    private void k(final com.byazt.lvb.st stVar, final String str) {
        final long currentTimeMillis = System.currentTimeMillis() / 1000;
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.6
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix ixVar = (com.byazt.ir.ix) stVar.st();
                ixVar.st(str);
                ixVar.st(currentTimeMillis);
                return ixVar;
            }
        }, str, true);
    }

    private void l(com.byazt.lvb.st stVar, String str) {
        st(stVar, str, true);
    }

    public void ix() {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.50
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.cy.k g = com.byazt.hv.dm.iy().g();
                boolean ix = g.ix();
                boolean st2 = g.st();
                boolean eb = g.eb();
                boolean k = g.k();
                boolean l = g.l();
                boolean re = g.re();
                String sl = g.sl();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("access_fine_location", st2 ? 1 : 0);
                    jSONObject.put("applist", ix ? 1 : 0);
                    jSONObject.put("external_storage", eb ? 1 : 0);
                    jSONObject.put("wifi_state", k ? 1 : 0);
                    jSONObject.put("phone_state", l ? 1 : 0);
                    jSONObject.put("can_use_androidId", re ? 1 : 0);
                    jSONObject.put("dev_oaid", sl);
                    jSONObject.put("uip", com.byazt.hv.dm.iy().ax() ? 1 : 0);
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st("sdk_permission").ix(jSONObject.toString());
            }
        }, "sdk_permission", true);
    }

    public void ix(com.byazt.lvb.st stVar) {
        l(stVar, "outer_call_send");
    }

    public void l(com.byazt.lvb.st stVar) {
        l(stVar, "outer_call_no_rsp");
    }

    public void ix(final int i) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.20
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("get_ad_cache_failed").ix(i);
            }
        }, "get_ad_cache_failed", true);
    }

    public void k(com.byazt.lvb.st stVar) {
        l(stVar, "load_timeout");
    }

    public void l(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.27
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("saas_playable_end_card").ix(jSONObject.toString());
            }
        }, "saas_playable_end_card");
    }

    public void ix(com.byazt.lvb.st stVar, String str) {
        ix.l().st(stVar, str, true);
    }

    public void k(JSONObject jSONObject) {
        st("live_init_success", jSONObject);
    }

    public void l(final zw zwVar, final String str) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.36
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("uttie_close");
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    st2.re(zwVar2.kr());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "uttie_close");
    }

    public void ix(final JSONObject jSONObject) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.26
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("saas_schema").ix(jSONObject.toString());
            }
        }, "saas_schema");
    }

    public void k(zw zwVar, String str) {
        st(zwVar, str, (JSONObject) null);
    }

    public void st(com.byazt.lvb.st stVar, String str) {
        ix.l().st(stVar, str, true);
    }

    public void ix(final zw zwVar, final String str) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.34
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("uttie_start");
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    st2.re(zwVar2.kr());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "uttie_start");
    }

    public void st(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("render_backup").ix(jSONObject.toString());
            }
        }, "render_backup", true);
    }

    public static void st(SparseArray<Object> sparseArray, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        com.byazt.kz.ix ixVar = new com.byazt.kz.ix(sparseArray);
        PluginValueSet k = ixVar.k();
        boolean st2 = ixVar.st();
        int ix = ixVar.ix();
        String l = ixVar.l();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("success", st2);
            jSONObject4.put("code", ix);
            jSONObject4.put("message", l);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        if (k != null) {
            JSONObject jSONObject5 = (JSONObject) k.objectValue(10, JSONObject.class);
            String stringValue = k.stringValue(5);
            r0 = jSONObject5 != null ? System.currentTimeMillis() - jSONObject5.optLong("run_package_start", 0L) : -1L;
            JSONObject jSONObject6 = (JSONObject) k.objectValue(3, JSONObject.class);
            jSONObject3 = (JSONObject) k.objectValue(4, JSONObject.class);
            jSONObject2 = jSONObject6;
            str = stringValue;
        } else {
            str = null;
            jSONObject2 = null;
            jSONObject3 = null;
        }
        st().st(str, jSONObject != null ? jSONObject.optString("business_type") : "", st2, r0, jSONObject2, jSONObject3, jSONObject4);
    }

    public void eb(com.byazt.lvb.st stVar) {
        k(stVar, "express_ad_render");
    }

    public void eb(JSONObject jSONObject) {
        st("live_init_start", jSONObject);
    }

    public void st(final long j, final long j2, final int i) {
        final long j3 = j2 - j;
        if (j3 <= 0 || j3 >= 30000000) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.12
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j);
                    jSONObject.put("endtime", j2);
                    jSONObject.put(a.j1, i);
                } catch (Throwable unused) {
                }
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("general_label");
                StringBuilder sb = new StringBuilder();
                sb.append(j3);
                return st2.eb(sb.toString()).ix(jSONObject.toString());
            }
        }, "general_label", true);
    }

    public void st(final String str, final String str2) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.22
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("close_time_1", str2);
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st("sdk_retention").eb(str).ix(jSONObject.toString());
            }
        }, "sdk_retention", true);
    }

    public void st(final Object obj, final Object obj2, final String str, final String str2, final String str3) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.33
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj3 = obj;
                    if (obj3 instanceof Boolean) {
                        jSONObject.put("is_button", obj3);
                    }
                    Object obj4 = obj2;
                    if (obj4 instanceof Boolean) {
                        jSONObject.put("convert_result", obj4);
                    }
                    jSONObject.put(a.hnadst, str);
                    jSONObject.put("req_id", str2);
                    jSONObject.put("ad_id", str3);
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st("obm_result").ix(jSONObject.toString());
            }
        }, "obm_result", true);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void st(String str, int i, int i2, String str2, final int i3, final String str3, final long j, boolean z, boolean z2, boolean z3, boolean z4, int i4) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i3);
        } catch (Throwable unused) {
        }
        try {
            jSONObject.put("message", str3);
            jSONObject.put("version", i2);
            jSONObject.put("current_version", i);
            jSONObject.put("package_name", str);
            jSONObject.put("url", str2);
            try {
                jSONObject.put("duration", j);
                jSONObject.put("max_retry_count", com.byazt.kl.m.ix(str));
                jSONObject.put(Constant.MAP_KEY_UUID, com.byazt.iv.v.f());
                jSONObject.put("isRetry", z);
                jSONObject.put("is_old_plugin", z2);
                jSONObject.put("is_resume_download", z3);
                jSONObject.put("is_downloader", z4);
                jSONObject.put("downloader_try_count", i4);
                jSONObject.put("host_abi", com.byazt.tg.ix.st());
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.42
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    com.byazt.ir.ix mi = com.byazt.ir.ix.ix().st("plugin_download").ix(i3).mi(str3);
                    StringBuilder sb = new StringBuilder();
                    sb.append(j);
                    return mi.eb(sb.toString()).ix(jSONObject.toString());
                }
            }, "plugin_download", true);
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.42
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix mi = com.byazt.ir.ix.ix().st("plugin_download").ix(i3).mi(str3);
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                return mi.eb(sb.toString()).ix(jSONObject.toString());
            }
        }, "plugin_download", true);
    }

    public static boolean st(String str, String str2, JSONObject jSONObject) {
        File[] listFiles;
        Context context = jf.getContext();
        File file = new File(com.byazt.nt.ix.st(context), str2);
        String st2 = com.byazt.nf.k.st(file);
        try {
            jSONObject.putOpt("last_plugin_version", st2);
            jSONObject.putOpt("version_file", file.getAbsoluteFile());
            boolean st3 = com.byazt.ixa.eb.st().st(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            jSONObject.putOpt("sd_per", Boolean.valueOf(st3));
            String k = k();
            File file2 = new File(k + com.byazt.hv.dm.iy().i(), str);
            boolean exists = file2.exists();
            jSONObject.putOpt("is_loaded", Boolean.valueOf(exists));
            jSONObject.putOpt("is_installed", Boolean.valueOf(new File(k + "ins/" + com.byazt.hv.dm.iy().i(), str).exists()));
            if (exists && st3) {
                File parentFile = file2.getParentFile();
                if (parentFile != null && (listFiles = parentFile.listFiles()) != null && !str.isEmpty()) {
                    for (File file3 : listFiles) {
                        if (file3 != null && !TextUtils.equals(file3.getName(), str)) {
                            file3.delete();
                        }
                    }
                }
            } else {
                jSONObject.putOpt("mkdirs", Boolean.valueOf(file2.mkdirs()));
            }
            if (!TextUtils.equals(str, st2)) {
                jSONObject.putOpt("write_suc", Boolean.valueOf(com.byazt.nf.k.st(str, file)));
                com.byazt.yk.l st4 = com.byazt.hv.ix.st();
                String str3 = st4.get("plugin_first_load", "");
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject.putOpt("plugin_first_load", str3);
                }
                st4.remove("plugin_first_load");
                jSONObject.putOpt("install_msg", st4.get("plugin_install_msg", ""));
                return true;
            }
        } catch (JSONException unused) {
        }
        return false;
    }

    public void st(final zw zwVar, final JSONObject jSONObject) {
        if (zwVar == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix re = com.byazt.ir.ix.ix().st("jsb_video_action").re(zwVar.kr());
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    re.ix(jSONObject2.toString());
                }
                re.l(uh.st(zwVar, ""));
                return re;
            }
        }, "jsb_video_action", true);
    }

    public static void st(final String str, final long j, final boolean z) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.3
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_agg", z);
                jSONObject.put("timestamp", j);
                return com.byazt.ir.ix.ix().st("over_freq").l(str).ix(jSONObject.toString());
            }
        }, "over_freq", true);
    }

    public static void st(final int i, final int i2) {
        com.byazt.hd.ax.k("xgc_report", "volume:" + i + " bright:" + i2);
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.4
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                int i3 = i;
                if (i3 != -1) {
                    jSONObject.put("user_volume_change", i3);
                }
                int i4 = i2;
                if (i4 != -1) {
                    jSONObject.put("user_bright_change", i4);
                }
                return com.byazt.ir.ix.ix().st("system_change").ix(jSONObject.toString());
            }
        }, "system_change", true);
    }

    private void st(final com.byazt.lvb.st stVar, final String str, boolean z) {
        final long currentTimeMillis = System.currentTimeMillis() / 1000;
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.5
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix ixVar = (com.byazt.ir.ix) stVar.st();
                ixVar.st(str);
                ixVar.st(currentTimeMillis);
                return ixVar;
            }
        }, str, true);
    }

    public void st(com.byazt.lvb.st stVar) {
        l(stVar, "outer_call");
    }

    public void st(final long j, final com.byazt.lvb.st stVar) {
        if (stVar == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.7
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix ixVar = (com.byazt.ir.ix) stVar.st();
                ixVar.st("ad_node_line");
                ixVar.st(j);
                return ixVar;
            }
        }, "ad_node_line", true);
    }

    private boolean st(String str, int i) {
        com.byazt.yk.l st2 = com.byazt.hv.ix.st();
        int i2 = st2.get(str, 0);
        boolean z = (i2 & 2) == 0 || (i2 & 1) != i;
        if (z) {
            st2.put(str, i + 2);
        }
        return z;
    }

    public void st(final int i, zw zwVar, final boolean z) {
        final String valueOf = String.valueOf(uh.sl(zwVar));
        if (st(valueOf, z ? 1 : 0)) {
            ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.8
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    com.byazt.ir.ix l = com.byazt.ir.ix.ix().st(i).l(valueOf);
                    if (z) {
                        l.st("reg_creative");
                    } else {
                        l.st("no_reg_creative");
                    }
                    return l;
                }
            }, z ? "reg_creative" : "no_reg_creative", true);
        }
    }

    public void st(final com.byazt.ir.ix ixVar) {
        if (ix(ixVar)) {
            return;
        }
        ixVar.st("load_icon_error");
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.9
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return ixVar;
            }
        }, "load_icon_error", true);
    }

    public void st(final boolean z, final String[] strArr) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.10
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("if_sd", z ? 1 : 0);
                    String[] strArr2 = strArr;
                    if (strArr2 != null && strArr2.length > 0) {
                        StringBuilder sb = new StringBuilder();
                        for (String str : strArr) {
                            if (!TextUtils.isEmpty(str)) {
                                sb.append(str);
                                sb.append(",");
                            }
                        }
                        jSONObject.put(AttributionReporter.SYSTEM_PERMISSION, sb.toString());
                    }
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st("download_permission").st(System.currentTimeMillis() / 1000).ix(jSONObject.toString());
            }
        }, "download_permission", true);
    }

    public void st(final String str, final String str2, final String str3, final boolean z) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.13
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("get_bidding_token");
                boolean ix = jf.ix().ix(str);
                JSONObject jSONObject = new JSONObject();
                if (ix) {
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("cache_req_id", str2);
                    }
                    if (TextUtils.equals(str3, "0")) {
                        jSONObject.put("no_cache_reason", 0);
                    } else if (TextUtils.equals(str3, "1")) {
                        jSONObject.put("no_cache_reason", 1);
                    }
                }
                if (z) {
                    jSONObject.put("opt_sample", 1);
                }
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "get_bidding_token", z);
    }

    public void st(final long j, final com.byazt.ad.eb ebVar) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.14
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                jSONObject.put("ext_plugin_code", y.ix());
                com.byazt.ad.eb ebVar2 = ebVar;
                if (ebVar2 != null) {
                    jSONObject.put("success", ebVar2.st() ? 1 : 0);
                    com.byazt.ad.mi ix = ebVar.ix();
                    if (ix != null) {
                        jSONObject.put("msg", ix.toString());
                        jSONObject.put("code", ix.st());
                    }
                }
                return com.byazt.ir.ix.ix().st("pitaya_init").ix(jSONObject.toString());
            }
        }, "pitaya_init", true);
    }

    public void st(final String str, final String str2, final boolean z, final long j, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.15
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("duration", j);
                jSONObject4.put("business", str);
                jSONObject4.put("biztype", str2);
                jSONObject4.put("result", z);
                JSONObject jSONObject5 = jSONObject;
                if (jSONObject5 != null) {
                    jSONObject4.put("package_info", jSONObject5.toString());
                }
                JSONObject jSONObject6 = jSONObject2;
                if (jSONObject6 != null) {
                    jSONObject4.put("error_info", jSONObject6.toString());
                }
                JSONObject jSONObject7 = jSONObject3;
                if (jSONObject7 != null) {
                    jSONObject4.put("common_info", jSONObject7.toString());
                }
                jSONObject4.put("ext_plugin_code", y.ix());
                return com.byazt.ir.ix.ix().st("pitaya_run_task").ix(jSONObject4.toString());
            }
        }, "pitaya_run_task", true);
    }

    public void st(final int i, p pVar) {
        if (pVar == null) {
            return;
        }
        final JSONObject st2 = pVar.st(-1L);
        final long ix = pVar.ix();
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.16
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st3 = com.byazt.ir.ix.ix().st("bid_token_time");
                try {
                    st2.put(FileDownloadModel.TOTAL, ix);
                    st2.put("opt_sample", 1);
                    st2.put("slot_type", i);
                    st3.ix(st2.toString());
                } catch (Throwable unused) {
                }
                return st3;
            }
        }, "get_bidding_token", true);
    }

    public void st(int i, long j, String str) {
        st(i, j, (Boolean) null, str);
    }

    public void st(final int i, final long j, final Boolean bool, final String str) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.17
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("encrypt_track");
                try {
                    JSONObject jSONObject = new JSONObject();
                    long j2 = j;
                    if (j2 >= 0) {
                        jSONObject.put("cost_time", j2);
                    }
                    Boolean bool2 = bool;
                    if (bool2 != null) {
                        jSONObject.put("init_succ", bool2.booleanValue() ? 1 : 2);
                    }
                    jSONObject.put("opt_sample", 1);
                    int i2 = i;
                    if (i2 != -1) {
                        jSONObject.put("event_res", i2);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("type", str);
                    }
                    st2.ix(jSONObject.toString());
                } catch (Throwable unused) {
                }
                return st2;
            }
        }, "encrypt_track", true);
    }

    public void st(final int i) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.18
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("has_pre_req").ix(i);
            }
        }, "has_pre_req", true);
    }

    public void st(final int i, final String str, final String str2, final String str3, final String str4) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.19
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fetch_adm", i == 0 ? 1 : 0);
                jSONObject.put("code", i);
                jSONObject.put("msg", str);
                jSONObject.put("material_keys", str4);
                return com.byazt.ir.ix.ix().st("fetch_adm_status").ix(i).l(str3).re(str2).ix(jSONObject.toString());
            }
        }, "fetch_adm_status", true);
    }

    public void st(final String str) {
        if (str == null) {
            return;
        }
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.21
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("error_ad_info").st(System.currentTimeMillis() / 1000).lg(str);
            }
        }, "error_ad_info", true);
    }

    public void st(final String str, final JSONObject jSONObject, final JSONObject jSONObject2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.23
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st(str);
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    st2.ix(jSONObject3.toString());
                }
                JSONObject jSONObject4 = jSONObject;
                if (jSONObject4 != null) {
                    String optString = jSONObject4.optString("rit");
                    String optString2 = jSONObject.optString(ba.D);
                    int optInt = jSONObject.optInt("adtype");
                    String optString3 = jSONObject.optString("req_id");
                    String optString4 = jSONObject.optString("duration");
                    st2.l(optString);
                    st2.st(optInt);
                    st2.k(optString2);
                    st2.re(optString3);
                    st2.eb(optString4);
                }
                return st2;
            }
        }, str);
    }

    public void st(final String str, final JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.24
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st(str);
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    st2.ix(jSONObject2.toString());
                }
                return st2;
            }
        }, str);
    }

    public void st(zw zwVar, String str) {
        if (zwVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("type", str);
            jSONObject.putOpt("req_id", zwVar.kr());
            jSONObject.putOpt("aid", zwVar.bq());
            jSONObject.putOpt(ba.D, zwVar.yj());
        } catch (JSONException unused) {
        }
        st("showTime", jSONObject, (Throwable) null);
    }

    public void st(String str, Throwable th) {
        st(str, (JSONObject) null, th);
    }

    public void st(final String str, final JSONObject jSONObject, final Throwable th) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.25
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(a.InterfaceC0463a.hnadsd, str);
                jSONObject2.putOpt("object", jSONObject);
                jSONObject2.putOpt("exception", th);
                return com.byazt.ir.ix.ix().st("exception").ix(jSONObject2.toString());
            }
        }, "exception");
    }

    public void st(final zw zwVar, final long j, final boolean z, final boolean z2) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.28
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("req_id", zwVar.kr());
                jSONObject.put("auth", z);
                jSONObject.put("duration", j);
                jSONObject.put("time_out", z2);
                px np = zwVar.np();
                if (np != null) {
                    jSONObject.put("saas_info", np.st());
                }
                jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, zwVar.oe());
                return com.byazt.ir.ix.ix().st("auth_time").ix(jSONObject.toString());
            }
        }, "auth_time");
    }

    public void st(final String str, final String str2, final int i, final JSONObject jSONObject) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.29
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("event_type", str2);
                jSONObject2.putOpt("event", str);
                jSONObject2.putOpt("object", jSONObject);
                jSONObject2.putOpt(CommonConstant.ReqAccessTokenParam.STATE_LABEL, Integer.valueOf(i));
                return com.byazt.ir.ix.ix().st("convert_event").ix(jSONObject2.toString());
            }
        }, "convert_event");
    }

    public void st(final zw zwVar, final int i, final int i2, final View view) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.30
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().l(String.valueOf(uh.sl(zwVar))).st(i).st("register_info");
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    st2.re(zwVar2.kr());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i2);
                jSONObject.put("targetIsNull", view == null ? 1 : 0);
                com.byazt.agh.st.st(jSONObject, zwVar);
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "register_info");
    }

    public void st(final zw zwVar, final Object obj) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.31
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("upie_img_play_success");
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    st2.re(zwVar2.kr());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", obj);
                com.byazt.agh.st.st(jSONObject, zwVar);
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "upie_img_play_success");
    }

    public void st(final zw zwVar, final int i, final String str) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.32
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("upie_img_play_fail");
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    st2.re(zwVar2.kr());
                }
                st2.ix(i);
                st2.mi(str);
                JSONObject jSONObject = new JSONObject();
                com.byazt.agh.st.st(jSONObject, zwVar);
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "upie_img_play_fail");
    }

    public void st(final zw zwVar, final String str, final long j) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.35
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("uttie_played");
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    st2.re(zwVar2.kr());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                jSONObject.put("duration", j);
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "uttie_played");
    }

    public void st(final zw zwVar, final String str, final JSONObject jSONObject) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.37
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st(str);
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    st2.re(zwVar2.kr()).dm(zwVar.oe());
                }
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    st2.ix(jSONObject2.toString());
                }
                return st2;
            }
        }, str);
    }

    public static void st(final com.byazt.cy.ix ixVar, final long j, final long j2, final long j3, final int i, final int i2, final int i3) {
        st().mi(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.43
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                int i4 = i3 > 0 ? 2 : 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("available_type", Integer.valueOf(i4));
                jSONObject.putOpt("creative_check_duration", Long.valueOf(j2));
                jSONObject.putOpt("total_duration", Long.valueOf(j3));
                jSONObject.putOpt("ad_slot_type", Integer.valueOf(i));
                jSONObject.putOpt("check_count", Integer.valueOf(i2));
                jSONObject.putOpt("success_count", Integer.valueOf(i3));
                return com.byazt.ir.ix.ix().st(i).l(ixVar.k()).ix((int) j).ix(jSONObject.toString());
            }
        });
    }

    public void st(final zw zwVar, final float f, final float f2, final float f3, final float f4, final View view) {
        ix(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.45
            /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
            @Override // com.byazt.lvb.st
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.byazt.ir.st st() throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 216
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.byazt.vl.ax.AnonymousClass45.st():com.byazt.ir.st");
            }
        }, "video_size_gap");
    }

    public void st(final long j, final long j2, final int i, final int i2) {
        ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.vl.ax.46
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("encrypt_track");
                try {
                    JSONObject jSONObject = new JSONObject();
                    long j3 = j;
                    if (j3 >= 0) {
                        jSONObject.put("initZeusCostTime", j3);
                    }
                    long j4 = j2;
                    if (j4 > 0) {
                        jSONObject.put("loadCostTime", j4);
                    }
                    jSONObject.put("eventRes", i);
                    jSONObject.put(TraceUrlData.JsonKeyOld.KEY_EVENT_TYPE, i2);
                    st2.ix(jSONObject.toString());
                } catch (Throwable unused) {
                }
                return st2;
            }
        }, "dex_adapter_track", true);
    }
}
