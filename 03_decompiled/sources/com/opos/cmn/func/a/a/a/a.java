package com.opos.cmn.func.a.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7390a;
    public final long b;

    /* renamed from: com.opos.cmn.func.a.a.a.a$a, reason: collision with other inner class name */
    public static class C0858a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7391a = true;
        private long b = 0;

        public a a() {
            if (this.b <= 0) {
                this.b = com.opos.cmn.func.a.b.a.a.a() ? 173525665583603712L : 183259052372135936L;
            }
            return new a(this);
        }
    }

    private a(C0858a c0858a) {
        this.f7390a = c0858a.f7391a;
        this.b = c0858a.b;
    }

    public String toString() {
        return "AppTraceConfig{enableTrace=" + this.f7390a + ", traceConfigId=" + this.b + '}';
    }
}
