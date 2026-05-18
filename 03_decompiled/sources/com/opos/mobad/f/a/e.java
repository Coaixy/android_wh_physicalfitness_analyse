package com.opos.mobad.f.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f8221a;
    public final boolean b;
    public final String c;
    public final String d;
    public final int e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f8222a;
        public boolean b;
        public String c;
        public String d;
        public int e;

        public a a(int i) {
            this.f8222a = i;
            return this;
        }

        public a b(int i) {
            this.e = i;
            return this;
        }

        public String toString() {
            return "Builder{iconId=" + this.f8222a + ", autoCancel=" + this.b + ", notificationChannelId=" + this.c + ", notificationChannelName='" + this.d + "', notificationChannelImportance=" + this.e + '}';
        }

        public a a(String str) {
            this.c = str;
            return this;
        }

        public a b(String str) {
            this.d = str;
            return this;
        }

        public a a(boolean z) {
            this.b = z;
            return this;
        }

        public e a() {
            return new e(this);
        }
    }

    public e(a aVar) {
        this.f8221a = aVar.f8222a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
    }
}
