package com.xiaomi.onetrack.e;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.b.h;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.xiaomi.onetrack.f.b {
    private static final String d = s.d(new byte[]{112, 67, Ascii.NAK, 76, 10, 88, 36, 19, 87, 94, 67}, "36f8e5");

    public a(String str, String str2, String str3, String str4) {
        try {
            a(str);
            c(str3);
            b(str2);
            b(System.currentTimeMillis());
            b(new JSONObject(str4));
            a(h.a().a(str, str3, s.d(new byte[]{13, 85, 65, 84, 92}, "a07102"), 1));
        } catch (Exception e) {
            p.b(s.d(new byte[]{112, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 77, 92, 92, 36, 19, 87, 94, 67}, "35d931"), s.d(new byte[]{118, 71, 75, 77, 88, 8, 36, 19, 87, 94, 67, 70, 80, SignedBytes.MAX_POWER_OF_TWO, 74, 86, 69, 95}, "52897e") + e.toString());
        }
    }
}
