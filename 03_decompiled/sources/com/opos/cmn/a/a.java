package com.opos.cmn.a;

import android.text.TextUtils;
import defpackage.uj0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f7204a = new AtomicBoolean(false);
    private static volatile boolean b = false;
    private static AtomicReference<String> c = new AtomicReference<>(null);
    private static AtomicBoolean d = new AtomicBoolean(false);

    public static void a(boolean z, String str) {
        if (f7204a.compareAndSet(false, true)) {
            b = z;
        }
        uj0.OooO00o(c, null, str);
    }

    public static String b() {
        String str = c.get();
        return TextUtils.isEmpty(str) ? "CN" : str;
    }

    public static void c() {
        d.compareAndSet(false, true);
    }

    public static boolean a() {
        a(false, "CN");
        return b;
    }
}
