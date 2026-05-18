package com.igexin.c.a.d;

import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class c implements com.igexin.c.a.d.a.g {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f5980a = true;

    @Override // com.igexin.c.a.d.a.g
    public final boolean a(long j, f fVar) {
        return TimeUnit.SECONDS.toMillis((long) fVar.B) < j - fVar.z;
    }

    @Override // com.igexin.c.a.d.a.g
    public final long b(long j, f fVar) {
        return (TimeUnit.SECONDS.toMillis(fVar.B) + fVar.z) - j;
    }

    @Override // com.igexin.c.a.d.a.g
    public final boolean d() {
        return this.f5980a;
    }

    @Override // com.igexin.c.a.d.a.g
    public void b() {
        this.f5980a = false;
    }
}
