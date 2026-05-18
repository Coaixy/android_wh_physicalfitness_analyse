package com.opos.exoplayer.core.f.b;

import com.opos.exoplayer.core.f.d;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    private final List<com.opos.exoplayer.core.f.b> f7763a;

    public c(List<com.opos.exoplayer.core.f.b> list) {
        this.f7763a = list;
    }

    @Override // com.opos.exoplayer.core.f.d
    public int a(long j) {
        return -1;
    }

    @Override // com.opos.exoplayer.core.f.d
    public int b() {
        return 1;
    }

    @Override // com.opos.exoplayer.core.f.d
    public long a(int i) {
        return 0L;
    }

    @Override // com.opos.exoplayer.core.f.d
    public List<com.opos.exoplayer.core.f.b> b(long j) {
        return this.f7763a;
    }
}
