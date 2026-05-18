package com.tianmu.c.p;

import com.tianmu.biz.utils.f0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {
    private static d b;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.tianmu.c.j.c> f10745a = new HashMap();

    public com.tianmu.c.j.c a(String str) {
        Map<String, com.tianmu.c.j.c> map = this.f10745a;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f10745a.get(str);
    }

    public void b(String str) {
        Map<String, com.tianmu.c.j.c> map = this.f10745a;
        if (map != null) {
            map.remove(str);
        }
        f0.a("TianmuInfoLog", "remove ad detail cache : " + str);
    }

    public static d a() {
        if (b == null) {
            synchronized (d.class) {
                try {
                    if (b == null) {
                        b = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void a(String str, com.tianmu.c.j.c cVar) {
        if (this.f10745a == null) {
            this.f10745a = new HashMap();
        }
        this.f10745a.put(str, cVar);
        f0.a("TianmuInfoLog", "put ad detail cache : " + str);
    }
}
