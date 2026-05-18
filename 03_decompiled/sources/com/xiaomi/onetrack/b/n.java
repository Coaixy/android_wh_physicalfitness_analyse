package com.xiaomi.onetrack.b;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private static String f11931a = s.d(new byte[]{34, 11, 13, 2, 89, 80, 49, Ascii.ETB, 93, 70, 94, 2, 4, Ascii.SYN}, "adcd07");
    private static volatile boolean b = false;
    private static volatile boolean c = true;

    public static int a(int i) {
        int i2;
        if (p.b) {
            p.a(f11931a, s.d(new byte[]{85, 87, 1, Ascii.SYN, 1, 67, Ascii.DC4, Ascii.NAK, 94, 95, 86, 2, 17, 95, 12, 7, 3, 79, 65, Ascii.SYN, 87, 94, 83, 70, 84, 68, 6, 13, Ascii.DC2, 16, 65, 12, 95, 93, 82, 2, 88, 83, Ascii.ETB, 6, 10, 26}, "12ccfc"));
            return 0;
        }
        try {
            i2 = e.c().get(Integer.valueOf(i + 1)).intValue();
        } catch (Exception unused) {
            i2 = 60000;
        }
        p.a(f11931a, s.d(new byte[]{87, 80, Ascii.NAK, 97, 72, 9, 14, 4, 86, 121, 89, Ascii.DC2, 85, 71, Ascii.ETB, 85, 84, 69}, "05a48e") + i2);
        return i2;
    }

    public static void b(boolean z) {
        c = z;
    }

    public static boolean c() {
        return c;
    }

    public static synchronized void a(boolean z) {
        synchronized (n.class) {
            b = z;
        }
    }

    public static synchronized boolean b() {
        boolean z;
        synchronized (n.class) {
            z = b;
        }
        return z;
    }

    public static boolean a() {
        try {
            String[] b2 = com.xiaomi.onetrack.d.f.a().b();
            return (!TextUtils.isEmpty(b2[0]) && !TextUtils.isEmpty(b2[1])) && !q.a(f11931a);
        } catch (Exception e) {
            p.a(f11931a, s.d(new byte[]{118, 89, 10, 3, 8, 94, 49, Ascii.ETB, 93, 70, 94, 2, 80, 68, 74, 4, Ascii.ETB, 88, 8, 9, 83, 82, 91, 3}, "56dea9"), e);
            return false;
        }
    }
}
