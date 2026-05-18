package com.opos.mobad.g;

import android.content.Context;
import com.opos.mobad.c.a.d;
import com.opos.mobad.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends a {

    /* renamed from: a, reason: collision with root package name */
    private static c f8340a;

    private c() {
    }

    private com.opos.mobad.ad.c a(Context context, int i, boolean z) {
        return new n(context, i);
    }

    public static final void b(Context context) {
        synchronized (c.class) {
            try {
                c cVar = f8340a;
                if (cVar == null) {
                    return;
                }
                cVar.d();
                f8340a = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static c e() {
        c cVar;
        c cVar2 = f8340a;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (c.class) {
            try {
                if (f8340a == null) {
                    f8340a = new c();
                }
                cVar = f8340a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public void a(Context context, String str, int i, boolean z, boolean z2) {
        com.opos.cmn.an.f.a.b("", "tourist mode = " + z2);
        Context applicationContext = context.getApplicationContext();
        a(applicationContext, Integer.valueOf(d.a.f8034a), a(applicationContext, i, z2));
        a(applicationContext, z);
    }
}
