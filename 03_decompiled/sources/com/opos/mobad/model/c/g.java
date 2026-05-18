package com.opos.mobad.model.c;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends a {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, com.opos.mobad.l.b> f8511a = new ConcurrentHashMap<>();

    public ConcurrentHashMap<String, com.opos.mobad.l.b> a() {
        return this.f8511a;
    }

    public String toString() {
        return "FetchMaterialResponse{downloadResponseMap=" + this.f8511a + '}';
    }

    public void a(String str, com.opos.mobad.l.b bVar) {
        this.f8511a.put(str, bVar);
    }
}
