package com.igexin.c.a.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class b implements com.igexin.c.a.d.a.e {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f5979a;
    private long b;
    protected String y = getClass().getName();

    @Override // com.igexin.c.a.d.a.e
    public final void a(long j) {
        this.b = j;
    }

    @Override // com.igexin.c.a.d.a.e
    public final boolean j() {
        return this.f5979a;
    }

    @Override // com.igexin.c.a.d.a.e
    public final long k() {
        return this.b;
    }

    @Override // com.igexin.c.a.d.a.e
    public final void a(boolean z) {
        this.f5979a = !z;
    }
}
