package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import android.util.Pair;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class v0 {

    /* renamed from: a, reason: collision with root package name */
    private static final v0 f5132a = new v0();

    public static class a extends w0 {

        /* renamed from: a, reason: collision with root package name */
        String f5133a;
        String b;

        public a(String str, String str2) {
            this.f5133a = str;
            this.b = str2;
        }

        @Override // com.hihonor.hianalytics.hnha.w0
        public String a() {
            return f.d(this.f5133a, this.b);
        }

        @Override // com.hihonor.hianalytics.hnha.w0
        public String b() {
            return f.g(this.f5133a, this.b);
        }

        @Override // com.hihonor.hianalytics.hnha.w0
        public String c() {
            return f.j(this.f5133a, this.b);
        }

        @Override // com.hihonor.hianalytics.hnha.w0
        public int d() {
            return (f.k(this.f5133a, this.b) ? 4 : 0) | (f.e(this.f5133a, this.b) ? 2 : 0) | (f.h(this.f5133a, this.b) ? 1 : 0);
        }

        @Override // com.hihonor.hianalytics.hnha.w0
        public String a(String str) {
            return com.hihonor.hianalytics.util.i.a(str);
        }
    }

    public static v0 a() {
        return f5132a;
    }

    public String b(String str, String str2) {
        return g.b(str, str2);
    }

    public s0 c(String str, String str2) {
        return new a(str, str2).e();
    }

    public String d(String str, String str2) {
        return h.e(str, str2);
    }

    public String e(String str, String str2) {
        return h.i(str, str2);
    }

    public Pair<String, String> f(String str, String str2) {
        if (!f.f(str, str2)) {
            return new Pair<>("", "");
        }
        String n = x0.c().b().n();
        String o = x0.c().b().o();
        if (!TextUtils.isEmpty(n) && !TextUtils.isEmpty(o)) {
            return new Pair<>(n, o);
        }
        Pair<String, String> b = com.hihonor.hianalytics.util.n.b();
        x0.c().b().f((String) b.first);
        x0.c().b().g((String) b.second);
        return b;
    }

    public String g(String str, String str2) {
        return h.h(str, str2);
    }

    public String a(String str, String str2) {
        return g.a(str, str2);
    }
}
