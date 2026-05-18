package com.opos.mobad.g;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import com.opos.mobad.ad.a.a;
import com.opos.mobad.ad.c;
import com.opos.mobad.ad.c.e;
import com.opos.mobad.ad.d.j;
import com.opos.mobad.ad.d.m;
import com.opos.mobad.ad.d.n;
import com.opos.mobad.ad.d.o;
import com.opos.mobad.ad.d.s;
import com.opos.mobad.c.a.d;
import com.opos.mobad.g.a.l;
import com.opos.mobad.g.b.g;
import com.opos.mobad.g.b.i;
import com.opos.mobad.model.b;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.utils.AdHelper;
import com.opos.mobad.p;
import com.opos.mobad.q;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private c.a f8238a = new c.a(true, "");
    private AtomicBoolean c = new AtomicBoolean(false);
    private boolean d = false;
    private b b = new b();
    private com.opos.mobad.ad.privacy.a e = a();

    private com.opos.mobad.ad.b b(com.opos.mobad.g.b.a aVar) {
        com.opos.cmn.an.f.a.a("AdBaseFactory", "create default posId:" + aVar.f8339a);
        ArrayList arrayList = new ArrayList();
        d.a a2 = a(aVar.f8339a);
        return a(aVar, a2, new d(new com.opos.mobad.g.a.e.b(aVar.b), arrayList, a2, 0L, this.b));
    }

    private boolean e() {
        if (this.f8238a.f7972a || !com.opos.cmn.a.a.a()) {
            return com.opos.mobad.c.b.a().b();
        }
        com.opos.cmn.an.f.a.b("AdBaseFactory", "check result fail:" + this.f8238a.b);
        return false;
    }

    public com.opos.mobad.ad.a.b a(Activity activity, String str, com.opos.mobad.ad.a.c cVar) {
        return (com.opos.mobad.ad.a.b) a(new com.opos.mobad.g.b.b(activity, str, com.opos.mobad.c.b.a().i(), true, cVar));
    }

    public boolean c() {
        return this.b.a();
    }

    public void d() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.b();
        }
    }

    public com.opos.mobad.ad.b a(com.opos.mobad.g.b.a aVar) {
        List<d.a> list;
        com.opos.mobad.g.b.a aVar2;
        d.b a2 = e() ? com.opos.mobad.c.b.a().a(aVar.f8339a, true) : null;
        if (a2 == null || (list = a2.f8035a) == null || list.size() <= 0) {
            return b(aVar);
        }
        if (aVar instanceof com.opos.mobad.g.b.b) {
            com.opos.mobad.g.b.b bVar = (com.opos.mobad.g.b.b) aVar;
            aVar2 = new com.opos.mobad.g.b.b((Activity) bVar.d, aVar.f8339a, aVar.b, false, (com.opos.mobad.ad.a.c) bVar.e);
        } else {
            aVar2 = aVar;
        }
        if (a2.e == 1) {
            return a(aVar2, a2.f8035a, a2.b, a2.c, a2.d);
        }
        List<d.a> list2 = a2.f8035a;
        return a(aVar2, list2, a(list2, aVar.f8339a, a2.c), a2.d, a2.e);
    }

    public c.a b() {
        return this.f8238a;
    }

    private com.opos.mobad.ad.b a(com.opos.mobad.g.b.a aVar, d.a aVar2, com.opos.mobad.ad.c cVar) {
        if (aVar instanceof com.opos.mobad.g.b.b) {
            com.opos.mobad.g.b.b bVar = (com.opos.mobad.g.b.b) aVar;
            Point d = com.opos.mobad.c.b.a().d(bVar.f8339a);
            a.C0911a c0911a = new a.C0911a();
            if (d != null) {
                c0911a.a(d.x);
                c0911a.b(d.y);
            }
            return cVar.a((Activity) bVar.d, bVar.f8339a, aVar2.n, bVar.c, c0911a.a(), (com.opos.mobad.ad.a.c) bVar.e);
        }
        if (aVar instanceof com.opos.mobad.g.b.d) {
            com.opos.mobad.g.b.d dVar = (com.opos.mobad.g.b.d) aVar;
            return cVar.a((Activity) dVar.d, dVar.f8339a, aVar2.n, com.opos.mobad.c.b.a().a(dVar.f8339a) == com.opos.mobad.c.a.d.b, (com.opos.mobad.ad.c.d) dVar.e);
        }
        if (aVar instanceof com.opos.mobad.g.b.c) {
            com.opos.mobad.g.b.c cVar2 = (com.opos.mobad.g.b.c) aVar;
            return cVar.a((Activity) cVar2.d, cVar2.f8339a, aVar2.n, a(cVar2), (com.opos.mobad.ad.c.b) cVar2.e);
        }
        if (aVar instanceof com.opos.mobad.g.b.e) {
            com.opos.mobad.g.b.e eVar = (com.opos.mobad.g.b.e) aVar;
            return cVar.a(eVar.c, eVar.f8339a, aVar2.n, aVar2.q, aVar2.p, (j) eVar.d, this.e);
        }
        if (aVar instanceof g) {
            g gVar = (g) aVar;
            return cVar.a(gVar.c, gVar.e, gVar.f8339a, aVar2.n, (o) gVar.d);
        }
        if (aVar instanceof i) {
            i iVar = (i) aVar;
            return cVar.a(iVar.d, iVar.f8339a, aVar2.n, com.opos.mobad.c.b.a().a(iVar.f8339a) == com.opos.mobad.c.a.d.b, (com.opos.mobad.ad.e.b) iVar.e);
        }
        if (aVar instanceof com.opos.mobad.g.b.j) {
            com.opos.mobad.g.b.j jVar = (com.opos.mobad.g.b.j) aVar;
            f fVar = new f();
            com.opos.mobad.ad.f.b a2 = cVar.a((Activity) jVar.d, jVar.f8339a, aVar2.n, jVar.c, (com.opos.mobad.ad.f.c) jVar.e);
            fVar.a(a2);
            return a2;
        }
        com.opos.cmn.an.f.a.b("AdBaseFactory", "fail create:" + aVar);
        return null;
    }

    public com.opos.mobad.ad.f.b b(Activity activity, String str, com.opos.mobad.ad.f.c cVar, com.opos.mobad.ad.f.f fVar) {
        a(activity);
        return new l(activity, str, fVar, cVar, this.b);
    }

    private com.opos.mobad.ad.b a(com.opos.mobad.g.b.a aVar, List<d.a> list, d.a aVar2, long j, int i) {
        com.opos.cmn.an.f.a.a("AdBaseFactory", "create ssp posId:" + aVar.f8339a + "," + list + ",reserve =" + aVar2 + "," + i);
        return a(aVar, a(aVar.f8339a, list.get(0)), new d(new com.opos.mobad.g.a.e.c(i, aVar.b), list, aVar2, j, this.b));
    }

    private d.a b(String str, d.a aVar) {
        return new d.a(d.a.f8034a, str, 100, 30000L, aVar.p, aVar.q);
    }

    private com.opos.mobad.ad.b a(com.opos.mobad.g.b.a aVar, List<d.a> list, d.a aVar2, long j, long j2) {
        d.a a2 = a(aVar.f8339a, list, aVar2, j);
        com.opos.cmn.an.f.a.a("AdBaseFactory", "create delegator posId:" + aVar.f8339a + "," + list + "," + a2);
        return a(aVar, b(aVar.f8339a, list.get(0)), new d(new com.opos.mobad.g.a.e.b(aVar.b), list, a2, j2, this.b));
    }

    public com.opos.mobad.ad.c.a a(Activity activity, String str, com.opos.mobad.ad.c.e eVar, com.opos.mobad.ad.c.b bVar) {
        e.b bVar2 = e.b.NORMAL;
        if (eVar != null) {
            bVar2 = eVar.c;
        }
        return (com.opos.mobad.ad.c.a) a((com.opos.mobad.g.b.a) new com.opos.mobad.g.b.c(activity, str, com.opos.mobad.c.b.a().n(), bVar2, bVar));
    }

    public com.opos.mobad.ad.c.c a(Activity activity, String str, com.opos.mobad.ad.c.d dVar) {
        return (com.opos.mobad.ad.c.c) a(new com.opos.mobad.g.b.d(activity, str, com.opos.mobad.c.b.a().p(), dVar));
    }

    private com.opos.mobad.ad.c.e a(com.opos.mobad.g.b.c cVar) {
        return new e.a().a(com.opos.mobad.c.b.a().a(cVar.f8339a) == com.opos.mobad.c.a.d.b).b(com.opos.mobad.c.b.a().e(cVar.f8339a)).a(cVar.c).a();
    }

    public com.opos.mobad.ad.d.c a(Context context, String str, int i, m mVar) {
        com.opos.mobad.ad.c b;
        b bVar = this.b;
        if (bVar == null || (b = bVar.b(d.a.f8034a)) == null || (b instanceof p)) {
            return null;
        }
        if (b instanceof com.opos.mobad.o) {
            return ((com.opos.mobad.o) b).a(context, str, str, i, mVar);
        }
        if (b instanceof com.opos.mobad.g.a.d.b) {
            return ((com.opos.mobad.g.a.d.b) b).a(context, str, str, i, mVar);
        }
        return null;
    }

    public com.opos.mobad.ad.d.c a(Context context, String str, com.opos.mobad.ad.d.f fVar) {
        com.opos.mobad.ad.c b;
        b bVar = this.b;
        if (bVar == null || (b = bVar.b(d.a.f8034a)) == null) {
            return null;
        }
        return b.a(context, str, str, fVar);
    }

    public com.opos.mobad.ad.d.g a(Context context, String str, j jVar) {
        return (com.opos.mobad.ad.d.g) a(new com.opos.mobad.g.b.e(context, str, com.opos.mobad.c.b.a().s(), jVar));
    }

    public n a(Context context, String str, s sVar, o oVar) {
        return (n) a(new g(context, str, com.opos.mobad.c.b.a().u(), sVar, oVar));
    }

    public com.opos.mobad.ad.e.a a(Context context, String str, com.opos.mobad.ad.e.b bVar) {
        return (com.opos.mobad.ad.e.a) a(new i(context, str, com.opos.mobad.c.b.a().q(), bVar));
    }

    public com.opos.mobad.ad.f.a a(Context context, String str, com.opos.mobad.ad.f.c cVar, com.opos.mobad.ad.f.f fVar) {
        a(context);
        return new com.opos.mobad.g.a.c(context, str, fVar, cVar, this.b);
    }

    public com.opos.mobad.ad.f.b a(Activity activity, String str, com.opos.mobad.ad.f.c cVar, com.opos.mobad.ad.f.f fVar) {
        a(activity);
        return new l(activity, str, fVar, cVar, this.b);
    }

    public static com.opos.mobad.ad.privacy.a a() {
        return new com.opos.mobad.cmn.a.c(new q());
    }

    private d.a a(String str) {
        return new d.a(d.a.f8034a, str, 100, 30000L, 0, 0);
    }

    private d.a a(String str, d.a aVar) {
        return new d.a(d.a.f8034a, str, 100, 30000L, aVar.p, aVar.q);
    }

    private d.a a(String str, List<d.a> list, d.a aVar, long j) {
        boolean z = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        for (d.a aVar2 : list) {
            i2 = aVar2.p;
            i3 = aVar2.q;
            int i4 = aVar2.r;
            i += i4;
            z = z || d.a.f8034a == aVar2.m;
            z2 = z2 || (aVar != null && aVar.m == aVar2.m && i4 > 0);
        }
        if (!z && i < 100) {
            list.add(new d.a(d.a.f8034a, str, 100 - i, j, i2, i3));
            z = true;
        }
        if (!z2 && aVar != null) {
            return aVar;
        }
        if (z) {
            return null;
        }
        return new d.a(d.a.f8034a, str, 100, j, i2, i3);
    }

    private d.a a(List<d.a> list, String str, long j) {
        List<d.a> arrayList = list == null ? new ArrayList<>() : list;
        d.a aVar = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (d.a aVar2 : arrayList) {
            if (d.a.f8034a == aVar2.m) {
                aVar = aVar2;
            }
            i2 = aVar2.p;
            i3 = aVar2.q;
            i += aVar2.r;
        }
        if (aVar != null) {
            return aVar;
        }
        d.a aVar3 = new d.a(d.a.f8034a, str, Math.max(0, 100 - i), j, i2, i3);
        arrayList.add(aVar3);
        return aVar3;
    }

    public String a(String str, int i) {
        b bVar = this.b;
        if (bVar == null) {
            com.opos.cmn.an.f.a.d("AdBaseFactory", "not init error");
            return null;
        }
        com.opos.mobad.ad.c b = bVar.b(d.a.f8034a);
        if (b != null) {
            return b.a(str, i);
        }
        com.opos.cmn.an.f.a.a("", "get token but null adCreator");
        return null;
    }

    public void a(Context context) {
        this.b.a(context.getApplicationContext(), com.opos.mobad.c.b.a(), this.d);
    }

    public void a(Context context, Integer num, com.opos.mobad.ad.c cVar) {
        com.opos.cmn.an.f.a.b("AdBaseFactory", "checkAndAddCreator:" + num + ", creator:" + cVar.getClass().getName());
        c.a a2 = this.b.a(context, num, cVar);
        if (a2.f7972a) {
            return;
        }
        this.f8238a = a2;
    }

    public void a(final Context context, final boolean z) {
        this.d = z;
        com.opos.mobad.c.b.a().a(new d.InterfaceC0917d() { // from class: com.opos.mobad.g.a.1
            @Override // com.opos.mobad.c.a.d.InterfaceC0917d
            public void a(boolean z2) {
                a.this.b.a(context, com.opos.mobad.c.b.a(), z);
                final com.opos.mobad.c.a.a m = com.opos.mobad.c.b.a().m();
                if (!m.a() || z2) {
                    return;
                }
                com.opos.cmn.an.f.a.a("AdBaseFactory", "refresh bottom ad start");
                final com.opos.mobad.b b = com.opos.mobad.d.a().b(context);
                final String b2 = m.b();
                if (TextUtils.isEmpty(b2)) {
                    com.opos.cmn.an.f.a.a("AdBaseFactory", "BottomReqAdPosId is empty.");
                } else {
                    com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.g.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.opos.mobad.s.c.b(context, "fallbackAdPosId", b2);
                            com.opos.mobad.model.b.a(context).a(b, b2, new b.a() { // from class: com.opos.mobad.g.a.1.1.1
                                @Override // com.opos.mobad.model.b.a
                                public void a(int i, AdHelper.AdHelperData adHelperData) {
                                    com.opos.cmn.an.f.a.a("AdBaseFactory", "refresh bottom ad success");
                                }

                                @Override // com.opos.mobad.model.b.a
                                public void a(int i, String str, AdData adData) {
                                    com.opos.cmn.an.f.a.a("AdBaseFactory", "refresh bottom ad failed, code = " + i, "msg = " + str);
                                }
                            }, m.a());
                        }
                    });
                }
            }
        });
        this.b.a(context, com.opos.mobad.c.b.a(), z);
    }
}
