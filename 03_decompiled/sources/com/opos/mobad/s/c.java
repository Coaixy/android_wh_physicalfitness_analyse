package com.opos.mobad.s;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    public static long a(Context context, String str, long j) {
        SharedPreferences a2 = a(context);
        if (a2 != null) {
            j = a2.getLong(str, j);
        }
        com.opos.cmn.an.f.a.b("SPUtils", "getLong = " + j);
        return j;
    }

    public static void b(Context context, String str, long j) {
        SharedPreferences a2 = a(context);
        if (a2 != null) {
            SharedPreferences.Editor edit = a2.edit();
            edit.putLong(str, j);
            edit.apply();
            com.opos.cmn.an.f.a.b("SPUtils", "setLong key = " + str + " value = " + j);
        }
    }

    public static final SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("com.opos.mobad.utils.prefs", 0);
    }

    public static void b(Context context, String str, String str2) {
        SharedPreferences a2 = a(context);
        if (a2 != null) {
            SharedPreferences.Editor edit = a2.edit();
            edit.putString(str, str2);
            edit.apply();
            com.opos.cmn.an.f.a.b("SPUtils", "setString key = " + str + " value = " + str2);
        }
    }

    public static String a(Context context, String str, String str2) {
        SharedPreferences a2 = a(context);
        if (a2 != null) {
            str2 = a2.getString(str, str2);
        }
        com.opos.cmn.an.f.a.b("SPUtils", "getString = " + str2);
        return str2;
    }
}
