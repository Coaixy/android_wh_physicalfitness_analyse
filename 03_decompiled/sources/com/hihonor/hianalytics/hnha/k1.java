package com.hihonor.hianalytics.hnha;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class k1 {
    private static k1 b;

    /* renamed from: a, reason: collision with root package name */
    private volatile Map<String, l1> f5095a = new HashMap();

    private k1() {
    }

    public static k1 a() {
        if (b == null) {
            b();
        }
        return b;
    }

    private static synchronized void b() {
        synchronized (k1.class) {
            if (b == null) {
                b = new k1();
            }
        }
    }

    public l1 c(String str, long j) {
        j2.a("SessionHandler", "refreshSession tag=" + str + ",timestamp=" + j);
        l1 a2 = a(str);
        if (a2 != null) {
            a2.b(j);
        }
        return a2;
    }

    private l1 a(String str) {
        l1 l1Var;
        synchronized (this) {
            try {
                if (!this.f5095a.containsKey(str)) {
                    this.f5095a.put(str, new l1());
                }
                l1Var = this.f5095a.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return l1Var;
    }

    public void b(String str) {
        l1 a2 = a(str);
        if (a2 != null) {
            a2.a();
        }
    }

    public void a(String str, long j) {
        l1 a2 = a(str);
        if (a2 != null) {
            a2.c(j);
        }
    }

    public void b(String str, long j) {
        l1 a2 = a(str);
        if (a2 != null) {
            a2.a(j);
        }
    }
}
