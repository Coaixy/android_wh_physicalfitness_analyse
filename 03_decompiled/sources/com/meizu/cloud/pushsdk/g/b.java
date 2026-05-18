package com.meizu.cloud.pushsdk.g;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f6502a;
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final Map j;
    private final byte[] k;

    /* renamed from: com.meizu.cloud.pushsdk.g.b$b, reason: collision with other inner class name */
    public static class C0825b {

        /* renamed from: a, reason: collision with root package name */
        private final String f6503a;
        private String b = "GET";
        private int c = 0;
        private int d = 0;
        private int e = 0;
        private int f = 0;
        private boolean g = false;
        private boolean h = true;
        private boolean i = false;
        private Map j;
        private byte[] k;

        public C0825b(String str) {
            this.f6503a = str;
        }

        public b a() {
            return new b(this);
        }

        public C0825b b(int i) {
            this.d = i;
            return this;
        }

        public C0825b a(int i) {
            this.c = i;
            return this;
        }

        public C0825b a(Map map) {
            this.j = map;
            return this;
        }
    }

    private b(C0825b c0825b) {
        this.f6502a = c0825b.f6503a;
        this.b = c0825b.b;
        this.c = c0825b.c;
        this.d = c0825b.d;
        this.e = c0825b.e;
        this.f = c0825b.f;
        this.g = c0825b.g;
        this.h = c0825b.h;
        this.i = c0825b.i;
        this.j = c0825b.j;
        this.k = c0825b.k;
    }

    public int a() {
        return this.e;
    }

    public int b() {
        return this.c;
    }

    public boolean c() {
        return this.h;
    }

    public boolean d() {
        return this.i;
    }

    public int e() {
        return this.f;
    }

    public byte[] f() {
        return this.k;
    }

    public int g() {
        return this.d;
    }

    public String h() {
        return this.b;
    }

    public Map i() {
        return this.j;
    }

    public String j() {
        return this.f6502a;
    }

    public boolean k() {
        return this.g;
    }

    public String toString() {
        return "Request{url='" + this.f6502a + "', requestMethod='" + this.b + "', connectTimeout='" + this.c + "', readTimeout='" + this.d + "', chunkedStreamingMode='" + this.e + "', fixedLengthStreamingMode='" + this.f + "', useCaches=" + this.g + "', doInput=" + this.h + "', doOutput='" + this.i + "', requestProperties='" + this.j + "', parameters='" + this.k + "'}";
    }
}
