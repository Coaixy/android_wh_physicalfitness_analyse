package com.opos.mobad.p;

import android.app.Activity;
import android.view.View;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.model.b;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.utils.AdHelper;
import com.opos.mobad.p.f;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.opos.mobad.q.b implements com.opos.mobad.ad.f.a {

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.mobad.b f8574a;
    private final b b;
    private final String c;
    private String d;
    private final com.opos.mobad.ad.f.f g;
    private int h;
    private AdHelper.AdHelperData i;

    /* renamed from: com.opos.mobad.p.a$2, reason: invalid class name */
    public class AnonymousClass2 implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8576a;

        public AnonymousClass2(String str) {
            this.f8576a = str;
        }

        @Override // com.opos.mobad.model.b.a
        public void a(final int i, final AdHelper.AdHelperData adHelperData) {
            if (adHelperData == null || adHelperData.f8545a.a() != 0) {
                a.this.c(new Callable<Boolean>() { // from class: com.opos.mobad.p.a.2.1
                    @Override // java.util.concurrent.Callable
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Boolean call() throws Exception {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        a.this.d = anonymousClass2.f8576a;
                        a.this.h = i;
                        AdHelper.AdHelperData adHelperData2 = adHelperData;
                        if (adHelperData2 != null) {
                            a.this.i = adHelperData2;
                            com.opos.cmn.an.f.a.b("InterHotSplashStateAd", "fetchAd success");
                            final f.a a2 = f.a(a.this.g, adHelperData);
                            if (a2 != null) {
                                a.this.a(new Runnable() { // from class: com.opos.mobad.p.a.2.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                        a.this.a(a2, anonymousClass22.f8576a);
                                    }
                                });
                            } else {
                                com.opos.cmn.an.f.a.c("InterHotSplashStateAd", "splashVo data is null!");
                            }
                        }
                        return Boolean.TRUE;
                    }
                });
                return;
            }
            a.this.f8574a.j().a(a.this.c, 6, adHelperData.c.f(), adHelperData.c.b(), adHelperData.d.X(), adHelperData.c.a(), adHelperData.c.O());
            a.this.h = adHelperData.f8545a.c();
            a.this.d(-1, com.opos.mobad.ad.a.a(-1));
        }

        @Override // com.opos.mobad.model.b.a
        public void a(int i, String str, AdData adData) {
            com.opos.cmn.an.f.a.b("InterHotSplashStateAd", "fetchAd failed,[code, msg] = " + i + "," + str);
            if (adData != null) {
                a.this.h = adData.c();
            }
            a.this.c(i, str);
        }
    }

    public a(com.opos.mobad.b bVar, String str, com.opos.mobad.cmn.func.a aVar, com.opos.mobad.ad.f.c cVar, com.opos.mobad.ad.f.f fVar, com.opos.mobad.cmn.a.b bVar2, com.opos.mobad.cmn.func.adhandler.f fVar2) {
        super(cVar);
        com.opos.mobad.b c = bVar.c();
        this.f8574a = c;
        this.c = str;
        this.g = fVar;
        com.opos.mobad.cmn.func.adhandler.a aVar2 = new com.opos.mobad.cmn.func.adhandler.a(c, str, aVar, fVar2);
        if (cVar instanceof com.opos.mobad.ad.f) {
            aVar2.a((com.opos.mobad.ad.f) cVar);
        }
        this.b = new b(c, str, aVar2, new d() { // from class: com.opos.mobad.p.a.1
            @Override // com.opos.mobad.cmn.func.a.a.b
            public void a(int i, String str2) {
                a.this.d(i, str2);
            }

            @Override // com.opos.mobad.cmn.func.a.a.b
            public void d() {
                a.this.m();
            }

            @Override // com.opos.mobad.ad.l.b
            public void a(long j) {
                a.this.l();
            }

            @Override // com.opos.mobad.ad.l.b
            public void a(String str2) {
                a.this.e(str2);
            }
        }, bVar2);
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int e() {
        AdHelper.AdHelperData adHelperData;
        return (!d() || (adHelperData = this.i) == null) ? super.e() : adHelperData.c.ab();
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int f() {
        AdHelper.AdHelperData adHelperData;
        return (!d() || (adHelperData = this.i) == null) ? super.f() : adHelperData.c.ac();
    }

    @Override // com.opos.mobad.ad.f.b
    public View g() {
        b bVar;
        if (!g.d() || 5 == c() || (bVar = this.b) == null) {
            return null;
        }
        return bVar.a();
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        com.opos.cmn.an.f.a.b("InterHotSplashStateAd", "destroyAd");
        super.b();
        b bVar = this.b;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void c(int i) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.b(i);
        }
    }

    private static com.opos.mobad.template.d a(f.a aVar) {
        final com.opos.mobad.ad.f.d b = aVar.b();
        if (b != null) {
            return new com.opos.mobad.template.d() { // from class: com.opos.mobad.p.a.3
                @Override // com.opos.mobad.template.d
                public View a() {
                    return com.opos.mobad.ad.f.d.this.a();
                }
            };
        }
        return null;
    }

    @Override // com.opos.mobad.ad.f.a
    public void a(Activity activity) {
        this.b.a(activity);
        com.opos.mobad.cmn.func.b.e.a(this.f8574a, this.c, this.d, this.i);
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        return false;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b(String str) {
        super.a(str, 3000);
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i) {
        return b(str, i, (List<String>) null);
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i, List<String> list) {
        this.h = 0;
        com.opos.mobad.model.b.a(this.f8574a.b().getApplicationContext()).a(this.f8574a, this.c, 6, str, i, new AnonymousClass2(str), list);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(f.a aVar, String str) {
        if (this.b != null) {
            this.b.a(aVar, com.opos.mobad.ui.c.b.a().a(this.f8574a.b(), aVar.b, null), e.a(aVar, this.f8574a.b(), aVar.f8590a), a(aVar), str);
        }
    }
}
