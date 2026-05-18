package com.opos.exoplayer.core.f.f;

import com.opos.exoplayer.core.i.y;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class f implements com.opos.exoplayer.core.f.d {

    /* renamed from: a, reason: collision with root package name */
    private final c f7777a;
    private final long[] b;
    private final Map<String, b> c;
    private final Map<String, d> d;

    public f(c cVar, Map<String, b> map, Map<String, d> map2) {
        this.f7777a = cVar;
        this.d = map2;
        this.c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.b = cVar.b();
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
        return this.b[i];
    }

    @Override // com.opos.exoplayer.core.f.d
    public List<com.opos.exoplayer.core.f.b> b(long j) {
        return this.f7777a.a(j, this.c, this.d);
    }
}
