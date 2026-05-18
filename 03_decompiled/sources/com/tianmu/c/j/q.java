package com.tianmu.c.j;

import java.net.URLEncoder;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q {
    private List<String> A;
    private List<String> B;
    private int C;

    /* renamed from: a, reason: collision with root package name */
    private List<String> f10680a;
    private List<String> b;
    private List<String> c;
    private List<String> d;
    private List<String> e;
    private List<String> f;
    private List<String> g;
    private List<String> h;
    private List<String> i;
    private List<String> j;
    private List<String> k;
    private List<String> l;
    private List<String> m;
    private List<String> n;
    private List<String> o;
    private List<String> p;
    private List<String> q;
    private List<String> r;
    private List<String> s;
    private List<String> t;
    private List<String> u;
    private List<String> v;
    private List<String> w;
    private List<String> x;
    private List<String> y;
    private List<String> z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private q f10681a = new q();

        public a A(List<String> list) {
            this.f10681a.w = list;
            return this;
        }

        public a B(List<String> list) {
            this.f10681a.j = list;
            return this;
        }

        public a a(List<String> list) {
            this.f10681a.k = list;
            return this;
        }

        public a b(List<String> list) {
            this.f10681a.b = list;
            return this;
        }

        public a c(List<String> list) {
            this.f10681a.d = list;
            return this;
        }

        public a d(List<String> list) {
            this.f10681a.c = list;
            return this;
        }

        public a e(List<String> list) {
            this.f10681a.f10680a = list;
            return this;
        }

        public a f(List<String> list) {
            this.f10681a.f = list;
            return this;
        }

        public a g(List<String> list) {
            this.f10681a.e = list;
            return this;
        }

        public a h(List<String> list) {
            this.f10681a.h = list;
            return this;
        }

        public a i(List<String> list) {
            this.f10681a.g = list;
            return this;
        }

        public a j(List<String> list) {
            this.f10681a.i = list;
            return this;
        }

        public a k(List<String> list) {
            this.f10681a.B = list;
            return this;
        }

        public a l(List<String> list) {
            this.f10681a.y = list;
            return this;
        }

        public a m(List<String> list) {
            this.f10681a.r = list;
            return this;
        }

        public a n(List<String> list) {
            this.f10681a.m = list;
            return this;
        }

        public a o(List<String> list) {
            this.f10681a.A = list;
            return this;
        }

        public a p(List<String> list) {
            this.f10681a.z = list;
            return this;
        }

        public a q(List<String> list) {
            this.f10681a.l = list;
            return this;
        }

        public a r(List<String> list) {
            this.f10681a.p = list;
            return this;
        }

        public a s(List<String> list) {
            this.f10681a.v = list;
            return this;
        }

        public a t(List<String> list) {
            this.f10681a.s = list;
            return this;
        }

        public a u(List<String> list) {
            this.f10681a.o = list;
            return this;
        }

        public a v(List<String> list) {
            this.f10681a.x = list;
            return this;
        }

        public a w(List<String> list) {
            this.f10681a.t = list;
            return this;
        }

        public a x(List<String> list) {
            this.f10681a.u = list;
            return this;
        }

        public a y(List<String> list) {
            this.f10681a.n = list;
            return this;
        }

        public a z(List<String> list) {
            this.f10681a.q = list;
            return this;
        }

        public q a() {
            return this.f10681a;
        }
    }

    public List<String> a() {
        return a(this.k);
    }

    public List<String> b() {
        return a(this.b);
    }

    public List<String> c() {
        return a(this.d);
    }

    public List<String> d() {
        return a(this.c);
    }

    public List<String> e() {
        return a(this.f10680a);
    }

    public List<String> f() {
        return a(this.f);
    }

    public List<String> g() {
        return a(this.e);
    }

    public List<String> h() {
        return a(this.h);
    }

    public List<String> i() {
        return a(this.g);
    }

    public List<String> j() {
        return a(this.i);
    }

    public List<String> k() {
        return a(this.B);
    }

    public List<String> l() {
        return a(this.y);
    }

    public List<String> m() {
        return a(this.r);
    }

    public List<String> n() {
        return a(this.m);
    }

    public List<String> o() {
        return a(this.l);
    }

    public List<String> p() {
        return a(this.p);
    }

    public List<String> q() {
        return a(this.v);
    }

    public List<String> r() {
        return a(this.s);
    }

    public List<String> s() {
        return a(this.o);
    }

    public List<String> t() {
        return a(this.x);
    }

    public List<String> u() {
        return a(this.t);
    }

    public List<String> v() {
        return a(this.n);
    }

    public List<String> w() {
        return a(this.q);
    }

    public List<String> x() {
        return a(this.w);
    }

    public List<String> y() {
        return a(this.j);
    }

    public List<String> a(List<String> list) {
        int i;
        try {
            if (this.C >= 0 && list != null && list.size() > 0) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    String str = list.get(i2);
                    if (str.contains("__TM_BID_PRICE__") && (i = this.C) >= 0) {
                        String replace = str.replace("__TM_BID_PRICE__", URLEncoder.encode(com.tianmu.c.e.a.c(String.valueOf(i), "0276af914fee82a4"), "UTF-8"));
                        list.remove(i2);
                        list.add(i2, replace);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return list;
    }

    public void a(int i) {
        this.C = i;
    }
}
