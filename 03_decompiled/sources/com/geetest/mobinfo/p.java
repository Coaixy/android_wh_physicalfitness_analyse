package com.geetest.mobinfo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.provider.Settings;
import com.kuaishou.weapon.p0.an;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class p {
    public static String a(Context context) {
        try {
            return "" + context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "$unknown";
        }
    }

    public static String b(Context context) {
        try {
            return "" + context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
        } catch (Exception e) {
            e.printStackTrace();
            return "$unknown";
        }
    }

    public static String c(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        ActivityInfo activityInfo = resolveActivity.activityInfo;
        return (activityInfo == null || activityInfo.packageName.equals("android")) ? "$unknown" : resolveActivity.activityInfo.packageName;
    }

    public static JSONObject d(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String string = Settings.System.getString(context.getContentResolver(), "screen_off_timeout");
            String string2 = Settings.System.getString(context.getContentResolver(), "sound_effects_enabled");
            String string3 = Settings.System.getString(context.getContentResolver(), "screen_brightness_mode");
            String string4 = Settings.Secure.getString(context.getContentResolver(), "development_settings_enabled");
            String string5 = Settings.System.getString(context.getContentResolver(), "accelerometer_rotation");
            String string6 = Settings.System.getString(context.getContentResolver(), "lock_pattern_visible_pattern");
            String string7 = Settings.System.getString(context.getContentResolver(), "lock_pattern_autolock");
            String string8 = Settings.System.getString(context.getContentResolver(), "usb_mass_storage_enabled");
            jSONObject.put("sot", string);
            jSONObject.put("see", string2);
            jSONObject.put("sbm", string3);
            jSONObject.put("ar", string5);
            jSONObject.put("dse", string4);
            jSONObject.put("lvp", string6);
            jSONObject.put("lpa", string7);
            jSONObject.put("umse", string8);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean a() {
        try {
            try {
                Class.forName("de.robv.android.xposed.XC_MethodHook");
                return true;
            } catch (Exception unused) {
                return false;
            }
        } catch (Exception unused2) {
            Class.forName(an.f6325a);
            return false;
        }
    }
}
