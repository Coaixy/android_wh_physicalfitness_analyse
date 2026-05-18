package com.opos.mobad.h;

import android.app.Activity;
import android.os.RemoteException;
import android.text.TextUtils;
import com.opos.mobad.ad.c.e;
import com.opos.mobad.ad.f;
import com.opos.mobad.cmn.func.adhandler.a;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.model.b;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.utils.AdHelper;
import com.opos.mobad.t.a;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.opos.mobad.q.c implements com.opos.mobad.ad.c.a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.b f8352a;
    private com.opos.mobad.h.a b;
    private String c;
    private String d;
    private com.opos.mobad.ad.c.e g;
    private AdHelper.AdHelperData h;
    private int i;
    private int j;
    private a.c k;
    private com.opos.mobad.cmn.func.a l;
    private com.opos.mobad.cmn.func.adhandler.a m;
    private com.opos.mobad.video.player.d n;
    private BinderC0942b o;
    private com.opos.mobad.video.player.b.c p;

    public class a extends com.opos.mobad.video.player.b.c implements com.opos.mobad.ad.b.a, f {
        private com.opos.mobad.ad.c.b b;

        public a(com.opos.mobad.ad.c.b bVar) {
            this.b = bVar;
        }

        private void e() {
            if (b.this.h == null || b.this.h.d == null || b.this.h.d.Q() != 0 || TextUtils.isEmpty(b.this.h.d.u())) {
                return;
            }
            b.this.m.a(b.this.h.c, null, b.this.o);
        }

        @Override // com.opos.mobad.cmn.func.a.a.b
        public void a(int i, String str) {
            b.this.d(i, str);
        }

        @Override // com.opos.mobad.ad.b.a
        public void c() {
            com.opos.mobad.ad.c.b bVar = this.b;
            if (bVar instanceof com.opos.mobad.ad.b.a) {
                ((com.opos.mobad.ad.b.a) bVar).c();
            }
        }

        @Override // com.opos.mobad.cmn.func.a.a.b
        public void d() {
            com.opos.mobad.h.a aVar = b.this.b;
            if (aVar != null) {
                aVar.a();
            }
            b.this.m();
        }

        @Override // com.opos.mobad.video.player.b.c, com.opos.mobad.m.d.a
        public void g_() {
            e();
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(long j) {
            b.this.p();
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(String str) {
            b.this.q();
        }

        @Override // com.opos.mobad.ad.f
        public void a(Map<String, String> map) {
            com.opos.mobad.ad.c.b bVar = this.b;
            if (bVar instanceof f) {
                ((f) bVar).a(map);
            }
        }
    }

    /* renamed from: com.opos.mobad.h.b$b, reason: collision with other inner class name */
    public class BinderC0942b extends a.AbstractBinderC0973a {
        private BinderC0942b() {
        }

        @Override // com.opos.mobad.t.a
        public void a() {
            if (b.this.c() == 5) {
                return;
            }
            com.opos.mobad.service.c.c(new Runnable() { // from class: com.opos.mobad.h.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    com.opos.mobad.h.a aVar = b.this.b;
                    if (aVar != null) {
                        aVar.a();
                    }
                    b.this.m();
                }
            });
        }

        @Override // com.opos.mobad.t.a
        public void a(com.opos.mobad.t.b bVar) {
        }

        @Override // com.opos.mobad.t.a
        public void a(Map map) throws RemoteException {
        }
    }

    public b(Activity activity, com.opos.mobad.b bVar, String str, com.opos.mobad.ad.c.e eVar, com.opos.mobad.cmn.func.a aVar, com.opos.mobad.ad.c.b bVar2, com.opos.mobad.video.player.d dVar, com.opos.mobad.cmn.func.adhandler.f fVar) {
        super(bVar2);
        this.f8352a = bVar.c();
        this.c = str;
        this.g = eVar;
        this.l = aVar;
        this.p = new a(bVar2);
        com.opos.mobad.cmn.func.adhandler.a aVar2 = new com.opos.mobad.cmn.func.adhandler.a(bVar, this.c, this.l, fVar);
        this.m = aVar2;
        if (bVar2 instanceof f) {
            aVar2.a((f) bVar2);
        }
        a.c b = g.b(activity);
        this.k = b;
        this.m.a(b);
        this.n = dVar;
        this.o = new BinderC0942b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e.b g() {
        com.opos.mobad.ad.c.e eVar = this.g;
        return eVar != null ? eVar.c : e.b.NORMAL;
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int e() {
        AdHelper.AdHelperData adHelperData;
        return (!d() || (adHelperData = this.h) == null) ? super.e() : adHelperData.c.ab();
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int f() {
        AdHelper.AdHelperData adHelperData;
        return (!d() || (adHelperData = this.h) == null) ? super.f() : adHelperData.c.ac();
    }

    private int a(AdHelper.AdHelperData adHelperData) {
        if (!com.opos.mobad.ui.c.f.a(adHelperData.d.Z())) {
            return 10000;
        }
        if (adHelperData.c.t() == 1 && TextUtils.isEmpty(com.opos.cmn.d.d.a(this.f8352a.b(), adHelperData.e.a(), adHelperData.e.b()))) {
            com.opos.cmn.an.f.a.b("InterInterstitialAd", "illegal cache url");
            return 10408;
        }
        if (!com.opos.cmn.an.h.c.a.d(this.f8352a.b())) {
            com.opos.cmn.an.f.a.b("InterInterstitialAd", "no net");
            return 10403;
        }
        if (System.currentTimeMillis() <= adHelperData.c.u()) {
            return 10000;
        }
        com.opos.cmn.an.f.a.b("InterInterstitialAd", "exp time");
        return 10404;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public synchronized void b() {
        try {
            com.opos.cmn.an.f.a.b("InterInterstitialAd", "destroyAd");
            if (g.d()) {
                a.c cVar = this.k;
                if (cVar != null) {
                    cVar.a();
                    this.k = null;
                }
                com.opos.mobad.h.a aVar = this.b;
                if (aVar != null) {
                    aVar.a();
                }
                super.b();
            }
            if (this.f8352a != null) {
                this.f8352a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void c(int i) {
        this.j = i;
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        return false;
    }

    @Override // com.opos.mobad.q.k
    public boolean b(Activity activity) {
        com.opos.cmn.an.f.a.b("InterInterstitialAd", "doShow()");
        com.opos.mobad.cmn.func.b.e.a(this.f8352a, this.c, this.d, this.h);
        if (com.opos.cmn.i.b.a(activity)) {
            d(-1, "Activity is null or activity is finishing.");
            com.opos.cmn.an.f.a.b("InterInterstitialAd", "doShow() show but activity error");
            return false;
        }
        AdHelper.AdHelperData adHelperData = this.h;
        if (adHelperData == null) {
            d(-1, com.opos.mobad.ad.a.a(-1));
            com.opos.cmn.an.f.a.b("InterInterstitialAd", "doShow() show but data null");
            return false;
        }
        if (adHelperData != null && adHelperData.f8545a.a() == 0) {
            this.f8352a.j().a(this.c, 2, this.h.c.f(), this.h.c.b(), this.h.d.X(), this.h.c.a(), this.h.c.O());
            d(-1, com.opos.mobad.ad.a.a(-1));
            com.opos.cmn.an.f.a.b("InterInterstitialAd", "doShow() show but vip");
            return false;
        }
        int a2 = a(this.h);
        if (10000 != a2) {
            com.opos.cmn.an.f.a.b("InterInterstitialAd", "illegal play video condition");
            d(a2, com.opos.mobad.ad.a.a(a2));
            return false;
        }
        com.opos.mobad.h.a a3 = c.a(activity, this.f8352a, this.c, g(), this.p, this.n, this.m, this.h, this.j);
        this.b = a3;
        return a3.a(activity, this.d);
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i) {
        return b(str, i, (List<String>) null);
    }

    @Override // com.opos.mobad.q.j
    public boolean b(final String str, int i, List<String> list) {
        com.opos.cmn.an.f.a.b("InterInterstitialAd", "doLoad");
        this.i = 0;
        this.j = 0;
        com.opos.mobad.model.b.a(this.f8352a.b().getApplicationContext()).a(this.f8352a, this.c, 2, str, i, new b.a() { // from class: com.opos.mobad.h.b.1
            @Override // com.opos.mobad.model.b.a
            public void a(final int i2, final AdHelper.AdHelperData adHelperData) {
                b.this.c(new Callable<Boolean>() { // from class: com.opos.mobad.h.b.1.1
                    @Override // java.util.concurrent.Callable
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Boolean call() throws Exception {
                        com.opos.cmn.an.f.a.b("InterInterstitialAd", " call load succ");
                        b.this.i = i2;
                        b.this.h = adHelperData;
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        b.this.d = str;
                        return Boolean.TRUE;
                    }
                });
            }

            @Override // com.opos.mobad.model.b.a
            public void a(int i2, String str2, AdData adData) {
                b.this.c(i2, str2);
                if (adData != null) {
                    b.this.i = adData.c();
                }
                try {
                    if (b.this.g() == e.b.INSTANT_EXIT) {
                        b.this.f8352a.i().b(b.this.c);
                    }
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.c("InterInterstitialAd", "reportDefaultInstantExit()", e);
                }
            }
        }, list);
        return true;
    }
}
