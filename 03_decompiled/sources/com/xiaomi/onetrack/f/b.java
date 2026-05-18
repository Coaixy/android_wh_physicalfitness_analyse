package com.xiaomi.onetrack.f;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.i;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.aa;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.v;
import com.xiaomi.onetrack.util.z;
import ijiami_1011.s.s.s;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11960a = 0;
    public static final int b = 1;
    public static final int c = 2;
    private static final String d = s.d(new byte[]{38, 16, 93, 90, 70}, "cf842f");
    private long e;
    private String f;
    private String g;
    private String h;
    private int i;
    private JSONObject j;
    private long k;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private long f11961a;
        private String b;
        private String c;
        private String d;
        private int e;
        private JSONObject f;
        private long g;

        public a b(long j) {
            this.g = j;
            return this;
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a a(int i) {
            this.e = i;
            return this;
        }

        public a b(String str) {
            this.c = str;
            return this;
        }

        public a a(long j) {
            this.f11961a = this.f11961a;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public b a() {
            return new b(this);
        }
    }

    /* renamed from: com.xiaomi.onetrack.f.b$b, reason: collision with other inner class name */
    public static class C1168b {

        /* renamed from: a, reason: collision with root package name */
        public static String f11962a = s.d(new byte[]{86, Ascii.ETB, 3, 89, 65}, "3af756");
        public static String b = s.d(new byte[]{92, 90, 4, 94}, "57a741");
        public static String c = s.d(new byte[]{89, 5, 10, 86}, "6dc2c8");
        public static String d = s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 89}, "379aa3");
        public static String e = s.d(new byte[]{2, 4, 81, 87}, "ee83fc");
        public static String f = s.d(new byte[]{88, 13, 7, SignedBytes.MAX_POWER_OF_TWO, 14, 10, 5, 58, 91, 84}, "9cc2ac");
        public static String g = s.d(new byte[]{90, 89, 68, Ascii.DC2, 82, 13, 2, 0, 109, 89, 83}, "377f3c");
        public static String h = s.d(new byte[]{95, 87, 74, 17}, "218bca");
        public static String i = s.d(new byte[]{84, 90, 87, 4, 8}, "953ad7");
        public static String j = s.d(new byte[]{Ascii.DC2, 95, 3, 16, 83, 92, 19, 8}, "b3bd53");
        public static String k = s.d(new byte[]{85, 94, 16, 92}, "87e5c0");
        public static String l = s.d(new byte[]{81, Ascii.ETB, 91, 84, 82}, "3b2862");
        public static String m = s.d(new byte[]{89, 74, 109, 71, 80, Ascii.ETB}, "69215e");
        public static String n = s.d(new byte[]{2, 71, 70, 105, 93, 5}, "c7664a");
        public static String o = s.d(new byte[]{88, 71, 68, 60, 70, 0, 19}, "974c0e");
        public static String p = s.d(new byte[]{68, 88, 5}, "43b3a9");
        public static String q = s.d(new byte[]{85, 11, 80, 91, 91, 81, 13}, "6c1554");
        public static String r = s.d(new byte[]{1, 60, 76, Ascii.SYN}, "dc8ea8");
        public static String s = s.d(new byte[]{Ascii.SYN, 78}, "b46521");
        public static String t = s.d(new byte[]{90, 0, 69}, "4e1322");
        public static String u = s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 86, 81, 8, 13, 92}, "236ab2");
        public static String v = s.d(new byte[]{68, 10, Ascii.ETB, 85, 11, 90, 62, 12, 86}, "4fb2b4");
        public static String w = s.d(new byte[]{67, 86, 93, 109, 71, 82, 19}, "026217");
        public static String x = s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 12, 86}, "5e2df2");
        public static String y = s.d(new byte[]{Ascii.ETB, 94, 87, 59, Ascii.ETB, 76, 17, 0}, "b73dc5");
        public static String z = s.d(new byte[]{69, 94, 5}, "67aced");
        public static String A = s.d(new byte[]{67, 92, 93, 60, 95, 12, 5, 0}, "086c2c");
        public static String B = s.d(new byte[]{88, 77, 102, 80, 12, 75, Ascii.DC2, 17, 109, 84, 86, Ascii.US}, "7996e9");
        public static String C = s.d(new byte[]{94, Ascii.DC2, 62, 68, 85, Ascii.NAK, Ascii.NAK, 58, 87, 94, 65}, "1fa00f");
        public static String D = s.d(new byte[]{91, 67, 57, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 80, Ascii.ETB, 4, 81, 73, 104, Ascii.SYN, 91, 91, 15, 83, 75}, "47f029");
        public static String E = s.d(new byte[]{12, 5, 66, 95, 81, 70, 62, 11, 83, 93, 82}, "ad0442");
        public static String F = s.d(new byte[]{86, 70, 107, 81, 85}, "924012");
        public static String G = s.d(new byte[]{93, 67, 108, 4, 80, 17, 8, 6, 109, 93, 88, 2, 87}, "273f1b");
        public static String H = s.d(new byte[]{92, 65, 62, 81, 84, 57, 12, 10, 92, 89, 67, 9, 65}, "35a00f");
        public static String I = s.d(new byte[]{13, Ascii.DC2, 57, 13, Ascii.CAN, 84, 19, 12, 86, 111, 67, Ascii.US, Ascii.DC2, 3}, "bffea6");
    }

    public b() {
    }

    public static JSONObject a(i iVar, Configuration configuration, OneTrack.IEventHook iEventHook, v vVar, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        Context b2 = com.xiaomi.onetrack.f.a.b();
        jSONObject.put(C1168b.f11962a, iVar.a());
        if (!z) {
            if (!(q.a() ? q.h() : configuration.isInternational())) {
                String a2 = com.xiaomi.onetrack.util.oaid.a.a().a(b2);
                jSONObject.put(C1168b.c, a2);
                if (!z.b(a2)) {
                    jSONObject.put(C1168b.f, DeviceUtil.k(b2));
                }
            } else if (iEventHook != null && iEventHook.isRecommendEvent(iVar.a())) {
                String e = DeviceUtil.e(b2);
                if (!TextUtils.isEmpty(e)) {
                    jSONObject.put(C1168b.e, e);
                }
            }
            jSONObject.put(C1168b.g, o.a().b());
            jSONObject.put(C1168b.v, configuration.getPluginId());
            if (!TextUtils.isEmpty(iVar.e()) && !TextUtils.isEmpty(iVar.f())) {
                jSONObject.put(C1168b.x, iVar.e());
                jSONObject.put(C1168b.y, iVar.f());
            }
            jSONObject.put(C1168b.z, q.f());
        }
        jSONObject.put(C1168b.F, z2);
        jSONObject.put(C1168b.h, DeviceUtil.d());
        jSONObject.put(C1168b.i, DeviceUtil.b());
        jSONObject.put(C1168b.j, s.d(new byte[]{112, 95, 1, 16, 11, 95, 5}, "11ebd6"));
        jSONObject.put(C1168b.k, q.d());
        jSONObject.put(C1168b.l, q.c());
        jSONObject.put(C1168b.m, q.e());
        jSONObject.put(C1168b.o, com.xiaomi.onetrack.f.a.c());
        jSONObject.put(C1168b.r, iVar.b());
        jSONObject.put(C1168b.s, q.b());
        jSONObject.put(C1168b.t, com.xiaomi.onetrack.g.c.a(b2).toString());
        jSONObject.put(C1168b.u, q.i());
        jSONObject.put(C1168b.w, s.d(new byte[]{83, Ascii.RS, 2, Ascii.EM, 81}, "a037c2"));
        jSONObject.put(C1168b.n, iVar.c());
        jSONObject.put(C1168b.p, com.xiaomi.onetrack.f.a.e());
        jSONObject.put(C1168b.q, !TextUtils.isEmpty(iVar.d()) ? iVar.d() : s.d(new byte[]{86, 87, 80, 83, 76, 95, Ascii.NAK}, "226293"));
        jSONObject.put(C1168b.A, (configuration.getMode() != null ? configuration.getMode() : OneTrack.Mode.APP).getType());
        jSONObject.put(C1168b.B, ac.d(aa.B()));
        if (p.c) {
            jSONObject.put(C1168b.C, true);
        }
        jSONObject.put(C1168b.D, vVar.a());
        jSONObject.put(C1168b.E, DeviceUtil.c());
        jSONObject.put(C1168b.G, z);
        jSONObject.put(C1168b.I, s.d(new byte[]{126, 102}, "45247d"));
        return jSONObject;
    }

    public long b() {
        return this.e;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.h;
    }

    public int f() {
        return this.i;
    }

    public JSONObject g() {
        return this.j;
    }

    public long h() {
        return this.k;
    }

    public boolean i() {
        try {
            JSONObject jSONObject = this.j;
            if (jSONObject != null && jSONObject.has(s.d(new byte[]{44}, "d0772c")) && this.j.has(s.d(new byte[]{115}, "1cfa17")) && !TextUtils.isEmpty(this.f)) {
                if (!TextUtils.isEmpty(this.g)) {
                    return true;
                }
            }
        } catch (Exception e) {
            p.b(d, s.d(new byte[]{84, 88, 81, 1, 93, 16, 4, 19, 87, 94, 67, 70, 94, 67, 98, 3, 90, 89, 5, 69, 87, 66, 69, 9, 69, Ascii.FS, Ascii.DC4}, "704b60"), e);
        }
        return false;
    }

    private b(a aVar) {
        this.e = aVar.f11961a;
        this.f = aVar.b;
        this.g = aVar.c;
        this.h = aVar.d;
        this.i = aVar.e;
        this.j = aVar.f;
        this.k = aVar.g;
    }

    public static JSONObject a(String str, Configuration configuration, OneTrack.IEventHook iEventHook, v vVar, boolean z, boolean z2) {
        return a(str, configuration, iEventHook, "", vVar, z, z2);
    }

    public void b(long j) {
        this.k = j;
    }

    public void c(String str) {
        this.h = str;
    }

    public static JSONObject a(String str, Configuration configuration, OneTrack.IEventHook iEventHook, String str2, v vVar, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        Context b2 = com.xiaomi.onetrack.f.a.b();
        jSONObject.put(C1168b.f11962a, str);
        if (!z) {
            if (!(q.a() ? q.h() : configuration.isInternational())) {
                String a2 = com.xiaomi.onetrack.util.oaid.a.a().a(b2);
                jSONObject.put(C1168b.c, a2);
                if (!z.b(a2)) {
                    jSONObject.put(C1168b.f, DeviceUtil.k(b2));
                }
            } else if (iEventHook != null && iEventHook.isRecommendEvent(str)) {
                String e = DeviceUtil.e(b2);
                if (!TextUtils.isEmpty(e)) {
                    jSONObject.put(C1168b.e, e);
                }
            }
            jSONObject.put(C1168b.g, o.a().b());
            a(jSONObject, configuration, str2);
            a(jSONObject, b2);
            jSONObject.put(C1168b.z, q.f());
        }
        jSONObject.put(C1168b.h, DeviceUtil.d());
        jSONObject.put(C1168b.i, DeviceUtil.b());
        jSONObject.put(C1168b.j, s.d(new byte[]{119, 90, 84, 17, 9, 88, 5}, "640cf1"));
        jSONObject.put(C1168b.k, q.d());
        jSONObject.put(C1168b.l, q.c());
        jSONObject.put(C1168b.m, q.e());
        jSONObject.put(C1168b.o, com.xiaomi.onetrack.f.a.c());
        jSONObject.put(C1168b.r, System.currentTimeMillis());
        jSONObject.put(C1168b.s, q.b());
        jSONObject.put(C1168b.t, com.xiaomi.onetrack.g.c.a(b2).toString());
        String i = q.i();
        com.xiaomi.onetrack.b.a.a().d(i);
        jSONObject.put(C1168b.u, i);
        jSONObject.put(C1168b.w, s.d(new byte[]{4, Ascii.EM, 83, Ascii.ESC, 1}, "67b536"));
        jSONObject.put(C1168b.n, z2 ? configuration.getAdEventAppId() : configuration.getAppId());
        jSONObject.put(C1168b.F, z2);
        jSONObject.put(C1168b.p, com.xiaomi.onetrack.f.a.e());
        jSONObject.put(C1168b.q, !TextUtils.isEmpty(configuration.getChannel()) ? configuration.getChannel() : s.d(new byte[]{80, 82, 87, 87, 71, 95, Ascii.NAK}, "471623"));
        jSONObject.put(C1168b.A, (configuration.getMode() != null ? configuration.getMode() : OneTrack.Mode.APP).getType());
        jSONObject.put(C1168b.B, ac.d(aa.B()));
        if (p.c) {
            jSONObject.put(C1168b.C, true);
        }
        jSONObject.put(C1168b.D, vVar.a());
        jSONObject.put(C1168b.E, DeviceUtil.c());
        jSONObject.put(C1168b.G, z);
        return jSONObject;
    }

    public void b(String str) {
        this.g = str;
    }

    public void a(int i) {
        this.i = i;
    }

    public void b(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    public void a(long j) {
        this.e = j;
    }

    public void a(String str) {
        this.f = str;
    }

    private static void a(JSONObject jSONObject, Context context) {
        String u = aa.u();
        String w = aa.w();
        if (TextUtils.isEmpty(u) || TextUtils.isEmpty(w)) {
            return;
        }
        jSONObject.put(C1168b.x, u);
        jSONObject.put(C1168b.y, w);
    }

    private static void a(JSONObject jSONObject, Configuration configuration, String str) {
        if (TextUtils.isEmpty(str)) {
            jSONObject.put(C1168b.v, configuration.getPluginId());
        } else {
            jSONObject.put(C1168b.v, str);
        }
    }
}
