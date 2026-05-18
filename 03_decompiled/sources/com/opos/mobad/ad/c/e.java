package com.opos.mobad.ad.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7973a;
    public final boolean b;
    public final b c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7974a = true;
        private boolean b = false;
        private b c = b.NORMAL;

        public a a(b bVar) {
            this.c = bVar;
            return this;
        }

        public a b(boolean z) {
            this.b = z;
            return this;
        }

        public a a(boolean z) {
            this.f7974a = z;
            return this;
        }

        public e a() {
            return new e(this);
        }
    }

    public enum b {
        NORMAL,
        INSTANT_EXIT
    }

    public e(a aVar) {
        this.f7973a = aVar.b;
        this.b = aVar.f7974a;
        this.c = aVar.c;
    }
}
