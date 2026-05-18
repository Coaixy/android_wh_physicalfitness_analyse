package com.opos.mobad.g.a;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.opos.mobad.ad.b;
import com.opos.mobad.ad.f.f;
import com.opos.mobad.c.a.d;
import com.opos.mobad.g.a.a.c;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l extends com.opos.mobad.q.i {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.ad.f.f f8326a;
    private String b;
    private RelativeLayout c;
    private ViewGroup d;
    private Context g;
    private com.opos.mobad.g.a.a.p<com.opos.mobad.ad.f.b> h;
    private RelativeLayout i;
    private com.opos.mobad.g.b j;

    public class a extends com.opos.mobad.g.a.a.b implements com.opos.mobad.ad.f.c {
        private final int b;

        public a(int i, com.opos.mobad.g.a.a.p pVar) {
            super(i, pVar);
            this.b = i;
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.ad.b.a
        public void a(int i, String str) {
            l.this.d("ad failed:" + i + ",msg:" + str + ", state=" + l.this.c());
            if (1 == l.this.c()) {
                super.a(i, str);
                return;
            }
            if (2 == l.this.c() && this.b == l.this.h.i()) {
                l.this.d(i, str);
                com.opos.mobad.service.c.c(new Runnable() { // from class: com.opos.mobad.g.a.l.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (l.this.c() == 5) {
                            l.this.d("onFail to destroy view but destroy state");
                        } else {
                            l.this.r();
                        }
                    }
                });
                return;
            }
            l.this.d("ignore fail:" + this.b);
        }

        @Override // com.opos.mobad.g.a.a.b, com.opos.mobad.ad.b.a
        public void b() {
            l.this.d("ad close:" + this.b + "," + l.this.h.h());
            if (this.b != l.this.h.i()) {
                return;
            }
            l.this.m();
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(long j) {
            l.this.d("ad click:" + this.b + "," + l.this.h.h());
            if (this.b != l.this.h.i()) {
                return;
            }
            com.opos.mobad.c.b.g().b(l.this.b);
            l.this.l();
        }

        @Override // com.opos.mobad.ad.l.b
        public void a(String str) {
            l.this.d("ad show");
            if (this.b != l.this.h.i()) {
                return;
            }
            com.opos.mobad.c.b.g().a(l.this.b);
            l.this.e(str);
        }
    }

    public l(final Activity activity, final String str, com.opos.mobad.ad.f.f fVar, com.opos.mobad.ad.f.c cVar, final com.opos.mobad.g.b bVar) {
        super(cVar);
        if (fVar == null) {
            com.opos.cmn.an.f.a.c("SplashAdDelegator", "SplashAd params null.");
            d(-1, "SplashAd params null.");
            return;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            com.opos.cmn.an.f.a.c("SplashAdDelegator", "SplashAd constructor param activity error.");
            d(-1, "SplashAd Constructor param Activity was died.");
            return;
        }
        if (!com.opos.cmn.an.h.f.a.a(activity)) {
            com.opos.cmn.an.f.a.c("SplashAdDelegator", "SplashAd must be displayed in full screen mode.");
            d(-1, "SplashAd must be displayed in full screen mode.");
            return;
        }
        this.b = str;
        this.g = activity.getApplicationContext();
        this.f8326a = a(fVar);
        this.c = new RelativeLayout(this.g);
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
        this.d = viewGroup;
        this.j = bVar;
        if (viewGroup == null) {
            com.opos.cmn.an.f.a.c("SplashAdDelegator", "SplashAd must has contentView.");
            d(-1, "SplashAd must has contentView.");
        } else if (a(this.f8326a.e.a())) {
            String a2 = com.opos.mobad.ad.a.a(10502);
            d(10502, a2);
            com.opos.cmn.an.f.a.c("SplashAdDelegator", a2);
        } else {
            if (fVar.h) {
                a(this.g, this.f8326a);
            }
            this.h = a(str, new com.opos.mobad.g.a.b.b<com.opos.mobad.ad.f.b>() { // from class: com.opos.mobad.g.a.l.1
                @Override // com.opos.mobad.g.a.b.a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public com.opos.mobad.ad.f.b b(d.a aVar, com.opos.mobad.g.a.a.p pVar) {
                    com.opos.mobad.ad.c b = bVar.b(aVar.m);
                    if (b == null) {
                        return null;
                    }
                    return b.a(activity, str, aVar.n, l.this.f8326a, (com.opos.mobad.ad.f.c) l.this.new a(aVar.m, pVar));
                }
            }, new com.opos.mobad.g.a.c.a(this.g));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.c.removeAllViews();
        com.opos.mobad.g.a.a.p<com.opos.mobad.ad.f.b> pVar = this.h;
        if (pVar == null) {
            return;
        }
        boolean z = pVar.i() != d.a.f8034a;
        if (z) {
            com.opos.mobad.ad.f.f fVar = this.f8326a;
            if (fVar.h) {
                View a2 = fVar.e.a();
                if (this.c != null && a2 != null) {
                    if (a2.getParent() != null) {
                        ((ViewGroup) a2.getParent()).removeView(a2);
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) ((com.opos.cmn.an.h.f.a.b(this.g) * 0.3778f) + 0.5f));
                    layoutParams.addRule(12);
                    a2.setId(1);
                    a2.setBackgroundColor(-1);
                    n.a(this.c, a2, layoutParams);
                }
            }
        }
        com.opos.mobad.ad.f.b h = this.h.h();
        if (h != null) {
            View g = h.g();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            if (z) {
                layoutParams2.addRule(2, 1);
            }
            if (!n.a(this.c, g, layoutParams2)) {
                d(10500, com.opos.mobad.ad.a.a(10500));
                return;
            }
        }
        n.a(this.d, this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.g.a.l.4
            @Override // java.lang.Runnable
            public void run() {
                if (l.this.c() == 5) {
                    l.this.d("remove pre view but has destroy");
                    return;
                }
                l.this.d("removePreLoadView");
                if (l.this.d == null || l.this.i == null) {
                    return;
                }
                l.this.d.removeView(l.this.i);
                l.this.i.removeAllViews();
                l.this.i = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                viewGroup.removeView(relativeLayout);
            }
            RelativeLayout relativeLayout2 = this.c;
            if (relativeLayout2 != null) {
                viewGroup.removeView(relativeLayout2);
            }
            this.d = null;
        }
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void b() {
        super.b();
        com.opos.mobad.g.a.a.p<com.opos.mobad.ad.f.b> pVar = this.h;
        if (pVar != null) {
            pVar.b();
        }
        r();
    }

    @Override // com.opos.mobad.ad.f.b
    public View g() {
        if (c() != 2) {
            return null;
        }
        p();
        return this.c;
    }

    @Override // com.opos.mobad.q.i, com.opos.mobad.ad.f.b
    public View j() {
        return null;
    }

    private com.opos.mobad.ad.f.f a(com.opos.mobad.ad.f.f fVar) {
        String str;
        f.a a2 = new f.a(this.g).a(fVar.f7985a).a(fVar.d).b(fVar.f).c(fVar.h).a(fVar.g);
        if (TextUtils.isEmpty(fVar.b)) {
            Context context = this.g;
            str = com.opos.mobad.q.n.a(context, context.getPackageName());
        } else {
            str = fVar.b;
        }
        String str2 = TextUtils.isEmpty(fVar.c) ? "欢迎使用" : fVar.c;
        return a2.b(str2).a(str).a(m.a(fVar.e, this.g, str, str2)).a();
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        return false;
    }

    public void d(String str) {
        com.opos.cmn.an.f.a.b("SplashAdDelegator", str);
    }

    @Override // com.opos.mobad.q.i, com.opos.mobad.ad.f.b
    public void h() {
    }

    @Override // com.opos.mobad.q.i, com.opos.mobad.ad.f.b
    public void i() {
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public boolean d() {
        com.opos.mobad.ad.f.b h = this.h.h();
        if (h != null) {
            return h.d();
        }
        return false;
    }

    private com.opos.mobad.g.a.a.p<com.opos.mobad.ad.f.b> a(final String str, final com.opos.mobad.g.a.b.b<com.opos.mobad.ad.f.b> bVar, final com.opos.mobad.g.a.c.a aVar) {
        final b.a aVar2 = new b.a() { // from class: com.opos.mobad.g.a.l.2
            @Override // com.opos.mobad.ad.b.a
            public void a() {
                l.this.d("onAdReady");
                com.opos.mobad.service.c.c(new Runnable() { // from class: com.opos.mobad.g.a.l.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (l.this.c() == 5) {
                            l.this.d("remove but has destroy");
                        } else {
                            l.this.q();
                            l.this.p();
                        }
                    }
                });
                l.this.o();
            }

            @Override // com.opos.mobad.ad.b.a
            public void b() {
                l.this.d("onAdClose");
                l.this.m();
            }

            @Override // com.opos.mobad.ad.b.a
            public void a(int i, String str2) {
                int a2 = com.opos.mobad.g.a.a.l.a(i);
                com.opos.cmn.an.f.a.b("SplashAdDelegator", "onAdFailed code=" + i + ",msg =" + str2 + "ErrorCodeTranslate: " + a2);
                l.this.c(a2, str2);
                l.this.q();
            }
        };
        final int k = com.opos.mobad.c.b.a().k();
        return new com.opos.mobad.g.a.a.c(str, 60, new c.a<com.opos.mobad.g.a.a.p<com.opos.mobad.ad.f.b>>() { // from class: com.opos.mobad.g.a.l.3
            @Override // com.opos.mobad.g.a.a.c.a
            public int a(int i) {
                return l.this.j.a(i);
            }

            @Override // com.opos.mobad.g.a.a.c.a
            public com.opos.mobad.g.a.a.p<com.opos.mobad.ad.f.b> a(List<d.a> list, d.a aVar3, long j) {
                return com.opos.mobad.g.a.a.k.a(str, new com.opos.mobad.g.a.e.b(k), list, aVar3, j, bVar, aVar, aVar2);
            }

            @Override // com.opos.mobad.g.a.a.c.a
            public com.opos.mobad.g.a.a.p<com.opos.mobad.ad.f.b> a(List<d.a> list, d.a aVar3, long j, int i) {
                return com.opos.mobad.g.a.a.k.a(str, new com.opos.mobad.g.a.e.c(i, k), list, aVar3, j, bVar, aVar, aVar2);
            }
        });
    }

    @Override // com.opos.mobad.q.j
    public boolean b(String str, int i) {
        d("doLoad");
        this.h.a(str, i);
        return true;
    }

    @Override // com.opos.mobad.q.j, com.opos.mobad.ad.b
    public void a() {
        a(com.opos.mobad.c.b.a().k());
    }

    public void a(Context context, com.opos.mobad.ad.f.f fVar) {
        View a2 = fVar.e.a();
        boolean z = fVar.d;
        d("showPreLoadPage: " + z);
        if (z) {
            RelativeLayout relativeLayout = new RelativeLayout(context);
            this.i = relativeLayout;
            relativeLayout.setBackgroundColor(-1);
            this.i.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, n.a(context));
            layoutParams.addRule(12);
            this.i.addView(a2, layoutParams);
            n.a(this.d, this.i);
        }
    }

    private boolean a(View view) {
        return (view == null || view.getParent() == null) ? false : true;
    }
}
