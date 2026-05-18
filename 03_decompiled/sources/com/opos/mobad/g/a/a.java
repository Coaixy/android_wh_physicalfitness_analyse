package com.opos.mobad.g.a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.opos.mobad.ad.b;
import com.opos.mobad.c.a.d;
import com.opos.mobad.g.a.i;
import com.opos.mobad.g.a.k;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.opos.mobad.q.a {
    private static Map<String, Boolean> g = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private String f8242a;
    private com.opos.mobad.g.a.a.n<com.opos.mobad.ad.a.b> b;
    private b c;
    private p d;
    private Context h;
    private String i;
    private int j;
    private boolean k;
    private List<String> l;
    private String m;

    /* renamed from: com.opos.mobad.g.a.a$a, reason: collision with other inner class name */
    public class C0936a extends com.opos.mobad.g.a.a.b implements com.opos.mobad.ad.a.c, com.opos.mobad.ad.f {
        private final int b;
        private final com.opos.mobad.ad.a.c c;

        public C0936a(int i, com.opos.mobad.g.a.a.p pVar, com.opos.mobad.ad.a.c cVar) {
            super(i, pVar);
            this.b = i;
            this.c = cVar;
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.ad.b.a
        public void a(int i, String str) {
            if (1 == a.this.c()) {
                super.a(i, str);
            } else {
                if (this.b != a.this.b.i()) {
                    return;
                }
                a.this.d(i, str);
            }
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.ad.b.a
        public void b() {
            if (this.b == a.this.j) {
                a.this.j = -1;
                a.this.m();
                a.this.r();
                return;
            }
            a.this.d("channel is diff =" + this.b + ", " + a.this.b.i());
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(long j) {
            if (this.b != a.this.b.i()) {
                return;
            }
            com.opos.mobad.c.b.g().b(a.this.f8242a);
            a.this.h();
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(String str) {
            if (this.b != a.this.b.i()) {
                return;
            }
            com.opos.mobad.c.b.g().a(a.this.f8242a);
            a.this.i();
        }

        @Override // com.opos.mobad.ad.f
        public void a(Map<String, String> map) {
            com.opos.mobad.ad.a.c cVar = this.c;
            if (cVar instanceof com.opos.mobad.ad.f) {
                ((com.opos.mobad.ad.f) cVar).a(map);
            }
        }
    }

    public a(final Activity activity, final String str, com.opos.mobad.g.a.e.a aVar, final boolean z, final com.opos.mobad.ad.a.a aVar2, final com.opos.mobad.ad.a.c cVar, List<d.a> list, d.a aVar3, long j, final com.opos.mobad.g.b bVar) {
        super(cVar);
        this.j = -1;
        this.k = false;
        this.f8242a = str;
        Context applicationContext = activity.getApplicationContext();
        this.h = applicationContext;
        this.c = new b(applicationContext, aVar2, new k.a() { // from class: com.opos.mobad.g.a.a.1
            @Override // com.opos.mobad.g.a.k.a
            public void a(int i, int i2) {
                a.this.b(i, i2);
            }
        });
        this.b = a(str, aVar, list, aVar3, j, new com.opos.mobad.g.a.b.b<com.opos.mobad.ad.a.b>() { // from class: com.opos.mobad.g.a.a.2
            @Override // com.opos.mobad.g.a.b.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.opos.mobad.ad.a.b b(d.a aVar4, com.opos.mobad.g.a.a.p pVar) {
                com.opos.mobad.ad.c b = bVar.b(aVar4.m);
                if (b != null) {
                    return b.a(activity, str, aVar4.n, z, aVar2, a.this.new C0936a(aVar4.m, pVar, cVar));
                }
                a.this.d("new banner ad but creator = null,channel is =" + aVar4.m);
                return null;
            }
        }, new com.opos.mobad.g.a.c.a(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        d("banner showView");
        com.opos.mobad.ad.a.b h = this.b.h();
        this.j = this.b.i();
        this.c.a(h.g());
    }

    private int l() {
        return com.opos.mobad.c.b.a().i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        try {
            d("setBannerCovered posId=" + this.f8242a);
            g.put(this.f8242a, Boolean.TRUE);
            r();
            b bVar = this.c;
            if (bVar != null) {
                bVar.b();
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("BannerAdDelegator", "", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        p pVar = this.d;
        if (pVar != null) {
            pVar.a();
            this.d.b();
            this.d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s() {
        boolean z = false;
        try {
            if (g.containsKey(this.f8242a)) {
                z = g.get(this.f8242a).booleanValue();
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("BannerAdDelegator", "", e);
        }
        d("isBannerCovered=" + z);
        return z;
    }

    @Override // com.opos.mobad.q.a, com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        super.b();
        r();
        this.b.b();
        this.c.b();
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void c(int i) {
        com.opos.mobad.ad.a.b h;
        if ((com.opos.mobad.c.b.a().b(this.f8242a) || this.l != null) && (h = this.b.h()) != null) {
            h.c(i);
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int f() {
        if (com.opos.mobad.c.b.a().b(this.f8242a)) {
            return h.a(this.b.h(), this.b.j());
        }
        return 0;
    }

    @Override // com.opos.mobad.ad.a.b
    public View g() {
        return this.c.a();
    }

    private com.opos.mobad.g.a.a.n<com.opos.mobad.ad.a.b> a(String str, com.opos.mobad.g.a.e.a aVar, List<d.a> list, d.a aVar2, long j, com.opos.mobad.g.a.b.b<com.opos.mobad.ad.a.b> bVar, com.opos.mobad.g.a.c.a aVar3) {
        return com.opos.mobad.g.a.a.k.a(this.h, str, aVar, list, aVar2, j, bVar, aVar3, new b.a() { // from class: com.opos.mobad.g.a.a.3
            @Override // com.opos.mobad.ad.b.a
            public void a() {
                a.this.d("onAdReady");
                a.this.o();
                a.this.j();
            }

            @Override // com.opos.mobad.ad.b.a
            public void b() {
                a.this.d("onAdClose");
                a.this.m();
            }

            @Override // com.opos.mobad.ad.b.a
            public void a(int i, String str2) {
                int a2 = com.opos.mobad.g.a.a.l.a(i);
                com.opos.cmn.an.f.a.b("BannerAdDelegator", "onAdFailed code=" + i + ",msg =" + str2 + "ErrorCodeTranslate: " + a2);
                a.this.c(a2, str2);
            }
        });
    }

    private void p() {
        if (this.l != null) {
            com.opos.cmn.an.f.a.b("BannerAdDelegator", "server bid not auto refresh");
        } else if (this.d == null) {
            p pVar = new p(new Runnable() { // from class: com.opos.mobad.g.a.a.4
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.c == null || !a.this.c.c()) {
                        a.this.d("banner is invisibile");
                    } else if (a.this.s() || com.opos.cmn.i.k.a(a.this.h, a.this.g())) {
                        a.this.q();
                        a.this.d(11004, "you shouldn't play ad on the top in the shaped screen mobile");
                        return;
                    } else if (TextUtils.isEmpty(a.this.m)) {
                        a.this.a();
                    } else {
                        a aVar = a.this;
                        aVar.a(aVar.m);
                    }
                    if (a.this.d != null) {
                        a.this.d.a(com.opos.mobad.service.d.b().a(a.this.f8242a));
                    }
                }
            });
            this.d = pVar;
            pVar.a(com.opos.mobad.service.d.b().a(this.f8242a));
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void b(int i) {
        if (com.opos.mobad.c.b.a().b(this.f8242a) && c() == 2 && !this.k) {
            this.k = true;
            com.opos.mobad.c.b.f().a(this.f8242a, this.i, this.b.i(), f(), i);
        }
    }

    public void d(String str) {
        com.opos.cmn.an.f.a.b("BannerAdDelegator", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2) {
        com.opos.mobad.g.a.a.n<com.opos.mobad.ad.a.b> nVar = this.b;
        if (nVar != null) {
            nVar.a(i, i2);
        }
        d("notify banner size change w = " + i + ",h =" + i2);
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void a() {
        a(l());
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public boolean d() {
        com.opos.mobad.ad.a.b h = this.b.h();
        if (h != null) {
            return h.d();
        }
        return false;
    }

    @Override // com.opos.mobad.ad.a.b
    public void a(int i, int i2) {
        b(i, i2);
        d("setBannerWidthAndHeight width = " + i + ", height = " + i2);
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        return false;
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void a(int i, String str, int i2) {
        if (com.opos.mobad.c.b.a().b(this.f8242a) && c() == 2 && !this.k) {
            this.k = true;
            com.opos.mobad.c.b.f().a(this.f8242a, this.i, i, str, this.b.i(), f(), i2);
        }
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.k
    public void a(int i, List<String> list) {
        i.a a2 = i.a(list);
        if (a2.f8319a != 0) {
            com.opos.mobad.c.b.g().c(this.f8242a);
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
        int i2;
        String str3;
        d("doload");
        if (TextUtils.isEmpty(str)) {
            d("error request Id");
            i2 = 10701;
            str3 = "show error, please reload";
        } else {
            this.k = false;
            this.i = str;
            if (!s() && !com.opos.cmn.i.k.a(this.h, g())) {
                this.l = list;
                this.m = str2;
                this.b.a(str, i, list, str2);
                if (this.l != null) {
                    p pVar = this.d;
                    if (pVar != null) {
                        pVar.a();
                    }
                } else {
                    p();
                }
                return true;
            }
            q();
            i2 = 11004;
            str3 = "you shouldn't play ad on the top in the shaped screen mobile";
        }
        d(i2, str3);
        return true;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.k
    public void a(List<String> list) {
        a(l(), list);
    }
}
