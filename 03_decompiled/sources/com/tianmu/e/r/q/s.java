package com.tianmu.e.r.q;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class s {

    /* renamed from: a, reason: collision with root package name */
    private final Map<com.tianmu.e.r.h, l<?>> f10957a = new HashMap();
    private final Map<com.tianmu.e.r.h, l<?>> b = new HashMap();

    public l<?> a(com.tianmu.e.r.h hVar, boolean z) {
        return a(z).get(hVar);
    }

    public void b(com.tianmu.e.r.h hVar, l<?> lVar) {
        Map<com.tianmu.e.r.h, l<?>> a2 = a(lVar.f());
        if (lVar.equals(a2.get(hVar))) {
            a2.remove(hVar);
        }
    }

    private Map<com.tianmu.e.r.h, l<?>> a(boolean z) {
        return z ? this.b : this.f10957a;
    }

    public void a(com.tianmu.e.r.h hVar, l<?> lVar) {
        a(lVar.f()).put(hVar, lVar);
    }
}
