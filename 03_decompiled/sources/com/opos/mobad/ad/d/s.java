package com.opos.mobad.ad.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f7980a;
    public final int b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f7981a = 0;
        private int b = 0;

        public a a(int i) {
            this.f7981a = i;
            return this;
        }

        public a b(int i) {
            this.b = i;
            return this;
        }

        public s a() {
            return new s(this);
        }
    }

    public s(a aVar) {
        this.f7980a = aVar.f7981a;
        this.b = aVar.b;
    }

    public String toString() {
        return "NativeAdSize{widthInDp=" + this.f7980a + ", heightInDp=" + this.b + '}';
    }
}
