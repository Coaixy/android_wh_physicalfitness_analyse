package com.opos.cmn.an.f.c;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f7245a = false;

    public static String a(Context context) {
        try {
            b(context);
            return com.oplus.stdid.sdk.a.a() ? com.oplus.stdid.sdk.a.d(context) : "";
        } catch (Exception unused) {
            return "";
        }
    }

    private static void b(Context context) {
        if (f7245a) {
            return;
        }
        com.oplus.stdid.sdk.a.b(context);
        f7245a = true;
    }
}
