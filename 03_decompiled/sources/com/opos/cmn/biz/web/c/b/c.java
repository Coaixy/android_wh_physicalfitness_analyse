package com.opos.cmn.biz.web.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f7385a;
    public final boolean b;
    public final String c;

    public static class a {
        private String b;

        /* renamed from: a, reason: collision with root package name */
        private boolean f7386a = true;
        private String c = "";

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a b(String str) {
            this.c = str;
            return this;
        }

        public a a(boolean z) {
            this.f7386a = z;
            return this;
        }

        public c a() {
            if (this.c == null) {
                this.c = "";
            }
            return new c(this);
        }
    }

    private c(a aVar) {
        this.b = aVar.f7386a;
        this.c = aVar.b;
        this.f7385a = aVar.c;
    }

    public String toString() {
        return "JsCommonInitParams{, businessType=" + this.f7385a + "forceJsInit=" + this.b + ", jsSign=" + this.c + '}';
    }
}
