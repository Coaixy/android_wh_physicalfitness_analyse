package com.tianmu.e.r.s.h;

import androidx.annotation.NonNull;
import com.tianmu.e.r.q.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends com.tianmu.e.r.s.f.c<c> implements r {
    public e(c cVar) {
        super(cVar);
    }

    @Override // com.tianmu.e.r.q.v
    public int b() {
        return ((c) this.f11066a).f();
    }

    @Override // com.tianmu.e.r.q.v
    @NonNull
    public Class<c> c() {
        return c.class;
    }

    @Override // com.tianmu.e.r.q.v
    public void d() {
        ((c) this.f11066a).stop();
        ((c) this.f11066a).g();
    }

    @Override // com.tianmu.e.r.s.f.c, com.tianmu.e.r.q.r
    public void e() {
        ((c) this.f11066a).c().prepareToDraw();
    }
}
