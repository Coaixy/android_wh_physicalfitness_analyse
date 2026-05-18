package com.byazt.ys;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.nt.PluginConstants;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@com.byazt.od.st(st = {0, 1, 999, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class p {
    public static JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        Context context = com.byazt.cm.ix.getContext();
        try {
            jSONObject.put("device_id", x.st());
            jSONObject.put("user_unique_id", !TextUtils.isEmpty(x.st()) ? x.st() : UUID.randomUUID().toString());
            jSONObject.put("sdk_version", com.byazt.esl.ix.ix());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, com.byazt.esl.ix.k());
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", x.ax());
            jSONObject.put("device_model", x.mi());
            jSONObject.put("resolution", com.byazt.orw.re.l(com.byazt.cm.ix.getContext()) + "x" + com.byazt.orw.re.ix(com.byazt.cm.ix.getContext()));
            jSONObject.put("language", x.lg());
            jSONObject.put(bm.M, x.mp());
            jSONObject.put(bm.Q, x.re());
            jSONObject.put("openudid", x.k());
            jSONObject.put("aid", "5685");
            jSONObject.put("display_name", lg.ix());
            jSONObject.put("app_version", lg.st());
            jSONObject.put("package", y.st());
            jSONObject.put("region", Locale.getDefault().getCountry());
            jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
            jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
            jSONObject.put("rom", x.wy());
            jSONObject.put(bm.H, Build.MANUFACTURER);
            st(context, jSONObject);
            jSONObject.put("display_density", x.y());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("density_dpi", com.byazt.orw.re.eb(context));
            jSONObject.put(bm.F, Build.BRAND);
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("build_serial", x.gi());
            jSONObject.put("version_code", y.ix());
            jSONObject.put("udid", x.jf());
            jSONObject.put("custom", l());
            String i = x.i();
            if (TextUtils.isEmpty(i)) {
                i = "127.0.0.1";
            } else if (i.contains(",")) {
                i = st(i);
            }
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, i);
        } catch (Exception e) {
            com.byazt.gfm.ix.st("getUploadEventV3Header", "exception: " + e.toString());
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    private static JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imei", x.jf());
            jSONObject.put(Constants.EXTRA_KEY_IMEI_MD5, i.st(x.jf()));
            jSONObject.put(a.hnadsv, dm.st().ix());
            jSONObject.put("applog_did", x.st());
            jSONObject.put("publisher_did", com.byazt.cm.st.v().iy());
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, x.k());
            jSONObject.put(a.hnadsw, x.ix());
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", x.t());
            jSONObject.put("imei", x.jf());
            jSONObject.put(Constants.EXTRA_KEY_IMEI_MD5, i.st(x.jf()));
            jSONObject.put(a.hnadsv, dm.st().ix());
            jSONObject.put(a.hnadsw, x.ix());
            jSONObject.put("applog_did", x.st());
            jSONObject.put("device_model", x.mi());
            jSONObject.put("vendor", x.iy());
            jSONObject.put("ua", x.ab());
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, x.i());
            jSONObject.put("package_name", y.st());
            jSONObject.put("publisher_did", com.byazt.cm.st.v().iy());
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, x.k());
            jSONObject.put("os_version", x.ax());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static JSONObject st(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imei", x.jf());
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, x.k());
            jSONObject.put(Constant.MAP_KEY_UUID, x.p());
            jSONObject.put("ssid", x.c());
            jSONObject.put("wifi_mac", x.dw());
            jSONObject.put("imsi", x.x());
            StringBuilder sb = new StringBuilder();
            sb.append(SystemClock.elapsedRealtime());
            jSONObject.put("power_on_time", sb.toString());
            jSONObject.put(a.k, gi.st());
            jSONObject.put("sys_compiling_time", x.l());
            jSONObject.put("type", x.z());
            jSONObject.put("os", x.t());
            jSONObject.put("os_version", x.ax());
            jSONObject.put("vendor", x.iy());
            jSONObject.put("device_model", x.mi());
            jSONObject.put("language", x.lg());
            jSONObject.put("conn_type", x.eb());
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_MAC, x.qj());
            jSONObject.put(a.e, com.byazt.orw.re.ix(context));
            jSONObject.put(a.f, com.byazt.orw.re.l(context));
            jSONObject.put(a.hnadsw, x.ix());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private static void st(Context context, JSONObject jSONObject) {
        ArrayList<String> st;
        if (context == null || jSONObject == null || (st = m.st(context, "MD5")) == null || st.isEmpty()) {
            return;
        }
        try {
            jSONObject.put("sig_hash", Build.MANUFACTURER);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private static String st(String str) {
        String[] split = str.split(",");
        if (split != null && split.length > 0 && !TextUtils.isEmpty(split[0])) {
            return split[0].trim();
        }
        return "127.0.0.1";
    }
}
