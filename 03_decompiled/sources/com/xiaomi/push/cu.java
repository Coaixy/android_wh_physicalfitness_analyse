package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cu {

    /* renamed from: a, reason: collision with root package name */
    private static cm f12119a;

    /* renamed from: a, reason: collision with other field name */
    private static cn f257a;

    public static void a(Context context) {
        a("onSendMsg");
        if (m336b(context)) {
            cx.a(context, System.currentTimeMillis(), m335a(context));
        }
    }

    public static void b(Context context) {
        a("onReceiveMsg");
        if (m336b(context)) {
            cx.b(context, System.currentTimeMillis(), m335a(context));
        }
    }

    public static void c(Context context) {
        a("onPing");
        if (m336b(context)) {
            cx.c(context, System.currentTimeMillis(), m335a(context));
        }
    }

    public static void d(Context context) {
        a("onPong");
        if (m336b(context)) {
            cx.d(context, System.currentTimeMillis(), m335a(context));
        }
    }

    public static void a(Context context, fb fbVar) {
        if (m336b(context)) {
            if (f12119a == null) {
                f12119a = new cm(context);
            }
            if (f257a == null) {
                f257a = new cn(context);
            }
            cm cmVar = f12119a;
            fbVar.a(cmVar, cmVar);
            cn cnVar = f257a;
            fbVar.b(cnVar, cnVar);
            a("startStats");
        }
    }

    public static void b(Context context, fb fbVar) {
        cm cmVar = f12119a;
        if (cmVar != null) {
            fbVar.a(cmVar);
            f12119a = null;
        }
        cn cnVar = f257a;
        if (cnVar != null) {
            fbVar.b(cnVar);
            f257a = null;
        }
        a("stopStats");
    }

    public static void a(String str) {
        cl.a("Push-PowerStats", str);
    }

    /* renamed from: b, reason: collision with other method in class */
    private static boolean m336b(Context context) {
        return cl.a(context);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m335a(Context context) {
        return i.m702b(context);
    }
}
