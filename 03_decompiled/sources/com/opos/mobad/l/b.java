package com.opos.mobad.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8450a;
    public final long b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f8451a = false;
        private long b = -1;

        public a a(long j) {
            this.b = j;
            return this;
        }

        public a a(boolean z) {
            this.f8451a = z;
            return this;
        }

        public b a() {
            return new b(this);
        }
    }

    public b(a aVar) {
        this.f8450a = aVar.f8451a;
        this.b = aVar.b;
    }

    public String toString() {
        return "DownloadResponse{success=" + this.f8450a + ", contentLength=" + this.b + '}';
    }
}
