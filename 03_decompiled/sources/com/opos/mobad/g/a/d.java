package com.opos.mobad.g.a;

import android.app.Activity;
import android.text.TextUtils;
import com.opos.mobad.ad.b;
import com.opos.mobad.c.a.d;
import com.opos.mobad.g.a.i;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends com.opos.mobad.q.c {

    /* renamed from: a, reason: collision with root package name */
    private String f8292a;
    private com.opos.mobad.g.a.a.p<com.opos.mobad.ad.c.a> b;
    private boolean c;
    private String d;
    private List<String> g;

    public class a extends com.opos.mobad.g.a.a.b implements com.opos.mobad.ad.b.a, com.opos.mobad.ad.c.b, com.opos.mobad.ad.f {
        private final int b;
        private final com.opos.mobad.ad.c.b c;

        public a(int i, com.opos.mobad.g.a.a.p pVar, com.opos.mobad.ad.c.b bVar) {
            super(i, pVar);
            this.b = i;
            this.c = bVar;
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.g.a.a.o
        public void a(int i, int i2, String str) {
            if (1 == d.this.c()) {
                super.a(i, i2, str);
            } else {
                if (this.b != d.this.b.i()) {
                    return;
                }
                d.this.e(i2, str);
            }
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.ad.b.a
        public void b() {
            if (this.b != d.this.b.i()) {
                return;
            }
            d.this.m();
        }

        @Override // com.opos.mobad.ad.b.a
        public void c() {
            com.opos.mobad.ad.c.b bVar = this.c;
            if (bVar instanceof com.opos.mobad.ad.b.a) {
                ((com.opos.mobad.ad.b.a) bVar).c();
            }
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(long j) {
            if (this.b != d.this.b.i()) {
                return;
            }
            com.opos.mobad.c.b.g().b(d.this.f8292a);
            d.this.p();
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(String str) {
            if (this.b != d.this.b.i()) {
                return;
            }
            com.opos.mobad.c.b.g().a(d.this.f8292a);
            d.this.q();
        }

        @Override // com.opos.mobad.ad.f
        public void a(Map<String, String> map) {
            com.opos.mobad.ad.c.b bVar = this.c;
            if (bVar instanceof com.opos.mobad.ad.f) {
                ((com.opos.mobad.ad.f) bVar).a(map);
            }
        }
    }

    public d(final Activity activity, final String str, com.opos.mobad.g.a.e.a aVar, final com.opos.mobad.ad.c.b bVar, List<d.a> list, d.a aVar2, long j, final com.opos.mobad.g.b bVar2, final com.opos.mobad.ad.c.e eVar) {
        super(bVar);
        this.f8292a = str;
        this.b = a(str, aVar, list, aVar2, j, new com.opos.mobad.g.a.b.b<com.opos.mobad.ad.c.a>() { // from class: com.opos.mobad.g.a.d.1
            @Override // com.opos.mobad.g.a.b.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.opos.mobad.ad.c.a b(d.a aVar3, com.opos.mobad.g.a.a.p pVar) {
                com.opos.mobad.ad.c b = bVar2.b(aVar3.m);
                if (b == null) {
                    return null;
                }
                return b.a(activity, str, aVar3.n, eVar, d.this.new a(aVar3.m, pVar, bVar));
            }
        }, new com.opos.mobad.g.a.c.a(activity));
    }

    private com.opos.mobad.g.a.a.p<com.opos.mobad.ad.c.a> a(String str, com.opos.mobad.g.a.e.a aVar, List<d.a> list, d.a aVar2, long j, com.opos.mobad.g.a.b.b<com.opos.mobad.ad.c.a> bVar, com.opos.mobad.g.a.c.a aVar3) {
        return com.opos.mobad.g.a.a.k.a(str, aVar, list, aVar2, j, bVar, aVar3, new b.a() { // from class: com.opos.mobad.g.a.d.2
            @Override // com.opos.mobad.ad.b.a
            public void a() {
                d.this.o();
            }

            @Override // com.opos.mobad.ad.b.a
            public void b() {
                d.this.m();
            }

            @Override // com.opos.mobad.ad.b.a
            public void a(int i, String str2) {
                int a2 = com.opos.mobad.g.a.a.l.a(i);
                com.opos.cmn.an.f.a.b("InterstitialAdDelegator", "onAdFailed code=" + i + ",msg =" + str2 + "ErrorCodeTranslate: " + a2);
                d.this.c(a2, str2);
            }
        });
    }

    private int g() {
        return com.opos.mobad.c.b.a().n();
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        super.b();
        this.b.b();
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int f() {
        if (com.opos.mobad.c.b.a().b(this.f8292a)) {
            return h.a(this.b.h(), this.b.j());
        }
        return 0;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void a() {
        a(g());
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void b(int i) {
        if (com.opos.mobad.c.b.a().b(this.f8292a) && c() == 2 && !this.c) {
            this.c = true;
            com.opos.mobad.c.b.f().a(this.f8292a, this.d, this.b.i(), f(), i);
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void c(int i) {
        com.opos.mobad.ad.c.a h;
        if ((com.opos.mobad.c.b.a().b(this.f8292a) || this.g != null) && (h = this.b.h()) != null) {
            h.c(i);
        }
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public boolean d() {
        com.opos.mobad.ad.c.a h = this.b.h();
        if (h != null) {
            return h.d();
        }
        return false;
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void a(int i, String str, int i2) {
        if (com.opos.mobad.c.b.a().b(this.f8292a) && c() == 2 && !this.c) {
            this.c = true;
            com.opos.mobad.c.b.f().a(this.f8292a, this.d, i, str, this.b.i(), f(), i2);
        }
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        return false;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.k
    public void a(int i, List<String> list) {
        i.a a2 = i.a(list);
        if (a2.f8319a != 0) {
            com.opos.mobad.c.b.g().c(this.f8292a);
        }
        a(a2.b, i, list);
    }

    @Override // com.opos.mobad.q.k
    public boolean b(Activity activity) {
        com.opos.mobad.ad.c.a h = this.b.h();
        if (h == null) {
            d(-1, "ad is null");
            return false;
        }
        h.a(activity);
        return h.c() == 3;
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i) {
        return b(str, i, (List<String>) null);
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.k
    public void a(List<String> list) {
        a(g(), list);
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i, List<String> list) {
        return b(str, i, list, "");
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i, List<String> list, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
            this.c = false;
            this.g = list;
            this.b.a(str, i, list, str2);
            return true;
        }
        com.opos.cmn.an.f.a.b("InterstitialAdDelegator", "error request Id:" + str);
        d(10701, "show error, please reload");
        return true;
    }
}
