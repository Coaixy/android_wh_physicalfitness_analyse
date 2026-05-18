package com.opos.exoplayer.core.c;

import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements l {

    /* renamed from: a, reason: collision with root package name */
    public final int f7609a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    private final long f;

    public a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.f7609a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    public int a(long j) {
        return y.a(this.e, j, true, true);
    }

    @Override // com.opos.exoplayer.core.c.l
    public long b() {
        return this.f;
    }

    @Override // com.opos.exoplayer.core.c.l
    public boolean a() {
        return true;
    }

    @Override // com.opos.exoplayer.core.c.l
    public l.a b(long j) {
        int a2 = a(j);
        m mVar = new m(this.e[a2], this.c[a2]);
        if (mVar.b >= j || a2 == this.f7609a - 1) {
            return new l.a(mVar);
        }
        int i = a2 + 1;
        return new l.a(mVar, new m(this.e[i], this.c[i]));
    }
}
