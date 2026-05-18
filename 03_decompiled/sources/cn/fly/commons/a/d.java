package cn.fly.commons.a;

import cn.fly.commons.ab;
import cn.fly.commons.ac;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private static volatile d f1148a;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final ArrayList<c> c = new ArrayList<>();

    private d() {
        a(new a());
        a(new b());
        a(new e());
        a(new f());
        a(new k());
        g gVar = new g();
        gVar.c();
        a(gVar);
        a(new h());
        a(new j());
        a(new i());
        a(new m());
        a(new n());
        a(new o());
    }

    public static d a() {
        if (f1148a == null) {
            synchronized (ab.class) {
                try {
                    if (f1148a == null) {
                        f1148a = new d();
                    }
                } finally {
                }
            }
        }
        return f1148a;
    }

    private long c() {
        return ((Integer) ResHelper.forceCast(cn.fly.commons.c.a(l.a("0034ekUkj"), 300), 300)).intValue() * 1000;
    }

    public void b() {
        if (this.b.compareAndSet(false, true)) {
            ac.f1180a.execute(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.isEmpty()) {
            l.a().b(c(), this);
            return;
        }
        if (!cn.fly.commons.c.e() || !cn.fly.commons.e.j()) {
            l.a().b(60000L, this);
            return;
        }
        try {
            Iterator<c> it = this.c.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next.i() || next.f()) {
                    next.j();
                }
            }
        } catch (Throwable unused) {
        }
        l.a().b(c(), this);
    }

    public void b(c cVar, long j, int i) {
        l.a().a(j, cVar, i, false);
    }

    private <T extends c> void a(T t) {
        this.c.add(t);
    }

    public void a(c cVar, long j, int i) {
        l.a().a(j, (long) cVar, i);
    }
}
