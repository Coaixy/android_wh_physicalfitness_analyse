package com.huawei.hms.ads.uiengineloader;

import com.acse.ottn.p3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class ab {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5420a = "EmuiUtil";
    private static final String b = "EMUI_SDK_INT";
    private static final String c = "com.huawei.android.os.BuildEx$VERSION";
    private static final int d = -1;
    private static final int e = 7;
    private static final int f = 8;
    private static final int g = 9;
    private static final int h = 10;
    private static final int i = 11;
    private static final int j = 14;
    private static final int k = 15;
    private static final int l = 17;
    private static final int m = 30;
    private static final int n = 31;
    private static final int o = 40;
    private static final int p = 41;
    private static final int q = 50;
    private static final int r = 60;
    private static final int s = 81;
    private static final int t = 90;
    private static int u = -1;
    private static int v = d();

    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.uiengineloader.ab.<clinit>():void");
    }

    public static boolean a() {
        return u == 50;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b() {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.uiengineloader.ab.b():void");
    }

    private static void c() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, "ro.build.version.emui");
            af.a(f5420a, "isNeed2UseHwEmui :");
            if (str != null) {
                if (str.contains("EmotionUI_3.0")) {
                    u = 30;
                    return;
                }
                if (str.contains("EmotionUI_3.1")) {
                    u = 31;
                    return;
                }
                if (str.contains("EmotionUI_4.0")) {
                    u = 40;
                    return;
                }
                if (str.contains("EmotionUI_4.1")) {
                    u = 41;
                    return;
                }
                if (str.contains("EmotionUI_5.0")) {
                    u = 50;
                } else if (str.contains("EmotionUI_6.0")) {
                    u = 60;
                } else {
                    u = -1;
                }
            }
        } catch (Throwable th) {
            af.d(f5420a, "dealTypeUnknow Exception:" + th.getClass().getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int d() {
        /*
            java.lang.String r0 = "EmuiUtil"
            java.lang.String r1 = "com.huawei.android.os.BuildEx$VERSION"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L1b java.lang.SecurityException -> L21 java.lang.NoSuchFieldException -> L24 java.lang.IllegalAccessException -> L27 java.lang.ClassNotFoundException -> L2a
            java.lang.String r2 = "EMUI_SDK_INT"
            java.lang.reflect.Field r2 = r1.getDeclaredField(r2)     // Catch: java.lang.Exception -> L1b java.lang.SecurityException -> L21 java.lang.NoSuchFieldException -> L24 java.lang.IllegalAccessException -> L27 java.lang.ClassNotFoundException -> L2a
            java.lang.reflect.Field[] r3 = new java.lang.reflect.Field[]{r2}     // Catch: java.lang.Exception -> L1b java.lang.SecurityException -> L21 java.lang.NoSuchFieldException -> L24 java.lang.IllegalAccessException -> L27 java.lang.ClassNotFoundException -> L2a
            r4 = 1
            java.lang.reflect.AccessibleObject.setAccessible(r3, r4)     // Catch: java.lang.Exception -> L1b java.lang.SecurityException -> L21 java.lang.NoSuchFieldException -> L24 java.lang.IllegalAccessException -> L27 java.lang.ClassNotFoundException -> L2a
            java.lang.Object r0 = r2.get(r1)     // Catch: java.lang.Exception -> L1b java.lang.SecurityException -> L21 java.lang.NoSuchFieldException -> L24 java.lang.IllegalAccessException -> L27 java.lang.ClassNotFoundException -> L2a
            goto L2e
        L1b:
            java.lang.String r1 = "getEMUIVersionCode exception "
        L1d:
            com.huawei.hms.ads.uiengineloader.af.c(r0, r1)
            goto L2d
        L21:
            java.lang.String r1 = "getEMUIVersionCode SecurityException"
            goto L1d
        L24:
            java.lang.String r1 = "getEMUIVersionCode NoSuchFieldException"
            goto L1d
        L27:
            java.lang.String r1 = "getEMUIVersionCode IllegalAccessException"
            goto L1d
        L2a:
            java.lang.String r1 = "getEMUIVersionCode ClassNotFoundException"
            goto L1d
        L2d:
            r0 = 0
        L2e:
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 != 0) goto L34
            r0 = 0
            return r0
        L34:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.uiengineloader.ab.d():int");
    }
}
