package com.tencent.open.utils;

import android.content.Context;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private static Context f10063a;

    public static Context a() {
        Context context = f10063a;
        if (context == null) {
            return null;
        }
        return context;
    }

    public static String b() {
        return a() == null ? "" : a().getPackageName();
    }

    public static File c() {
        Context a2 = a();
        if (a2 != null) {
            return a2.getCacheDir();
        }
        return null;
    }

    public static File d() {
        return a((String) null);
    }

    public static void a(Context context) {
        f10063a = context;
    }

    public static File a(String str) {
        return p.h(a(), str);
    }
}
