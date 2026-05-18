package com.getui.gs.h;

import android.util.Log;
import com.getui.gs.h.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f4598a = "GsIdo-DebugMode";
    public static boolean b = false;

    public static void a(String str) {
        if (b) {
            StringBuilder sb = new StringBuilder("--- ");
            sb.append(d(str));
            sb.append(" ---");
        }
        b.a.f4600a.f4599a.d(d(str));
    }

    public static void b(String str) {
        if (b) {
            StringBuilder sb = new StringBuilder("--- ");
            sb.append(d(str));
            sb.append(" ---");
        }
    }

    public static void c(String str) {
        if (b) {
            Log.e(f4598a, "--- " + d(str) + " ---");
        }
    }

    private static String d(String str) {
        return str == null ? com.igexin.push.core.b.m : str;
    }
}
