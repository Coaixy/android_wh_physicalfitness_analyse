package com.igexin.push.c;

import android.text.TextUtils;
import com.igexin.push.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class g extends h implements i {
    private static g e;

    private g() {
        super(com.igexin.push.core.e.ap, com.igexin.push.core.e.ar);
        this.d.j = false;
    }

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            try {
                if (e == null) {
                    e = new g();
                }
                gVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @Override // com.igexin.push.c.i
    public final void b() {
    }

    @Override // com.igexin.push.c.h
    public final int c() {
        return b.EnumC0584b.b;
    }

    @Override // com.igexin.push.c.h
    public final i d() {
        return this;
    }

    @Override // com.igexin.push.c.i
    public final void a(int i, d dVar) {
        e a2;
        if (dVar == null || TextUtils.isEmpty(dVar.a()) || (a2 = a(dVar.a())) == null) {
            return;
        }
        a(dVar);
        a2.a();
        m();
        if (i == b.a.f6028a) {
            l();
        }
    }
}
