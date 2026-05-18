package com.hihonor.adsdk.base.download;

import android.content.Context;
import android.text.TextUtils;
import com.hihonor.android.app.PackageManagerEx;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class q {
    private static final String hnadsa = "SysAPPHelper";
    private static final String hnadsb = "preload/app";
    private static final String hnadsc = "com." + com.hihonor.adsdk.base.j.m.hnadsa() + ".android.app.PackageManagerEx";

    private static boolean hnadsa(String str) {
        if (!com.hihonor.adsdk.base.j.j.hnadsr()) {
            return PackageManagerEx.scanInstallApk(str);
        }
        try {
            Class<?> cls = Class.forName(hnadsc);
            Boolean bool = (Boolean) cls.getDeclaredMethod("scanInstallApk", String.class).invoke(cls.newInstance(), str);
            if (bool != null) {
                return bool.booleanValue();
            }
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "error= " + e.getMessage(), new Object[0]);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (android.text.TextUtils.isEmpty(r4) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        com.hihonor.adsdk.common.b.b.hnadsc(com.hihonor.adsdk.base.download.q.hnadsa, "recoverSysApp appPath is empty!!!", new java.lang.Object[0]);
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        com.hihonor.adsdk.common.b.b.hnadsc(com.hihonor.adsdk.base.download.q.hnadsa, "recoverSysApp, recoverSuccess: " + r9, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r3 = r9;
        r9 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        new com.hihonor.adsdk.base.g.j.d.x("", com.hihonor.adsdk.base.g.j.g.b.hnadsb(), com.hihonor.adsdk.base.ErrorCode.AD_RECOVER_SYS_APP_ERR, "recoverSysApp,fail.,Exception msg : " + r9.getMessage() + "magicOs is " + com.hihonor.adsdk.base.j.j.hnadsg()).hnadse();
        r0 = new java.lang.StringBuilder();
        r0.append("recoverSysApp, fail : ");
        r0.append(r9.getMessage());
        com.hihonor.adsdk.common.b.b.hnadse(com.hihonor.adsdk.base.download.q.hnadsa, r0.toString(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        r9 = hnadsa(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean hnadsb(java.lang.String r9) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "SysAPPHelper"
            r2 = 0
            java.util.List r3 = com.hihonor.adsdk.base.j.j.hnadsb()     // Catch: java.lang.Throwable -> L27
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L27
        Ld:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L33
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L27
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L27
            android.content.pm.PackageInfo r5 = com.hihonor.adsdk.base.j.j.hnadsb(r4)     // Catch: java.lang.Throwable -> L27
            if (r5 != 0) goto L2a
            java.lang.String r9 = "recoverSysApp but packageInfo is null by getPackageArchiveInfo"
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L27
            com.hihonor.adsdk.common.b.b.hnadse(r1, r9, r3)     // Catch: java.lang.Throwable -> L27
            return r2
        L27:
            r9 = move-exception
            r3 = r2
            goto L62
        L2a:
            java.lang.String r5 = r5.packageName     // Catch: java.lang.Throwable -> L27
            boolean r5 = r9.equals(r5)     // Catch: java.lang.Throwable -> L27
            if (r5 == 0) goto Ld
            goto L34
        L33:
            r4 = r0
        L34:
            boolean r9 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L27
            if (r9 == 0) goto L43
            java.lang.String r9 = "recoverSysApp appPath is empty!!!"
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L27
            com.hihonor.adsdk.common.b.b.hnadsc(r1, r9, r3)     // Catch: java.lang.Throwable -> L27
            r9 = r2
            goto L47
        L43:
            boolean r9 = hnadsa(r4)     // Catch: java.lang.Throwable -> L27
        L47:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
            r3.<init>()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r4 = "recoverSysApp, recoverSuccess: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L5e
            r3.append(r9)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L5e
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L5e
            com.hihonor.adsdk.common.b.b.hnadsc(r1, r3, r4)     // Catch: java.lang.Throwable -> L5e
            goto Lac
        L5e:
            r3 = move-exception
            r8 = r3
            r3 = r9
            r9 = r8
        L62:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "recoverSysApp,fail.,Exception msg : "
            r4.append(r5)
            java.lang.String r5 = r9.getMessage()
            r4.append(r5)
            java.lang.String r5 = "magicOs is "
            r4.append(r5)
            java.lang.String r5 = com.hihonor.adsdk.base.j.j.hnadsg()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.hihonor.adsdk.base.g.j.d.h1.a r5 = com.hihonor.adsdk.base.g.j.g.b.hnadsb()
            com.hihonor.adsdk.base.g.j.d.x r6 = new com.hihonor.adsdk.base.g.j.d.x
            r7 = 30070(0x7576, float:4.2137E-41)
            r6.<init>(r0, r5, r7, r4)
            r6.hnadse()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "recoverSysApp, fail : "
            r0.append(r4)
            java.lang.String r9 = r9.getMessage()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[r2]
            com.hihonor.adsdk.common.b.b.hnadse(r1, r9, r0)
            r9 = r3
        Lac:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.adsdk.base.download.q.hnadsb(java.lang.String):boolean");
    }

    public static boolean hnadsa(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "checkInstalled: Exception: " + e.getMessage(), new Object[0]);
            return false;
        }
    }

    public static boolean hnadsa(Context context) {
        if (Objects.isNull(context)) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "checkInstallType but context is null.", new Object[0]);
            return false;
        }
        try {
            String packageName = context.getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "checkInstallType but pkgName isEmpty.", new Object[0]);
                return false;
            }
            String str = context.getPackageManager().getApplicationInfo(packageName, 0).sourceDir;
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "isRecoverableApp " + str.contains(hnadsb), new Object[0]);
            return str.contains(hnadsb);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "checkInstallType: Exception: " + e.getMessage(), new Object[0]);
            return false;
        }
    }
}
