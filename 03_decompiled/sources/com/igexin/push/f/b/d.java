package com.igexin.push.f.b;

import com.igexin.push.d.c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d extends f {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6272a = 20160629;
    public static final long b = 604800000;
    private static final String c = "PollingTimerTask";
    private long e;
    private AtomicBoolean f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f6273a = new d();

        private a() {
        }
    }

    public d() {
        super(604800000L, (byte) 0);
        this.e = com.igexin.push.config.d.y;
        this.f = new AtomicBoolean(false);
        this.p = true;
    }

    private void b(long j) {
        a(j, TimeUnit.MILLISECONDS);
    }

    private static d q() {
        return a.f6273a;
    }

    @Override // com.igexin.c.a.d.a.e
    public final int c() {
        return f6272a;
    }

    public final void g() {
        if (!this.f.getAndSet(true)) {
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) this, false, true);
        }
        b(this.e);
    }

    @Override // com.igexin.push.f.b.f
    public final void h() {
        com.igexin.push.d.b bVar;
        a(this.e, TimeUnit.MILLISECONDS);
        if (com.igexin.push.core.e.u) {
            com.igexin.c.a.c.a.b(c, "polling sendHeartbeat");
            com.igexin.push.core.a.b.d();
            com.igexin.push.core.a.b.f();
        } else if (com.igexin.push.core.e.n && com.igexin.push.core.e.p && com.igexin.push.core.e.s && com.igexin.push.g.c.a()) {
            com.igexin.c.a.c.a.a("PollingTimerTask|run = true", new Object[0]);
            com.igexin.push.d.c cVar = c.b.f6245a;
            if (cVar.b && (bVar = cVar.e) != null && !(bVar instanceof com.igexin.push.d.d)) {
                cVar.e = new com.igexin.push.d.d();
            }
            e.g().a(c, 100L);
        }
    }

    public final void i() {
        a(604800000L, TimeUnit.MILLISECONDS);
    }
}
