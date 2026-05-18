package com.xiaomi.onetrack.api;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static volatile a c;
    private static String j;
    private final Context h = com.xiaomi.onetrack.f.a.a();
    private final Context i = com.xiaomi.onetrack.f.a.b();
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{112, 72, Ascii.DC2, 114, 90, 77, 8, 19, 87, 114, 69, 9, 80, 92, 1, 82, 74, 77, 44, 4, 92, 81, 80, 3, 67}, "18b399");
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{84, 13, 88, Ascii.SYN, 7, 8, Ascii.NAK, 95, Ascii.GS, Ascii.US, 84, 9, 90, 76, 91, 11, Ascii.ETB, 15, 79, 4, 92, 81, 91, Ascii.US, 67, 11, 85, 17, 76, 41, 15, 0, 102, 66, 86, 5, 92, 50, 68, 13, Ascii.DC4, 15, 5, 0, SignedBytes.MAX_POWER_OF_TWO, Ascii.US, 67, Ascii.DC4, 86, 1, 83, 43, 6}, "7b6bbf");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 17, 80, 5, 93, 123, 5}, "cc1f82");
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{17, 90, 4}, "a1c082");
    private static final String g = ijiami_1011.s.s.s.d(new byte[]{69, 93, 80, 8}, "647f72");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11869a = ijiami_1011.s.s.s.d(new byte[]{5, 84, 17, 89, 10, 95}, "d7e0e1");
    private static final String k = ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 82, 1, 82, 89, 84, 4}, "f3b983");
    private static final String l = ijiami_1011.s.s.s.d(new byte[]{80, 15, Ascii.DC2, 76, 0, 94, 13, 0, SignedBytes.MAX_POWER_OF_TWO}, "9aa8a2");
    private static final String m = ijiami_1011.s.s.s.d(new byte[]{76, 67, 81, 66, 124, 1}, "90405e");
    private static final String n = ijiami_1011.s.s.s.d(new byte[]{89, 88, 67, 15, 39, 86, Ascii.NAK, 12, 68, 85, 126, 2}, "416ff5");
    private static final String o = ijiami_1011.s.s.s.d(new byte[]{85, 92, Ascii.ETB, 92, 116, 90, Ascii.NAK, 12, 68, 85, 99, 15, 85, 80}, "85b559");
    private static final String p = ijiami_1011.s.s.s.d(new byte[]{89, 2, 77, 15, 70, 86, 53, 12, 95, 85}, "8a9f03");
    private static final String q = ijiami_1011.s.s.s.d(new byte[]{70, 70, 85, 68, 76, 108, 8, 8, 87}, "730658");
    private static final Set<String> r = new HashSet(Arrays.asList(ijiami_1011.s.s.s.d(new byte[]{84, 13, 88, 77, 73, 8, 0, 10, 95, 89, Ascii.EM, Ascii.RS, 90, 17, 83}, "7b5c1a"), ijiami_1011.s.s.s.d(new byte[]{80, 13, 9, 74, 75, 90, 0, 10, 95, 89, Ascii.EM, 11, 82, 16, 15, 1, 71}, "3bdd33"), ijiami_1011.s.s.s.d(new byte[]{83, 93, 15, 72, 91, 15, Ascii.DC4, 12, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 86, 5, 91, 83, 5, 3, 95, 8, Ascii.DC2, 17, 83, 92, 91, 3, 66}, "02bf6f")));

    private a() {
        j = com.xiaomi.onetrack.f.a.e();
    }

    public static void b() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f() {
        int i;
        try {
            i = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo(ijiami_1011.s.s.s.d(new byte[]{82, 90, 91, 79, 89, 8, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 93, 76, 66, 8, 87, Ascii.DC2}, "156a4a"), 0).versionCode;
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(b, ijiami_1011.s.s.s.d(new byte[]{91, 65, 55, 16, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 14, Ascii.ETB, 70, 117, 90, Ascii.SYN, 70, 75, 33, 19, 1, 94, Ascii.NAK, 69, 87, 66, 69, 9, SignedBytes.MAX_POWER_OF_TWO, 8}, "22ded0") + th.getMessage());
        }
        if (i >= 2023010300) {
            return true;
        }
        com.xiaomi.onetrack.util.p.a(b, ijiami_1011.s.s.s.d(new byte[]{87, 95, 67, Ascii.CAN, 66, 69, 17, Ascii.NAK, 93, 66, 67, 70, 94, 85, 67, 108, 67, 81, 2, 0, 123, 84, Ascii.ETB, 16, 92, 66, 68, 81, 94, 94, 34, 10, 86, 85, 13, 70}, "907810") + i);
        return false;
    }

    public boolean c() {
        return r.contains(com.xiaomi.onetrack.f.a.b().getPackageName());
    }

    public static a a() {
        if (c == null) {
            b();
        }
        return c;
    }

    public String a(Intent intent) {
        Exception e2;
        String str;
        FutureTask futureTask = new FutureTask(new b(this, intent));
        long currentTimeMillis = System.currentTimeMillis();
        com.xiaomi.onetrack.util.i.a(futureTask);
        try {
            str = (String) futureTask.get(5L, TimeUnit.SECONDS);
        } catch (Exception e3) {
            e2 = e3;
            str = "";
        }
        try {
            if (com.xiaomi.onetrack.util.p.f12021a) {
                com.xiaomi.onetrack.util.p.a(b, ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 2, 1, 15, 81, 95, 4, 43, 83, 93, 82, 92}, "ecbd08") + j + ijiami_1011.s.s.s.d(new byte[]{19, 108, 74, 16, 87, 75, Ascii.NAK, 69, Ascii.US, Ascii.GS, 26, 75, Ascii.RS, Ascii.RS, 94, 1, 66, 109, 19, 4, 81, 85, 126, 2, 9}, "339d69") + str + ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 17, 109, Ascii.ETB, 91, 83, 91}, "412c27") + Process.myTid());
            }
        } catch (Exception e4) {
            e2 = e4;
            com.xiaomi.onetrack.util.p.b(b, ijiami_1011.s.s.s.d(new byte[]{94, 1, 69, 100, 67, 88, 2, 0, 123, 84, Ascii.ETB, 3, 75, Ascii.SYN, 94, 66, 11, Ascii.EM}, "9d1019") + e2.toString());
            com.xiaomi.onetrack.util.p.a(b, ijiami_1011.s.s.s.d(new byte[]{19, 83, 84, 10, 89, 1, 4, 43, 83, 93, 82, 92}, "c27a8f") + j + ijiami_1011.s.s.s.d(new byte[]{17, 104, 0, 15, 80, 16, 76, 72, Ascii.US, Ascii.GS, 26, 75, 86, 82, 17, 53, 70, 81, 2, 0, 123, 84, 13}, "17ea40") + str + ijiami_1011.s.s.s.d(new byte[]{68, 66, Base64.padSymbol, 69, 80, 0, 91}, "dbb19d") + Process.myTid() + ijiami_1011.s.s.s.d(new byte[]{67, 82, 81, 84, 85, 96, 8, 8, 87, 10}, "c68234") + (System.currentTimeMillis() - currentTimeMillis));
            return str;
        }
        com.xiaomi.onetrack.util.p.a(b, ijiami_1011.s.s.s.d(new byte[]{19, 83, 84, 10, 89, 1, 4, 43, 83, 93, 82, 92}, "c27a8f") + j + ijiami_1011.s.s.s.d(new byte[]{17, 104, 0, 15, 80, 16, 76, 72, Ascii.US, Ascii.GS, 26, 75, 86, 82, 17, 53, 70, 81, 2, 0, 123, 84, 13}, "17ea40") + str + ijiami_1011.s.s.s.d(new byte[]{68, 66, Base64.padSymbol, 69, 80, 0, 91}, "dbb19d") + Process.myTid() + ijiami_1011.s.s.s.d(new byte[]{67, 82, 81, 84, 85, 96, 8, 8, 87, 10}, "c68234") + (System.currentTimeMillis() - currentTimeMillis));
        return str;
    }
}
