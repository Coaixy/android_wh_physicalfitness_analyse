package com.oplus.stdid.sdk;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.oplus.stdid.sdk.b;
import com.yfanads.android.model.YFAdError;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f7174a = false;
    public static boolean b = false;
    public static boolean c = false;
    public static Context d;

    public static String a(int i, String str) {
        HashMap<String, String> a2;
        if (!f7174a) {
            Log.e("IDHelper", YFAdError.ERROR_NET_ERROR);
            return "";
        }
        if (!c) {
            a2 = s_a.s_a.s_a.c.d.a(i);
        } else {
            if (!b()) {
                return "";
            }
            a2 = a(i);
        }
        return a2.get(str) == null ? "" : a2.get(str);
    }

    public static boolean b() {
        String str;
        if (!b) {
            str = "1002";
        } else {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return true;
            }
            str = "1003";
        }
        Log.e("IDHelper", str);
        return false;
    }

    public static HashMap<String, String> a(int i) {
        int a2 = s_a.s_a.s_a.c.a.a(i);
        if (a2 == 10000) {
            return b.a.f7171a.a(d, s_a.s_a.s_a.c.a.b(i));
        }
        throw new RuntimeException(a2 + "");
    }

    public static boolean a() {
        if (!f7174a) {
            Log.e("IDHelper", YFAdError.ERROR_NET_ERROR);
            return false;
        }
        if (c) {
            return b;
        }
        if (!s_a.s_a.s_a.c.d.f12798a) {
            Log.e("IDHelper", YFAdError.ERROR_NET_ERROR);
        }
        return s_a.s_a.s_a.c.d.b || s_a.s_a.s_a.c.d.c;
    }
}
