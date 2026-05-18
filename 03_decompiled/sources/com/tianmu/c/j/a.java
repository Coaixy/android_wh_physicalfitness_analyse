package com.tianmu.c.j;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f10667a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private int j = 0;
    private String k;
    private String l;
    private String m;

    /* renamed from: com.tianmu.c.j.a$a, reason: collision with other inner class name */
    public static class C1087a {

        /* renamed from: a, reason: collision with root package name */
        private a f10668a = new a();

        public C1087a a(int i) {
            this.f10668a.j = i;
            return this;
        }

        public C1087a b(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.c = "";
            } else {
                this.f10668a.c = str;
            }
            return this;
        }

        public C1087a c(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.d = "";
            } else {
                this.f10668a.d = str;
            }
            return this;
        }

        public C1087a d(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.f10667a = "";
            } else {
                this.f10668a.f10667a = str;
            }
            return this;
        }

        public C1087a e(String str) {
            this.f10668a.k = str;
            return this;
        }

        public C1087a f(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.b = "";
            } else {
                this.f10668a.b = str;
            }
            return this;
        }

        public C1087a g(String str) {
            this.f10668a.l = str;
            return this;
        }

        public C1087a h(String str) {
            this.f10668a.m = str;
            return this;
        }

        public C1087a i(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.g = "";
            } else {
                this.f10668a.g = str;
            }
            return this;
        }

        public C1087a j(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.h = "";
            } else {
                this.f10668a.h = str;
            }
            return this;
        }

        public C1087a k(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.f = "";
            } else {
                this.f10668a.f = str;
            }
            return this;
        }

        public C1087a a(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10668a.e = "";
            } else {
                this.f10668a.e = str;
            }
            return this;
        }

        public a a() {
            return this.f10668a;
        }
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.f10667a;
    }

    public String e() {
        return this.k;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.l;
    }

    public int h() {
        return this.j;
    }

    public String i() {
        return this.m;
    }

    public String j() {
        return this.g;
    }

    public String k() {
        return this.h;
    }

    public String l() {
        return this.f;
    }

    public boolean m() {
        return TextUtils.isEmpty(k()) && TextUtils.isEmpty(j());
    }

    public boolean n() {
        return this.i;
    }

    public boolean o() {
        return TextUtils.isEmpty(d()) && TextUtils.isEmpty(f()) && TextUtils.isEmpty(a()) && TextUtils.isEmpty(l()) && TextUtils.isEmpty(j()) && TextUtils.isEmpty(k());
    }

    public boolean p() {
        return TextUtils.isEmpty(l()) && TextUtils.isEmpty(j()) && TextUtils.isEmpty(k()) && TextUtils.isEmpty(g());
    }

    public String a() {
        return this.e;
    }

    public void a(boolean z) {
        this.i = z;
    }
}
