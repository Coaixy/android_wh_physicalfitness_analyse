package com.xiaomi.onetrack.util;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.OneTrack;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public static final int f12022a = 33;
    public static final int b = 29;
    public static final int c = 25;
    public static final int d = 24;
    public static final int e = 23;
    public static final int f = 22;
    public static final int g = 21;
    public static final int h = 19;
    public static final int i = 17;
    public static final int j = 28;
    public static final int k = 2;
    public static final int l = 4;
    private static Class n = null;
    private static Method o = null;
    private static Boolean p = null;
    private static Method r = null;
    private static boolean s = false;
    private static String t = null;
    private static boolean u = false;
    private static int v;
    private static final String m = ijiami_1011.s.s.s.d(new byte[]{46, 65, 109, 71, 93, 10}, "a2834f");
    private static final String q = ijiami_1011.s.s.s.d(new byte[0], "858d62");

    static {
        try {
            r = Class.forName(ijiami_1011.s.s.s.d(new byte[]{84, 95, 0, 19, 89, 80, 5, 75, 93, 67, Ascii.EM, 53, 76, 66, 16, 4, 91, 105, 19, 10, 66, 85, 69, Ascii.DC2, 92, 84, Ascii.ETB}, "51da69")).getMethod(ijiami_1011.s.s.s.d(new byte[]{83, 6, 70}, "4c2f71"), String.class);
        } catch (Throwable th) {
            p.b(ijiami_1011.s.s.s.d(new byte[]{45, Ascii.ETB, 108, 17, 80, 9}, "bd9e9e"), ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 114, 83, 71, 49, 70, 14, Ascii.NAK, Ascii.DC2, 89, 89, 15, Ascii.DC2, Ascii.NAK, 80, 82, 8, 88, 4, 1, Ascii.DC2, 85, 79, 92, 70}, "f563a4") + th.getMessage());
        }
        try {
            n = Class.forName(ijiami_1011.s.s.s.d(new byte[]{15, 8, 76, 10, Ascii.US, 10, Ascii.DC2, 75, 112, 69, 94, 10, 6}, "ba9c1e"));
        } catch (Throwable th2) {
            p.b(ijiami_1011.s.s.s.d(new byte[]{125, 16, 55, Ascii.DC2, 8, 10}, "2cbfaf"), ijiami_1011.s.s.s.d(new byte[]{75, 43, 88, 76, 11, 118, Ascii.DC4, 12, 94, 84, Ascii.ETB, 15, 86, 15, 69, Ascii.EM, 4, 85, 8, 9, 87, 84, Ascii.ETB, 3, SignedBytes.MAX_POWER_OF_TWO, 92, 17}, "8f19b4") + th2.getMessage());
        }
        try {
            Method declaredMethod = Class.forName(ijiami_1011.s.s.s.d(new byte[]{88, 87, 6, Ascii.DC4, 94, 90, 5, 75, 66, 66, 88, 16, 80, 93, 7, Ascii.DC4, Ascii.US, 126, 8, 16, 91, 99, 82, Ascii.DC2, 77, 80, 12, 1, 66, Ascii.ETB, 50, 0, 81, 69, 69, 3}, "99bf13")).getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{88, 69, 51, 68, 3, 71, 36, Ascii.GS, 66, 85, 69, 15, 84, 88, 5, 82, 54, 71, 14, 2, SignedBytes.MAX_POWER_OF_TWO, 81, 90, 35, 95, 87, 4, 91, 3}, "16f7f5"), ContentResolver.class);
            o = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable th3) {
            p.b(ijiami_1011.s.s.s.d(new byte[]{125, Ascii.DC2, 96, 16, 80, 13}, "2a5d9a"), ijiami_1011.s.s.s.d(new byte[]{74, 123, 89, 66, 92, 96, 36, 53, Byte.MAX_VALUE, 85, 67, 14, 86, 82, 16, 94, 91, 92, Ascii.NAK, 69, 84, 81, 94, 10, 92, 82, 16, 82, 77, 15, 65}, "960755") + th3.getMessage());
        }
    }

    public static String a(int i2) {
        char c2;
        try {
            int i3 = i2 / 60000;
            if (i3 < 0) {
                i3 = -i3;
                c2 = '-';
            } else {
                c2 = '+';
            }
            StringBuilder sb = new StringBuilder(9);
            sb.append(ijiami_1011.s.s.s.d(new byte[]{117, 125, 102}, "202ba2"));
            sb.append(c2);
            a(sb, i3 / 60);
            sb.append(':');
            a(sb, i3 % 60);
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String b() {
        return a(TimeZone.getDefault().getRawOffset());
    }

    public static String c() {
        Class cls = n;
        if (cls == null) {
            return "";
        }
        try {
            if (((Boolean) cls.getField(ijiami_1011.s.s.s.d(new byte[]{125, 97, 59, 34, 41, 53, 41, 36, 109, 114, 98, 47, 120, 118}, "42dcee")).get(null)).booleanValue()) {
                return ijiami_1011.s.s.s.d(new byte[]{32}, "a48fb0");
            }
            if (((Boolean) n.getField(ijiami_1011.s.s.s.d(new byte[]{124, 50, 57, 50, 98, 37, 35, 41, 119, 111, 97, 35, 103, 50, 47, 46, 120}, "5afa6d")).get(null)).booleanValue()) {
                return ijiami_1011.s.s.s.d(new byte[]{96}, "3f3673");
            }
            boolean contains = Build.VERSION.INCREMENTAL.contains(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 37, 117, 48}, "8a0fa6"));
            boolean booleanValue = ((Boolean) n.getField(ijiami_1011.s.s.s.d(new byte[]{42, 54, 111, 112, 119, 48, 36, 41, 125, 96, 122, 35, 45, 49, 111, 98, 119, 52, 50, 44, 125, 126}, "ce042f")).get(null)).booleanValue();
            return (!booleanValue || contains) ? (booleanValue && contains) ? ijiami_1011.s.s.s.d(new byte[]{Base64.padSymbol}, "e3d83d") : "" : ijiami_1011.s.s.s.d(new byte[]{39}, "cdc0da");
        } catch (Exception e2) {
            Log.e(m, ijiami_1011.s.s.s.d(new byte[]{95, 81, 65, 97, 94, 88, 35, 16, 91, 92, 83, 37, 87, 80, 80, 19, 87, 84, 8, 9, 87, 84, 13, 70}, "845315") + e2.toString());
            return "";
        }
    }

    public static String d() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String e() {
        return Build.VERSION.RELEASE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int f() {
        /*
            r0 = 28
            r1 = 1
            r2 = 0
            r3 = 21
            r4 = 9
            r5 = 0
            byte[] r6 = new byte[r3]     // Catch: java.lang.Throwable -> L62
            r6 = {x0096: FILL_ARRAY_DATA , data: [87, 12, 0, 64, 11, 93, 5, 75, 93, 67, 25, 51, 69, 7, 22, 122, 5, 90, 5, 9, 87} // fill-array     // Catch: java.lang.Throwable -> L62
            java.lang.String r7 = "6bd2d4"
            java.lang.String r6 = ijiami_1011.s.s.s.d(r6, r7)     // Catch: java.lang.Throwable -> L62
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch: java.lang.Throwable -> L62
            byte[] r4 = new byte[r4]
            r4 = {x00a6: FILL_ARRAY_DATA , data: [1, 93, 76, 49, 70, 81, 19, 44, 86} // fill-array
            java.lang.String r7 = "f88d54"
            java.lang.String r4 = ijiami_1011.s.s.s.d(r4, r7)
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L62
            java.lang.Class[] r7 = new java.lang.Class[]{r7}     // Catch: java.lang.Throwable -> L62
            java.lang.reflect.Method r4 = r6.getDeclaredMethod(r4, r7)     // Catch: java.lang.Throwable -> L62
            r4.setAccessible(r1)     // Catch: java.lang.Throwable -> L62
            int r1 = android.os.Process.myUid()     // Catch: java.lang.Throwable -> L62
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L62
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> L62
            java.lang.Object r4 = r4.invoke(r5, r6)     // Catch: java.lang.Throwable -> L62
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = com.xiaomi.onetrack.util.q.m
            byte[] r0 = new byte[r0]
            r0 = {x00b0: FILL_ARRAY_DATA , data: [87, 83, 71, 100, 17, 83, 19, 44, 86, 28, 23, 19, 89, 82, 9, 20, 6, 26, 65, 16, 65, 85, 69, 47, 84, 12, 22, 85} // fill-array
            java.lang.String r6 = "0631b6"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r4}     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = java.lang.String.format(r0, r1)     // Catch: java.lang.Throwable -> L5f
            com.xiaomi.onetrack.util.p.a(r5, r0)     // Catch: java.lang.Throwable -> L5f
            goto L8b
        L5f:
            r0 = move-exception
            r5 = r4
            goto L63
        L62:
            r0 = move-exception
        L63:
            java.lang.String r1 = com.xiaomi.onetrack.util.q.m
            java.lang.String r1 = com.xiaomi.onetrack.util.p.a(r1)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            byte[] r3 = new byte[r3]
            r3 = {x00c2: FILL_ARRAY_DATA , data: [95, 93, 77, 49, 21, 7, 19, 44, 86, 16, 82, 30, 91, 93, 73, 16, 15, 13, 15, 95, 18} // fill-array
            java.lang.String r6 = "889dfb"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r3, r6)
            r4.append(r3)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            android.util.Log.e(r1, r0)
            r4 = r5
        L8b:
            if (r4 != 0) goto L91
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
        L91:
            int r0 = r4.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.util.q.f():int");
    }

    @TargetApi(17)
    public static boolean g() {
        try {
            boolean z = Settings.Global.getInt(com.xiaomi.onetrack.f.a.b().getContentResolver(), ijiami_1011.s.s.s.d(new byte[]{85, 85, 67, 15, 0, 7, 62, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 95, 65, 15, 66, 89, 90, 8, 6, 6}, "105fcb"), 0) != 0;
            if (!z) {
                p.c(m, ijiami_1011.s.s.s.d(new byte[]{49, 67, 9, 69, 94, 71, 8, 10, 92, 85, 83, 92, 65}, "a1f374") + z);
            }
            return z;
        } catch (Exception e2) {
            p.b(m, ijiami_1011.s.s.s.d(new byte[]{92, Ascii.DC2, 34, 4, SignedBytes.MAX_POWER_OF_TWO, 80, 2, 0, 98, 66, 88, 16, 92, Ascii.DC2, 15, 14, 88, 92, 5, 69, 87, 72, 84, 3, 69, Ascii.NAK, 15, 14, 88}, "5afa69"), e2);
            return true;
        }
    }

    public static boolean h() {
        return (!a() || u) ? s : l();
    }

    public static String i() {
        if ((!a() || u) && !TextUtils.isEmpty(t)) {
            return t;
        }
        return k();
    }

    public static String j() {
        return k();
    }

    private static String k() {
        try {
            String a2 = ab.a(ijiami_1011.s.s.s.d(new byte[]{65, 12, 79, 93, 95, 71, 8, 75, SignedBytes.MAX_POWER_OF_TWO, 85, 80, 15, 92, 13}, "3ca062"), "");
            if (TextUtils.isEmpty(a2)) {
                a2 = ab.a(ijiami_1011.s.s.s.d(new byte[]{67, 13, 77, 68, Ascii.SYN, 89, 5, 16, 81, 68, Ascii.EM, 10, 94, 1, 2, 88, 1, Ascii.CAN, 19, 0, 85, 89, 88, 8}, "1bc4d6"), "");
            }
            if (TextUtils.isEmpty(a2)) {
                Object invoke = Class.forName(ijiami_1011.s.s.s.d(new byte[]{82, 10, 0, 66, 89, 10, 5, 75, 93, 67, Ascii.EM, 42, 92, 7, 5, 92, 83, 47, 8, Ascii.SYN, 70}, "3dd06c")).getMethod(ijiami_1011.s.s.s.d(new byte[]{81, 82, Ascii.SYN, 114, 80, 3, 0, 16, 94, 68}, "67b65e"), null).invoke(null, null);
                Object invoke2 = invoke.getClass().getMethod(ijiami_1011.s.s.s.d(new byte[]{69, 81, Ascii.US, 4}, "68eaf4"), null).invoke(invoke, null);
                if ((invoke2 instanceof Integer) && ((Integer) invoke2).intValue() > 0) {
                    Object invoke3 = invoke.getClass().getMethod(ijiami_1011.s.s.s.d(new byte[]{2, 80, Ascii.ETB}, "e5c1ce"), Integer.TYPE).invoke(invoke, 0);
                    Object invoke4 = invoke3.getClass().getMethod(ijiami_1011.s.s.s.d(new byte[]{6, 3, 65, 37, 10, 70, 15, 17, SignedBytes.MAX_POWER_OF_TWO, 73}, "af5fe3"), null).invoke(invoke3, null);
                    if (invoke4 instanceof String) {
                        a2 = (String) invoke4;
                    }
                }
            }
            if (TextUtils.isEmpty(a2)) {
                a2 = Locale.getDefault().getCountry();
            }
            if (!TextUtils.isEmpty(a2)) {
                return a2.trim();
            }
        } catch (Throwable th) {
            p.b(m, ijiami_1011.s.s.s.d(new byte[]{87, 1, Ascii.NAK, 48, 0, 3, 8, 10, 92, 16, 114, Ascii.RS, 83, 1, 17, Ascii.SYN, 12, 11, 15, 95, Ascii.DC2}, "0dabed") + th.getMessage());
        }
        return "";
    }

    private static boolean l() {
        Class cls = n;
        if (cls != null) {
            try {
                return ((Boolean) cls.getField(ijiami_1011.s.s.s.d(new byte[]{45, 53, 62, 123, 123, 49, 36, 55, 124, 113, 99, 47, 43, 40, 32, 126, 106, 39, 52, 44, 126, 116}, "dfa25e")).get(null)).booleanValue();
            } catch (Exception unused) {
            }
        }
        if (TextUtils.isEmpty(k())) {
            return false;
        }
        return !TextUtils.equals(ijiami_1011.s.s.s.d(new byte[]{116, 125}, "731332"), r0.toUpperCase());
    }

    private static void a(StringBuilder sb, int i2) {
        String num = Integer.toString(i2);
        for (int i3 = 0; i3 < 2 - num.length(); i3++) {
            sb.append('0');
        }
        sb.append(num);
    }

    private static String b(String str) {
        try {
            Method method = r;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Exception e2) {
            p.b(m, ijiami_1011.s.s.s.d(new byte[]{80, 7, Ascii.SYN, 54, Ascii.SYN, 86, 17, 69, 84, 81, 94, 10, 82, 6, 66, 3, Ascii.FS, 3, 65}, "7bbfd9") + e2.getMessage());
        }
        return null;
    }

    public static void a(boolean z) {
        u = z;
    }

    public static void a(boolean z, String str, OneTrack.Mode mode) {
        int i2 = mode == OneTrack.Mode.APP ? 3 : mode == OneTrack.Mode.PLUGIN ? 2 : mode == OneTrack.Mode.SDK ? 1 : 0;
        if (v <= i2) {
            s = z;
            t = str;
            v = i2;
        }
    }

    public static boolean a() {
        Boolean bool = p;
        if (bool != null) {
            return bool.booleanValue();
        }
        p = !TextUtils.isEmpty(b(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 87, 26, 84, 81, 17, 8, 75, 71, 89, Ascii.EM, 16, 3, 74, 71, 80, 87, 10, 79, 6, 93, 84, 82}, "f8498d"))) ? Boolean.TRUE : Boolean.FALSE;
        return p.booleanValue();
    }

    public static boolean a(Context context) {
        if (o == null) {
            try {
                if (a()) {
                    int i2 = Settings.Secure.getInt(context.getContentResolver(), ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 68, 89, 12, 84, 2, 62, 9, 93, 87, 104, Ascii.SYN, 16, 81, 83}, "b45c5f"), -1);
                    p.a(m, ijiami_1011.s.s.s.d(new byte[]{94, 66, 103, 66, 93, SignedBytes.MAX_POWER_OF_TWO, 36, Ascii.GS, 66, 85, 69, 15, 82, 95, 81, 84, 104, 94, 0, 11, 119, 94, 86, 4, 91, 84, 86, 17, 77, 66, 13, 10, 83, 84, 104, 10, 88, 86, 109, 71, 89, 94, Ascii.DC4, 0, 8, 16}, "712182") + i2);
                    if (i2 != 1 && i2 == 0) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                p.a(m, ijiami_1011.s.s.s.d(new byte[]{49, 82, Ascii.ETB, 76, 11, 89, 6, Ascii.SYN, Ascii.DC2, 86, 86, 15, 14, 82, 7, 2, 66}, "b7c8b7") + th.toString());
            }
        }
        try {
            return ((Boolean) o.invoke(null, context.getContentResolver())).booleanValue();
        } catch (Throwable th2) {
            StringBuilder sb = new StringBuilder();
            sb.append(ijiami_1011.s.s.s.d(new byte[]{12, SignedBytes.MAX_POWER_OF_TWO, 97, 75, 82, 71, 36, Ascii.GS, 66, 85, 69, 15, 0, 93, 87, 93, 103, 89, 0, 11, 119, 94, 86, 4, 9, 86, 80, Ascii.CAN, 81, 84, 8, 9, 87, 84, 13, 70}, "e34875"));
            sb.append(th2.getMessage());
            return true;
        }
    }

    public static boolean a(String str) {
        String d2;
        if (OneTrack.isDisable() || OneTrack.isUseSystemNetTrafficOnly()) {
            d2 = ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 12, 88, 66, 90, 7, 65, 11, 93, 68, Ascii.ETB, 7, 80, 7, 82, 68, 69, 67, 15, 0, 70, 71, 88, Ascii.DC4, 88, 68, 88, 69, Ascii.SYN, 15, 14, 6, 83, 68, 94, 9, 93, 72, Ascii.ETB, 84, 66, 2}, "3d776c");
        } else if (!g()) {
            d2 = ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 14, 88, 70, 91, 85, 65, 11, 93, 68, Ascii.ETB, 7, 80, 5, 82, SignedBytes.MAX_POWER_OF_TWO, 68, 17, 15, 0, 70, 71, 88, Ascii.DC4, 88, 70, 88, 65, Ascii.ETB, 93, 14, 6, 83, 68, 94, 9, 93, 74, Ascii.ETB, 93, 88, 69, 65, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 95, 65, 15, SignedBytes.MAX_POWER_OF_TWO, 15, 88, 93, 82, 85}, "3f7371");
        } else {
            if (com.xiaomi.onetrack.c.i.b()) {
                return false;
            }
            d2 = ijiami_1011.s.s.s.d(new byte[]{69, 12, 13, 19, 91, 87, 65, 11, 93, 68, Ascii.ETB, 7, 85, 7, 7, Ascii.NAK, 68, 19, 15, 0, 70, 71, 88, Ascii.DC4, 93, 68, 13, Ascii.DC4, Ascii.ETB, 95, 14, 6, 83, 68, 94, 9, 88, 72, 66, 5, 67, 82}, "6dbf73");
        }
        p.c(str, d2);
        return true;
    }
}
