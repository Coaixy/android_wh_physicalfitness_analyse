package com.oplus.log.d;

import android.os.Build;
import android.text.TextUtils;
import com.acse.ottn.p3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private static String f7150a = "";
    private static String b = null;
    private static int c = -1;

    public static String a() {
        return (d() || f()) ? g() : e() ? d.b() : "UNKNOWN";
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (com.oplus.log.d.b.a().getPackageManager().hasSystemFeature("com." + com.oplus.log.d.g.g + ".mobilephone") != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (com.oplus.log.d.g.d.equalsIgnoreCase(r1) != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b() {
        /*
            java.lang.String r0 = com.oplus.log.d.f.b
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            java.lang.String r0 = com.oplus.log.d.f.b
            return r0
        Lb:
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r1 = com.oplus.log.d.g.f7151a
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L22
            java.lang.String r1 = h()
            java.lang.String r2 = com.oplus.log.d.g.d
            boolean r2 = r2.equalsIgnoreCase(r1)
            if (r2 == 0) goto L64
            goto L65
        L22:
            java.lang.String r1 = com.oplus.log.d.g.d
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 != 0) goto L64
            java.lang.String r1 = com.oplus.log.d.g.f
            boolean r2 = r1.equalsIgnoreCase(r0)
            if (r2 == 0) goto L33
            goto L64
        L33:
            r2 = 0
            android.content.Context r3 = com.oplus.log.d.b.a()     // Catch: java.lang.Throwable -> L58
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: java.lang.Throwable -> L58
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L58
            java.lang.String r5 = "com."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L58
            java.lang.String r5 = com.oplus.log.d.g.g     // Catch: java.lang.Throwable -> L58
            r4.append(r5)     // Catch: java.lang.Throwable -> L58
            java.lang.String r5 = ".mobilephone"
            r4.append(r5)     // Catch: java.lang.Throwable -> L58
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L58
            boolean r3 = r3.hasSystemFeature(r4)     // Catch: java.lang.Throwable -> L58
            if (r3 == 0) goto L62
            goto L65
        L58:
            r1 = move-exception
            boolean r3 = com.oplus.log.b.c()
            if (r3 == 0) goto L62
            r1.printStackTrace()
        L62:
            r1 = r2
            goto L65
        L64:
            r1 = r0
        L65:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L6c
            goto L6d
        L6c:
            r0 = r1
        L6d:
            com.oplus.log.d.f.b = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.log.d.f.b():java.lang.String");
    }

    public static String c() {
        return String.valueOf((d() || f()) ? i() : e() ? d.a() : -1);
    }

    private static boolean d() {
        return g.f7151a.equalsIgnoreCase(TextUtils.isEmpty(b) ? b() : b);
    }

    private static boolean e() {
        return g.f.equalsIgnoreCase(TextUtils.isEmpty(b) ? b() : b);
    }

    private static boolean f() {
        return g.d.equalsIgnoreCase(TextUtils.isEmpty(b) ? b() : b);
    }

    private static String g() {
        if (TextUtils.isEmpty(f7150a)) {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                f7150a = (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, "ro.build.version." + g.b + "rom", "0");
            } catch (Exception e) {
                if (com.oplus.log.b.c()) {
                    e.printStackTrace();
                }
            }
        }
        return f7150a;
    }

    private static String h() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, "ro.product.brand.sub", "");
        } catch (Exception e) {
            if (!com.oplus.log.b.c()) {
                return "";
            }
            e.printStackTrace();
            return "";
        }
    }

    private static int i() {
        int i;
        String str;
        StringBuilder sb;
        int i2 = c;
        if (i2 >= 0) {
            return i2;
        }
        try {
            if (Build.VERSION.SDK_INT > 29) {
                str = "com.oplus.os.OplusBuild";
                sb = new StringBuilder(p3.f);
                sb.append(g.n);
                sb.append("VERSION");
            } else {
                str = "com." + g.l + ".os." + g.m;
                sb = new StringBuilder(p3.f);
                sb.append(g.h);
                sb.append("VERSION");
            }
            i = ((Integer) j.a(j.a(str), sb.toString(), null, null)).intValue();
        } catch (Exception e) {
            if (com.oplus.log.b.c()) {
                e.printStackTrace();
            }
            i = 0;
        }
        if (i == 0) {
            try {
                String a2 = a();
                if (a2.startsWith("V1.4")) {
                    return 3;
                }
                if (a2.startsWith("V2.0")) {
                    return 4;
                }
                if (a2.startsWith("V2.1")) {
                    return 5;
                }
            } catch (Exception e2) {
                if (com.oplus.log.b.c()) {
                    e2.printStackTrace();
                }
            }
        }
        c = i;
        return i;
    }
}
