package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class u1 {
    public static JSONObject a(Context context) {
        String b = b(context);
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "UNKNOWN";
        }
        String str2 = Build.VERSION.RELEASE;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        String b2 = b("ro.product.CustCVersion", "");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_sys_language", b);
            jSONObject.put("_cust_version", b2);
            jSONObject.put("_manufacturer", str);
            jSONObject.put("_os", "android");
            jSONObject.put("_os_ver", str2);
            jSONObject.put("_screen_height", i);
            jSONObject.put("_screen_width", i2);
            return jSONObject;
        } catch (JSONException unused) {
            j2.g("HianalyticsSDK", "getDeviceInfo() json Exc,A parameter error!");
            return null;
        }
    }

    public static String b(Context context) {
        Locale locale;
        Configuration configuration = context.getResources().getConfiguration();
        return (configuration == null || (locale = configuration.locale) == null) ? "" : locale.toString();
    }

    public static JSONObject a(Context context, String str, String str2) {
        String str3;
        JSONObject a2 = a(context);
        if (a2 != null) {
            try {
                a2.put("_start_type", str);
                a2.put("_start_cmd", str2);
                return a2;
            } catch (JSONException unused) {
                str3 = "startType or startCMD error";
            }
        } else {
            str3 = "getInfoJson is null";
        }
        j2.g("HianalyticsSDK", str3);
        return null;
    }

    public static String b(String str, String str2) {
        return com.hihonor.hianalytics.util.j.b(str, str2);
    }

    public static JSONObject a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_old_app_version", str2);
            jSONObject.put("_current_app_version", str);
            return jSONObject;
        } catch (JSONException unused) {
            j2.g("HianalyticsSDK", "Json Exc : app ver error");
            return null;
        }
    }
}
