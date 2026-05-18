package com.opos.exoplayer.core.c.g;

import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.m;
import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class b implements l {

    /* renamed from: a, reason: collision with root package name */
    private final int f7695a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private long g;
    private long h;

    public b(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f7695a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public long a(long j) {
        return (Math.max(0L, j - this.g) * 1000000) / this.c;
    }

    @Override // com.opos.exoplayer.core.c.l
    public long b() {
        return ((this.h / this.d) * 1000000) / this.b;
    }

    public boolean c() {
        return (this.g == 0 || this.h == 0) ? false : true;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.b * this.e * this.f7695a;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.f7695a;
    }

    public int h() {
        return this.f;
    }

    public void a(long j, long j2) {
        this.g = j;
        this.h = j2;
    }

    @Override // com.opos.exoplayer.core.c.l
    public l.a b(long j) {
        long j2 = this.d;
        long a2 = y.a((((this.c * j) / 1000000) / j2) * j2, 0L, this.h - j2);
        long j3 = this.g + a2;
        long a3 = a(j3);
        m mVar = new m(a3, j3);
        if (a3 < j) {
            long j4 = this.h;
            long j5 = this.d;
            if (a2 != j4 - j5) {
                long j6 = j3 + j5;
                return new l.a(mVar, new m(a(j6), j6));
            }
        }
        return new l.a(mVar);
    }

    @Override // com.opos.exoplayer.core.c.l
    public boolean a() {
        return true;
    }
}
