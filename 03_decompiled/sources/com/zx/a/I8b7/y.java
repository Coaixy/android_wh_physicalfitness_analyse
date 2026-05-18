package com.zx.a.I8b7;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f12733a = false;

    public static void a(String str) {
        if (f12733a) {
            StringBuilder a2 = q3.a("--- ");
            a2.append(str == null ? com.igexin.push.core.b.m : str);
            a2.append(" ---");
        }
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        c3.a(str);
    }

    public static void b(String str) {
        if (f12733a) {
            StringBuilder a2 = q3.a("--- ");
            if (str == null) {
                str = com.igexin.push.core.b.m;
            }
            a2.append(str);
            a2.append(" ---");
            Log.e("zx-DebugMode", a2.toString());
        }
    }
}
