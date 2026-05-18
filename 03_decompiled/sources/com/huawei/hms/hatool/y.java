package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class y {
    private static y b;

    /* renamed from: a, reason: collision with root package name */
    private volatile Map<String, p0> f5608a = new HashMap();

    private y() {
    }

    private p0 a(String str) {
        if (!this.f5608a.containsKey(str)) {
            this.f5608a.put(str, new p0());
        }
        return this.f5608a.get(str);
    }

    private static synchronized void b() {
        synchronized (y.class) {
            if (b == null) {
                b = new y();
            }
        }
    }

    public p0 a(String str, long j) {
        p0 a2 = a(str);
        a2.a(j);
        return a2;
    }

    public static y a() {
        if (b == null) {
            b();
        }
        return b;
    }
}
