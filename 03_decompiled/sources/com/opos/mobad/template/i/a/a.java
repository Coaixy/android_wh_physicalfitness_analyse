package com.opos.mobad.template.i.a;

import android.text.TextUtils;
import com.opos.mobad.template.d.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: com.opos.mobad.template.i.a.a$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9490a;

        static {
            int[] iArr = new int[com.opos.mobad.template.e.a.values().length];
            f9490a = iArr;
            try {
                iArr[com.opos.mobad.template.e.a.TILT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9490a[com.opos.mobad.template.e.a.SHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9490a[com.opos.mobad.template.e.a.SHAKE_AND_UP_SLIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9490a[com.opos.mobad.template.e.a.FORWARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int a(int i) {
        com.opos.cmn.an.f.a.b("ImageSplashUtil", "getBigButtonBottomMarginInDp()==>splashType=" + i);
        switch (i) {
            case 0:
            case 1:
            case 5:
            case 9:
            case 10:
            case 11:
                return 42;
            case 2:
                return 79;
            case 3:
                return 28;
            case 4:
                return 30;
            case 6:
            case 7:
            case 8:
            default:
                return 81;
            case 12:
                return 24;
        }
    }

    public static int b(int i) {
        com.opos.cmn.an.f.a.b("ImageSplashUtil", "getClickViewBottomMarginInDp()==>splashType=" + i);
        switch (i) {
            case 0:
            case 1:
            case 5:
            case 9:
            case 10:
                return 78;
            case 2:
                return 79;
            case 3:
                return 28;
            case 4:
            case 11:
            case 12:
                return 24;
            case 6:
            case 7:
            case 8:
            default:
                return 81;
        }
    }

    public static boolean c(int i) {
        return i == 71 || i == 2073 || i == 2024 || i == 59 || i == 68 || i == 2053 || i == 2061;
    }

    public static boolean d(int i) {
        return i == 2073 || i == 59 || i == 68 || i == 2061;
    }

    public static boolean e(int i) {
        return i == 59 || i == 68 || i == 71 || i == 2024 || i == 2041 || i == 2053 || i == 2058 || i == 2061 || i == 2073;
    }

    public static boolean f(int i) {
        return i == 59 || i == 60;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x002f, code lost:
    
        if (r7 != 12) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(boolean r6, int r7) {
        /*
            r0 = 87
            r1 = 28
            r2 = 81
            r3 = 4
            r4 = 3
            r5 = 2
            if (r6 == 0) goto L23
            if (r7 == 0) goto L20
            if (r7 == r5) goto L34
            if (r7 == r4) goto L1d
            if (r7 == r3) goto L1b
            r6 = 5
            if (r7 == r6) goto L20
            switch(r7) {
                case 9: goto L20;
                case 10: goto L20;
                case 11: goto L1d;
                case 12: goto L1b;
                default: goto L19;
            }
        L19:
            r0 = r2
            goto L34
        L1b:
            r0 = r1
            goto L34
        L1d:
            r0 = 18
            goto L34
        L20:
            r0 = 46
            goto L34
        L23:
            if (r7 == r5) goto L34
            if (r7 == r4) goto L32
            if (r7 == r3) goto L32
            r6 = 11
            if (r7 == r6) goto L1b
            r6 = 12
            if (r7 == r6) goto L1b
            goto L19
        L32:
            r0 = 37
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.template.i.a.a.a(boolean, int):int");
    }

    public static String a(b bVar, boolean z) {
        String str;
        com.opos.mobad.template.e.a aVar = com.opos.mobad.template.e.a.UNKNOWN;
        String str2 = "点击";
        if (bVar != null) {
            aVar = bVar.L;
            if (z) {
                int i = AnonymousClass1.f9490a[aVar.ordinal()];
                if (i == 1) {
                    str = "倾斜或";
                } else if (i == 2 || i == 3) {
                    str = "摇动或";
                } else if (i == 4) {
                    str = "前倾或";
                }
                if (TextUtils.isEmpty(bVar.j) && bVar.j.contains("点击")) {
                    str2 = str + bVar.j;
                } else {
                    str2 = str + "点击" + bVar.j;
                }
            }
            str = "";
            if (TextUtils.isEmpty(bVar.j)) {
            }
            str2 = str + "点击" + bVar.j;
        }
        com.opos.cmn.an.f.a.b("ImageSplashUtil", "getClickBtnText()==>", "btnText=", str2, ", isSupport=", Boolean.valueOf(z), ", mode=", aVar);
        return str2;
    }
}
