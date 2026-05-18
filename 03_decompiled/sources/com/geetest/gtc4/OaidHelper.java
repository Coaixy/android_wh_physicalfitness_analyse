package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class OaidHelper {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0070 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getOaid(android.content.Context r6) {
        /*
            boolean r0 = com.geetest.gtc4.g6.c()
            r1 = 1
            java.lang.String r2 = "ro.build.version.emui"
            java.lang.String r3 = ""
            if (r0 != 0) goto L16
            java.lang.String r0 = com.geetest.gtc4.g6.a(r2, r3)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L25
        L16:
            android.content.pm.PackageManager r0 = r6.getPackageManager()
            r4 = 0
            java.lang.String r5 = "com.huawei.hwid"
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r5, r4)     // Catch: java.lang.Exception -> L2d
            if (r0 == 0) goto L25
            r4 = r1
            goto L2d
        L25:
            com.geetest.gtc4.x4 r0 = com.geetest.gtc4.f6.a(r6)
            boolean r4 = r0.a()
        L2d:
            if (r4 == 0) goto L70
            boolean r0 = com.geetest.gtc4.g6.c()     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L6b
            java.lang.String r0 = com.geetest.gtc4.g6.a(r2, r3)     // Catch: java.lang.Throwable -> L70
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L40
            goto L6b
        L40:
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference     // Catch: java.lang.Throwable -> L70
            r0.<init>()     // Catch: java.lang.Throwable -> L70
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L70
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L70
            com.geetest.gtc4.i3 r1 = new com.geetest.gtc4.i3     // Catch: java.lang.Throwable -> L70
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L70
            com.geetest.gtc4.x4 r6 = com.geetest.gtc4.f6.a(r6)     // Catch: java.lang.Throwable -> L70
            r6.getClass()     // Catch: java.lang.Throwable -> L70
            r6.a(r1)     // Catch: java.lang.Throwable -> L70
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L70
            r4 = 1
            boolean r6 = r2.await(r4, r6)     // Catch: java.lang.Throwable -> L70
            if (r6 == 0) goto L70
            java.lang.Object r6 = r0.get()     // Catch: java.lang.Throwable -> L70
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L70
        L69:
            r3 = r6
            goto L70
        L6b:
            java.lang.String r6 = com.geetest.gtc4.h4.a(r6)     // Catch: java.lang.Throwable -> L70
            goto L69
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.gtc4.OaidHelper.getOaid(android.content.Context):java.lang.String");
    }
}
