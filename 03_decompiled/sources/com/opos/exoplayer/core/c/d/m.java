package com.opos.exoplayer.core.c.d;

import com.opos.exoplayer.core.i.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f7646a;
    public final long[] b;
    public final int[] c;
    public final int d;
    public final long[] e;
    public final int[] f;
    public final long g;

    public m(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        com.opos.exoplayer.core.i.a.a(iArr.length == jArr2.length);
        com.opos.exoplayer.core.i.a.a(jArr.length == jArr2.length);
        com.opos.exoplayer.core.i.a.a(iArr2.length == jArr2.length);
        this.b = jArr;
        this.c = iArr;
        this.d = i;
        this.e = jArr2;
        this.f = iArr2;
        this.g = j;
        this.f7646a = jArr.length;
    }

    public int a(long j) {
        for (int a2 = y.a(this.e, j, true, false); a2 >= 0; a2--) {
            if ((this.f[a2] & 1) != 0) {
                return a2;
            }
        }
        return -1;
    }

    public int b(long j) {
        for (int b = y.b(this.e, j, true, false); b < this.e.length; b++) {
            if ((this.f[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }
}
