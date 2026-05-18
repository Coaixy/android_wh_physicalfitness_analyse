package com.huawei.hms.ads;

import android.content.Context;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cz extends cr {
    private static final int B = 32;
    private static final int C = 8;
    private static final byte[] F = new byte[0];
    public static final String I = "CN";
    private static da S = null;
    private static final String Z = "ThirdDeviceImpl";

    public cz(Context context) {
        super(context);
    }

    private static da I(Context context) {
        da daVar;
        synchronized (F) {
            try {
                if (S == null) {
                    S = new cz(context);
                }
                daVar = S;
            } catch (Throwable th) {
                throw th;
            }
        }
        return daVar;
    }

    public static da V(Context context) {
        return I(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0010, code lost:
    
        r5 = r5.getRootWindowInsets().getDisplayCutout();
     */
    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int Code(android.view.View r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 != 0) goto L4
            return r0
        L4:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L30
            r2 = 28
            if (r1 < r2) goto L32
            android.view.WindowInsets r1 = r5.getRootWindowInsets()     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L32
            android.view.WindowInsets r5 = r5.getRootWindowInsets()     // Catch: java.lang.Throwable -> L30
            android.view.DisplayCutout r5 = defpackage.m71.OooO00o(r5)     // Catch: java.lang.Throwable -> L30
            if (r5 == 0) goto L32
            java.util.List r5 = defpackage.zj1.OooO00o(r5)     // Catch: java.lang.Throwable -> L30
            boolean r1 = com.huawei.openalliance.ad.utils.ag.Code(r5)     // Catch: java.lang.Throwable -> L30
            if (r1 != 0) goto L32
            r1 = 0
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Throwable -> L30
            android.graphics.Rect r5 = (android.graphics.Rect) r5     // Catch: java.lang.Throwable -> L30
            int r0 = r5.height()     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r5 = move-exception
            goto L6f
        L32:
            java.lang.String r5 = "android"
            java.lang.String r1 = "dimen"
            if (r0 >= 0) goto L50
            android.content.Context r2 = r4.Code     // Catch: java.lang.Throwable -> L30
            android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = "notch_height"
            int r2 = r2.getIdentifier(r3, r1, r5)     // Catch: java.lang.Throwable -> L30
            if (r2 <= 0) goto L50
            android.content.Context r3 = r4.Code     // Catch: java.lang.Throwable -> L30
            android.content.res.Resources r3 = r3.getResources()     // Catch: java.lang.Throwable -> L30
            int r0 = r3.getDimensionPixelSize(r2)     // Catch: java.lang.Throwable -> L30
        L50:
            if (r0 >= 0) goto L82
            android.content.Context r2 = r4.Code     // Catch: java.lang.Throwable -> L30
            android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = "status_bar_height"
            int r5 = r2.getIdentifier(r3, r1, r5)     // Catch: java.lang.Throwable -> L30
            if (r5 <= 0) goto L6a
            android.content.Context r1 = r4.Code     // Catch: java.lang.Throwable -> L30
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Throwable -> L30
            int r0 = r1.getDimensionPixelSize(r5)     // Catch: java.lang.Throwable -> L30
        L6a:
            if (r0 != 0) goto L82
            r0 = 110(0x6e, float:1.54E-43)
            goto L82
        L6f:
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getSimpleName()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r1 = "ThirdDeviceImpl"
            java.lang.String r2 = "getNotchHeight err: %s"
            com.huawei.hms.ads.fh.V(r1, r2, r5)
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.cz.Code(android.view.View):int");
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public boolean Code() {
        return "CN".equalsIgnoreCase(ej.Code(this.Code).Y());
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public boolean V() {
        return Code();
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public boolean Code(Context context) {
        String str;
        boolean z = false;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            if (((Integer) cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, "ro.miui.notch", 0)).intValue() != 0) {
                z = true;
            }
        } catch (Throwable th) {
            fh.I(Z, "isNotchEnable mi Throwable:" + th.getClass().getSimpleName());
        }
        fh.Code(Z, "isNotchEnable xiaomi, hasNotch = %s", Boolean.valueOf(z));
        if (!z) {
            try {
                z = context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
            } catch (Throwable th2) {
                fh.I(Z, "isNotchEnable oppo Throwable:" + th2.getClass().getSimpleName());
            }
        }
        fh.Code(Z, "isNotchEnable oppo, hasNotch = %s", Boolean.valueOf(z));
        if (!z) {
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
                Method method = loadClass.getMethod("isFeatureSupport", Integer.TYPE);
                ((Boolean) method.invoke(loadClass, 32)).booleanValue();
                z = ((Boolean) method.invoke(loadClass, 8)).booleanValue();
            } catch (ClassNotFoundException unused) {
                str = "hasNotchAtVivo ClassNotFoundException";
                fh.Z("Notch", str);
                fh.Code(Z, "isNotchEnable vivo, hasNotch = %s", Boolean.valueOf(z));
                return z;
            } catch (NoSuchMethodException unused2) {
                str = "hasNotchAtVivo NoSuchMethodException";
                fh.Z("Notch", str);
                fh.Code(Z, "isNotchEnable vivo, hasNotch = %s", Boolean.valueOf(z));
                return z;
            } catch (Exception unused3) {
                str = "hasNotchAtVivo Exception";
                fh.Z("Notch", str);
                fh.Code(Z, "isNotchEnable vivo, hasNotch = %s", Boolean.valueOf(z));
                return z;
            }
        }
        fh.Code(Z, "isNotchEnable vivo, hasNotch = %s", Boolean.valueOf(z));
        return z;
    }
}
