package com.opos.cmn.an.c;

import android.os.Build;
import android.os.SystemProperties;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f7209a;
    public static final String b;
    public static final String c;
    public static final String d;
    private static String e;
    private static String f;
    private static final String g;
    private static final String h;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("ro.build.version.");
        String str = com.opos.cmn.an.b.a.c;
        sb.append(str);
        sb.append("rom");
        g = sb.toString();
        h = "persist.sys." + str + ".region";
        f7209a = com.opos.cmn.an.b.b.a("Z2V0Q29sb3JPU1ZFUlNJT04=");
        b = com.opos.cmn.an.b.b.a("Y29tLmNvbG9yLm9zLkNvbG9yQnVpbGQ=");
        c = com.opos.cmn.an.b.b.a("Z2V0Q29sb3JPU1Zlck5hbWU=");
        d = com.opos.cmn.an.b.b.a("Z2V0Q29sb3JPU1ZlckNvZGU=");
    }

    public static String a() {
        if (e == null) {
            try {
                e = SystemProperties.get("ro.build.display.id");
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.c("OSPropertyTool", "getOSVerName", e2);
            }
        }
        String str = e;
        return str != null ? str : "";
    }

    public static String b() {
        if (f == null) {
            if (Build.VERSION.SDK_INT > 29) {
                try {
                    f = SystemProperties.get("ro.build.version.oplusrom");
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(f)) {
                try {
                    f = SystemProperties.get(g);
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.c("OSPropertyTool", c, e2);
                }
            }
        }
        String str = f;
        return str != null ? str : "";
    }

    public static int c() {
        int i = 0;
        try {
            if (Build.VERSION.SDK_INT > 29) {
                try {
                    Object invoke = Class.forName("com.oplus.os.OplusBuild").getMethod("getOplusOSVERSION", null).invoke(null, null);
                    if (invoke instanceof Integer) {
                        i = ((Integer) invoke).intValue();
                    }
                } catch (Throwable unused) {
                }
            }
            if (i > 0) {
                return i;
            }
            Object invoke2 = Class.forName(b).getMethod(f7209a, null).invoke(null, null);
            return invoke2 instanceof Integer ? ((Integer) invoke2).intValue() : i;
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.c("OSPropertyTool", d, th);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0020 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String d() {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            java.lang.String r2 = "cn"
            java.lang.String r3 = ""
            if (r0 <= r1) goto L19
            int r0 = c()     // Catch: java.lang.Exception -> L19
            r1 = 22
            if (r0 < r1) goto L19
            java.lang.String r0 = "persist.sys.oplus.region"
            java.lang.String r0 = android.os.SystemProperties.get(r0, r2)     // Catch: java.lang.Exception -> L19
            goto L1a
        L19:
            r0 = r3
        L1a:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L49
            java.lang.String r1 = com.opos.cmn.an.c.c.d()     // Catch: java.lang.Exception -> L3d
            boolean r4 = com.opos.cmn.an.d.a.a(r1)     // Catch: java.lang.Exception -> L3d
            if (r4 != 0) goto L3f
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Exception -> L3d
            java.lang.String r4 = com.opos.cmn.an.b.a.f7205a     // Catch: java.lang.Exception -> L3d
            boolean r1 = r1.equalsIgnoreCase(r4)     // Catch: java.lang.Exception -> L3d
            if (r1 == 0) goto L3f
            java.lang.String r1 = "persist.sys.oem.region"
        L38:
            java.lang.String r0 = android.os.SystemProperties.get(r1, r2)     // Catch: java.lang.Exception -> L3d
            goto L49
        L3d:
            r1 = move-exception
            goto L42
        L3f:
            java.lang.String r1 = com.opos.cmn.an.c.d.h     // Catch: java.lang.Exception -> L3d
            goto L38
        L42:
            java.lang.String r2 = "OSPropertyTool"
            java.lang.String r4 = "getRegion"
            com.opos.cmn.an.f.a.c(r2, r4, r1)
        L49:
            if (r0 == 0) goto L4c
            r3 = r0
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.an.c.d.d():java.lang.String");
    }
}
