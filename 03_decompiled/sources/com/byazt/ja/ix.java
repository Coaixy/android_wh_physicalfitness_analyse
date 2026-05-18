package com.byazt.ja;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.byazt.ku.dm;
import com.byazt.xe.lg;
import com.byazt.xe.m;
import com.byazt.xe.t;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.common.SocializeConstants;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1860, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix {
    public static final String[] st = {"version_code", "manifest_version_code", "aid", "update_version_code"};
    public Context ix;
    public JSONObject l = new JSONObject();

    public ix(Context context) {
        this.ix = context;
    }

    private void eb(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        try {
            if (com.byazt.xe.l.l()) {
                sb.append("MIUI-");
            } else if (com.byazt.xe.l.k()) {
                sb.append("FLYME-");
            } else {
                String st2 = com.byazt.xe.l.st();
                if (com.byazt.xe.l.st(st2)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(st2)) {
                    sb.append(st2);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
            if (sb.length() > 0) {
                jSONObject.put("rom", sb.toString());
            }
            jSONObject.put(a.k, t.st());
        } catch (Throwable unused) {
        }
    }

    private String ix() {
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.SUPPORTED_ABIS.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (i >= strArr.length) {
                        break;
                    }
                    sb.append(strArr[i]);
                    if (i != strArr.length - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            return TextUtils.isEmpty(sb.toString()) ? "unknown" : sb.toString();
        } catch (Exception e) {
            m.ix(e);
            return "unknown";
        }
    }

    private void k(JSONObject jSONObject) {
        try {
            String language = this.ix.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put("language", language);
            }
            String country = Locale.getDefault().getCountry();
            if (!TextUtils.isEmpty(country)) {
                jSONObject.put("region", country);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put(bm.M, rawOffset);
        } catch (Exception unused) {
        }
    }

    private String l() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(FileUtil.FILE_EXTENSION_SEPARATOR)) {
            return str;
        }
        return str + ".0";
    }

    private void mi(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.ix.getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put(bm.P, networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private void re(JSONObject jSONObject) {
        try {
            jSONObject.put(bm.Q, lg.st(this.ix));
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    public static ix st(Context context) {
        ix ixVar = new ix(context);
        JSONObject st2 = ixVar.st();
        ixVar.st(st2);
        ixVar.l(st2);
        ixVar.k(st2);
        ixVar.eb(st2);
        ixVar.re(st2);
        ixVar.mi(st2);
        ixVar.ix(st2);
        return ixVar;
    }

    private void l(JSONObject jSONObject) {
        String str;
        try {
            DisplayMetrics displayMetrics = this.ix.getResources().getDisplayMetrics();
            int i = displayMetrics.densityDpi;
            if (i == 120) {
                str = "ldpi";
            } else if (i == 240) {
                str = "hdpi";
            } else if (i != 320) {
                str = "mdpi";
            } else {
                str = "xhdpi";
            }
            jSONObject.put("density_dpi", i);
            jSONObject.put("display_density", str);
            jSONObject.put("resolution", displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    private void st(JSONObject jSONObject) {
        int i;
        try {
            ApplicationInfo applicationInfo = this.ix.getPackageManager().getPackageInfo(this.ix.getPackageName(), 0).applicationInfo;
            if (applicationInfo != null && (i = applicationInfo.labelRes) > 0) {
                jSONObject.put("display_name", this.ix.getString(i));
            }
            jSONObject.put("sdk_version", 138);
            jSONObject.put(a.hnadsz, "0.0.1-alpha.18-cloud");
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", l());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put(bm.F, Build.BRAND);
            jSONObject.put(bm.H, Build.MANUFACTURER);
            jSONObject.put("cpu_abi", ix());
        } catch (Exception unused) {
        }
    }

    private void ix(JSONObject jSONObject) {
        Map<String, Object> ix;
        Object obj;
        com.byazt.j.st st2 = dm.st();
        if (st2 == null || jSONObject == null || (ix = st2.ix()) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (String str : ix.keySet()) {
                if (!TextUtils.isEmpty(str) && (obj = ix.get(str)) != null) {
                    jSONObject2.put(str, obj);
                }
            }
            jSONObject.put("custom", jSONObject2);
        } catch (Exception e) {
            m.ix(e);
        }
    }

    public JSONObject ix(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.l.put(SocializeConstants.TENCENT_UID, str);
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        return this.l;
    }

    public JSONObject st(@Nullable Map<String, Object> map) {
        if (map == null) {
            return this.l;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!this.l.has(entry.getKey())) {
                this.l.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str : st) {
            if (map.containsKey(str)) {
                try {
                    this.l.put(str, Integer.parseInt((String) map.get(str)));
                } catch (Exception unused) {
                    this.l.put(str, map.get(str));
                }
            }
        }
        if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
            this.l.put("manifest_version_code", Integer.parseInt((String) map.get("version_code")));
        }
        if (map.containsKey("iid")) {
            this.l.put("udid", map.get("iid"));
            this.l.remove("iid");
        }
        return this.l;
    }

    public JSONObject st(String str) {
        try {
            this.l.put("device_id", str);
        } catch (JSONException e) {
            ax.st(e);
        }
        return this.l;
    }

    public JSONObject st() {
        return this.l;
    }
}
