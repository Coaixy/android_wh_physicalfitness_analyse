package com.xiaomi.onetrack.b;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.aa;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.x;
import com.xiaomi.onetrack.util.z;
import ijiami_1011.s.s.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {
    private static final long g = 172800000;
    private static final String b = s.d(new byte[]{118, 88, 15, 15, 91, 13, 34, 10, 92, 86, 94, 1, 96, 71, 6, 3, SignedBytes.MAX_POWER_OF_TWO, 6, 19}, "57bb4c");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11922a = s.d(new byte[]{84}, "8f194e");
    private static final String c = s.d(new byte[]{Ascii.NAK}, "a19cde");
    private static final String d = s.d(new byte[]{92, 7, 71, 82, 91, 66}, "0b1771");
    private static final String e = s.d(new byte[]{114, 87, 7, 67, 10, 90, 5}, "39c1e3");
    private static ConcurrentHashMap<Integer, Integer> f = new ConcurrentHashMap<>();

    public static void a() {
        com.xiaomi.onetrack.util.i.a(new f());
    }

    public static void b() {
        if (e()) {
            f();
        } else {
            p.a(b, s.d(new byte[]{116, 89, 88, 95, 91, 8, 34, 10, 92, 86, 94, 1, 98, 70, 81, 83, SignedBytes.MAX_POWER_OF_TWO, 3, 19, 69, 118, 95, 82, Ascii.NAK, Ascii.ETB, 88, 90, 70, Ascii.DC4, 11, 4, 0, 70, 16, 71, Ascii.DC4, 82, 68, 80, 67, 65, 15, Ascii.DC2, 12, 70, 85, 68, 70, 81, 89, 71, Ascii.DC2, 70, 3, 16, 16, 87, 67, 67}, "76524f"));
        }
    }

    public static Map<Integer, Integer> c() {
        try {
        } catch (Exception e2) {
            p.a(b, s.d(new byte[]{81, 3, Ascii.NAK, 40, 81, 78, 4, 9, 123, 94, 67, 3, 68, 16, 0, 8, 119, 87, 15, 3, 91, 87, 13, 70}, "6fad48") + e2.toString());
        }
        if (!f.isEmpty()) {
            return f;
        }
        String l = aa.l();
        if (!TextUtils.isEmpty(l)) {
            JSONArray optJSONArray = new JSONObject(l).optJSONArray(d);
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject jSONObject = optJSONArray.getJSONObject(i);
                int optInt = jSONObject.optInt(f11922a);
                int optInt2 = jSONObject.optInt(c);
                if (optInt > 0 && optInt2 > 0) {
                    f.put(Integer.valueOf(optInt), Integer.valueOf(optInt2));
                }
            }
        }
        return f.isEmpty() ? g() : f;
    }

    private static boolean e() {
        if (!com.xiaomi.onetrack.g.c.a()) {
            p.b(b, s.d(new byte[]{92, 1, 67, 68, 13, 69, 65, 11, 93, 68, Ascii.ETB, 5, 93, 10, 89, 1, 7, 66, 4, 1, 19}, "2d7dd6"));
            return false;
        }
        if (TextUtils.isEmpty(aa.l())) {
            return true;
        }
        long j = aa.j();
        return j < System.currentTimeMillis() || j - System.currentTimeMillis() > 172800000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        String str = b;
        if (q.a(str)) {
            return;
        }
        HashMap hashMap = new HashMap();
        try {
            String a2 = com.xiaomi.onetrack.util.oaid.a.a().a(com.xiaomi.onetrack.f.a.b());
            if (z.b(a2)) {
                a2 = com.xiaomi.onetrack.d.d.c(a2);
            }
            hashMap.put(s.d(new byte[]{93, 88}, "29df94"), a2);
            hashMap.put(s.d(new byte[]{86, Ascii.DC2}, "9daaab"), q.d());
            hashMap.put(s.d(new byte[]{86, 0}, "9b4c00"), q.c());
            hashMap.put(s.d(new byte[]{8, 90}, "a38a40"), q.h() ? s.d(new byte[]{80}, "ad91d2") : s.d(new byte[]{6}, "6a1bfd"));
            hashMap.put(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 66}, "347379"), s.d(new byte[]{81, 77, 4, Ascii.RS, 11}, "cc509f"));
            hashMap.put(s.d(new byte[]{2, Ascii.DC4, 70, 98, 83, 19}, "cd646a"), com.xiaomi.onetrack.f.a.c());
            hashMap.put(s.d(new byte[]{3, 66}, "b40fa8"), q.e());
            hashMap.put(s.d(new byte[]{11, 13}, "fa1256"), DeviceUtil.b());
            hashMap.put(s.d(new byte[]{65, 87}, "32e9d4"), q.i());
            hashMap.put(s.d(new byte[]{67, 91, 7, 70, 0, 95, 19, 8}, "37f2f0"), e);
            String d2 = x.a().d();
            String b2 = com.xiaomi.onetrack.g.b.b(d2, hashMap, true);
            p.a(str, s.d(new byte[]{16, 19, 88, 88}, "ea4beb") + d2 + s.d(new byte[]{68, 74, 81, 16, 71, 93, 15, Ascii.SYN, 87, 10}, "d84c72") + b2);
            a(b2);
        } catch (IOException e2) {
            p.a(b, s.d(new byte[]{17, 87, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 4, 71, Ascii.NAK, 38, 94, 95, 66, 2, 39, 83, 69, 2, 91, Ascii.DC4}, "c21ca4") + e2.toString());
        }
    }

    private static HashMap<Integer, Integer> g() {
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        hashMap.put(1, 1000);
        hashMap.put(2, Integer.valueOf(com.xiaomi.onetrack.g.b.b));
        hashMap.put(3, Integer.valueOf(Constants.MAX_VALID_TIME_FOR_REGISTRATION_REQUEST));
        return hashMap;
    }

    private static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(s.d(new byte[]{81, 14, 92, 85}, "2a8056")) == 0) {
                String optString = jSONObject.optString(s.d(new byte[]{80, 88, 16, 14}, "89cf59"));
                JSONObject optJSONObject = jSONObject.optJSONObject(s.d(new byte[]{85, 80, 76, 88}, "118932"));
                if (optJSONObject != null) {
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 93, 85, 92, 86, 86, 52, Ascii.ETB, 94}, "282598"));
                    if (optJSONObject2 != null) {
                        x.a().a(optJSONObject2);
                    }
                    aa.d(optJSONObject.toString());
                    aa.c(optString);
                }
                aa.j(System.currentTimeMillis() + 86400000 + new Random().nextInt(86400000));
            }
        } catch (JSONException e2) {
            p.a(b, s.d(new byte[]{74, 80, 71, 7, 116, 88, 12, 8, 93, 94, 116, 10, 86, 68, 85, 38, 86, 67, 0, 95, Ascii.DC2}, "911b77") + e2.toString());
        }
    }
}
