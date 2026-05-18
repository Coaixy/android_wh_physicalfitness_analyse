package com.opos.mobad.service;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Context f8657a;
    private static volatile Context b;

    public static Context a(Context context) {
        return f8657a != null ? f8657a : context;
    }

    public static Context b(Context context) {
        return b != null ? b : context;
    }

    public static void a() {
        f8657a = null;
        b = null;
    }

    public static void a(Context context, Context context2) {
        f8657a = context;
        b = context2;
    }
}
