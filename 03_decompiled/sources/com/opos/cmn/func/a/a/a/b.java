package com.opos.cmn.func.a.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7392a;
    public final long b;
    public final a c;

    public enum a {
        CN,
        EU,
        SA,
        SEA
    }

    /* renamed from: com.opos.cmn.func.a.a.a.b$b, reason: collision with other inner class name */
    public static class C0859b {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7394a = true;
        private long b = 54883;
        private a c = null;

        public b a() {
            return new b(this);
        }
    }

    private b(C0859b c0859b) {
        this.f7392a = c0859b.f7394a;
        this.b = c0859b.b;
        this.c = c0859b.c;
    }

    public String toString() {
        return "CloudConfig{enableCloudConfig=" + this.f7392a + ", productId=" + this.b + ", areaCode=" + this.c + '}';
    }
}
