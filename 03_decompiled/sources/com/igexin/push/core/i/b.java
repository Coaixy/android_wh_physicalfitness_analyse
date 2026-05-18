package com.igexin.push.core.i;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b {
    private static b b;

    /* renamed from: a, reason: collision with root package name */
    private Map<Long, a> f6217a = new HashMap();

    private b() {
    }

    private void b(a aVar) {
        if (aVar != null) {
            a(aVar);
        }
    }

    private void c(a aVar) {
        if (aVar != null) {
            this.f6217a.put(aVar.a(), aVar);
        }
    }

    public final a a(Long l) {
        return this.f6217a.get(l);
    }

    public static b a() {
        if (b == null) {
            b = new b();
        }
        return b;
    }

    public final void a(a aVar) {
        if (aVar != null) {
            this.f6217a.remove(aVar.a());
        }
    }
}
