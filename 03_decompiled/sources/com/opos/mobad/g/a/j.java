package com.opos.mobad.g.a;

import android.content.Context;
import android.text.TextUtils;
import com.opos.mobad.ad.b;
import com.opos.mobad.c.a.d;
import com.opos.mobad.g.a.i;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j extends com.opos.mobad.q.h {

    /* renamed from: a, reason: collision with root package name */
    private String f8320a;
    private com.opos.mobad.g.a.a.p<com.opos.mobad.ad.e.a> b;
    private boolean c;
    private boolean d;
    private String g;
    private com.opos.mobad.ad.e.a h;
    private boolean i;
    private List<String> j;
    private boolean k;
    private Context l;

    public class a extends com.opos.mobad.g.a.a.b implements com.opos.mobad.ad.e.b, com.opos.mobad.ad.f {
        private final int c;
        private final com.opos.mobad.ad.e.b d;

        public a(int i, com.opos.mobad.g.a.a.p pVar, com.opos.mobad.ad.e.b bVar) {
            super(i, pVar);
            this.c = i;
            this.d = bVar;
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.g.a.a.o
        public void a(int i, int i2, String str) {
            j.this.d("onAdFailed code=" + i2 + ",msg=" + str + ",currentState=" + j.this.c() + ", realChannel =" + i);
            if (1 == j.this.c()) {
                super.a(i, i2, str);
                return;
            }
            j.this.d("current:" + this.c + ",select=" + j.this.b.i());
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.e(i2, str);
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.ad.b.a
        public void b() {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.m();
        }

        @Override // com.opos.mobad.ad.e.b
        public void c() {
            if (this.c != j.this.b.i()) {
                return;
            }
            com.opos.mobad.c.b.g().a(j.this.f8320a);
            j.this.h();
        }

        @Override // com.opos.mobad.ad.e.b
        public void d() {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.i();
        }

        @Override // com.opos.mobad.ad.e.b
        public void e() {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.j();
        }

        @Override // com.opos.mobad.ad.e.b
        public void f() {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.l();
        }

        @Override // com.opos.mobad.ad.e.b, com.opos.mobad.ad.l.b
        public void a(long j) {
            if (this.c != j.this.b.i()) {
                return;
            }
            com.opos.mobad.c.b.g().b(j.this.f8320a);
            j.this.a(j);
        }

        @Override // com.opos.mobad.ad.e.b
        public void b(long j) {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.b(j);
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(String str) {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.q();
        }

        @Override // com.opos.mobad.ad.e.b
        public void b(String str) {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.e(str);
        }

        @Override // com.opos.mobad.ad.f
        public void a(Map<String, String> map) {
            com.opos.mobad.ad.e.b bVar = this.d;
            if (bVar instanceof com.opos.mobad.ad.f) {
                ((com.opos.mobad.ad.f) bVar).a(map);
            }
        }

        @Override // com.opos.mobad.ad.j
        public void a(Object... objArr) {
            if (this.c != j.this.b.i()) {
                return;
            }
            j.this.a(objArr);
        }
    }

    public j(final Context context, final String str, com.opos.mobad.g.a.e.a aVar, final com.opos.mobad.ad.e.b bVar, final boolean z, List<d.a> list, d.a aVar2, long j, final com.opos.mobad.g.b bVar2) {
        super(bVar);
        this.i = false;
        this.k = false;
        this.l = context.getApplicationContext();
        this.f8320a = str;
        com.opos.mobad.g.a.b.b<com.opos.mobad.ad.e.a> bVar3 = new com.opos.mobad.g.a.b.b<com.opos.mobad.ad.e.a>() { // from class: com.opos.mobad.g.a.j.1
            @Override // com.opos.mobad.g.a.b.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.opos.mobad.ad.e.a b(d.a aVar3, com.opos.mobad.g.a.a.p pVar) {
                com.opos.mobad.ad.c b = bVar2.b(aVar3.m);
                if (b == null) {
                    return null;
                }
                return b.a(context, str, aVar3.n, z, j.this.new a(aVar3.m, pVar, bVar));
            }
        };
        this.h = a(context, bVar2, str);
        this.b = a(str, aVar, list, aVar2, j, bVar3, new com.opos.mobad.g.a.c.a(context));
    }

    private com.opos.mobad.ad.e.a a(Context context, com.opos.mobad.g.b bVar, String str) {
        com.opos.mobad.ad.c b;
        if (context == null || bVar == null || (b = bVar.b(1000)) == null) {
            return null;
        }
        return b.a(context, str, str, true, new com.opos.mobad.ad.e.b() { // from class: com.opos.mobad.g.a.j.3
            @Override // com.opos.mobad.ad.b.a
            public void a() {
            }

            @Override // com.opos.mobad.ad.b.a
            public void b() {
                j.this.m();
            }

            @Override // com.opos.mobad.ad.e.b
            public void c() {
                j.this.h();
            }

            @Override // com.opos.mobad.ad.e.b
            public void d() {
                j.this.i();
            }

            @Override // com.opos.mobad.ad.e.b
            public void e() {
                j.this.j();
            }

            @Override // com.opos.mobad.ad.e.b
            public void f() {
                j.this.l();
            }

            @Override // com.opos.mobad.ad.b.a
            public void a(int i, String str2) {
            }

            @Override // com.opos.mobad.ad.e.b
            public void b(long j) {
                j.this.b(j);
            }

            @Override // com.opos.mobad.ad.e.b, com.opos.mobad.ad.l.b
            public void a(long j) {
                j.this.a(j);
            }

            @Override // com.opos.mobad.ad.e.b
            public void b(String str2) {
                j.this.e(str2);
            }

            @Override // com.opos.mobad.ad.l.b
            public void a(String str2) {
                j.this.q();
            }

            @Override // com.opos.mobad.ad.j
            public void a(Object... objArr) {
                j.this.a(objArr);
            }
        });
    }

    private int r() {
        return com.opos.mobad.c.b.a().q();
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        super.b();
        this.b.b();
        com.opos.mobad.ad.e.a aVar = this.h;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int f() {
        if (com.opos.mobad.c.b.a().b(this.f8320a)) {
            return h.a(this.b.h(), this.b.j());
        }
        return 0;
    }

    @Override // com.opos.mobad.q.h, com.opos.mobad.ad.e.a
    public void g() {
        if (!this.d && (c() == 3 || c() == 4)) {
            this.d = true;
            com.opos.mobad.c.b.f().a(this.f8320a, this.g);
            return;
        }
        d("notify user rewarded but ignore " + c() + "," + this.d);
    }

    private com.opos.mobad.g.a.a.p<com.opos.mobad.ad.e.a> a(String str, com.opos.mobad.g.a.e.a aVar, List<d.a> list, d.a aVar2, long j, com.opos.mobad.g.a.b.b<com.opos.mobad.ad.e.a> bVar, com.opos.mobad.g.a.c.a aVar3) {
        return com.opos.mobad.g.a.a.k.a(str, aVar, list, aVar2, j, bVar, aVar3, new b.a() { // from class: com.opos.mobad.g.a.j.2
            @Override // com.opos.mobad.ad.b.a
            public void a() {
                j.this.d("onAdReady");
                j.this.o();
            }

            @Override // com.opos.mobad.ad.b.a
            public void b() {
                j.this.m();
            }

            @Override // com.opos.mobad.ad.b.a
            public void a(int i, String str2) {
                int a2 = com.opos.mobad.g.a.a.l.a(i);
                com.opos.cmn.an.f.a.b("RewardVideoAdDelegator", "onAdFailed code=" + i + ",msg =" + str2 + "ErrorCodeTranslate: " + a2);
                if (j.this.h != null && j.this.d(i) && j.this.h.c() == 2) {
                    j.this.c(new Callable<Boolean>() { // from class: com.opos.mobad.g.a.j.2.1
                        @Override // java.util.concurrent.Callable
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public Boolean call() throws Exception {
                            j.this.i = true;
                            return Boolean.TRUE;
                        }
                    });
                } else {
                    j.this.c(a2, str2);
                }
            }
        });
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void b(int i) {
        if (com.opos.mobad.c.b.a().b(this.f8320a) && c() == 2 && !this.c) {
            this.c = true;
            com.opos.mobad.c.b.f().a(this.f8320a, this.g, this.b.i(), f(), i);
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void c(int i) {
        com.opos.mobad.ad.e.a h;
        if ((com.opos.mobad.c.b.a().b(this.f8320a) || this.j != null) && (h = this.b.h()) != null) {
            h.c(i);
        }
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void a() {
        a(r());
    }

    @Override // com.opos.mobad.q.j
    public void b(int i, String str) {
        com.opos.mobad.b b;
        super.b(i, str);
        if ((i != 10006 && i != 10008) || this.k || (b = com.opos.mobad.d.a().b(this.l)) == null) {
            return;
        }
        b.i().a(i, this.f8320a, 5);
    }

    public void d(String str) {
        com.opos.cmn.an.f.a.b("RewardVideoAdDelegator", str);
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void a(int i, String str, int i2) {
        if (com.opos.mobad.c.b.a().b(this.f8320a) && c() == 2 && !this.c) {
            this.c = true;
            com.opos.mobad.c.b.f().a(this.f8320a, this.g, i, str, this.b.i(), f(), i2);
        }
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        return false;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public boolean d() {
        if (this.i) {
            return this.h.d();
        }
        com.opos.mobad.ad.e.a h = this.b.h();
        if (h != null) {
            return h.d();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(int i) {
        if (i == 10011) {
            return true;
        }
        if (i != -1 && i != -2 && i != -5 && i != -8 && i != -3) {
            return false;
        }
        d("need to intercept check errorCode = " + i);
        return true;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.k
    public void a(int i, List<String> list) {
        i.a a2 = i.a(list);
        if (a2.f8319a != 0) {
            com.opos.mobad.c.b.g().c(this.f8320a);
        }
        a(a2.b, i, list);
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i) {
        return b(str, i, (List<String>) null);
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i, List<String> list) {
        return b(str, i, list, "");
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i, List<String> list, String str2) {
        if (TextUtils.isEmpty(str)) {
            com.opos.cmn.an.f.a.b("RewardVideoAdDelegator", "error request Id:" + str);
            d(10701, "show error, please reload");
            return true;
        }
        this.c = false;
        this.d = false;
        this.g = str;
        this.i = false;
        this.k = true;
        this.j = list;
        com.opos.mobad.ad.e.a aVar = this.h;
        if (aVar != null) {
            aVar.a(str, i);
        }
        this.b.a(str, i, list, str2);
        return true;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.k
    public void a(List<String> list) {
        a(r(), list);
    }

    @Override // com.opos.mobad.q.h
    public boolean b(boolean z) {
        d("doShow");
        com.opos.mobad.ad.e.a h = this.i ? this.h : this.b.h();
        if (h == null) {
            d(-1, "ad is null");
            return false;
        }
        h.a(z);
        this.k = false;
        return h.c() == 3;
    }
}
