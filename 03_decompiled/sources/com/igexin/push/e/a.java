package com.igexin.push.e;

import com.igexin.c.a.c.a.d;
import com.igexin.c.a.d.f;
import com.igexin.push.config.SDKUrlConfig;
import com.igexin.push.core.d;
import com.igexin.push.core.e;
import com.igexin.push.core.j;
import com.igexin.push.core.l;
import com.igexin.push.d.c;
import com.igexin.push.d.c.c;
import com.igexin.push.d.c.i;
import com.igexin.push.g.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f6260a = "com.igexin.push.e.a";
    public boolean b;

    private int a(String str, c cVar) {
        return a(str, cVar, false);
    }

    public static void c() {
        j.a().a(j.a.d);
        boolean e = com.igexin.push.g.c.e();
        com.igexin.c.a.c.a.a(f6260a, "network changed, available = " + e + ", last = " + e.n);
        com.igexin.c.a.c.a.a(f6260a + "|network changed, available = " + e + ", last = " + e.n, new Object[0]);
        c.b.f6245a.a();
        if (!e) {
            com.igexin.c.a.c.a.a(f6260a + "|network changed, available = false, do nothing", new Object[0]);
            a(false);
        } else if (!e.n) {
            com.igexin.c.a.c.a.a(f6260a + "|network changed, try connect reset delay", new Object[0]);
            f();
        }
        if (e) {
            com.igexin.push.c.c.a().c();
        }
        e.n = e;
    }

    public static boolean d() {
        return (e.p && e.s) ? false : true;
    }

    private boolean e() {
        return this.b;
    }

    private static void f() {
        com.igexin.c.a.c.a.a(f6260a + "|call -> tryConnect and reset delay = 0", new Object[0]);
        a(true);
    }

    private static void g() {
        com.igexin.push.d.a.c.b = -1;
        if (e.q) {
            com.igexin.c.a.c.a.a(f6260a, "isAppidWrong = true");
            com.igexin.c.a.c.a.a(f6260a + "|isAppidWrong = true", new Object[0]);
            d.a().a("isAppidWrong = true");
            return;
        }
        if (!g.a()) {
            com.igexin.c.a.c.a.a(f6260a, "so error ++++++++");
            com.igexin.c.a.c.a.a(f6260a + "|so error ++++++++", new Object[0]);
            return;
        }
        if (e.az) {
            a("disconnect success");
            return;
        }
        com.igexin.c.a.c.a.a(f6260a, "initSuccess = false");
        com.igexin.c.a.c.a.a(f6260a + "|initSuccess = false", new Object[0]);
    }

    private static void h() {
        com.igexin.push.c.c.a().d().c();
        com.igexin.push.c.a d = com.igexin.push.c.c.a().d();
        j.a().a(j.a.c);
        d.f();
        if (d()) {
            com.igexin.c.a.c.a.a(f6260a, "sdkOn = false or pushOn = false, disconnect|user");
            com.igexin.c.a.c.a.a(f6260a + "|sdkOn = false or pushOn = false, disconnect|user", new Object[0]);
        } else {
            com.igexin.c.a.c.a.a(f6260a + "|disconnect by network", new Object[0]);
        }
        com.igexin.c.a.d.e<f> eVar = com.igexin.c.a.b.e.a().s;
        if (eVar != null) {
            eVar.a(com.igexin.c.a.b.a.a.f.class);
        }
        a(false);
    }

    public final void b() {
        b(false);
        if (e.u) {
            e.u = false;
            l.a().b();
        }
        com.igexin.c.a.c.a.a(f6260a + "|stop by user", new Object[0]);
        com.igexin.push.c.c.a().d().f();
    }

    private void b(boolean z) {
        com.igexin.c.a.c.a.a(f6260a, "call setActive, param active = " + z + "; this.active = " + this.b + "; reConnectDelayTime=" + e.O);
        com.igexin.c.a.c.a.a(f6260a + "|call setActive, param active = " + z + "; this.active = " + this.b + "; reConnectDelayTime=" + e.O, new Object[0]);
        boolean z2 = this.b;
        if (z2 != z) {
            this.b = z;
            if (z) {
                com.igexin.c.a.c.a.a(f6260a + "|active = true, start connect~~~~", new Object[0]);
                f();
                return;
            }
            com.igexin.c.a.c.a.a(f6260a + "|active = false, disconnect...", new Object[0]);
            a(true);
            return;
        }
        if (z2) {
            if (e.u) {
                com.igexin.push.core.a.b.d();
                com.igexin.push.core.a.b.f();
                return;
            }
            if (e.O <= 1500) {
                com.igexin.c.a.c.a.a(f6260a + "|online  false , already reconnect ", new Object[0]);
                return;
            }
            com.igexin.c.a.c.a.a(f6260a + "|start active again, online = false, reset delay", new Object[0]);
            e.a("Active", 0L);
            a("Active");
        }
    }

    public final int a(String str, com.igexin.push.d.c.c cVar, boolean z) {
        if (str == null || cVar == null) {
            return -1;
        }
        if (!e.u && !(cVar instanceof com.igexin.push.d.c.g) && !(cVar instanceof i) && !(cVar instanceof com.igexin.push.d.c.d)) {
            com.igexin.c.a.c.a.a("networkLayer|sendData|not online|" + cVar.getClass().getName(), new Object[0]);
            return -3;
        }
        if (this.b) {
            if (z) {
                int i = com.igexin.push.config.d.f;
                if (i <= 0) {
                    i = 10;
                }
                if (com.igexin.c.a.b.e.a().a(SDKUrlConfig.getConnectAddress(), d.a.f6125a.g, cVar, i, new com.igexin.push.d.f()) == null) {
                    return -2;
                }
            } else if (com.igexin.c.a.b.e.a().a(SDKUrlConfig.getConnectAddress(), d.a.f6125a.g, cVar) == null) {
                return -2;
            }
        }
        return 0;
    }

    public final void a() {
        boolean z = e.p;
        boolean z2 = e.s;
        boolean a2 = com.igexin.push.g.c.a();
        if (z && z2 && a2) {
            b(true);
        }
    }

    public static void a(int i) {
        if (i == com.igexin.c.a.b.a.a.j.f5965a) {
            com.igexin.c.a.b.e.a().a(new com.igexin.push.d.b.b());
            com.igexin.c.a.b.e.a().b();
        } else if (i == com.igexin.c.a.b.a.a.j.b) {
            com.igexin.c.a.b.e.a().a(new com.igexin.push.d.b.a());
            com.igexin.c.a.b.e.a().b();
        }
    }

    public static void a(com.igexin.push.d.c.c cVar) {
        if (cVar == null) {
            return;
        }
        com.igexin.push.core.a.b.d().a(cVar);
    }

    public static void a(String str) {
        com.igexin.push.f.b.e.g().a(str, c.b.f6245a.e.a());
    }

    public static void a(boolean z) {
        com.igexin.c.a.c.a.a(f6260a + "|call -> disconnect, reset delay = " + z, new Object[0]);
        if (z) {
            e.a("disconnect", 0L);
        }
        com.igexin.c.a.b.a.a.d.a().d();
    }
}
