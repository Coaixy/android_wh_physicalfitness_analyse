package com.opos.cmn.g.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f7489a = false;
    private static volatile com.opos.cmn.g.a.a b;

    public static class b extends com.opos.cmn.g.a.a {
        private b() {
        }

        @Override // com.opos.cmn.g.a.a
        public String a(Context context) {
            return com.oplus.stdid.sdk.a.d(context);
        }

        @Override // com.opos.cmn.g.a.a
        public String b(Context context) {
            return com.oplus.stdid.sdk.a.e(context);
        }

        @Override // com.opos.cmn.g.a.a
        public boolean c(Context context) {
            return com.oplus.stdid.sdk.a.c(context);
        }

        @Override // com.opos.cmn.g.a.a
        public void d(Context context) {
            com.oplus.stdid.sdk.a.b(context);
        }

        @Override // com.opos.cmn.g.a.a
        public boolean a() {
            return com.oplus.stdid.sdk.a.a();
        }
    }

    private static synchronized com.opos.cmn.g.a.a a() {
        com.opos.cmn.g.a.a aVar;
        synchronized (g.class) {
            try {
                if (b == null) {
                    b = new b();
                }
                aVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public static String b(Context context) {
        Exception e;
        String str;
        long currentTimeMillis;
        try {
            currentTimeMillis = System.currentTimeMillis();
            e(context);
            str = a().a() ? a().b(context) : "";
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        try {
            com.opos.cmn.an.f.a.a("IdentifierManager", "getDUID costTime=" + (System.currentTimeMillis() - currentTimeMillis) + " result=" + str);
        } catch (Exception e3) {
            e = e3;
            com.opos.cmn.an.f.a.c("IdentifierManager", "", e);
            return str;
        }
        return str;
    }

    public static boolean c(Context context) {
        boolean z;
        try {
            e(context);
            z = a().a();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("IdentifierManager", "", e);
            z = false;
        }
        com.opos.cmn.an.f.a.a("IdentifierManager", "isSupportedOpenId " + z);
        return z;
    }

    public static boolean d(Context context) {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            e(context);
            z = a().c(context);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("IdentifierManager", "", e);
            z = false;
        }
        com.opos.cmn.an.f.a.a("IdentifierManager", "getOUIDStatus costTime=" + (System.currentTimeMillis() - currentTimeMillis) + " result=" + z);
        return z;
    }

    private static void e(Context context) {
        if (f7489a) {
            return;
        }
        a().d(context);
        f7489a = true;
    }

    public static String a(Context context) {
        Exception e;
        String str;
        long currentTimeMillis;
        try {
            currentTimeMillis = System.currentTimeMillis();
            e(context);
            str = a().a() ? a().a(context) : "";
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        try {
            com.opos.cmn.an.f.a.a("IdentifierManager", "getOUID costTime=" + (System.currentTimeMillis() - currentTimeMillis) + " result=" + str);
        } catch (Exception e3) {
            e = e3;
            com.opos.cmn.an.f.a.c("IdentifierManager", "", e);
            return str;
        }
        return str;
    }
}
