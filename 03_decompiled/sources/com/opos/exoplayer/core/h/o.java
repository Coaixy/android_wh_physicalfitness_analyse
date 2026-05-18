package com.opos.exoplayer.core.h;

import com.opos.exoplayer.core.h.q;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o extends q.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f7819a;
    private final t<? super g> b;
    private final int c;
    private final int d;
    private final boolean e;

    public o(String str, t<? super g> tVar) {
        this(str, tVar, 8000, 8000, false);
    }

    @Override // com.opos.exoplayer.core.h.q.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public n b(q.f fVar) {
        return new n(this.f7819a, null, this.b, this.c, this.d, this.e, fVar);
    }

    public o(String str, t<? super g> tVar, int i, int i2, boolean z) {
        this.f7819a = str;
        this.b = tVar;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
