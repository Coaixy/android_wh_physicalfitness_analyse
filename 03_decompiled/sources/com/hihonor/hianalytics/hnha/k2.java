package com.hihonor.hianalytics.hnha;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class k2 {
    private static n2 d = l2.a();
    private String b;

    /* renamed from: a, reason: collision with root package name */
    private int f5096a = 4;
    private boolean c = false;

    public int a() {
        return this.f5096a;
    }

    public void b(int i, String str, String str2) {
        if (a(i)) {
            o2 a2 = a(i, str, str2);
            d.a(a2.d() + a2.a(), i, a2.e(), str2);
        }
    }

    public void c(int i, String str, String str2) {
        o2 a2 = a(i, str, str2);
        d.a(a2.d() + a2.a(), i, a2.e(), str2);
    }

    private o2 a(int i, String str, String str2) {
        o2 o2Var = new o2(7, this.b, i, str);
        o2Var.a((o2) str2);
        return o2Var;
    }

    public boolean b() {
        return this.c;
    }

    public void a(int i, String str) {
        this.f5096a = i;
        this.b = str;
        d.a("HiAnalytics");
        this.c = true;
    }

    public boolean a(int i) {
        return this.c && i >= this.f5096a;
    }
}
