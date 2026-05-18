package com.yfanads.android.adx.utils;

import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f12510a;
    public static final Method b;
    public static final Method c;

    static {
        try {
            f12510a = Class.class.getDeclaredMethod("forName", String.class);
            b = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            c = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0005, B:7:0x0035, B:19:0x002c), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(android.telephony.TelephonyManager r4, java.lang.Class[] r5, java.lang.Object... r6) {
        /*
            java.lang.String r0 = "android.telephony.TelephonyManager"
            java.lang.String r1 = "getServiceStateForSubscriber"
            r2 = 0
            boolean r3 = a()     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L32
            java.lang.reflect.Method r3 = com.yfanads.android.adx.utils.c.f12510a     // Catch: java.lang.Throwable -> L2a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r0 = r3.invoke(r2, r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.Class r0 = (java.lang.Class) r0     // Catch: java.lang.Throwable -> L2a
            java.lang.reflect.Method r3 = com.yfanads.android.adx.utils.c.b     // Catch: java.lang.Throwable -> L2a
            java.lang.Object[] r5 = new java.lang.Object[]{r1, r5}     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r5 = r3.invoke(r0, r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch: java.lang.Throwable -> L2a
            r0 = 1
            r5.setAccessible(r0)     // Catch: java.lang.Throwable -> L28
            goto L33
        L28:
            r0 = move-exception
            goto L2c
        L2a:
            r0 = move-exception
            r5 = r2
        L2c:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L30
            goto L33
        L30:
            r4 = move-exception
            goto L3a
        L32:
            r5 = r2
        L33:
            if (r5 == 0) goto L3d
            java.lang.Object r2 = r5.invoke(r4, r6)     // Catch: java.lang.Throwable -> L30
            goto L3d
        L3a:
            r4.printStackTrace()
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.utils.c.a(android.telephony.TelephonyManager, java.lang.Class[], java.lang.Object[]):java.lang.Object");
    }

    public static boolean a() {
        return (f12510a == null || b == null || c == null) ? false : true;
    }
}
