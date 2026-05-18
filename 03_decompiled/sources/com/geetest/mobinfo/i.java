package com.geetest.mobinfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class i {
    public static String a(Context context) {
        return p.c(context);
    }

    public static String b(Context context) {
        return p.a(context);
    }

    public static String c(Context context) {
        return p.b(context);
    }

    public static String d(Context context) {
        return "$unknown";
    }

    public static boolean e() {
        return p.a();
    }

    public static JSONObject f(Context context) {
        return p.d(context);
    }

    public static void g(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences("geetest", 0).edit();
            edit.putString(str, str2);
            edit.apply();
        } catch (Exception unused) {
        }
    }

    public static String h(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences("geetest", 0).getString(str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String i() {
        return System.currentTimeMillis() + "";
    }

    public static boolean j(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public static JSONArray k(Context context) {
        return l.a(context);
    }

    public static String l(Context context) {
        return l.b(context);
    }

    public static String m(Context context) {
        return l.c(context);
    }
}
