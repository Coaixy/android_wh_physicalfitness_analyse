package com.opos.exoplayer.core;

import com.opos.exoplayer.core.e.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class ad {

    /* renamed from: a, reason: collision with root package name */
    public final e.b f7597a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;

    public ad(e.b bVar, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        this.f7597a = bVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
    }

    public ad a(int i) {
        return new ad(this.f7597a.a(i), this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public ad a(long j) {
        return new ad(this.f7597a, j, this.c, this.d, this.e, this.f, this.g);
    }
}
