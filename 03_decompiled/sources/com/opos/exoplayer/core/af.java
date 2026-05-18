package com.opos.exoplayer.core;

import androidx.annotation.Nullable;
import com.opos.exoplayer.core.e.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class af {

    /* renamed from: a, reason: collision with root package name */
    public final z f7599a;

    @Nullable
    public final Object b;
    public final e.b c;
    public final long d;
    public final long e;
    public final int f;
    public final boolean g;
    public final com.opos.exoplayer.core.g.i h;
    public volatile long i;
    public volatile long j;

    public af(z zVar, long j, com.opos.exoplayer.core.g.i iVar) {
        this(zVar, null, new e.b(0), j, -9223372036854775807L, 1, false, iVar);
    }

    public af a(int i) {
        af afVar = new af(this.f7599a, this.b, this.c.a(i), this.d, this.e, this.f, this.g, this.h);
        a(this, afVar);
        return afVar;
    }

    public af b(int i) {
        af afVar = new af(this.f7599a, this.b, this.c, this.d, this.e, i, this.g, this.h);
        a(this, afVar);
        return afVar;
    }

    public af(z zVar, @Nullable Object obj, e.b bVar, long j, long j2, int i, boolean z, com.opos.exoplayer.core.g.i iVar) {
        this.f7599a = zVar;
        this.b = obj;
        this.c = bVar;
        this.d = j;
        this.e = j2;
        this.i = j;
        this.j = j;
        this.f = i;
        this.g = z;
        this.h = iVar;
    }

    public af a(e.b bVar, long j, long j2) {
        return new af(this.f7599a, this.b, bVar, j, bVar.a() ? j2 : -9223372036854775807L, this.f, this.g, this.h);
    }

    public af a(com.opos.exoplayer.core.g.i iVar) {
        af afVar = new af(this.f7599a, this.b, this.c, this.d, this.e, this.f, this.g, iVar);
        a(this, afVar);
        return afVar;
    }

    public af a(z zVar, Object obj) {
        af afVar = new af(zVar, obj, this.c, this.d, this.e, this.f, this.g, this.h);
        a(this, afVar);
        return afVar;
    }

    public af a(boolean z) {
        af afVar = new af(this.f7599a, this.b, this.c, this.d, this.e, this.f, z, this.h);
        a(this, afVar);
        return afVar;
    }

    private static void a(af afVar, af afVar2) {
        afVar2.i = afVar.i;
        afVar2.j = afVar.j;
    }
}
