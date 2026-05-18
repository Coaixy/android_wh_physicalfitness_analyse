package com.opos.cmn.an.f.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f7220a;
    public final boolean b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f7221a;
        private boolean b = true;

        public a a(String str) {
            this.f7221a = str;
            return this;
        }

        public a a(boolean z) {
            this.b = z;
            return this;
        }

        public c a() {
            return new c(this);
        }
    }

    private c(a aVar) {
        this.f7220a = aVar.f7221a;
        this.b = aVar.b;
    }

    public String toString() {
        return "UploadParams{, businessType=" + this.f7220a + ", onlyWifi=" + this.b + '}';
    }
}
