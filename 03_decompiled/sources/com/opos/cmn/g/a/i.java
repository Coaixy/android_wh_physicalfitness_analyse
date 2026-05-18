package com.opos.cmn.g.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.mob.tools.network.NetCommunicator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class i {
    public static String a(Context context) {
        SharedPreferences e = e(context);
        return e != null ? e.getString("ouid", "") : "";
    }

    public static String b(Context context) {
        SharedPreferences e = e(context);
        return e != null ? e.getString(NetCommunicator.KEY_DUID, "") : "";
    }

    public static String c(Context context) {
        SharedPreferences e = e(context);
        return e != null ? e.getString(com.hihonor.adsdk.base.g.j.e.a.hnadsv, "") : "";
    }

    public static boolean d(Context context) {
        SharedPreferences e = e(context);
        if (e != null) {
            return e.getBoolean("ouid_status", false);
        }
        return false;
    }

    private static final SharedPreferences e(Context context) {
        return context.getSharedPreferences("com.opos.cmn.third.id.prefs", 0);
    }

    public static void a(Context context, String str) {
        SharedPreferences e;
        if (TextUtils.isEmpty(str) || (e = e(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = e.edit();
        edit.putString("ouid", str);
        edit.apply();
    }

    public static void b(Context context, String str) {
        SharedPreferences e;
        if (TextUtils.isEmpty(str) || (e = e(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = e.edit();
        edit.putString(NetCommunicator.KEY_DUID, str);
        edit.apply();
    }

    public static void c(Context context, String str) {
        SharedPreferences e;
        if (TextUtils.isEmpty(str) || (e = e(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = e.edit();
        edit.putString(com.hihonor.adsdk.base.g.j.e.a.hnadsv, str);
        edit.apply();
    }

    public static void a(Context context, boolean z) {
        SharedPreferences e = e(context);
        if (e != null) {
            SharedPreferences.Editor edit = e.edit();
            edit.putBoolean("ouid_status", z);
            edit.apply();
        }
    }

    public static void b(Context context, boolean z) {
        SharedPreferences e = e(context);
        if (e != null) {
            SharedPreferences.Editor edit = e.edit();
            edit.putBoolean("gaid_status", z);
            edit.apply();
        }
    }
}
