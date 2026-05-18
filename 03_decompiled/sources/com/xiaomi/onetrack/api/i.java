package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import kotlin.io.encoding.Base64;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11899a = ijiami_1011.s.s.s.d(new byte[]{42, 86, 125, 5, 67, 4, 44, 10, 86, 85, 91}, "bc9d7e");
    private String b;
    private long c;
    private String d;
    private String e;
    private String f;
    private String g;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static String f11900a = ijiami_1011.s.s.s.d(new byte[]{80, 67, 4, 12, 68}, "55ab00");
        public static String b = ijiami_1011.s.s.s.d(new byte[]{69, 92, Ascii.DC2, 66, 81, 13, 15, 58, 91, 84}, "69a18b");
        public static String c = ijiami_1011.s.s.s.d(new byte[]{11, 89, SignedBytes.MAX_POWER_OF_TWO, 68, 0, 88, 2, 0, 109, 89, 83}, "b730a6");
        public static String d = ijiami_1011.s.s.s.d(new byte[]{66, 95, 88, Ascii.ETB, 80, 86, 19, 8}, "239c69");
        public static String e = ijiami_1011.s.s.s.d(new byte[]{82, 110, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO}, "71a355");
        public static String f = ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 66}, "a805ab");
        public static String g = ijiami_1011.s.s.s.d(new byte[]{68, 7, 82, 58, Ascii.DC2, 80, 19}, "7c9ed5");
        public static String h = ijiami_1011.s.s.s.d(new byte[]{87, 19, Ascii.DC2, Base64.padSymbol, 89, 1}, "6cbb0e");
        public static String i = ijiami_1011.s.s.s.d(new byte[]{0, 80, 87, 88, 95, 0, 13}, "c8661e");
        public static String j = ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 90, 7}, "c3cf1f");
        public static String k = ijiami_1011.s.s.s.d(new byte[]{76, 93, 86, 58, 17, 26, 17, 0}, "942eec");
    }

    public i(JSONObject jSONObject) {
        this.b = a(jSONObject, a.f11900a);
        try {
            this.c = Long.parseLong(a(jSONObject, a.e));
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{126, 83, 115, 82, 17, 82, 44, 10, 86, 85, 91}, "6f73e3"), ijiami_1011.s.s.s.d(new byte[]{0, 110, 17, 70, 67, 71, 0, Ascii.ETB, 65, 85, Ascii.ETB, 3, Ascii.ETB, 67, 10, 71, 89, Ascii.ETB}, "e1e5c7") + e.getMessage());
        }
        this.d = a(jSONObject, a.h);
        this.e = a(jSONObject, a.i);
        this.f = a(jSONObject, a.j);
        this.g = a(jSONObject, a.k);
    }

    public String a() {
        return this.b;
    }

    public long b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        return this.g;
    }

    public String toString() {
        return ijiami_1011.s.s.s.d(new byte[]{120, 83, 125, 83, Ascii.NAK, 88, 44, 10, 86, 85, 91, Ascii.GS, 85, 16, 92, 92, Ascii.NAK, 119, 0, 8, 87, 13, 16}, "0f92a9") + this.b + '\'' + ijiami_1011.s.s.s.d(new byte[]{79, 67, 1, 62, 70, 16, 92}, "ccda2c") + this.c + ijiami_1011.s.s.s.d(new byte[]{74, Ascii.DC2, 4, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 124, 5, 88, Ascii.NAK}, "f2ef05") + this.d + '\'' + ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, Ascii.SYN, 90, 95, 2, 94, 15, 0, 94, 13, 16}, "9697c0") + this.e + '\'' + ijiami_1011.s.s.s.d(new byte[]{77, 70, Ascii.DC4, 81, 92, 11, 70}, "afa886") + this.f + '\'' + ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 19, 77, 81, 81, 99, Ascii.CAN, Ascii.NAK, 87, 13, 16}, "938857") + this.g + "'}";
    }

    private String a(JSONObject jSONObject, String str) {
        Object opt = jSONObject.opt(str);
        return opt == null ? "" : String.valueOf(opt);
    }
}
