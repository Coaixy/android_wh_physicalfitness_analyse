package com.cmic.tyrz_android_common.utils;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f4035a;

    public b() {
        this.f4035a = new ConcurrentHashMap<>(64);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(b());
    }

    public ConcurrentHashMap<String, Object> b() {
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        for (String str : this.f4035a.keySet()) {
            concurrentHashMap.put(str, this.f4035a.get(str));
        }
        return concurrentHashMap;
    }

    public ConcurrentHashMap<String, Object> c() {
        return this.f4035a;
    }

    public b(ConcurrentHashMap<String, Object> concurrentHashMap) {
        this.f4035a = concurrentHashMap;
    }

    public void a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f4035a.put(str, str2);
    }
}
