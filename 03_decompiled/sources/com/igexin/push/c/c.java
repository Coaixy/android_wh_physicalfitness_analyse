package com.igexin.push.c;

import com.igexin.push.c.a;
import com.igexin.push.c.b;
import com.igexin.push.config.SDKUrlConfig;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6030a = b.f6027a + c.class.getName();
    private static c b;
    private static int c;

    private c() {
        c = com.igexin.push.g.c.b() ? b.EnumC0584b.f6029a : b.EnumC0584b.b;
    }

    public static synchronized c a() {
        c cVar;
        synchronized (c.class) {
            try {
                if (b == null) {
                    b = new c();
                }
                cVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public static void b() {
        if (SDKUrlConfig.hasMultipleXfr()) {
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) f.g(), false, true);
            return;
        }
        com.igexin.c.a.c.a.a(f6030a + "|xfr len = 1, detect = false", new Object[0]);
    }

    public final void c() {
        if (SDKUrlConfig.hasMultipleXfr()) {
            try {
                f().e();
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
        }
    }

    public final a d() {
        return f().d;
    }

    public final void e() {
        if (SDKUrlConfig.hasMultipleXfr()) {
            try {
                j.a();
                h.k();
                j.a().g();
                g.a().g();
                h f = f();
                if (f != null) {
                    f.i();
                    return;
                }
                return;
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
                return;
            }
        }
        j.a().f();
        g.a().f();
        f.g().i();
        try {
            g.a().d.a((List<a.b>) null);
            j.a().d.a((List<a.b>) null);
            j.a().h();
            g.a().h();
            j.a();
            h.k();
        } catch (Throwable th2) {
            com.igexin.c.a.c.a.a(th2);
        }
    }

    public final synchronized h f() {
        h a2;
        h a3;
        try {
            a2 = com.igexin.push.g.c.b() ? j.a() : g.a();
            int c2 = a2.c();
            if (c2 != c) {
                if (c2 == b.EnumC0584b.f6029a) {
                    a3 = g.a();
                } else if (c2 == b.EnumC0584b.b) {
                    a3 = j.a();
                }
                a3.f();
            }
            c = c2;
        } catch (Throwable th) {
            throw th;
        }
        return a2;
    }
}
