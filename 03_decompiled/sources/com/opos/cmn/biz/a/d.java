package com.opos.cmn.biz.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f7293a = "";

    public static String a(Context context) {
        if (!com.opos.cmn.an.d.a.a(f7293a)) {
            return f7293a;
        }
        if (context != null) {
            f7293a = f.b(context);
        }
        if (com.opos.cmn.an.d.a.a(f7293a)) {
            f7293a = com.opos.cmn.an.c.d.d();
            if (com.opos.cmn.an.d.a.a(f7293a)) {
                f7293a = "CN";
            }
        }
        return f7293a;
    }

    public static synchronized void a(Context context, String str) {
        synchronized (d.class) {
            if (com.opos.cmn.an.d.a.a(str)) {
                com.opos.cmn.an.f.a.c("RegionTool", "init, setRegion= null");
                return;
            }
            try {
                String upperCase = str.toUpperCase();
                if (!com.opos.cmn.an.d.a.a(upperCase) && !upperCase.contentEquals(f7293a)) {
                    f7293a = upperCase;
                    if (context != null) {
                        final Context applicationContext = context.getApplicationContext();
                        new Thread(new Runnable() { // from class: com.opos.cmn.biz.a.d.1
                            @Override // java.lang.Runnable
                            public void run() {
                                f.b(applicationContext, d.f7293a);
                            }
                        }).start();
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("RegionTool", "setRegion", e);
            }
            com.opos.cmn.an.f.a.a("RegionTool", "init, setRegion=" + str);
        }
    }
}
