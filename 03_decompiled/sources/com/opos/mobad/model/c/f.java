package com.opos.mobad.model.c;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f extends a {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, com.opos.mobad.l.a> f8510a;

    public ConcurrentHashMap<String, com.opos.mobad.l.a> a() {
        return this.f8510a;
    }

    public String toString() {
        return "FetchMaterialRequest{downloadRequestMap=" + this.f8510a + '}';
    }

    public void a(ConcurrentHashMap<String, com.opos.mobad.l.a> concurrentHashMap) {
        this.f8510a = concurrentHashMap;
    }
}
