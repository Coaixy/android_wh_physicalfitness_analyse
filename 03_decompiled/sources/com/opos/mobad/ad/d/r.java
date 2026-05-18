package com.opos.mobad.ad.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f7978a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private long f7979a = 30000;

        public a a(long j) {
            if (j >= 500 && j <= 30000) {
                this.f7979a = j;
            }
            return this;
        }

        public r a() {
            return new r(this);
        }
    }

    public r(a aVar) {
        this.f7978a = aVar.f7979a;
    }

    public String toString() {
        return "NativeAdParams{fetchTimeout=" + this.f7978a + '}';
    }
}
