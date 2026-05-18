package com.opos.exoplayer.core.f.e;

import com.opos.exoplayer.core.f.d;
import com.opos.exoplayer.core.i.y;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.exoplayer.core.f.b[] f7771a;
    private final long[] b;

    public b(com.opos.exoplayer.core.f.b[] bVarArr, long[] jArr) {
        this.f7771a = bVarArr;
        this.b = jArr;
    }

    @Override // com.opos.exoplayer.core.f.d
    public int a(long j) {
        int b = y.b(this.b, j, false, false);
        if (b < this.b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.opos.exoplayer.core.f.d
    public int b() {
        return this.b.length;
    }

    @Override // com.opos.exoplayer.core.f.d
    public long a(int i) {
        com.opos.exoplayer.core.i.a.a(i >= 0);
        com.opos.exoplayer.core.i.a.a(i < this.b.length);
        return this.b[i];
    }

    @Override // com.opos.exoplayer.core.f.d
    public List<com.opos.exoplayer.core.f.b> b(long j) {
        com.opos.exoplayer.core.f.b bVar;
        int a2 = y.a(this.b, j, true, false);
        return (a2 == -1 || (bVar = this.f7771a[a2]) == null) ? Collections.emptyList() : Collections.singletonList(bVar);
    }
}
