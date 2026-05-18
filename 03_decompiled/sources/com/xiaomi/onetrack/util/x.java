package com.xiaomi.onetrack.util;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class x {
    private Context B;

    /* renamed from: a, reason: collision with root package name */
    private static final String f12028a = ijiami_1011.s.s.s.d(new byte[]{51, 80, 95, 81, 10, 94, 37, 10, 95, 81, 94, 8, 44, 84, 86, 89, 2, 85, 19}, "a588e0");
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{39, 42}, "ddba0c");
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{124, 119, 54, 123}, "59b701");
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{125, 43}, "4e8e2d");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{103, 100}, "51c334");
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{80, 66, 66, SignedBytes.MAX_POWER_OF_TWO, 95, Ascii.EM, 78}, "8660e6");
    private static final String g = ijiami_1011.s.s.s.d(new byte[]{80, 70, SignedBytes.MAX_POWER_OF_TWO, 73, 65, 8, 78, 74}, "824922");
    private static String h = ijiami_1011.s.s.s.d(new byte[0], "67e7cc");
    private static String i = ijiami_1011.s.s.s.d(new byte[0], "1fd083");
    private static String j = ijiami_1011.s.s.s.d(new byte[0], "769c4e");
    private static String k = ijiami_1011.s.s.s.d(new byte[0], "7a1d2a");
    private static String l = ijiami_1011.s.s.s.d(new byte[0], "7e789c");
    private static String m = ijiami_1011.s.s.s.d(new byte[0], "ebccc1");
    private static String n = ijiami_1011.s.s.s.d(new byte[0], "6a583d");
    private static String o = ijiami_1011.s.s.s.d(new byte[0], "c12106");
    private static final String x = ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 89, 85, 14, 78, 19, 6}, "2b286e");
    private static final String y = ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, 66, 67, 4, 84, 93, 78, 14, 87, 73, 104, 1, 81, 66}, "461e76");
    private static final String z = ijiami_1011.s.s.s.d(new byte[]{73, 87, 66, 91, 77, Ascii.NAK, 85, 74, 86, 85, 67, 7, 15, 90, Ascii.GS, 81, 13, 13, 7, 12, 85}, "f622bc");
    private static final String A = ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, 85, 19, 95, Ascii.US, 19, 85, 74, 86, 85, 67, 7, 90, 88, 76, 85, 95, 11, 7, 12, 85, 111, 84, 9, 94, 89, 12, 88}, "34c60e");
    private static final byte[] p = {116, 114, 97, 99, 107, 105, 110, 103, 46, 109, 105, 117, 105, 46, 99, 111, 109};
    private static final byte[] q = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 116, 108, 46, 109, 105, 117, 105, 46, 99, 111, 109};
    private static final byte[] r = {116, 114, 97, 99, 107, 105, 110, 103, 46, 114, 117, 115, 46, 109, 105, 117, 105, 46, 99, 111, 109};
    private static final byte[] s = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 100, 105, 97, 46, 109, 105, 117, 105, 46, 99, 111, 109};
    private static final byte[] t = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};
    private static final byte[] u = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 105, 110, 116, 108, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};
    private static final byte[] v = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 105, 110, 100, 105, 97, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};
    private static final byte[] w = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 114, 117, 115, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};
    private static ConcurrentHashMap<String, String> C = new ConcurrentHashMap<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final x f12029a = new x();

        private a() {
        }
    }

    private x() {
        f();
        C.put(ijiami_1011.s.s.s.d(new byte[]{120, 123}, "150663"), k);
        C.put(ijiami_1011.s.s.s.d(new byte[]{96, 51}, "2f1cc0"), j);
        g();
    }

    public static x a() {
        return a.f12029a;
    }

    private void f() {
        h = a(p);
        i = a(q);
        j = a(r);
        k = a(s);
        l = a(t);
        m = a(u);
        n = a(v);
        o = a(w);
    }

    private void g() {
        try {
            String h2 = aa.h();
            if (TextUtils.isEmpty(h2)) {
                return;
            }
            a(new JSONObject(h2));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private String h() {
        return g;
    }

    private String i() {
        return a(q.h(), q.i());
    }

    private String j() {
        boolean h2 = q.h();
        String i2 = q.i();
        return !h2 ? l : TextUtils.equals(i2, d) ? n : TextUtils.equals(i2, e) ? o : m;
    }

    public String b() {
        try {
            if (TextUtils.isEmpty(aa.l())) {
                com.xiaomi.onetrack.b.e.b();
            }
        } catch (Exception e2) {
            p.a(f12028a, ijiami_1011.s.s.s.d(new byte[]{82, 80, 69, 49, SignedBytes.MAX_POWER_OF_TWO, 81, 2, 14, 91, 94, 80, 51, 71, 89, 11, 69}, "551e20") + e2.toString());
        }
        return a(h(), i(), x);
    }

    public String c() {
        return a(h(), j(), z);
    }

    public String d() {
        return a(h(), j(), A);
    }

    public String e() {
        return a(h(), i(), y);
    }

    public String a(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    private String a(boolean z2, String str) {
        if (!z2) {
            return h;
        }
        String str2 = C.get(str);
        return TextUtils.isEmpty(str2) ? i : str2;
    }

    private String a(byte[] bArr) {
        String str;
        try {
            str = new String(bArr, ijiami_1011.s.s.s.d(new byte[]{51, 49, 37, Ascii.NAK, 8}, "fec80e"));
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        try {
            p.a(f12028a, ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 19, 89, 88, 66, 84, 8, 17, 102, 95, 100, Ascii.DC2, 16, 8, 86, 81, 17, 81, 14, Ascii.SYN, 70, 10}, "ba8619") + str);
        } catch (Exception e3) {
            e = e3;
            p.b(f12028a, e.getMessage());
            return str;
        }
        return str;
    }

    public synchronized void a(JSONObject jSONObject) {
        try {
            p.a(f12028a, ijiami_1011.s.s.s.d(new byte[]{17, 17, 1, 0, 16, 4, 41, 10, 65, 68, 122, 7, Ascii.DC4, 91}, "daeada") + jSONObject.toString());
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String optString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(optString)) {
                        C.put(next, optString);
                    }
                }
                aa.b(new JSONObject(C).toString());
            } catch (Exception e2) {
                p.a(f12028a, ijiami_1011.s.s.s.d(new byte[]{76, 17, 5, 81, 71, 83, 41, 10, 65, 68, 122, 7, 73, 91, 65}, "9aa036") + e2.toString());
            }
            p.a(f12028a, ijiami_1011.s.s.s.d(new byte[]{92, 0, SignedBytes.MAX_POWER_OF_TWO, 5, 86, Ascii.DC2, 2, 10, 92, 86, 94, 1, 11}, "1e2b32") + new JSONObject(C).toString());
        } catch (Throwable th) {
            throw th;
        }
    }
}
