package com.xiaomi.onetrack.util;

import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ab {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11977a = ijiami_1011.s.s.s.d(new byte[]{100, Ascii.CAN, 74, SignedBytes.MAX_POWER_OF_TWO, 0, 84, 49, Ascii.ETB, 93, SignedBytes.MAX_POWER_OF_TWO, 82, Ascii.DC4, 67, 8, 92, 71}, "7a94e9");

    public static long a(String str, Long l) {
        try {
            return ((Long) Class.forName(ijiami_1011.s.s.s.d(new byte[]{82, 15, 6, 71, 13, 92, 5, 75, 93, 67, Ascii.EM, 53, 74, Ascii.DC2, Ascii.SYN, 80, 15, 101, 19, 10, 66, 85, 69, Ascii.DC2, 90, 4, 17}, "3ab5b5")).getMethod(ijiami_1011.s.s.s.d(new byte[]{82, 85, 16, 121, 91, 12, 6}, "50d54b"), String.class, Long.TYPE).invoke(null, str, l)).longValue();
        } catch (Throwable th) {
            Log.e(p.a(f11977a), ijiami_1011.s.s.s.d(new byte[]{5, 83, 68, 117, 89, 95, 6, 69, 87}, "b60961") + th.getMessage());
            return l.longValue();
        }
    }

    public static String a(String str) {
        return a(str, "");
    }

    public static String a(String str, String str2) {
        try {
            return (String) Class.forName(ijiami_1011.s.s.s.d(new byte[]{5, 12, 82, Ascii.DC4, 92, 92, 5, 75, 93, 67, Ascii.EM, 53, Ascii.GS, 17, 66, 3, 94, 101, 19, 10, 66, 85, 69, Ascii.DC2, 13, 7, 69}, "db6f35")).getMethod(ijiami_1011.s.s.s.d(new byte[]{94, 7, 16}, "9bd06c"), String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            Log.e(p.a(f11977a), ijiami_1011.s.s.s.d(new byte[]{5, 7, 65, 17, 4}, "bb51ab") + th.getMessage());
            return str2;
        }
    }
}
