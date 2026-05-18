package com.xiaomi.onetrack.util;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.HashSet;
import java.util.Set;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static final String f12025a = ijiami_1011.s.s.s.d(new byte[]{97, 82, 19, 90, 80, 74, Ascii.DC2, 12, 93, 94, 98, Ascii.DC2, 88, 91}, "17a799");
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{80, 91, 81, 71, 11, 10, 5, 75, 66, 85, 69, 11, 88, 70, 70, 92, 11, 13, 79, 55, 119, 113, 115, 57, 97, 103, 124, 99, 45, 47, 36, 34, 119, 116, 104, 54, 121, 122, 123, 112, 59, 48, 53, 36, 102, 117}, "1555dc");
    private static Set<String> c;

    static {
        try {
            HashSet hashSet = new HashSet();
            c = hashSet;
            hashSet.add(ijiami_1011.s.s.s.d(new byte[]{89, 88, 2, 68, 88, 93, 5}, "86f674"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{1, 13, 89, Ascii.SYN, 89, 95, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 14, Ascii.ESC, SignedBytes.MAX_POWER_OF_TWO, 81, 87, 69}, "bb4846"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{82, 86, 9, Ascii.US, 93, 89, Ascii.DC4, 12, Ascii.FS, 83, 94, Ascii.DC2}, "19d100"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{81, 11, 15, Ascii.EM, 79, 95, 0, 10, 95, 89, Ascii.EM, 0, 91, 10, 6, 83, 82, SignedBytes.MAX_POWER_OF_TWO, 8, 6, 87}, "2db776"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{91, 94, 90, Ascii.RS, 8, 94, Ascii.DC4, 12, Ascii.FS, 67, 82, 5, 77, 67, 94, 68, Ascii.FS, 84, 4, 11, 70, 85, 69}, "8170e7"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{2, 94, 14, 72, 0, 93, 5, Ascii.ETB, 93, 89, 83, 72, Ascii.DC2, 84, Ascii.ETB, Ascii.DC2, 8, 93, 6, Ascii.SYN}, "a1cfa3"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{86, 95, 89, 74, 3, 13, 5, Ascii.ETB, 93, 89, 83, 72, 67, 85, 90, 0, 11, 13, 6}, "504dbc"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{90, 11, 12, 26, 83, 86, 14, 2, 94, 85, Ascii.EM, 7, 87, 0, 19, 91, 93, 93, 79, 2, 95, 67}, "9da449"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{1, 11, 95, 76, Ascii.ESC, 12, 0, 10, 95, 89, Ascii.EM, 0, 3, 7, 70, 13, 17, Ascii.FS, 79, 8, 95, 89}, "bd2bce"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{81, 90, 12, Ascii.CAN, 85, 13, Ascii.DC4, 12, Ascii.FS, 65, 69}, "25a68d"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{87, 94, 88, 72, 89, 88, 5, Ascii.ETB, 93, 89, 83, 72, 87, 94, 91, Ascii.DC2, 89, 85, Ascii.NAK, Ascii.SYN}, "415f86"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{91, 14, 84, Ascii.FS, 72, 65, 0, 9, 81, 95, 90, 11, Ascii.SYN, 16, 77, 91, Ascii.ETB, 85, Ascii.DC4, 17, 93, 66, 82, 1, 81, Ascii.DC2, 77, SignedBytes.MAX_POWER_OF_TWO, 88, SignedBytes.MAX_POWER_OF_TWO, 8, 10, 92}, "8a9294"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{80, 14, 8, Ascii.EM, 94, 11, Ascii.DC4, 12, Ascii.FS, 68, 68, 11, 80, 13, 12, 82, 93, Ascii.SYN}, "3ae73b"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{83, 88, 93, Ascii.FS, 9, 8, Ascii.DC4, 12, Ascii.FS, 67, 82, 13, 85, 78, 68, 93, 11, 13}, "0702da"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{85, 13, 95, Ascii.CAN, 5, 94, 5, Ascii.ETB, 93, 89, 83, 72, 67, Ascii.DC2, 86, 87, 16, 85, 19}, "6b26d0"));
            if (!ijiami_1011.s.s.s.d(new byte[]{87, 12, 105, 90, 9, 12, 15, 4, 95, 95, 85, 15, 88, 7}, "4b69ae").equals(ab.a(ijiami_1011.s.s.s.d(new byte[]{67, 87, Ascii.EM, 91, 15, 16, 8, 75, 81, 69, 68, Ascii.DC2, 110, 78, 86, 68, 15, 4, 15, 17}, "1876fe")))) {
                if (!ijiami_1011.s.s.s.d(new byte[]{86, 88, 60, 81, 94, 94, 15, 4, 70, 85, 91, 3, 86, 89, 14}, "56c267").equals(ab.a(ijiami_1011.s.s.s.d(new byte[]{70, 94, Ascii.FS, 84, 13, 71, 8, 75, 81, 69, 68, Ascii.DC2, 107, 71, 83, 75, 13, 83, 15, 17}, "4129d2")))) {
                    return;
                }
            }
            c.add(ijiami_1011.s.s.s.d(new byte[]{1, 87, 88, Ascii.EM, 90, 10, 3, 12, 94, 85, 67, 9, 13, 84, 70, Ascii.EM, 68, Ascii.FS, Ascii.DC2, 17, 87, 93, 95, 3, 14, 72, 80, 69}, "b8577e"));
            c.add(ijiami_1011.s.s.s.d(new byte[]{83, 94, 95, 74, 95, 81, Ascii.DC4, 12, Ascii.FS, 84, 90, Ascii.DC4, 85, 86, 65, 1, SignedBytes.MAX_POWER_OF_TWO, 78, 8, 6, 87}, "012d28"));
        } catch (Exception e) {
            Log.e(ijiami_1011.s.s.s.d(new byte[]{103, 85, 74, 8, 88, 75, Ascii.DC2, 12, 93, 94, 98, Ascii.DC2, 94, 92}, "708e18"), ijiami_1011.s.s.s.d(new byte[]{17, 71, 85, Ascii.ETB, 92, 83, 65, 12, 92, 89, 67, 15, 3, 95, 93, Ascii.EM, 80, 66, 91, 69}, "b34c50") + e.toString());
        }
    }

    private static boolean a() {
        try {
            if (!q.a()) {
                return false;
            }
            if (!q.h()) {
                if (ijiami_1011.s.s.s.d(new byte[]{9}, "821069").equals(ab.a(ijiami_1011.s.s.s.d(new byte[]{65, 87, 79, 94, 90, 67, 8, 75, SignedBytes.MAX_POWER_OF_TWO, 85, 68, Ascii.DC2, 65, 81, 2, 71, 108, 95, 12, 0, 91}, "38a336")))) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            p.b(f12025a, ijiami_1011.s.s.s.d(new byte[]{15, 70, 96, 85, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 19, 12, 81, 68, 126, 43, 35, 124, Ascii.DC2}, "f5203f") + e.toString());
            return false;
        }
    }

    public static boolean b(Context context) {
        return a(context, Build.VERSION.SDK_INT < 29 ? ijiami_1011.s.s.s.d(new byte[]{82, 10, 7, 19, 12, 11, 5, 75, 66, 85, 69, 11, 90, Ascii.ETB, 16, 8, 12, 12, 79, 55, 119, 113, 115, 57, 99, 44, 44, 47, 38, Base64.padSymbol, 50, 49, 115, 100, 114}, "3dcacb") : b);
    }

    public static boolean a(Context context) {
        String str;
        if (Build.VERSION.SDK_INT < 29) {
            str = ijiami_1011.s.s.s.d(new byte[]{86, 95, 86, Ascii.DC4, 93, 81, 5, 75, 66, 85, 69, 11, 94, 66, 65, 15, 93, 86, 79, 55, 119, 113, 115, 57, 103, 121, 125, 40, 119, 103, 50, 49, 115, 100, 114}, "712f28");
        } else {
            if (a()) {
                return a(com.xiaomi.onetrack.f.a.e()) && a(context, b);
            }
            str = b;
        }
        return a(context, str);
    }

    private static boolean a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    private static boolean a(String str) {
        Set<String> set;
        return (TextUtils.isEmpty(str) || (set = c) == null || !set.contains(str)) ? false : true;
    }
}
