package com.geetest.gtc4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class h4 {

    /* renamed from: a, reason: collision with root package name */
    public static final d4 f4466a;
    public static Context b = null;
    public static boolean c = false;
    public static PackageManager d;

    static {
        Build.MANUFACTURER.toUpperCase();
        f4466a = new d4();
    }

    public static String a(Context context) {
        d4 d4Var;
        f4 f4Var;
        e4 e4Var;
        f4 f4Var2;
        d4 d4Var2 = f4466a;
        if (d4Var2 != null && context != null) {
            Context applicationContext = context.getApplicationContext();
            b = applicationContext;
            if (applicationContext != null) {
                try {
                    if (d4Var2.a(applicationContext)) {
                        c = d4Var2.b(b);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        boolean z = c;
        if (z) {
            try {
                Context context2 = b;
                if (context2 != null && (d4Var = f4466a) != null && z) {
                    if (TextUtils.isEmpty(g4.b) && (f4Var = d4Var.f4460a) != null && (e4Var = f4Var.f4455a) != null) {
                        try {
                            String a2 = e4Var.a();
                            g4.b = a2;
                            if (!TextUtils.isEmpty(a2) && (f4Var2 = d4Var.f4460a) != null) {
                                context2.unbindService(f4Var2);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    return g4.b;
                }
            } catch (Throwable unused3) {
            }
        }
        return null;
    }
}
