package com.hihonor.hianalytics.hnha;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class o3 {
    private static o3 b;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, n3> f5109a = new ConcurrentHashMap();

    private o3() {
    }

    private static synchronized void b() {
        synchronized (o3.class) {
            if (b == null) {
                b = new o3();
            }
        }
    }

    public m3 a(byte[] bArr, Map<String, String> map, String str) {
        n3 n3Var = this.f5109a.get(str);
        if (n3Var != null) {
            return n3Var.a(bArr, map);
        }
        j2.c("ReportManager", "report instance is null");
        return new m3(-100, "");
    }

    public static o3 a() {
        if (b == null) {
            b();
        }
        return b;
    }

    public synchronized void a(String str, String[] strArr) {
        j2.c("HianalyticsSDK", "ReportManager:init instance with url");
        n3 n3Var = new n3(str);
        n3Var.a(strArr);
        this.f5109a.put(str, n3Var);
    }
}
