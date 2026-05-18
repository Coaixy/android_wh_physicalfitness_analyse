package com.xiaomi.onetrack.util;

import android.content.Context;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11989a = ijiami_1011.s.s.s.d(new byte[]{124, 82, 1, 95, 77, 81, 7, 12, 87, 66, 122, 7, 91, 87, 3, 84, 75}, "56d198");
    private static Object b;
    private static Class<?> c;
    private static Method d;
    private static Method e;
    private static Method f;
    private static Method g;

    static {
        try {
            Class<?> cls = Class.forName(ijiami_1011.s.s.s.d(new byte[]{84, 94, 85, Ascii.SYN, 83, 94, 5, Ascii.ETB, 93, 89, 83, 72, 94, 85, Ascii.SYN, 81, 95, SignedBytes.MAX_POWER_OF_TWO, 13, 75, 123, 84, 103, Ascii.DC4, 88, 71, 81, 92, 87, 66, 40, 8, 66, 92}, "718820"));
            c = cls;
            b = cls.newInstance();
            d = c.getMethod(ijiami_1011.s.s.s.d(new byte[]{85, 0, 16, 108, 117, 45, 37}, "2ed91d"), Context.class);
            e = c.getMethod(ijiami_1011.s.s.s.d(new byte[]{85, 0, 77, 41, 120, 47, 37}, "2e9f9f"), Context.class);
            f = c.getMethod(ijiami_1011.s.s.s.d(new byte[]{84, 92, SignedBytes.MAX_POWER_OF_TWO, 110, 113, 112, 37}, "394809"), Context.class);
            g = c.getMethod(ijiami_1011.s.s.s.d(new byte[]{82, 0, Ascii.ETB, 34, 118, 44, 37}, "5ecc7e"), Context.class);
        } catch (Exception e2) {
            p.a(ijiami_1011.s.s.s.d(new byte[]{113, 81, 0, 8, Ascii.ETB, 12, 7, 12, 87, 66, 122, 7, 86, 84, 2, 3, 17}, "85efce"), ijiami_1011.s.s.s.d(new byte[]{16, 7, 83, 91, 85, 6, Ascii.NAK, 69, 87, 72, 84, 3, Ascii.DC2, Ascii.SYN, 92, 88, 94, 68}, "bb570e"), e2);
        }
    }

    public static String a(Context context) {
        return a(context, d);
    }

    public static String b(Context context) {
        return a(context, e);
    }

    public static String c(Context context) {
        return a(context, f);
    }

    public static String d(Context context) {
        return a(context, g);
    }

    private static String a(Context context, Method method) {
        Object obj;
        if (context == null || (obj = b) == null || method == null) {
            return "";
        }
        try {
            Object invoke = method.invoke(obj, context);
            return invoke != null ? (String) invoke : "";
        } catch (Throwable th) {
            p.a(f11989a, ijiami_1011.s.s.s.d(new byte[]{11, 88, 90, 1, 66, 80, 15, 19, 93, 91, 82, 70, 1, 65, 80, 0, Ascii.DC2, 77, 8, 10, 92, 17}, "d93eb9"), th);
            return "";
        }
    }

    public static boolean a() {
        return (c == null || b == null) ? false : true;
    }
}
