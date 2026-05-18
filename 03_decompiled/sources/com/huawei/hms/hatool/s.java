package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class s {
    static Map<String, l1> b = new HashMap();
    private static s c;

    /* renamed from: a, reason: collision with root package name */
    private g1 f5600a = new g1();

    private s() {
    }

    public static s c() {
        if (c == null) {
            d();
        }
        return c;
    }

    private static synchronized void d() {
        synchronized (s.class) {
            if (c == null) {
                c = new s();
            }
        }
    }

    public l1 a(String str) {
        return b.get(str);
    }

    public g1 b() {
        return this.f5600a;
    }

    public Set<String> a() {
        return b.keySet();
    }

    public void a(String str, l1 l1Var) {
        b.put(str, l1Var);
    }
}
