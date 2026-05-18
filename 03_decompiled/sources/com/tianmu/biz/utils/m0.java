package com.tianmu.biz.utils;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m0 {
    private static m0 k;

    /* renamed from: a, reason: collision with root package name */
    private String f10391a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;

    private m0() {
    }

    public static m0 k() {
        if (k == null) {
            synchronized (m0.class) {
                try {
                    if (k == null) {
                        k = new m0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return k;
    }

    public String a() {
        String c = com.tianmu.c.p.j.L().c();
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        if (!TextUtils.isEmpty(this.f10391a)) {
            return this.f10391a;
        }
        String a2 = n0.a();
        if (TextUtils.isEmpty(a2)) {
            return "";
        }
        this.f10391a = a2;
        return a2;
    }

    public String b() {
        String f = com.tianmu.c.p.j.L().f();
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        String b = n0.b();
        if (TextUtils.isEmpty(b)) {
            return "";
        }
        this.b = b;
        return b;
    }

    public String c() {
        String g = com.tianmu.c.p.j.L().g();
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        String c = n0.c();
        if (TextUtils.isEmpty(c)) {
            return "";
        }
        this.d = c;
        return c;
    }

    public String d() {
        String h = com.tianmu.c.p.j.L().h();
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        if (!TextUtils.isEmpty(this.e)) {
            return this.e;
        }
        String d = n0.d();
        if (TextUtils.isEmpty(d)) {
            return "";
        }
        this.e = d;
        return d;
    }

    public String e() {
        String i = com.tianmu.c.p.j.L().i();
        if (!TextUtils.isEmpty(i)) {
            return i;
        }
        if (!TextUtils.isEmpty(this.f)) {
            return this.f;
        }
        String e = n0.e();
        if (TextUtils.isEmpty(e)) {
            return "";
        }
        this.f = e;
        return e;
    }

    public String f() {
        String j = com.tianmu.c.p.j.L().j();
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        String f = n0.f();
        if (TextUtils.isEmpty(f)) {
            return "";
        }
        this.g = f;
        return f;
    }

    public String g() {
        String k2 = com.tianmu.c.p.j.L().k();
        if (!TextUtils.isEmpty(k2)) {
            return k2;
        }
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        String g = n0.g();
        if (TextUtils.isEmpty(g)) {
            return "";
        }
        this.c = g;
        return g;
    }

    public String h() {
        String q = com.tianmu.c.p.j.L().q();
        if (!TextUtils.isEmpty(q)) {
            return q;
        }
        if (!TextUtils.isEmpty(this.h)) {
            return this.h;
        }
        String h = n0.h();
        if (TextUtils.isEmpty(h)) {
            return "";
        }
        this.h = h;
        return h;
    }

    public String i() {
        String t = com.tianmu.c.p.j.L().t();
        if (!TextUtils.isEmpty(t)) {
            return t;
        }
        if (!TextUtils.isEmpty(this.j)) {
            return this.j;
        }
        String i = n0.i();
        if (TextUtils.isEmpty(i)) {
            return "";
        }
        this.j = i;
        return i;
    }

    public String j() {
        String u = com.tianmu.c.p.j.L().u();
        if (!TextUtils.isEmpty(u)) {
            return u;
        }
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        String j = n0.j();
        if (TextUtils.isEmpty(j)) {
            return "";
        }
        this.i = j;
        return j;
    }
}
