package com.xiaomi.onetrack.a.c;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11867a = s.d(new byte[]{36, 87, 40, 12, 87, 10, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 101, 71, 10, 10, 82, 1, 6, 75}, "e3ec9c");

    public static void a() {
        ArrayList<com.xiaomi.onetrack.a.b.a> arrayList;
        Integer valueOf;
        ArrayList<Integer> arrayList2;
        int i = 0;
        try {
            if (b()) {
                p.a(f11867a, s.d(new byte[]{-48, -70, -48, -45, -46, -79, -119, -54, -119, -43, -72, -16, -45, -94, -45, -48, ByteSourceJsonBootstrapper.UTF8_BOM_1, -103, -124, -33, -95, -43, -114, -48, -47, -113, -23, -46, -34, -105, -121, -16, -126, -42, -70, -56}, "57c6b7"));
                while (i <= 20) {
                    com.xiaomi.onetrack.a.a.a().d();
                    a b = com.xiaomi.onetrack.a.a.a().b();
                    if (b != null && (arrayList = b.b) != null && arrayList.size() > 0) {
                        ArrayList<Integer> arrayList3 = new ArrayList<>();
                        ArrayList<Integer> arrayList4 = new ArrayList<>();
                        Iterator<com.xiaomi.onetrack.a.b.a> it = b.b.iterator();
                        while (it.hasNext()) {
                            com.xiaomi.onetrack.a.b.a next = it.next();
                            boolean b2 = com.xiaomi.onetrack.g.b.b(next.c());
                            int b3 = next.b();
                            if (b2) {
                                valueOf = Integer.valueOf(b3);
                                arrayList2 = arrayList3;
                            } else {
                                valueOf = Integer.valueOf(b3);
                                arrayList2 = arrayList4;
                            }
                            arrayList2.add(valueOf);
                        }
                        if (arrayList3.size() > 0) {
                            com.xiaomi.onetrack.a.a.a().a(arrayList3);
                        }
                        if (arrayList4.size() > 0) {
                            com.xiaomi.onetrack.a.a.a().b(arrayList4);
                        }
                        i++;
                        if (b.c) {
                            p.a(f11867a, s.d(new byte[]{121, 94, Ascii.EM, 84, 11, Ascii.SYN, 4, 69, 83, 84, Ascii.ETB, 11, 88, 95, 80, 77, 11, Ascii.SYN, 65, Ascii.ETB, 87, 83, 88, Ascii.DC4, 83, 66}, "7199dd"));
                            return;
                        }
                    }
                    p.a(f11867a, s.d(new byte[]{-33, -117, -104, -47, -44, -123, -121, -8, -109, -44, -116, -48, -34, -86, -67, 88, 6, 123, 14, 11, 91, 68, 88, Ascii.DC4, -47, -98, -119, -36, -33, -93, -123, -35, -120, -41, -98, -36, -42, -116, -75, -36, ByteSourceJsonBootstrapper.UTF8_BOM_1, -123, -124, -43, -76, -40, -120, -14, -36, -85, -89}, "9099b6"));
                    return;
                }
            }
        } catch (Throwable th) {
            p.a(f11867a, s.d(new byte[]{76, 17, 89, 95, 82, 5, 37, 4, 70, 81, Ascii.ETB, 50, 81, 19, 90, 71, 82, 3, 13, 0, 8}, "9a503a") + th.getMessage());
        }
    }

    private static boolean b() {
        String d;
        String str = f11867a;
        if (q.a(str)) {
            d = s.d(new byte[]{70, 11, 93, Ascii.CAN, 5, 4, Ascii.ETB, 12, 81, 85, Ascii.ETB, 15, 65, 67, 86, 87, Ascii.NAK, 65, 17, Ascii.ETB, 93, 70, 94, Ascii.NAK, 91, 12, 86, 93, 5, 77, 65, Ascii.SYN, 70, 95, 71, 70, 66, 12, 84, 84, SignedBytes.MAX_POWER_OF_TWO}, "2c88aa");
        } else if (!com.xiaomi.onetrack.g.c.a()) {
            d = s.d(new byte[]{86, 82, 69, 68, 13, Ascii.ETB, 10, 69, 91, 67, Ascii.ETB, 19, 86, 84, 94, 93, 12, 0, 2, 17, 87, 84, Ascii.ESC, 70, 75, 67, 94, 67, 66, Ascii.NAK, 14, 9, 94, 17}, "8713be");
        } else {
            if (com.xiaomi.onetrack.a.a.a().e() != 0) {
                return true;
            }
            d = s.d(new byte[]{86, 95, 65, 2, 81, Ascii.NAK, 0, 69, SignedBytes.MAX_POWER_OF_TWO, 85, 90, 7, 81, 94, 65, 15, 94, 65, 5, 7, Ascii.RS, 16, 68, Ascii.DC2, 87, SignedBytes.MAX_POWER_OF_TWO, 65, Ascii.SYN, 95, 13, 13, 68}, "80af0a");
        }
        p.a(str, d);
        return false;
    }
}
