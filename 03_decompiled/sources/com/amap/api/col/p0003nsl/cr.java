package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class cr {

    /* renamed from: a, reason: collision with root package name */
    private a f2514a;
    private b b;
    private b c;

    public static class a extends cq {
    }

    public static class b extends cq {
    }

    public final synchronized void a() {
        try {
            a aVar = this.f2514a;
            if (aVar != null) {
                aVar.a();
                this.f2514a = null;
            }
            b bVar = this.b;
            if (bVar != null) {
                bVar.a();
                this.b = null;
            }
            b bVar2 = this.c;
            if (bVar2 != null) {
                bVar2.a();
                this.c = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
