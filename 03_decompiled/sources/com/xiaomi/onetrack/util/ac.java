package com.xiaomi.onetrack.util;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Random;
import java.util.TimeZone;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ac {

    /* renamed from: a, reason: collision with root package name */
    public static final long f11978a = 604800000;
    public static final int b = 86400000;
    public static final int c = 43200000;
    public static final int d = 3600000;
    public static final int e = 60000;
    public static final int f = 1000;
    private static final String g = ijiami_1011.s.s.s.d(new byte[]{98, 88, 9, 3, 52, 16, 8, 9}, "61dfad");
    private static final long h = 300000;
    private static long i;
    private static long j;
    private static long k;

    public static long a() {
        return System.currentTimeMillis();
    }

    public static long b() {
        Calendar calendar;
        try {
            calendar = Calendar.getInstance(TimeZone.getTimeZone(q.b()));
        } catch (Exception unused) {
            calendar = Calendar.getInstance();
        }
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static String c(long j2) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j2);
            return new SimpleDateFormat(ijiami_1011.s.s.s.d(new byte[]{112, 126, 10, 90, 88, 89, Ascii.DC2, Ascii.SYN, Ascii.DC2, 73, 78, 75, 117, 123, Ascii.GS, 83, 81}, "86075c")).format(calendar.getTime());
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean d(long j2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ijiami_1011.s.s.s.d(new byte[]{116, 124, 48, Ascii.DC2, 15}, "31d974")));
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone(ijiami_1011.s.s.s.d(new byte[]{116, 40, 109, 77, 92}, "3e9fd5")));
        calendar2.setTimeInMillis(j2);
        return calendar2.get(1) == calendar.get(1) && calendar2.get(2) == calendar.get(2) && calendar2.get(5) == calendar.get(5);
    }

    public static boolean a(long j2) {
        String str = ijiami_1011.s.s.s.d(new byte[]{92, 10, 97, 92, 0, 4, Ascii.CAN, 73, 81, 69, 69, Ascii.DC4, 80, 10, 65, 19, 16, Ascii.SYN, 65, 95}, "5d53de") + a();
        String str2 = g;
        p.a(str2, str);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(a());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        long j3 = timeInMillis + 86400000;
        p.a(str2, ijiami_1011.s.s.s.d(new byte[]{108, 75, 70, 89, 67, 17, 60, 95}, "78281e") + timeInMillis + ijiami_1011.s.s.s.d(new byte[]{51, 62, 81, 93, 2, 111, 91}, "9e43f2") + j3 + ijiami_1011.s.s.s.d(new byte[]{85, 71, 68, 3, 65, 94, 14, 11}, "126b57") + ((j3 - timeInMillis) - 86400000));
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{12, Ascii.NAK, Ascii.DC2, 11, 88, 19, Ascii.NAK, 10, 86, 81, 78, 92}, "ef2b63"));
        sb.append(timeInMillis <= j2 && j2 < j3);
        p.a(str2, sb.toString());
        return timeInMillis <= j2 && j2 < j3;
    }

    public static boolean b(long j2) {
        String str = ijiami_1011.s.s.s.d(new byte[]{13, 12, 55, 90, 86, 0, Ascii.CAN, 38, 94, 89, 82, 8, 16, 54, 10, 88, 87, 77, 2, 16, SignedBytes.MAX_POWER_OF_TWO, 66, 82, 8, 16, 66, Ascii.ETB, 70, Ascii.DC2, 91}, "dbc52a") + System.currentTimeMillis();
        String str2 = g;
        p.a(str2, str);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        long j3 = timeInMillis + 86400000;
        p.a(str2, ijiami_1011.s.s.s.d(new byte[]{Base64.padSymbol, Ascii.DC2, 77, 7, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, 60, 95}, "fa9f2a") + timeInMillis + ijiami_1011.s.s.s.d(new byte[]{57, 58, 92, 90, 80, 110, 91}, "3a9443") + j3 + ijiami_1011.s.s.s.d(new byte[]{2, 17, 71, 3, Ascii.ETB, 15, 14, 11}, "fd5bcf") + ((j3 - timeInMillis) - 86400000));
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{90, 66, 65, 88, 12, 70, Ascii.NAK, 10, 86, 81, 78, 92}, "31a1bf"));
        sb.append(timeInMillis <= j2 && j2 < j3);
        p.a(str2, sb.toString());
        return timeInMillis <= j2 && j2 < j3;
    }

    public static boolean a(long j2, int i2) {
        return Math.abs(System.currentTimeMillis() - j2) >= ((long) (i2 + new Random().nextInt(i2 / 2)));
    }

    public static boolean a(long j2, long j3) {
        return Math.abs(System.currentTimeMillis() - j2) >= j3;
    }
}
