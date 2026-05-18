package com.opos.mobad.model.e;

import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.e.g;
import com.opos.mobad.q.o;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a implements g {

    /* renamed from: a, reason: collision with root package name */
    private g.a f8529a;
    private com.opos.mobad.q.o b = new o.a(1).a("ALoader").a(1, 2, 8).a(2, 3, 4, 8).a(3, 5, 8).a(4, 8).a(5, 6, 7, 8).a(6, 8).a(7, 8).a();

    public a(g.a aVar) {
        this.f8529a = aVar;
    }

    public abstract void a();

    public boolean a(Callable<Boolean> callable, AdData adData) {
        int a2 = this.b.a(3, callable);
        if (a2 == 3) {
            g.a aVar = this.f8529a;
            if (aVar == null) {
                return true;
            }
            aVar.a(adData);
            return true;
        }
        if (a2 != 8) {
            com.opos.cmn.an.f.a.c("ALoader", "error state:" + a2 + ":3");
        }
        return false;
    }

    public abstract void b();

    public boolean b(AdData adData) {
        int a2 = this.b.a(4);
        if (a2 == 4) {
            g.a aVar = this.f8529a;
            if (aVar == null) {
                return true;
            }
            aVar.b(adData);
            return true;
        }
        if (a2 == 8) {
            return false;
        }
        com.opos.cmn.an.f.a.c("ALoader", "error state:" + a2 + ":4");
        return false;
    }

    public void c(AdData adData) {
        int a2 = this.b.a(7);
        if (a2 == 7) {
            g.a aVar = this.f8529a;
            if (aVar != null) {
                aVar.d(adData);
                return;
            }
            return;
        }
        if (a2 != 8) {
            com.opos.cmn.an.f.a.c("ALoader", "error state:" + a2 + ":7");
        }
    }

    public void d(AdData adData) {
        int a2 = this.b.a(6);
        if (a2 == 6) {
            g.a aVar = this.f8529a;
            if (aVar != null) {
                aVar.c(adData);
                return;
            }
            return;
        }
        if (a2 != 8) {
            com.opos.cmn.an.f.a.c("ALoader", "error state:" + a2 + ":7");
        }
    }

    public abstract void e();

    public boolean e(AdData adData) {
        int a2 = this.b.a(2, 3);
        if (a2 == 3) {
            g.a aVar = this.f8529a;
            if (aVar == null) {
                return true;
            }
            aVar.a(adData);
            return true;
        }
        if (a2 != 8) {
            com.opos.cmn.an.f.a.c("ALoader", "error state:" + a2 + ":3");
        }
        return false;
    }

    @Override // com.opos.mobad.model.e.g
    public void g() {
        int a2 = this.b.a(2, new Callable<Boolean>() { // from class: com.opos.mobad.model.e.a.1
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                a.this.e();
                return Boolean.TRUE;
            }
        });
        if (a2 != 2) {
            com.opos.cmn.an.f.a.b("ALoader", "error state:" + a2 + ":2");
        }
    }

    @Override // com.opos.mobad.model.e.g
    public void h() {
        int a2 = this.b.a(5);
        if (5 == a2) {
            a();
            return;
        }
        com.opos.cmn.an.f.a.b("ALoader", "error state:" + a2 + ":5");
    }

    public void i() {
        this.b.a(8, new Callable<Boolean>() { // from class: com.opos.mobad.model.e.a.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                a.this.b();
                return Boolean.TRUE;
            }
        });
    }

    public int j() {
        return this.b.a();
    }
}
