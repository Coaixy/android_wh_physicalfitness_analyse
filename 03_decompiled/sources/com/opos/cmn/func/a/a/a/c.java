package com.opos.cmn.func.a.a.a;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7395a;
    public final String b;
    public final String c;
    public final boolean d;
    public final List<String> e;
    public final b f;

    public static class a {
        private String b;
        private String c;
        private List<String> e;
        private b f;

        /* renamed from: a, reason: collision with root package name */
        private boolean f7396a = true;
        private boolean d = true;

        public c a() {
            return new c(this);
        }
    }

    public interface b {
    }

    private c(a aVar) {
        this.f7395a = aVar.f7396a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    public String toString() {
        return "HttpDnsConfig{enableHttpDns=" + this.f7395a + ", region='" + this.b + "', appVersion='" + this.c + "', enableDnUnit=" + this.d + ", innerWhiteList=" + this.e + ", accountCallback=" + this.f + '}';
    }
}
