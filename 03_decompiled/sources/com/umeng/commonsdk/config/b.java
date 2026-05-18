package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements f {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f11350a = new HashMap();
    private static Object b = new Object();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f11351a = new b();

        private a() {
        }
    }

    public static b b() {
        return a.f11351a;
    }

    public void a() {
        synchronized (b) {
            f11350a.clear();
        }
    }

    private b() {
    }

    public static boolean a(String str) {
        if (!d.a(str)) {
            return false;
        }
        synchronized (b) {
            try {
                if (!f11350a.containsKey(str)) {
                    return true;
                }
                return f11350a.get(str).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.umeng.commonsdk.config.f
    public void a(String str, Boolean bool) {
        if (d.a(str)) {
            synchronized (b) {
                try {
                    Map<String, Boolean> map = f11350a;
                    if (map != null) {
                        map.put(str, bool);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
