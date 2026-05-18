package com.byazt.hv;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.nt.PluginConstants;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static String st = "AppEnvironment";
    public String eb;
    public Map<String, String> ix;
    public boolean k;
    public long l;

    @com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public static final k st = new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject eb() {
        JSONObject jSONObject = new JSONObject();
        try {
            Context context = jf.getContext();
            if (context == null) {
                return null;
            }
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4111);
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo != null) {
                jSONObject.put("application_name", applicationInfo.name);
            }
            jSONObject.put("app_id", dm.iy().i());
            if (packageInfo != null) {
                ActivityInfo[] activityInfoArr = packageInfo.activities;
                String[] strArr = packageInfo.requestedPermissions;
                ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
                ServiceInfo[] serviceInfoArr = packageInfo.services;
                ProviderInfo[] providerInfoArr = packageInfo.providers;
                if (activityInfoArr != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (ActivityInfo activityInfo : activityInfoArr) {
                        jSONArray.put(activityInfo.name);
                    }
                    jSONObject.put("activities", jSONArray);
                }
                if (strArr != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (String str : strArr) {
                        jSONArray2.put(str);
                    }
                    jSONObject.put("permissions", jSONArray2);
                }
                if (activityInfoArr2 != null) {
                    JSONArray jSONArray3 = new JSONArray();
                    for (ActivityInfo activityInfo2 : activityInfoArr2) {
                        jSONArray3.put(activityInfo2.name);
                    }
                    jSONObject.put("receivers", jSONArray3);
                }
                if (serviceInfoArr != null) {
                    JSONArray jSONArray4 = new JSONArray();
                    for (ServiceInfo serviceInfo : serviceInfoArr) {
                        jSONArray4.put(serviceInfo.name);
                    }
                    jSONObject.put("services", jSONArray4);
                }
                if (providerInfoArr != null) {
                    JSONArray jSONArray5 = new JSONArray();
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        jSONArray5.put(providerInfo.name);
                    }
                    jSONObject.put("providers", jSONArray5);
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void k() {
        Runtime runtime = Runtime.getRuntime();
        float maxMemory = (float) ((runtime.maxMemory() * 1.0d) / 1048576.0d);
        float f = (float) ((runtime.totalMemory() * 1.0d) / 1048576.0d);
        ActivityManager activityManager = (ActivityManager) jf.getContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        com.byazt.hd.ax.k(st, "系统是否处于低内存运行：" + memoryInfo.lowMemory);
        com.byazt.hd.ax.k(st, "maxMemory: ".concat(String.valueOf(maxMemory)));
        com.byazt.hd.ax.k(st, "totalMemory: ".concat(String.valueOf(f)));
        com.byazt.hd.ax.k(st, "freeMemory: ".concat(String.valueOf((float) ((runtime.freeMemory() * 1.0d) / 1048576.0d))));
        int i = (int) ((f / maxMemory) * 100.0f);
        com.byazt.hd.ax.k(st, "totalMaxRate: ".concat(String.valueOf(i)));
        this.ix.put("low_memory", String.valueOf(memoryInfo.lowMemory));
        this.ix.put("total_max_memory_rate", String.valueOf(i));
    }

    public void ix(String str) {
        this.ix.put("request_ad_info", str);
    }

    public void l(String str) {
        this.ix.put("show_ad_info", str);
    }

    private k() {
        this.eb = "";
        HashMap hashMap = new HashMap();
        this.ix = hashMap;
        hashMap.put("ad_style", "default");
        this.ix.put("ad_id", "default");
        this.ix.put("rit", "default");
        this.ix.put("request_id", "default");
        this.ix.put("ad_slot_type", "default");
        this.ix.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, "default");
        this.ix.put("low_memory", "default");
        this.ix.put("total_max_memory_rate", "default");
        this.ix.put("commit_hash", "7a58b85ec3");
        this.ix.put("branch", "");
        this.ix.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
        this.ix.put("sdk_api_version", z.eb);
        this.ix.put("setting_ab_version", com.byazt.eb.eb.st().eb());
        this.l = com.byazt.iv.vr.st("tt_sp_app_env").get("last_app_env_time", 0L);
        this.k = false;
    }

    public void ix(zw zwVar) {
        if (zwVar == null) {
            return;
        }
        this.ix.put("ad_id", zwVar.yj());
        Map<String, String> map = this.ix;
        StringBuilder sb = new StringBuilder();
        sb.append(uh.sl(zwVar));
        map.put("rit", sb.toString());
        this.ix.put("request_id", uh.e(zwVar));
        Map<String, String> map2 = this.ix;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uh.v(zwVar));
        map2.put("ad_slot_type", sb2.toString());
        this.ix.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, com.byazt.hd.e.mi(jf.getContext()));
        if (com.byazt.iv.x.ix(zwVar)) {
            this.ix.put("ad_style", "is_playable");
        }
        k();
    }

    public void l() {
        if (this.k || uh.st(this.l, System.currentTimeMillis())) {
            return;
        }
        this.k = true;
        com.byazt.vl.ax.st().dm(new com.byazt.lvb.st() { // from class: com.byazt.hv.k.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                k.this.k = false;
                com.byazt.ir.ix<com.byazt.ir.ix> ix = com.byazt.ir.ix.ix();
                JSONObject eb = k.this.eb();
                if (eb != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k.this.l = currentTimeMillis;
                    com.byazt.iv.vr.st("tt_sp_app_env").put("last_app_env_time", currentTimeMillis);
                    ix.ix(eb.toString());
                }
                return ix;
            }
        });
    }

    public static k st() {
        return st.st;
    }

    public void st(zw zwVar) {
        if (zwVar == null) {
            return;
        }
        String hx = zwVar.hx();
        Map<String, String> map = this.ix;
        if (TextUtils.isEmpty(hx)) {
            hx = "";
        }
        map.put("ad_info", hx);
    }

    public void st(String str) {
        this.ix.put("dynamic_ptpl_id", str);
    }

    public Map<String, String> ix() {
        return this.ix;
    }
}
