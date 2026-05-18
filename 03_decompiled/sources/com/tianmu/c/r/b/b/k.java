package com.tianmu.c.r.b.b;

import java.util.LinkedHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k {
    private static k b;
    private static j c;

    /* renamed from: a, reason: collision with root package name */
    private boolean f10816a;

    private k() {
        new LinkedHashMap();
        this.f10816a = b().f10814a;
    }

    public static void a(j jVar) {
        if (c == null) {
            synchronized (j.class) {
                try {
                    if (c == null) {
                        if (jVar == null) {
                            jVar = j.a().a();
                        }
                        c = jVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static j b() {
        a((j) null);
        return c;
    }

    public static k c() {
        if (b == null) {
            synchronized (k.class) {
                try {
                    if (b == null) {
                        b = new k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void a(boolean z) {
        this.f10816a = z;
    }

    public boolean a() {
        return this.f10816a;
    }
}
