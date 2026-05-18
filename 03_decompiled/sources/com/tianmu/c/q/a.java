package com.tianmu.c.q;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static a b;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.tianmu.c.q.e.a> f10788a = new HashMap();

    private a() {
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void b(String str) {
        this.f10788a.remove(str);
    }

    public com.tianmu.c.q.e.a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f10788a.get(str);
    }

    public void a(String str, com.tianmu.c.q.e.a aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        this.f10788a.put(str, aVar);
    }
}
