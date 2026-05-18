package com.tencent.connect.b;

import java.util.LinkedHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<Long, Integer> f9987a = new LinkedHashMap<>();

    public void a(int i) {
        if (i < 0 || i > 6) {
            return;
        }
        this.f9987a.put(Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i));
    }

    public boolean b(int i) {
        return this.f9987a.containsValue(Integer.valueOf(i));
    }
}
