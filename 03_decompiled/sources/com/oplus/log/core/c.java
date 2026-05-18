package com.oplus.log.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    String f7132a;
    public String b;
    String c;
    long d;
    long e;
    long f;
    long g;
    byte[] h;
    byte[] i;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public String f7133a;
        public String b;
        public byte[] e;
        public byte[] f;
        long c = 2097152;
        long d = 604800000;
        long g = com.hihonor.adsdk.common.video.g.a.hnadsb;
        public String h = "";

        public final a a(long j) {
            this.d = j * 86400000;
            return this;
        }

        public final c a() {
            c cVar = new c((byte) 0);
            cVar.f7132a = this.f7133a;
            cVar.b = this.b;
            cVar.d = this.c;
            cVar.g = this.g;
            cVar.e = this.d;
            cVar.h = this.e;
            cVar.i = this.f;
            cVar.c = this.h;
            return cVar;
        }
    }

    private c() {
        this.c = "";
        this.d = 2097152L;
        this.e = 604800000L;
        this.f = 500L;
        this.g = com.hihonor.adsdk.common.video.g.a.hnadsb;
    }

    public /* synthetic */ c(byte b) {
        this();
    }
}
