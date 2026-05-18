package com.gtups.sdk.a;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import com.gtups.sdk.core.CoreConsts;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f4785a = "Smartisan".toLowerCase();
    private static int b = CoreConsts.Device.NONE.code;

    public static int a() {
        ResolveInfo resolveService;
        if (b == CoreConsts.Device.NONE.code) {
            if (b()) {
                b = CoreConsts.Device.SMARTISAN.code;
            } else if (c()) {
                b = CoreConsts.Device.HISENSE.code;
            } else {
                String lowerCase = Build.BRAND.toLowerCase();
                if (!TextUtils.isEmpty(lowerCase) && lowerCase.contains("sony") && (resolveService = com.gtups.sdk.core.b.c.getPackageManager().resolveService(new Intent("com.sonymobile.action.service.DEVICE_SDK_INFO"), 64)) != null && resolveService.serviceInfo != null) {
                    b = CoreConsts.Device.SONY.code;
                }
            }
        }
        return b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r4 <= r5) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        if (r7 >= r4) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
    
        if (java.lang.Integer.parseInt(r2[r7]) <= 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0093, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (r7 >= r5) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009e, code lost:
    
        if (java.lang.Integer.parseInt(r1[r7]) <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a0, code lost:
    
        r2 = 65535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a3, code lost:
    
        r8 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean b() {
        /*
            r0 = 1
            java.lang.String r1 = "\\."
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r3 = 0
            java.lang.String r4 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L83
            java.lang.String r5 = com.gtups.sdk.a.b.f4785a     // Catch: java.lang.Throwable -> L83
            java.lang.String r4 = r4.toLowerCase()     // Catch: java.lang.Throwable -> L83
            boolean r4 = android.text.TextUtils.equals(r5, r4)     // Catch: java.lang.Throwable -> L83
            if (r4 != 0) goto L15
            return r3
        L15:
            java.lang.String r4 = "android.os.SystemProperties"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Throwable -> L83
            java.lang.String r5 = "get"
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r2}     // Catch: java.lang.Throwable -> L83
            java.lang.reflect.Method r2 = r4.getMethod(r5, r2)     // Catch: java.lang.Throwable -> L83
            r2.setAccessible(r0)     // Catch: java.lang.Throwable -> L83
            java.lang.String r4 = "ro.smartisan.version"
            java.lang.String r5 = "unknown"
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}     // Catch: java.lang.Throwable -> L83
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r4)     // Catch: java.lang.Throwable -> L83
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L83
            java.lang.String r4 = "-"
            java.lang.String[] r2 = r2.split(r4)     // Catch: java.lang.Throwable -> L83
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L83
            java.lang.String r4 = "([0-9]+)?((\\.[0-9]+)*)?"
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Throwable -> L83
            java.lang.String r5 = "7.2.0"
            boolean r6 = r2.matches(r4)     // Catch: java.lang.Throwable -> L83
            if (r6 == 0) goto La7
            boolean r4 = r5.matches(r4)     // Catch: java.lang.Throwable -> L83
            if (r4 != 0) goto L57
            goto La7
        L57:
            java.lang.String[] r2 = r2.split(r1)     // Catch: java.lang.Throwable -> L83
            java.lang.String[] r1 = r5.split(r1)     // Catch: java.lang.Throwable -> L83
            int r4 = r2.length     // Catch: java.lang.Throwable -> L83
            int r5 = r1.length     // Catch: java.lang.Throwable -> L83
            if (r4 <= r5) goto L65
            r6 = r4
            goto L66
        L65:
            r6 = r5
        L66:
            r7 = r3
        L67:
            if (r7 >= r6) goto La5
            r8 = -1
            if (r7 >= r4) goto L85
            if (r7 >= r5) goto L85
            r9 = r2[r7]     // Catch: java.lang.Throwable -> L83
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.Throwable -> L83
            r10 = r1[r7]     // Catch: java.lang.Throwable -> L83
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Throwable -> L83
            if (r9 <= r10) goto L7e
            r8 = r0
            goto La8
        L7e:
            if (r9 >= r10) goto L81
            goto La8
        L81:
            int r7 = r7 + r0
            goto L67
        L83:
            r0 = move-exception
            goto Lac
        L85:
            if (r4 <= r5) goto L95
            r8 = r3
        L88:
            if (r7 >= r4) goto La8
            r1 = r2[r7]     // Catch: java.lang.Throwable -> L83
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L83
            if (r1 <= 0) goto L93
            r8 = r0
        L93:
            int r7 = r7 + r0
            goto L88
        L95:
            r2 = r3
        L96:
            if (r7 >= r5) goto La3
            r4 = r1[r7]     // Catch: java.lang.Throwable -> L83
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> L83
            if (r4 <= 0) goto La1
            r2 = r8
        La1:
            int r7 = r7 + r0
            goto L96
        La3:
            r8 = r2
            goto La8
        La5:
            r8 = r3
            goto La8
        La7:
            r8 = -2
        La8:
            if (r8 < 0) goto Lab
            return r0
        Lab:
            return r3
        Lac:
            r0.getMessage()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gtups.sdk.a.b.b():boolean");
    }

    private static boolean c() {
        try {
            PackageManager packageManager = com.gtups.sdk.core.b.c.getPackageManager();
            Intent intent = new Intent();
            intent.setPackage("com.hmct.push");
            return packageManager.resolveService(intent, 64) != null;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }
}
