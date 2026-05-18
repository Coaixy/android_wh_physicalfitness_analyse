package com.opos.exoplayer.core.f.h;

import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class h implements com.opos.exoplayer.core.f.d {

    /* renamed from: a, reason: collision with root package name */
    private final List<com.opos.exoplayer.core.f.b> f7791a;

    public h(List<com.opos.exoplayer.core.f.b> list) {
        this.f7791a = Collections.unmodifiableList(list);
    }

    @Override // com.opos.exoplayer.core.f.d
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.opos.exoplayer.core.f.d
    public int b() {
        return 1;
    }

    @Override // com.opos.exoplayer.core.f.d
    public long a(int i) {
        com.opos.exoplayer.core.i.a.a(i == 0);
        return 0L;
    }

    @Override // com.opos.exoplayer.core.f.d
    public List<com.opos.exoplayer.core.f.b> b(long j) {
        return j >= 0 ? this.f7791a : Collections.emptyList();
    }
}
