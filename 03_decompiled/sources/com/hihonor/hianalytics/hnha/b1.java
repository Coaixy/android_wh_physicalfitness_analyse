package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.hihonor.hianalytics.util.SystemUtils;
import com.tencent.connect.common.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b1 {

    /* renamed from: a, reason: collision with root package name */
    private String f5067a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String i;
    private String j;
    private boolean k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private boolean q;
    private int h = 5;
    private String[] r = new String[0];
    private boolean s = true;
    private int t = 14400;
    private int u = 0;
    private int v = 30;
    private boolean w = false;
    private int x = 0;
    private int y = -1;
    private int z = 5;

    public b1() {
        A();
    }

    public void A() {
        int i;
        int a2;
        int i2 = this.t;
        int i3 = 60;
        if (i2 > 60) {
            if (i2 > 300) {
                i3 = AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING;
                if (i2 <= 1800) {
                    a2 = com.hihonor.hianalytics.util.b.a(0, 300);
                    this.u = a2;
                } else if (i2 <= 3600) {
                    i = 600;
                } else if (i2 <= 7200) {
                    i = 900;
                } else if (i2 <= 14400) {
                    i = 1200;
                }
            }
            a2 = com.hihonor.hianalytics.util.b.a(0, i3);
            this.u = a2;
        }
        i = 30;
        a2 = com.hihonor.hianalytics.util.b.a(0, i);
        this.u = a2;
    }

    public String a() {
        return this.e;
    }

    public String b() {
        if (TextUtils.isEmpty(this.i)) {
            this.i = u0.d();
        }
        return this.i;
    }

    public int c() {
        return this.v;
    }

    public int d() {
        return this.h;
    }

    public String e() {
        return this.o;
    }

    public String f() {
        return this.p;
    }

    public int g() {
        return this.x;
    }

    public int h() {
        return this.y;
    }

    public String i() {
        return this.g;
    }

    public String j() {
        return TextUtils.isEmpty(this.g) ? k() : this.g;
    }

    public String k() {
        if (TextUtils.isEmpty(this.f)) {
            this.f = SystemUtils.f();
        }
        return this.f;
    }

    public String l() {
        return this.b;
    }

    public String m() {
        if (TextUtils.isEmpty(this.f5067a)) {
            this.f5067a = u0.b();
        }
        return this.f5067a;
    }

    public String n() {
        return this.m;
    }

    public String o() {
        return this.n;
    }

    public String p() {
        if (TextUtils.isEmpty(this.j)) {
            this.j = com.hihonor.hianalytics.util.p.a("global_v2", Constants.PARAM_APP_VER, "");
        }
        return this.j;
    }

    public String[] q() {
        return (String[]) this.r.clone();
    }

    public int r() {
        return this.t + this.u;
    }

    public int s() {
        return this.z;
    }

    public String t() {
        return this.d;
    }

    public String u() {
        return this.c;
    }

    public String v() {
        return this.l;
    }

    public boolean w() {
        return this.w;
    }

    public boolean x() {
        return this.k;
    }

    public boolean y() {
        return this.q;
    }

    public boolean z() {
        return this.s;
    }

    public void a(int i) {
        this.v = i;
    }

    public void b(int i) {
        this.h = i;
    }

    public void c(int i) {
        this.x = i;
    }

    public void d(int i) {
        this.y = i;
    }

    public void e(int i) {
        boolean z = i != this.t;
        this.t = i;
        if (z) {
            A();
        }
    }

    public void f(int i) {
        this.z = i;
    }

    public void g(String str) {
        this.n = str;
    }

    public void h(String str) {
        this.d = str;
    }

    public void i(String str) {
        this.c = str;
    }

    public void j(String str) {
        this.l = str;
    }

    public void a(String str) {
        this.e = str;
    }

    public void b(String str) {
        this.o = str;
    }

    public void c(String str) {
        this.p = str;
    }

    public void d(String str) {
        this.g = str;
    }

    public void e(String str) {
        this.b = str;
    }

    public void f(String str) {
        this.m = str;
    }

    public void a(boolean z) {
        this.w = z;
    }

    public void b(boolean z) {
        this.k = z;
    }

    public void c(boolean z) {
        this.q = z;
    }

    public void d(boolean z) {
        this.s = z;
    }

    public void a(String[] strArr) {
        if (strArr != null) {
            this.r = (String[]) strArr.clone();
        }
    }
}
