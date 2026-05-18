package com.opos.mobad.model.e;

import android.content.Context;
import java.io.IOException;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f8534a;
    private com.opos.mobad.model.b.a b = new com.opos.mobad.model.a.d();
    private com.opos.mobad.model.c.d c;

    private c() {
    }

    public synchronized com.opos.mobad.model.c.d a(Context context) {
        if (this.c == null) {
            try {
                byte[] a2 = com.opos.mobad.s.b.a(context, "oposCache.txt");
                if (a2 == null) {
                    return null;
                }
                this.c = new com.opos.mobad.model.c.d(com.opos.mobad.b.a.d.c.a(com.opos.cmn.an.b.b.d(a2)));
            } catch (IOException e) {
                com.opos.cmn.an.f.a.d("FallBackAdManager", "getCacheAd fail ", e);
            }
        }
        return this.c;
    }

    public static final c a() {
        if (f8534a == null) {
            synchronized (c.class) {
                try {
                    if (f8534a == null) {
                        f8534a = new c();
                    }
                } finally {
                }
            }
        }
        return f8534a;
    }

    public void a(final com.opos.mobad.b bVar, final com.opos.mobad.model.c.d dVar, final List<com.opos.mobad.b.a.b> list, final int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("cache list num:");
        sb.append(list != null ? list.size() : 0);
        com.opos.cmn.an.f.a.b("FallBackAdManager", sb.toString());
        if (list == null || list.size() <= 0) {
            return;
        }
        this.c = dVar;
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.model.e.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.opos.mobad.s.b.a(bVar.b(), "oposCache.txt", com.opos.cmn.an.b.b.c(c.this.b.a(list, dVar, i).f8592a));
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.d("FallBackAdManager", "cache fail", e);
                }
            }
        });
    }
}
