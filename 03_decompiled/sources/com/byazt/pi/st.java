package com.byazt.pi;

import com.bytedance.pangle.log.ZeusLogger;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 988, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static Method ix;
    public static Method k;
    public static Method l;
    public static Method st;

    static {
        try {
            st = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            ix = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            l = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            k = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable th) {
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "DoubleReflectorinit failed", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Field st(java.lang.Class<?> r6, java.lang.String r7) {
        /*
            java.lang.reflect.Method r0 = com.byazt.pi.st.st
            r1 = 0
            if (r0 == 0) goto L40
            java.lang.Object[] r2 = new java.lang.Object[]{r7}     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r0 = r0.invoke(r6, r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L18
            r1 = 1
            r0.setAccessible(r1)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L1e
        L18:
            r1 = r0
            goto L40
        L1a:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L1e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "DoubleReflector"
            r2.<init>(r3)
            java.lang.String r3 = r6.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r7}
            java.lang.String r4 = "getField %s#%s failed !!!"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "Zeus_pangle"
            com.bytedance.pangle.log.ZeusLogger.w(r3, r2, r1)
            goto L18
        L40:
            if (r1 == 0) goto L43
            return r1
        L43:
            java.lang.reflect.Field r6 = com.byazt.cp.st.st(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pi.st.st(java.lang.Class, java.lang.String):java.lang.reflect.Field");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Method st(java.lang.Class<?> r6, java.lang.String r7, java.lang.Class<?>... r8) {
        /*
            java.lang.reflect.Method r0 = com.byazt.pi.st.ix
            r1 = 0
            if (r0 == 0) goto L40
            java.lang.Object[] r2 = new java.lang.Object[]{r7, r8}     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r0 = r0.invoke(r6, r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L18
            r1 = 1
            r0.setAccessible(r1)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L1e
        L18:
            r1 = r0
            goto L40
        L1a:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L1e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "DoubleReflector"
            r2.<init>(r3)
            java.lang.String r3 = r6.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r7}
            java.lang.String r4 = "getMethod %s#%s failed !!!"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "Zeus_pangle"
            com.bytedance.pangle.log.ZeusLogger.w(r3, r2, r1)
            goto L18
        L40:
            if (r1 == 0) goto L43
            return r1
        L43:
            java.lang.reflect.Method r6 = com.byazt.cp.st.st(r6, r7, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pi.st.st(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Constructor st(java.lang.Class<?> r4, java.lang.Class<?>... r5) {
        /*
            java.lang.reflect.Method r0 = com.byazt.pi.st.l
            if (r0 == 0) goto L3a
            java.lang.Object[] r1 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r0 = r0.invoke(r4, r1)     // Catch: java.lang.Throwable -> Lf
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0     // Catch: java.lang.Throwable -> Lf
            goto L3b
        Lf:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DoubleReflector"
            r1.<init>(r2)
            java.lang.String r2 = r4.getName()
            if (r5 == 0) goto L1f
            int r3 = r5.length
            goto L20
        L1f:
            r3 = 0
        L20:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "getConstructor %s<init>%s failed !!!"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Zeus_pangle"
            com.bytedance.pangle.log.ZeusLogger.w(r2, r1, r0)
        L3a:
            r0 = 0
        L3b:
            if (r0 == 0) goto L3e
            return r0
        L3e:
            java.lang.reflect.Constructor r4 = com.byazt.cp.st.st(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pi.st.st(java.lang.Class, java.lang.Class[]):java.lang.reflect.Constructor");
    }
}
