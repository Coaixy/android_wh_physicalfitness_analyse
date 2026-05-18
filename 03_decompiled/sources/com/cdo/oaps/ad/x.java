package com.cdo.oaps.ad;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class x {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x003f -> B:12:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float a(android.content.Context r4) {
        /*
            java.lang.String r0 = "oaps_version"
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            java.lang.String r2 = "com.nearme.gamecenter"
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r2, r3)     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            android.os.Bundle r2 = r1.metaData     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            if (r2 == 0) goto L3f
            boolean r2 = r2.containsKey(r0)     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            if (r2 == 0) goto L3f
            android.os.Bundle r1 = r1.metaData     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            if (r0 == 0) goto L3f
            boolean r1 = r0 instanceof java.lang.Number     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            if (r1 == 0) goto L2f
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            goto L41
        L2b:
            r0 = move-exception
            goto L3c
        L2d:
            r0 = move-exception
            goto L3c
        L2f:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> L2b android.content.pm.PackageManager.NameNotFoundException -> L2d
            goto L41
        L3c:
            r0.printStackTrace()
        L3f:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
        L41:
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L47
            return r0
        L47:
            float r4 = com.cdo.oaps.ad.w.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdo.oaps.ad.x.a(android.content.Context):float");
    }
}
