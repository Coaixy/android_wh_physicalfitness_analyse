package com.opos.mobad.model.a;

import com.opos.mobad.b.a.ab;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.e.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends a {
    private com.opos.mobad.b d;
    private String e;
    private String f;
    private com.opos.mobad.model.c.d g;

    public c(com.opos.mobad.b bVar, String str, String str2, com.opos.mobad.model.c.c cVar, boolean z, g.a aVar) {
        super(bVar, str, cVar, z, new g(str, str2, true), aVar);
        this.d = bVar;
        this.e = str;
        this.f = str2;
    }

    @Override // com.opos.mobad.model.a.a
    public void b(ab abVar) {
    }

    public void f() {
        if (j() != 4 || this.g == null) {
            return;
        }
        com.opos.cmn.an.f.a.b("cAdLoader", "cache origin cache");
        com.opos.mobad.model.e.b k = this.d.k();
        com.opos.mobad.b bVar = this.d;
        String str = this.e;
        com.opos.mobad.model.c.d dVar = this.g;
        k.a(bVar, str, dVar, dVar.h(), this.c.e(), ((a) this).b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x026d, code lost:
    
        if (r5 == null) goto L106;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.model.c.d a(com.opos.mobad.model.c.d r17, com.opos.mobad.model.a.i r18) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.model.a.c.a(com.opos.mobad.model.c.d, com.opos.mobad.model.a.i):com.opos.mobad.model.c.d");
    }

    @Override // com.opos.mobad.model.a.a
    public void a(com.opos.mobad.model.c.c cVar) {
        a(this.e, this.f, cVar);
    }

    private void a(final String str, String str2, final com.opos.mobad.model.c.c cVar) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.model.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                if (!c.this.d.p().a()) {
                    com.opos.cmn.an.f.a.b("cAdLoader", "cache disable");
                    c.this.b(new AdData(10001, "net response is null."));
                    return;
                }
                com.opos.mobad.model.c.c cVar2 = cVar;
                if (cVar2 != null && (com.opos.mobad.service.e.a.a(cVar2.i()) || cVar.l() != null)) {
                    com.opos.cmn.an.f.a.b("cAdLoader", "cache but in childMode", cVar.l());
                    c.this.b(new AdData(10001, "net response is null."));
                    return;
                }
                try {
                    com.opos.mobad.model.c.d a2 = c.this.d.k().a(str, cVar.e());
                    if (a2 == null) {
                        com.opos.cmn.an.f.a.b("cAdLoader", "cache null");
                        c.this.b(new AdData(10001, "net response is null."));
                        return;
                    }
                    if (System.currentTimeMillis() >= a2.i()) {
                        c.this.a(new com.opos.mobad.model.c.b(10003, "now time over ad expire time."));
                        return;
                    }
                    com.opos.cmn.an.f.a.b("cAdLoader", "cache data:", a2);
                    if (a2.h() == null || a2.h().size() <= 0) {
                        c.this.a(new com.opos.mobad.model.c.b(10004, "adItemList is null."));
                        return;
                    }
                    c cVar3 = c.this;
                    c.this.a(cVar3.a(a2, ((a) cVar3).f8476a));
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("cAdLoader", "fail cache", e);
                    c.this.a(new com.opos.mobad.model.c.b(-1, "unknown error."));
                }
            }
        });
    }

    @Override // com.opos.mobad.model.a.a
    public void a(boolean z) {
        super.a(z);
    }
}
