package com.byazt.nt;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1028, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements Runnable {
    public String ix;
    public final Map<String, String> k = re.ix();
    public String l;
    public final Context st;

    @com.byazt.od.st(st = {0, 1, 1028, 109})
    public static final class st {
        public int dm;
        public String eb;
        public int ix;
        public String k;
        public String l;
        public String lg;
        public boolean m;
        public int mi;
        public int re;
        public String st;

        public String toString() {
            try {
                return new JSONObject().put("package_name", this.st).put("version_code", this.ix).put("sign", this.k).put("max_version", this.mi).put("min_version", this.re).put("is_revert", this.m).put("md5", this.eb).put("plugin_file", this.lg).toString();
            } catch (JSONException unused) {
                return "";
            }
        }
    }

    public dm(Context context) {
        this.st = context;
    }

    private JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("conn_type", com.byazt.ee.eb.ix(this.st));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", "7.4.2.1");
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            jSONObject.put("app_version", k());
            jSONObject.put("package_name", this.l);
            jSONObject.put("vendor", Build.MANUFACTURER);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            String str = this.k.get("appid");
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("app_id", str);
            jSONObject.put("req_sign", com.byazt.ee.k.st(str != null ? str.concat(String.valueOf(currentTimeMillis)).concat("7.4.2.1") : ""));
            jSONObject.put("channel", "main");
            jSONObject.put("imei", this.k.get("imei"));
            jSONObject.put("source", 0);
            jSONObject.put("device_abi", com.byazt.flx.ix.st());
            jSONObject.put("plugins", l());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private String k() {
        Context context;
        if (TextUtils.isEmpty(this.ix) && (context = this.st) != null) {
            try {
                this.l = context.getPackageName();
                this.ix = this.st.getPackageManager().getPackageInfo(this.l, 0).versionName;
            } catch (Throwable unused) {
            }
        }
        return this.ix;
    }

    private JSONObject l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("app_id", this.k.get("appid"));
        jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
        jSONObject2.put("sdk_version", "7.4.2.1");
        jSONObject2.put("plugin_update_network", "2");
        jSONObject.put("com.byted.pangle", jSONObject2);
        return jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        eb.st("plugin_download", "start run");
        String st2 = com.byazt.tq.l.st().st(true, "https://api-access.pangolin-sdk-toutiao.com/api/ad/union/sdk/settings/plugins", com.byazt.ee.ix.st(ix()).toString().getBytes());
        if (st2 == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(st2);
            if (jSONObject.optInt("cypher") == 3) {
                String ix = com.byazt.ee.ix.ix(jSONObject.optString("message"));
                if (TextUtils.isEmpty(ix)) {
                    return;
                }
                l.st(this.st).st(st(new JSONObject(ix).optJSONArray("plugins")));
            }
        } catch (JSONException e) {
            eb.st("plugin_download", "failed:".concat(String.valueOf(e)));
        }
    }

    public void st() {
        if (com.byazt.ee.eb.st(this.st)) {
            run();
        }
    }

    private List<st> st(JSONArray jSONArray) {
        eb.st("plugin_download", "parse start");
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                st stVar = new st();
                stVar.st = optJSONObject.optString("package_name");
                stVar.ix = optJSONObject.optInt("version_code");
                stVar.l = optJSONObject.optString("download_url");
                stVar.k = optJSONObject.optString("sign");
                stVar.re = st(optJSONObject.optString("min_version"));
                stVar.mi = st(optJSONObject.optString("max_version"));
                stVar.dm = optJSONObject.optInt("plugin_update_network");
                arrayList.add(stVar);
                eb.st("plugin_download", "parse " + i + " : " + stVar);
            }
        }
        return arrayList;
    }

    private int st(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Integer.parseInt(str.replace(FileUtil.FILE_EXTENSION_SEPARATOR, ""));
            }
        } catch (NumberFormatException unused) {
        }
        return 0;
    }
}
