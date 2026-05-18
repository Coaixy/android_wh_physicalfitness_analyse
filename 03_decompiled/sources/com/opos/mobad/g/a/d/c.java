package com.opos.mobad.g.a.d;

import android.app.Activity;
import android.view.View;
import com.opos.mobad.c.a.d;
import com.opos.mobad.g.a.a.o;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends com.opos.mobad.q.a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.ad.a.b f8299a;
    private com.opos.mobad.ad.a.b b;
    private com.opos.mobad.ad.a.b c;
    private String d;
    private o g;

    public class a implements com.opos.mobad.ad.a.c {
        private final int b;

        public a(int i) {
            this.b = i;
        }

        @Override // com.opos.mobad.ad.b.a
        public void a() {
            if (c.this.l() != this.b) {
                return;
            }
            c.this.o();
        }

        @Override // com.opos.mobad.ad.b.a
        public void b() {
            if (c.this.l() != this.b) {
                return;
            }
            c.this.m();
        }

        @Override // com.opos.mobad.ad.b.a
        public void a(int i, String str) {
            if (c.this.l() != this.b) {
                return;
            }
            c.this.d(i, str);
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(long j) {
            if (c.this.l() != this.b) {
                return;
            }
            c.this.h();
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(String str) {
            if (c.this.l() != this.b) {
                return;
            }
            c.this.i();
        }
    }

    public c(Activity activity, String str, com.opos.mobad.ad.a.a aVar, com.opos.mobad.ad.a.c cVar, boolean z, com.opos.mobad.ad.c cVar2, com.opos.mobad.ad.c cVar3) {
        super(cVar);
        this.g = cVar instanceof o ? (o) cVar : null;
        this.d = str;
        this.c = cVar3 != null ? cVar3.a(activity, str, str, z, aVar, new a(1001)) : null;
        this.b = cVar2 != null ? cVar2.a(activity, str, str, z, aVar, new a(d.a.f8034a)) : null;
    }

    private com.opos.mobad.ad.a.b j() {
        if (this.c == null) {
            return this.b;
        }
        int a2 = d.a().a(this.d);
        if (a2 == 0) {
            return this.c;
        }
        if (a2 != 6) {
            com.opos.mobad.c.b.f().d().a(this.d, a2, d.a().b());
        }
        this.c.b();
        this.c = null;
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int l() {
        com.opos.mobad.ad.a.b bVar = this.f8299a;
        if (bVar == null) {
            return -1;
        }
        if (bVar == this.c) {
            return 1001;
        }
        return d.a.f8034a;
    }

    @Override // com.opos.mobad.q.a, com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        if (c() == 5) {
            return;
        }
        super.b();
        com.opos.mobad.ad.a.b bVar = this.b;
        if (bVar != null) {
            bVar.b();
        }
        com.opos.mobad.ad.a.b bVar2 = this.c;
        if (bVar2 != null) {
            bVar2.b();
        }
        this.g = null;
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void c(int i) {
        com.opos.mobad.ad.a.b bVar = this.f8299a;
        if (bVar == null) {
            return;
        }
        bVar.c(i);
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int e() {
        com.opos.mobad.ad.a.b bVar = this.f8299a;
        return bVar == null ? super.e() : bVar.e();
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int f() {
        com.opos.mobad.ad.a.b bVar = this.f8299a;
        return bVar == null ? super.f() : bVar.f();
    }

    @Override // com.opos.mobad.ad.a.b
    public View g() {
        com.opos.mobad.ad.a.b j = j();
        this.f8299a = j;
        if (j == null) {
            return null;
        }
        return j.g();
    }

    @Override // com.opos.mobad.ad.a.b
    public void a(int i, int i2) {
        com.opos.mobad.ad.a.b j = j();
        this.f8299a = j;
        if (j == null) {
            return;
        }
        j.a(i, i2);
    }

    @Override // com.opos.mobad.q.j
    public void b(int i, String str) {
        o oVar = this.g;
        if (oVar != null) {
            oVar.a(l(), i, str);
        }
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        return false;
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i) {
        com.opos.cmn.an.f.a.b("Mob-BannerDelegator", "do load");
        com.opos.mobad.ad.a.b j = j();
        this.f8299a = j;
        if (j == null) {
            return false;
        }
        j.a(str, i);
        return true;
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i, List<String> list) {
        com.opos.cmn.an.f.a.b("Mob-BannerDelegator", "do load bidIds");
        com.opos.mobad.ad.a.b bVar = this.b;
        this.f8299a = bVar;
        if (bVar == null) {
            return false;
        }
        bVar.a(str, i, list);
        return true;
    }
}
