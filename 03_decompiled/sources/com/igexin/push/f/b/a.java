package com.igexin.push.f.b;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends f {
    private static volatile a b;

    /* renamed from: a, reason: collision with root package name */
    private final List<c> f6270a;

    private a() {
        super(60000L, (byte) 0);
        this.p = true;
        this.f6270a = new ArrayList();
    }

    public static a g() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private void i() {
        a(360000L, TimeUnit.MILLISECONDS);
    }

    public final boolean a(c cVar, boolean z) {
        List<c> list = this.f6270a;
        if (list == null || list.contains(cVar)) {
            return false;
        }
        if (z) {
            cVar.b();
            cVar.a(System.currentTimeMillis());
        }
        return this.f6270a.add(cVar);
    }

    @Override // com.igexin.c.a.d.a.e
    public final int c() {
        return 0;
    }

    @Override // com.igexin.push.f.b.f
    public final void h() {
        Thread.currentThread().getName();
        com.igexin.push.core.a.b.d();
        com.igexin.push.core.a.b.k();
        for (c cVar : this.f6270a) {
            if (cVar.d()) {
                cVar.b();
                cVar.a(System.currentTimeMillis());
            }
        }
        a(360000L, TimeUnit.MILLISECONDS);
        com.igexin.c.a.b.e.a().a((Object) this);
    }
}
