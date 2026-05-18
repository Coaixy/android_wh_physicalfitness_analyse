package com.opos.mobad;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static volatile d f8190a;
    private k b;

    public static final d a() {
        d dVar;
        d dVar2 = f8190a;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (d.class) {
            try {
                dVar = f8190a;
                if (dVar == null) {
                    dVar = new d();
                    f8190a = dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    public b b(Context context) {
        com.opos.mobad.c.f k = com.opos.mobad.c.b.k();
        if (k == null || !k.a()) {
            com.opos.cmn.an.f.a.b("", "ad creator no init");
            return null;
        }
        if (this.b != null) {
            return new c(context, k.b(), k.c(), k.d(), k.e(), k.g(), this.b);
        }
        com.opos.cmn.an.f.a.b("", "context service no init");
        return null;
    }

    public void a(Context context) {
        this.b = new com.opos.mobad.e.b(context);
    }
}
