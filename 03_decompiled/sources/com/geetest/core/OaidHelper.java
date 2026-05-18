package com.geetest.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class OaidHelper {
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getOaid(android.content.Context r6) {
        /*
            boolean r0 = com.geetest.core.c.a()
            java.lang.String r1 = "ro.build.version.emui"
            r2 = 0
            java.lang.String r3 = ""
            r4 = 1
            if (r0 != 0) goto L18
            java.lang.String r0 = com.geetest.core.c.a(r1, r3)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r0 = r0 ^ r4
            if (r0 == 0) goto L26
        L18:
            android.content.pm.PackageManager r0 = r6.getPackageManager()
            java.lang.String r5 = "com.huawei.hwid"
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r5, r2)     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L26
            r0 = r4
            goto L30
        L26:
            com.geetest.core.b5 r0 = com.geetest.core.c.b(r6)
            boolean r0 = r0.a()
            goto L30
        L2f:
            r0 = r2
        L30:
            if (r0 == 0) goto L7a
            boolean r0 = com.geetest.core.c.a()     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L72
            java.lang.String r0 = com.geetest.core.c.a(r1, r3)     // Catch: java.lang.Throwable -> L70
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L70
            r0 = r0 ^ r4
            if (r0 == 0) goto L44
            goto L72
        L44:
            java.lang.String[] r0 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L70
            java.util.concurrent.CountDownLatch r1 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L70
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L70
            com.geetest.core.y4 r4 = new com.geetest.core.y4     // Catch: java.lang.Throwable -> L70
            r4.<init>(r0, r1)     // Catch: java.lang.Throwable -> L70
            com.geetest.core.b5 r6 = com.geetest.core.c.b(r6)     // Catch: java.lang.Throwable -> L70
            r6.getClass()     // Catch: java.lang.Throwable -> L70
            r6.a(r4)     // Catch: java.lang.Throwable -> L70
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L70
            r4 = 1
            boolean r6 = r1.await(r4, r6)     // Catch: java.lang.Throwable -> L70
            if (r6 == 0) goto L7a
            r6 = r0[r2]     // Catch: java.lang.Throwable -> L70
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L70
            if (r6 != 0) goto L7a
            r6 = r0[r2]     // Catch: java.lang.Throwable -> L70
        L6e:
            r3 = r6
            goto L7a
        L70:
            r6 = move-exception
            goto L77
        L72:
            java.lang.String r6 = com.geetest.core.z4.a(r6)     // Catch: java.lang.Throwable -> L70
            goto L6e
        L77:
            r6.printStackTrace()
        L7a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.core.OaidHelper.getOaid(android.content.Context):java.lang.String");
    }
}
