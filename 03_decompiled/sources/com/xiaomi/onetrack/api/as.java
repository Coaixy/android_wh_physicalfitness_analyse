package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class as {

    /* renamed from: a, reason: collision with root package name */
    public static final String f11889a = ijiami_1011.s.s.s.d(new byte[]{92, 0, 8, 86}, "2ae3f2");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{82, 87, 15, 93, 80, Ascii.ETB}, "52a95e");
    public static final String c = ijiami_1011.s.s.s.d(new byte[]{85, 12, 65, Ascii.DC2, 10, 81, 0, Ascii.FS}, "7e3fb5");
    public static final String d = ijiami_1011.s.s.s.d(new byte[]{73, 10, 12, 15, 82}, "9bca70");
    public static final String e = ijiami_1011.s.s.s.d(new byte[]{91, 86, 4}, "19f4d0");
    public static final String f = ijiami_1011.s.s.s.d(new byte[]{95, 94, 87, 91, 78}, "715979");
    public static final String g = ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 7, 80, 91, 89, 92}, "fb7262");
    public static final String h = ijiami_1011.s.s.s.d(new byte[]{17, 71, 90, Ascii.NAK, 88, 88, 2, 0}, "a55c16");
    public static final String i = ijiami_1011.s.s.s.d(new byte[]{87, 88, 69, Ascii.ESC}, "411bd8");
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f11890a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private String i;

        public a a(String str) {
            this.f11890a = str;
            return this;
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a c(String str) {
            this.c = str;
            return this;
        }

        public a d(String str) {
            this.d = str;
            return this;
        }

        public a e(String str) {
            this.e = str;
            return this;
        }

        public a f(String str) {
            this.f = str;
            return this;
        }

        public a g(String str) {
            this.g = str;
            return this;
        }

        public a h(String str) {
            this.h = str;
            return this;
        }

        public a i(String str) {
            this.i = str;
            return this;
        }

        public as a() {
            as asVar = new as();
            asVar.o = this.f;
            asVar.n = this.e;
            asVar.r = this.i;
            asVar.m = this.d;
            asVar.q = this.h;
            asVar.l = this.c;
            asVar.j = this.f11890a;
            asVar.p = this.g;
            asVar.k = this.b;
            return asVar;
        }
    }

    private as() {
    }

    public String a() {
        return this.j;
    }

    public String b() {
        return this.k;
    }

    public String c() {
        return this.l;
    }

    public String d() {
        return this.m;
    }

    public String e() {
        return this.n;
    }

    public String f() {
        return this.o;
    }

    public String g() {
        return this.p;
    }

    public String h() {
        return this.q;
    }

    public String i() {
        return this.r;
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f11889a, this.j);
            jSONObject.put(b, this.k);
            jSONObject.put(c, this.l);
            jSONObject.put(d, this.m);
            jSONObject.put(e, this.n);
            jSONObject.put(f, this.o);
            jSONObject.put(g, this.p);
            jSONObject.put(h, this.q);
            jSONObject.put(i, this.r);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return j().toString();
    }
}
