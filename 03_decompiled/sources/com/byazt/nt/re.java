package com.byazt.nt;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.byazt.nt.re;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1028, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class re {
    public static SharedPreferences ix;
    public static final List<Pair<String, JSONObject>> l = new CopyOnWriteArrayList();
    public static final Map<String, String> st = new HashMap();

    private static void eb(final String str, final JSONObject jSONObject) {
        com.byazt.gc.st.st().l().execute(new Runnable() { // from class: com.byazt.nt.re.1
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(re.re(str, jSONObject));
                re.ix(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(int i, String str, boolean z, mi miVar, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        if (miVar != null) {
            try {
                miVar.st(jSONObject);
            } catch (Throwable th2) {
                st("report_failed", null, th2);
                return;
            }
        }
        jSONObject.putOpt("code", Integer.valueOf(i));
        jSONObject.putOpt("message", str);
        jSONObject.putOpt("is_plugin", Boolean.valueOf(z));
        jSONObject.putOpt("api", Boolean.TRUE);
        lg.st(TTAppContextHolder.getContext());
        Plugin plugin = Zeus.getPlugin("com.byted.pangle");
        if (plugin != null) {
            jSONObject.putOpt("install_version", Integer.valueOf(plugin.getVersion()));
            jSONObject.putOpt("life_cycle", Integer.valueOf(plugin.getLifeCycle()));
        }
        jSONObject.putOpt("load_record", eb.ix());
        st("init_failed", jSONObject, th);
    }

    private static void k(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TTAdManager adManager = TTAdSdk.getAdManager();
        if (adManager == null) {
            eb(str, jSONObject);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("action", 1);
        bundle.putString("event_name", str);
        bundle.putString("event_extra", jSONObject.toString());
        adManager.getExtra(Bundle.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject re(String str, JSONObject jSONObject) {
        String str2 = "7.4.2.1";
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("support_abi", Arrays.toString(Build.SUPPORTED_ABIS));
            jSONObject.put("is_boost", true);
            jSONObject.put("is_only_armv8a", com.byazt.ee.l.l());
            jSONObject2.put("ad_sdk_version", "7.4.2.1");
            lg.st(TTAppContextHolder.getContext());
            String st2 = lg.st("com.byted.pangle");
            if (!TextUtils.isEmpty(st2)) {
                str2 = st2;
            }
            jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, str2);
            jSONObject2.put("timestamp", System.currentTimeMillis() / 1000);
            jSONObject2.put("is_plugin", true);
            Map<String, String> map = st;
            jSONObject.put("appid", map.get("appid"));
            jSONObject2.put("event_extra", jSONObject.toString());
            jSONObject2.put("type", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("model", Build.MODEL);
            jSONObject3.put("vendor", Build.MANUFACTURER);
            jSONObject3.put("imei", map.get("imei"));
            jSONObject3.put(a.hnadsw, map.get(a.hnadsw));
            jSONObject2.put("device_info", jSONObject3);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public static void st(String str, JSONObject jSONObject) {
        if (com.byazt.jcf.ix.v.equals(str)) {
            st(str, jSONObject, null);
        } else {
            k("zeus_".concat(String.valueOf(str)), jSONObject);
        }
    }

    public static void st() {
        List<Pair<String, JSONObject>> list = l;
        if (list.size() <= 0) {
            return;
        }
        try {
            for (Pair<String, JSONObject> pair : list) {
                if (pair != null) {
                    k((String) pair.first, (JSONObject) pair.second);
                }
            }
            l.clear();
        } catch (Exception unused) {
        }
    }

    public static void st(final int i, final String str, final boolean z, final mi miVar, final Throwable th) {
        if (com.byazt.ip.eb.st()) {
            return;
        }
        com.byazt.gc.st.st().l().execute(new Runnable() { // from class: dt1
            @Override // java.lang.Runnable
            public final void run() {
                re.ix(i, str, z, miVar, th);
            }
        });
    }

    public static void st(String str, JSONObject jSONObject, Throwable th) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(a.InterfaceC0463a.hnadsd, str);
            jSONObject2.putOpt("object", jSONObject);
            jSONObject2.putOpt("exception", Log.getStackTraceString(th));
            eb("exception", jSONObject2);
        } catch (Exception unused) {
        }
    }

    public static void ix(String str, JSONObject jSONObject) {
        l.add(new Pair<>(str, jSONObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(List<JSONObject> list) {
        if (list == null) {
            return;
        }
        if (ix == null) {
            ix = ix.ix(TTAppContextHolder.getContext(), "tt_sdk_settings_other", 0);
        }
        String format = String.format("https://%s%s", ix.getString("url_stats", "api-access.pangolin-sdk-toutiao.com"), "/api/ad/union/sdk/stats/batch/");
        JSONObject jSONObject = new JSONObject();
        try {
            List<Pair<String, JSONObject>> list2 = l;
            if (list2.size() > 0) {
                for (Pair<String, JSONObject> pair : list2) {
                    list.add(re((String) pair.first, (JSONObject) pair.second));
                }
                l.clear();
            }
            jSONObject.put("stats_list", new JSONArray((Collection) list));
        } catch (Exception unused) {
        }
        com.byazt.tq.l.st().st(true, format, com.byazt.ee.ix.st(jSONObject).toString().getBytes());
    }

    public static void st(AdConfig adConfig) {
        if (adConfig == null) {
            return;
        }
        Map<String, String> map = st;
        map.put("appid", adConfig.getAppId());
        int pluginUpdateConfig = adConfig.getPluginUpdateConfig();
        map.put("plugin_update_conf", pluginUpdateConfig != 0 ? String.valueOf(pluginUpdateConfig) : "2");
        TTCustomController customController = adConfig.getCustomController();
        if (customController != null) {
            try {
                map.put(a.hnadsw, customController.getDevOaid());
                map.put("imei", customController.getDevImei());
            } catch (Exception unused) {
            }
        }
    }

    public static Map<String, String> ix() {
        return st;
    }
}
