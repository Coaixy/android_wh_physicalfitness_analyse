package com.opos.mobad.model.a;

import com.opos.mobad.b.a.ab;
import com.opos.mobad.model.e.g;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m extends a {
    private com.opos.mobad.model.b.b d;
    private String e;
    private List<ab> f;
    private com.opos.mobad.b g;

    public m(com.opos.mobad.b bVar, String str, String str2, com.opos.mobad.model.c.c cVar, boolean z, g.a aVar, com.opos.mobad.model.b.c cVar2) {
        super(bVar, str, cVar, z, new g(str, str2, false), aVar);
        this.f = new ArrayList();
        this.g = bVar;
        this.e = str;
        this.d = new com.opos.mobad.model.b.a.a(bVar, cVar2);
    }

    private void f() {
        if (this.f.size() <= 0) {
            return;
        }
        int i = 0;
        for (ab abVar : this.f) {
            if (i >= 1) {
                return;
            }
            com.opos.mobad.model.utils.d.a(this.g.b(), abVar);
            i++;
        }
    }

    @Override // com.opos.mobad.model.a.a
    public void a(com.opos.mobad.model.c.c cVar) {
        a(this.e, cVar);
    }

    @Override // com.opos.mobad.model.a.a, com.opos.mobad.model.e.a
    public void b() {
        f();
        super.b();
    }

    private void a(final String str, final com.opos.mobad.model.c.c cVar) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.model.a.m.1
            @Override // java.lang.Runnable
            public void run() {
                com.opos.mobad.model.c.d a2 = m.this.d.a(str, cVar, ((a) m.this).f8476a);
                com.opos.cmn.an.f.a.b("sLoader", "response:" + a2);
                com.opos.mobad.model.utils.c.a(m.this.g.b(), str, a2.d());
                if (a2.p()) {
                    m.this.g.i().a();
                }
                if (a2.q()) {
                    m.this.g.n().a();
                }
                if (a2.f() == 1035) {
                    m.this.g.r().a(str, false, a2.l() * 1000);
                }
                m.this.a(a2);
            }
        });
    }

    @Override // com.opos.mobad.model.a.a
    public void b(ab abVar) {
        if (abVar != null) {
            this.f.add(abVar);
        }
    }
}
