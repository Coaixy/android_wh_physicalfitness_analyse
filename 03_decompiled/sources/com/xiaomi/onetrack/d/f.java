package com.xiaomi.onetrack.d;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.aa;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.x;
import ijiami_1011.s.s.s;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {
    private Context f;
    private JSONObject g;
    private String[] h;
    private static final String b = s.d(new byte[]{50, 85, 82, SignedBytes.MAX_POWER_OF_TWO, 92, 70, 42, 0, 75, 125, 86, 8, 0, 87, 84, SignedBytes.MAX_POWER_OF_TWO}, "a01292");
    private static final String c = s.d(new byte[]{Ascii.ETB, 0, 80, Ascii.ETB, 86, SignedBytes.MAX_POWER_OF_TWO, 42, 0, 75}, "de3e34");
    private static final String d = s.d(new byte[]{65, 92, 2}, "25f8e5");
    private static final String e = s.d(new byte[]{90, 84, Ascii.FS}, "11ea16");

    /* renamed from: a, reason: collision with root package name */
    public static final JSONObject f11957a = new JSONObject();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final f f11958a = new f();

        private a() {
        }
    }

    private f() {
        this.g = null;
        this.h = new String[2];
        this.f = com.xiaomi.onetrack.f.a.a();
    }

    public static f a() {
        return a.f11958a;
    }

    private void d() {
        if (p.f12021a) {
            if (TextUtils.isEmpty(this.h[0]) || TextUtils.isEmpty(this.h[1])) {
                p.a(b, s.d(new byte[]{91, 92, SignedBytes.MAX_POWER_OF_TWO, 68, 9, 67, 65, Ascii.SYN, 91, 84, Ascii.ETB, 15, 67, Ascii.EM, 80, 10, 16, 80, 13, 12, 86, 17}, "099df1"));
            } else {
                p.a(b, s.d(new byte[]{83, 1, Ascii.CAN, 16, Ascii.CAN, 86, 15, 1, Ascii.DC2, 67, 94, 2, Ascii.CAN, 13, Ascii.DC2, 16, 78, 86, 13, 12, 86, 17, Ascii.ETB}, "8da087"));
            }
        }
    }

    private JSONObject e() {
        JSONObject jSONObject = this.g;
        if (jSONObject == null && (jSONObject = f()) != null) {
            this.g = jSONObject;
        }
        return jSONObject == null ? c() : jSONObject;
    }

    private JSONObject f() {
        try {
            String g = aa.g();
            if (TextUtils.isEmpty(g)) {
                return null;
            }
            return new JSONObject(b.b(this.f, g));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public synchronized String[] b() {
        try {
            JSONObject e2 = e();
            this.h[0] = e2 != null ? e2.optString(e) : "";
            this.h[1] = e2 != null ? e2.optString(d) : "";
            d();
        } catch (Throwable th) {
            throw th;
        }
        return this.h;
    }

    public JSONObject c() {
        try {
        } catch (Exception e2) {
            p.b(b, s.d(new byte[]{19, 4, 71, SignedBytes.MAX_POWER_OF_TWO, 3, Ascii.DC2, Ascii.NAK, 54, 87, 83, 69, 3, Ascii.NAK, 37, 87, 65, 7, 91, 65}, "aa65fa") + e2.toString());
        }
        if (q.a(b)) {
            return f11957a;
        }
        byte[] a2 = com.xiaomi.onetrack.d.a.a();
        String a3 = c.a(e.a(a2));
        HashMap hashMap = new HashMap();
        hashMap.put(c, a3);
        String b2 = com.xiaomi.onetrack.g.b.b(x.a().e(), hashMap, true);
        if (!TextUtils.isEmpty(b2)) {
            JSONObject jSONObject = new JSONObject(b2);
            int optInt = jSONObject.optInt(s.d(new byte[]{80, 95, 1, 4}, "30ea3f"));
            JSONObject optJSONObject = jSONObject.optJSONObject(s.d(new byte[]{84, 81, 67, 0}, "007aaa"));
            if (optInt == 0 && optJSONObject != null) {
                String str = e;
                String optString = optJSONObject.optString(str);
                String str2 = d;
                String optString2 = optJSONObject.optString(str2);
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    String a4 = c.a(com.xiaomi.onetrack.d.a.b(c.a(optString), a2));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(str, a4);
                    jSONObject2.put(str2, optString2);
                    this.g = jSONObject2;
                    aa.a(b.a(this.f, jSONObject2.toString()));
                    aa.i(System.currentTimeMillis());
                }
            }
        }
        return this.g;
    }
}
