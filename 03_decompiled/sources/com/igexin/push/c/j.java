package com.igexin.push.c;

import android.text.TextUtils;
import com.igexin.push.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class j extends h implements i {
    private static j e;

    private j() {
        super(com.igexin.push.core.e.aq, com.igexin.push.core.e.as);
        this.d.j = true;
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            try {
                if (e == null) {
                    e = new j();
                }
                jVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    @Override // com.igexin.push.c.i
    public final void b() {
    }

    @Override // com.igexin.push.c.h
    public final int c() {
        return b.EnumC0584b.f6029a;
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
