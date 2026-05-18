package com.opos.cmn.biz.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f7290a = "";

    public static String a(Context context) {
        if (a(f7290a)) {
            return f7290a;
        }
        if (context != null) {
            f7290a = f.a(context);
        }
        if (!a(f7290a)) {
            f7290a = com.opos.cmn.an.c.c.d();
            if (!a(f7290a)) {
                f7290a = a.c;
            }
        }
        return f7290a;
    }

    public static synchronized void a(Context context, String str) {
        synchronized (b.class) {
            if (com.opos.cmn.an.d.a.a(str)) {
                com.opos.cmn.an.f.a.c("BrandTool", "init, set Brand = null");
                return;
            }
            try {
                String upperCase = str.toUpperCase();
                if (a(upperCase) && !upperCase.contentEquals(f7290a)) {
                    f7290a = upperCase;
                    if (context != null) {
                        final Context applicationContext = context.getApplicationContext();
                        new Thread(new Runnable() { // from class: com.opos.cmn.biz.a.b.1
                            @Override // java.lang.Runnable
                            public void run() {
                                f.a(applicationContext, b.f7290a);
                            }
                        }).start();
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("BrandTool", "setBrand", e);
            }
            com.opos.cmn.an.f.a.a("BrandTool", "init, set Brand = " + str);
        }
    }

    private static boolean a(String str) {
        Boolean bool = Boolean.TRUE;
        if (com.opos.cmn.an.d.a.a(str) || (!a.c.equalsIgnoreCase(str) && !a.f7289a.equalsIgnoreCase(str) && !a.b.equalsIgnoreCase(str))) {
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }
}
