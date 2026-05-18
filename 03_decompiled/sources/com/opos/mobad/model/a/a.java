package com.opos.mobad.model.a;

import com.opos.mobad.b.a.aa;
import com.opos.mobad.b.a.ab;
import com.opos.mobad.b.a.b;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.CustomInfoData;
import com.opos.mobad.model.data.InteractiveData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import com.opos.mobad.model.e.g;
import com.opos.mobad.model.e.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends com.opos.mobad.model.e.a {

    /* renamed from: a, reason: collision with root package name */
    protected g f8476a;
    protected final boolean b;
    protected com.opos.mobad.model.c.c c;
    private com.opos.mobad.b d;
    private String e;
    private com.opos.mobad.model.e.i f;
    private com.opos.mobad.model.c.d g;
    private AdData h;
    private Set<String> i;
    private Set<com.opos.mobad.model.c.e> j;
    private Set<com.opos.mobad.model.c.e> k;

    public a(com.opos.mobad.b bVar, String str, com.opos.mobad.model.c.c cVar, boolean z, g gVar, g.a aVar) {
        super(aVar);
        this.i = new HashSet();
        this.d = bVar;
        this.e = str;
        this.c = cVar;
        this.b = z;
        this.f8476a = gVar;
        this.f = new com.opos.mobad.model.e.e(bVar.b());
    }

    public abstract void a(com.opos.mobad.model.c.c cVar);

    public abstract void b(ab abVar);

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (!a(this.f8476a)) {
            this.f8476a.b(this.d);
        }
        d(this.h);
    }

    @Override // com.opos.mobad.model.e.a
    public void b() {
        if (j() != 3) {
            return;
        }
        this.f8476a.a(this.d);
    }

    public void c() {
        AdData adData;
        if (j() != 6 || (adData = this.h) == null) {
            return;
        }
        a(adData.f());
    }

    public boolean d() {
        StringBuilder sb = new StringBuilder();
        sb.append("resource size:");
        Set<com.opos.mobad.model.c.e> set = this.j;
        sb.append(set == null ? 0 : set.size());
        com.opos.cmn.an.f.a.b("ALoader", sb.toString());
        Set<com.opos.mobad.model.c.e> set2 = this.j;
        return set2 == null || set2.size() <= 0;
    }

    @Override // com.opos.mobad.model.e.a
    public void e() {
        a(this.c);
    }

    private AdData a(com.opos.mobad.model.c.c cVar, com.opos.mobad.model.c.d dVar, boolean z, i iVar, Set<com.opos.mobad.model.c.e> set, Set<com.opos.mobad.model.c.e> set2) {
        List<ab> list;
        ab abVar;
        int i;
        int i2;
        int i3;
        CustomInfoData customInfoData;
        a aVar = this;
        boolean z2 = z;
        try {
            if (dVar == null) {
                return new AdData(10001, "net response is null.");
            }
            if (dVar.f() != 0) {
                return new AdData(dVar.f(), dVar.g(), dVar.l(), dVar.m());
            }
            List<com.opos.mobad.b.a.b> h = dVar.h();
            if (h != null && h.size() > 0) {
                if (dVar.i() <= System.currentTimeMillis()) {
                    return new AdData(10003, com.opos.mobad.ad.a.a(10003), dVar.l(), dVar.m());
                }
                ArrayList arrayList = new ArrayList();
                int max = Math.max(1, dVar.e());
                CustomInfoData customInfoData2 = new CustomInfoData(dVar.r());
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (i6 < h.size() && i5 < max) {
                    com.opos.mobad.b.a.b bVar = h.get(i6);
                    if (bVar != null && (list = bVar.D) != null && list.size() > 0 && (abVar = list.get(i4)) != null) {
                        i = i5;
                        if (a(cVar.e(), bVar, abVar, false, iVar)) {
                            aVar.i.add(abVar.aV);
                            iVar.a(abVar, bVar.G);
                            iVar.a(abVar, bVar.aj);
                            iVar.a(abVar, bVar.ai);
                            MaterialFileData a2 = b.a(aVar.d, bVar, set, z2, iVar);
                            MaterialFileData a3 = b.a(aVar.d, bVar.aj, set, z2, iVar);
                            MaterialFileData a4 = b.a(aVar.d, bVar.ai, set, z2, iVar);
                            i2 = i6;
                            i3 = 0;
                            customInfoData = customInfoData2;
                            AdItemData adItemData = new AdItemData(bVar, b.a(aVar.d, abVar, set, set2, z, iVar), a2, dVar.k(), dVar.i(), dVar.j(), cVar.a(), customInfoData, cVar.e(), cVar.i(), dVar.s(), dVar.t(), "");
                            adItemData.b(a3);
                            adItemData.c(a4);
                            if (dVar.a()) {
                                adItemData.M();
                            }
                            arrayList.add(adItemData);
                            i++;
                        } else {
                            i2 = i6;
                            customInfoData = customInfoData2;
                            i3 = 0;
                        }
                        i6 = i2 + 1;
                        aVar = this;
                        z2 = z;
                        i4 = i3;
                        i5 = i;
                        customInfoData2 = customInfoData;
                    }
                    i = i5;
                    i2 = i6;
                    i3 = i4;
                    customInfoData = customInfoData2;
                    i6 = i2 + 1;
                    aVar = this;
                    z2 = z;
                    i4 = i3;
                    i5 = i;
                    customInfoData2 = customInfoData;
                }
                if (arrayList.size() <= 0) {
                    return new AdData(10004, "adItemList is null.", dVar.l(), dVar.m());
                }
                AdData adData = new AdData(dVar.f(), dVar.g(), dVar.l(), dVar.m());
                adData.a(dVar.i());
                adData.a(dVar.o());
                adData.d(dVar.n());
                adData.a(arrayList);
                adData.b(10000);
                adData.a("ok.");
                return adData;
            }
            return new AdData(10002, "response ad list is null.", dVar.l(), dVar.m());
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("ALoader", "", (Throwable) e);
            return new AdData(-1, "unknown error.");
        }
    }

    private static boolean c(ab abVar) {
        ab.i iVar = abVar.S;
        ab.i iVar2 = ab.i.DOWNLOAD;
        return iVar == iVar2 || abVar.av == iVar2 || abVar.aw == iVar2 || abVar.aJ == iVar2 || abVar.aK == iVar2;
    }

    @Override // com.opos.mobad.model.e.a
    public void a() {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.model.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.j == null || a.this.j.size() <= 0) {
                    com.opos.cmn.an.f.a.b("ALoader", "resource available");
                    a.this.f8476a.d();
                    a.this.f();
                    return;
                }
                boolean a2 = (a.this.j == null || a.this.j.size() <= 0) ? true : a.this.f.a(a.this.j, a.this.f8476a, new CustomInfoData(a.this.g.r()));
                a.this.f8476a.d();
                if (a2) {
                    a.this.f();
                    return;
                }
                AdData adData = new AdData(10011, "download material failed", a.this.h.g(), a.this.h.c());
                a aVar = a.this;
                aVar.f8476a.a(aVar.d, adData.d());
                a.this.c(adData);
            }
        });
    }

    public final void a(final com.opos.mobad.model.c.d dVar) {
        this.f8476a.b();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final AdData a2 = a(this.c, dVar, !this.b, this.f8476a, hashSet, hashSet2);
        this.f8476a.c();
        com.opos.cmn.an.f.a.b("ALoader", "load data:" + a2);
        if (a2 == null || a2.d() != 10000) {
            this.f8476a.a(this.d, a2 != null ? a2.d() : -1);
            b(a2);
        } else {
            a(new Callable<Boolean>() { // from class: com.opos.mobad.model.a.a.1
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Boolean call() throws Exception {
                    a.this.j = hashSet;
                    a.this.k = hashSet2;
                    a.this.h = a2;
                    a.this.g = dVar;
                    return Boolean.TRUE;
                }
            }, a2);
            if (j() == 8) {
                this.f8476a.a(this.d);
            }
        }
    }

    private void a(MaterialData materialData) {
        List<String> list;
        InteractiveData ad = materialData.ad();
        if (ad == null || (list = ad.e) == null || list.isEmpty()) {
            return;
        }
        o.a(this.d.b(), list);
    }

    private void a(List<AdItemData> list) {
        MaterialData materialData;
        com.opos.cmn.an.f.a.b("ALoader", "prepare web" + list);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<AdItemData> it = list.iterator();
        while (it.hasNext()) {
            List<MaterialData> i = it.next().i();
            if (i != null && i.size() > 0 && (materialData = i.get(0)) != null) {
                o.a(this.d.b(), materialData.i, materialData.h);
                a(materialData);
            }
        }
    }

    public void a(final boolean z) {
        final List<com.opos.mobad.b.a.b> h;
        com.opos.cmn.an.f.a.b("ALoader", this + ",cache:" + z);
        com.opos.mobad.model.c.d dVar = this.g;
        if (dVar != null && (h = dVar.h()) != null && h.size() > 0 && this.g.b() > 0) {
            com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.model.a.a.4
                @Override // java.lang.Runnable
                public void run() {
                    ab abVar;
                    com.opos.cmn.an.f.a.b("ALoader", "cache list");
                    ArrayList arrayList = new ArrayList();
                    for (com.opos.mobad.b.a.b bVar : h) {
                        List<ab> list = bVar.D;
                        if (list != null && list.size() > 0 && (abVar = bVar.D.get(0)) != null && (!z || !a.this.i.contains(abVar.aV))) {
                            a aVar = a.this;
                            if (aVar.a(aVar.c.e(), bVar, abVar, true, null)) {
                                arrayList.add(bVar);
                                if (arrayList.size() >= a.this.g.b()) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    a.this.d.k().a(a.this.d, a.this.e, a.this.g, arrayList, a.this.c.e(), a.this.b);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i, com.opos.mobad.b.a.b bVar, ab abVar, boolean z, i iVar) {
        if (!b.a(this.d.b(), abVar, iVar)) {
            return false;
        }
        if (!a(abVar)) {
            if (iVar != null) {
                iVar.b(abVar);
            }
            return false;
        }
        if (b.b(abVar) && !com.opos.mobad.cmn.func.b.i.a(this.d.b())) {
            if (iVar != null) {
                iVar.c(abVar);
            }
            return false;
        }
        if (!b.a(abVar)) {
            List<aa> list = abVar.W;
            if (list != null && list.size() > 0) {
                return true;
            }
            List<aa> list2 = abVar.T;
            if (list2 != null && list2.size() > 0) {
                return true;
            }
            List<aa> list3 = abVar.bb;
            if (list3 != null && list3.size() > 0) {
                return true;
            }
            if (iVar != null) {
                iVar.b(abVar);
            }
            return false;
        }
        List<aa> list4 = abVar.ar;
        if (list4 == null || list4.size() <= 0) {
            if (iVar != null) {
                iVar.d(abVar);
            }
            return false;
        }
        if ((i == 3 || i == 6) && bVar.P != null && b.d.PLAY_CACHE.getValue() != bVar.P.getValue()) {
            if (iVar != null) {
                iVar.f(abVar);
            }
            return false;
        }
        if (b.a(this.d, bVar, list4)) {
            return true;
        }
        if (iVar != null) {
            iVar.e(abVar);
        }
        if (!z) {
            b(abVar);
        }
        return z;
    }

    public static boolean a(ab abVar) {
        String str;
        ab.d dVar;
        ab.d dVar2;
        if (!c(abVar) || (dVar = abVar.ay) != (dVar2 = ab.d.DOWNLOADER)) {
            str = "is not downloader mat";
        } else {
            if (dVar != dVar2) {
                com.opos.cmn.an.f.a.b("ALoader", "is invalid downloader mat");
                return false;
            }
            str = "is downloader mat";
        }
        com.opos.cmn.an.f.a.b("ALoader", str);
        return true;
    }

    private boolean a(final g gVar) {
        Set<com.opos.mobad.model.c.e> set = this.k;
        if (set == null || set.size() <= 0) {
            return false;
        }
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.model.a.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.f.a(a.this.k, null);
                g gVar2 = gVar;
                if (gVar2 != null) {
                    gVar2.e();
                    gVar.b(a.this.d);
                }
            }
        });
        return true;
    }
}
