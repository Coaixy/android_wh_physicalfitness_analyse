package com.opos.mobad.video.player.e;

import android.app.Activity;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.heytap.msp.mobad.api.R;
import com.huawei.openalliance.ad.constant.br;
import com.opos.cmn.i.n;
import com.opos.mobad.ad.j;
import com.opos.mobad.cmn.func.adhandler.a;
import com.opos.mobad.cmn.func.b.e;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.m.f;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.AppPrivacyData;
import com.opos.mobad.model.data.InteractiveData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import com.opos.mobad.template.h.ad;
import com.opos.mobad.ui.b.e;
import com.opos.mobad.video.player.b;
import com.opos.mobad.video.player.c.a;
import com.opos.mobad.video.player.c.a.a;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends f {
    private boolean A;
    private boolean B;
    private final Activity f;
    private final com.opos.mobad.b g;
    private AdItemData h;
    private MaterialData i;
    private com.opos.mobad.video.player.c j;
    private com.opos.mobad.t.a k;
    private com.opos.mobad.video.player.f.d l;
    private b m;
    private com.opos.mobad.cmn.func.adhandler.a n;
    private boolean o;
    private com.opos.mobad.template.d.f p;
    private boolean q;
    private long r;
    private int s;
    private d t;
    private boolean u;
    private boolean v;
    private final int w;
    private boolean x;
    private InterfaceC1013a y;
    private n z;

    /* renamed from: com.opos.mobad.video.player.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC1013a {
        void a(int i, String str, Map<String, String> map);
    }

    public a(Activity activity, com.opos.mobad.b bVar, String str, com.opos.mobad.cmn.func.adhandler.a aVar, b bVar2, com.opos.mobad.video.player.f.d dVar, com.opos.mobad.t.a aVar2, int i) {
        super(bVar.c(), str, aVar, dVar, dVar);
        this.o = false;
        this.p = null;
        this.r = -1L;
        this.s = 1;
        this.v = false;
        this.x = false;
        this.y = null;
        this.A = false;
        this.B = false;
        this.g = bVar.c();
        this.f = activity;
        this.m = bVar2;
        this.k = aVar2;
        this.l = dVar;
        this.w = i;
        bVar2.b.a(new b.InterfaceC1006b() { // from class: com.opos.mobad.video.player.e.a.1
            @Override // com.opos.mobad.video.player.b.InterfaceC1006b
            public void a(View view, int[] iArr) {
                a.this.c(iArr);
            }

            @Override // com.opos.mobad.video.player.b.InterfaceC1006b
            public void b(View view, int[] iArr) {
                a.this.t();
            }
        });
        this.m.f9715a.a(this);
        com.opos.mobad.template.a aVar3 = this.m.d;
        if (aVar3 != null) {
            aVar3.a(this);
        }
        com.opos.mobad.template.a aVar4 = this.m.e;
        if (aVar4 != null) {
            aVar4.a(this);
        }
        this.m.c.a(new com.opos.mobad.ui.feedback.b() { // from class: com.opos.mobad.video.player.e.a.8
            @Override // com.opos.mobad.ui.feedback.b
            public void a(int i2) {
                ((f) a.this).f8474a.b(i2);
                boolean z = i2 == com.opos.mobad.ui.feedback.a.a.TAG_BLOCK_CONTENT.a() || i2 == com.opos.mobad.ui.feedback.a.a.TAG_CONTENT_COMPLAINT.a();
                a.this.p.b(z);
                a.this.m.f9715a.a(a.this.p);
                if (z) {
                    return;
                }
                a.this.f();
            }

            @Override // com.opos.mobad.ui.feedback.b
            public void b(boolean z) {
                if (a.this.m.f9715a != null) {
                    if (z) {
                        a.this.m.f9715a.b();
                    } else {
                        a.this.m.f9715a.a();
                    }
                }
            }

            @Override // com.opos.mobad.ui.feedback.b
            public void a(boolean z) {
                a.this.t();
            }
        });
        b bVar3 = this.m;
        com.opos.mobad.video.player.c.a aVar5 = bVar3.h;
        if (aVar5 != null) {
            aVar5.a(new a.InterfaceC1007a() { // from class: com.opos.mobad.video.player.e.a.9
                @Override // com.opos.mobad.video.player.c.a.InterfaceC1007a
                public void a() {
                    a aVar6 = a.this;
                    aVar6.a(aVar6.m.f9715a.c());
                }

                @Override // com.opos.mobad.video.player.c.a.InterfaceC1007a
                public void b() {
                    if (a.this.z != null) {
                        a.this.z.a();
                    }
                }
            });
        } else if (bVar3.i != null) {
            d dVar2 = new d(activity, bVar2, this);
            this.t = dVar2;
            dVar2.a(new a.b() { // from class: com.opos.mobad.video.player.e.a.10
                @Override // com.opos.mobad.video.player.c.a.a.b
                public boolean c() {
                    return a.this.u;
                }
            });
        }
        aVar.a(new a.d() { // from class: com.opos.mobad.video.player.e.a.11
            @Override // com.opos.mobad.cmn.func.adhandler.a.d
            public void a(int i2) {
                com.opos.cmn.an.f.a.b("AdShowController", "rewardFromDeepLink onSuccess:" + i2);
                if (i2 != 5 || ((f) a.this).c == null) {
                    return;
                }
                ((f) a.this).c.c();
            }

            @Override // com.opos.mobad.cmn.func.adhandler.a.d
            public void a(int i2, int i3) {
                com.opos.cmn.an.f.a.b("AdShowController", " rewardFromDeepLink onFailed:" + i2 + ";code:" + i3);
            }
        });
        aVar.a(new a.c() { // from class: com.opos.mobad.video.player.e.a.12
            @Override // com.opos.mobad.cmn.func.adhandler.a.c
            public void a() {
                a.this.m.b.a();
            }

            @Override // com.opos.mobad.cmn.func.adhandler.a.c
            public void a(final a.b bVar4) {
                a.this.m.f9715a.a();
                a.this.m.b.a(new b.a() { // from class: com.opos.mobad.video.player.e.a.12.1
                    @Override // com.opos.mobad.video.player.b.a
                    public void a() {
                        a.this.m.f9715a.b();
                        a.b bVar5 = bVar4;
                        if (bVar5 != null) {
                            bVar5.a();
                        }
                    }

                    @Override // com.opos.mobad.video.player.b.a
                    public void b() {
                        a.this.m.f9715a.b();
                        a.b bVar5 = bVar4;
                        if (bVar5 != null) {
                            bVar5.b();
                        }
                    }
                });
            }
        });
        this.n = aVar;
    }

    private boolean o() {
        View c;
        com.opos.mobad.template.a aVar = this.m.e;
        return (aVar == null || (c = aVar.c()) == null || c.getVisibility() != 0) ? false : true;
    }

    private void p() {
        q();
        com.opos.mobad.template.a aVar = this.m.e;
        if (aVar == null) {
            return;
        }
        aVar.c().setVisibility(8);
    }

    private void q() {
        com.opos.cmn.an.f.a.b("AdShowController", "setHasShowedInterRetainEndPage()==>");
        this.p.i("EXT_PARAM_KEY_TYPE_INTER_EXIT_ANI", "0");
        this.v = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r6.isEmpty() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
    
        r9 = r6.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008b, code lost:
    
        if (r6.isEmpty() == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean r() {
        /*
            r11 = this;
            com.opos.mobad.video.player.e.b r0 = r11.m
            com.opos.mobad.template.a r0 = r0.f9715a
            int r0 = r0.e()
            r1 = 7
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L24
            r1 = 12
            if (r0 == r1) goto L24
            r1 = 13
            if (r0 == r1) goto L24
            r1 = 14
            if (r0 == r1) goto L24
            r1 = 15
            if (r0 == r1) goto L24
            r1 = 2007(0x7d7, float:2.812E-42)
            if (r0 != r1) goto L22
            goto L24
        L22:
            r0 = r3
            goto L25
        L24:
            r0 = r2
        L25:
            com.opos.mobad.b r1 = r11.g
            com.opos.mobad.h r1 = r1.n()
            boolean r1 = r1.m()
            com.opos.mobad.model.data.AdItemData r4 = r11.h
            boolean r4 = r4.D()
            com.opos.mobad.model.data.MaterialData r5 = r11.i
            if (r5 == 0) goto Lba
            com.opos.mobad.model.data.AdItemData r6 = r11.h
            boolean r5 = com.opos.mobad.cmn.func.b.g.a(r6, r5)
            com.opos.mobad.model.data.MaterialData r6 = r11.i
            com.opos.mobad.model.data.FloatLayerData r6 = r6.R()
            if (r6 != 0) goto L4e
            com.opos.mobad.model.data.MaterialData r7 = r11.i
            java.lang.String r7 = r7.f()
            goto L52
        L4e:
            java.lang.String r7 = r6.b()
        L52:
            if (r6 != 0) goto L5b
            com.opos.mobad.model.data.MaterialData r8 = r11.i
            java.lang.String r8 = r8.g()
            goto L5f
        L5b:
            java.lang.String r8 = r6.c()
        L5f:
            r9 = 0
            if (r5 == 0) goto L78
            if (r6 != 0) goto L6b
            com.opos.mobad.model.data.MaterialData r6 = r11.i
            java.util.List r6 = r6.e()
            goto L6f
        L6b:
            java.util.List r6 = r6.d()
        L6f:
            if (r6 == 0) goto L94
            boolean r10 = r6.isEmpty()
            if (r10 != 0) goto L94
            goto L8d
        L78:
            if (r6 == 0) goto L7f
            com.opos.mobad.model.data.MaterialFileData r9 = r6.a()
            goto L94
        L7f:
            com.opos.mobad.model.data.MaterialData r6 = r11.i
            java.util.List r6 = r6.h()
            if (r6 == 0) goto L94
            boolean r10 = r6.isEmpty()
            if (r10 != 0) goto L94
        L8d:
            java.lang.Object r6 = r6.get(r3)
            r9 = r6
            com.opos.mobad.model.data.MaterialFileData r9 = (com.opos.mobad.model.data.MaterialFileData) r9
        L94:
            if (r9 == 0) goto L9b
            java.lang.String r6 = r9.a()
            goto L9d
        L9b:
            java.lang.String r6 = ""
        L9d:
            if (r5 == 0) goto Lad
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            if (r5 != 0) goto Lab
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            if (r5 == 0) goto Lba
        Lab:
            r5 = r2
            goto Lbb
        Lad:
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            if (r5 != 0) goto Lab
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r5 == 0) goto Lba
            goto Lab
        Lba:
            r5 = r3
        Lbb:
            if (r0 == 0) goto Lca
            if (r1 != 0) goto Lca
            if (r4 == 0) goto Lca
            boolean r0 = r11.n()
            if (r0 != 0) goto Lca
            if (r5 != 0) goto Lca
            goto Lcb
        Lca:
            r2 = r3
        Lcb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "canShowInterRetainDialog()==>canShow="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "AdShowController"
            com.opos.cmn.an.f.a.b(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.video.player.e.a.r():boolean");
    }

    private int s() {
        return this.m.f9715a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (this.q || this.B) {
            com.opos.cmn.an.f.a.b("AdShowController", "has complete not start");
        } else {
            this.m.f9715a.b();
        }
    }

    public void a() {
    }

    public void f() {
        c((int[]) null);
    }

    private void h() {
        this.A = false;
    }

    private void i() {
        com.opos.mobad.service.c.c(new Runnable() { // from class: com.opos.mobad.video.player.e.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.p == null) {
                    return;
                }
                if (((f) a.this).d >= 0) {
                    a.this.p.i("EXT_PARAM_KEY_COUNTDOWN", ((f) a.this).c.b() ? "0" : ((f) a.this).c.d(a.this.r));
                    a.this.p.f(((f) a.this).c.c(a.this.r));
                }
                a.this.m.f9715a.a(a.this.p);
            }
        });
    }

    private void j() {
        com.opos.mobad.template.d.f fVar;
        if (this.p == null) {
            return;
        }
        int i = 0;
        if (this.c.b() && this.s == 0) {
            this.p.c(0);
            return;
        }
        if (this.s == 0) {
            fVar = this.p;
            i = 1;
        } else {
            fVar = this.p;
        }
        fVar.c(i);
    }

    private void k() {
        MaterialData materialData;
        if (this.h == null || (materialData = this.i) == null) {
            return;
        }
        int Q = materialData.Q();
        if (Q != 0) {
            if (Q == 1) {
                l();
                return;
            } else {
                if (Q != 2) {
                    m(null, null);
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(this.i.u())) {
            this.n.a(this.h, null, this.k);
            com.opos.mobad.video.player.f.d dVar = this.l;
            if (dVar != null) {
                dVar.e();
            }
        }
        f();
    }

    private void l() {
        com.opos.mobad.template.a aVar;
        if (o() || (aVar = this.m.d) == null) {
            return;
        }
        aVar.c().setVisibility(0);
        q();
    }

    private boolean n() {
        View c;
        com.opos.mobad.template.a aVar = this.m.d;
        return (aVar == null || (c = aVar.c()) == null || c.getVisibility() != 0) ? false : true;
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void a(int i) {
        super.a(i);
        if (this.w != 4) {
            this.m.b.b();
        }
    }

    @Override // com.opos.mobad.m.f
    public void b() {
        com.opos.cmn.an.f.a.b("AdShowController", "destroy");
        com.opos.mobad.video.player.f.d dVar = this.l;
        if (dVar != null) {
            dVar.d();
            dVar.b(this.d);
            com.opos.mobad.cmn.service.pkginstall.c.a(this.g.b()).a(dVar);
            this.l = null;
        }
        super.b();
        n nVar = this.z;
        if (nVar != null) {
            nVar.b();
        }
        b bVar = this.m;
        if (bVar != null) {
            bVar.a();
        }
        d dVar2 = this.t;
        if (dVar2 != null) {
            dVar2.g();
        }
        if (this.y != null) {
            this.y = null;
        }
    }

    public void c() {
    }

    @Override // com.opos.mobad.m.f
    public void d() {
        if (!o()) {
            super.d();
        } else {
            t();
            p();
        }
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void e(View view, int[] iArr) {
        if (!r() || this.v) {
            d(iArr);
        } else {
            e(iArr);
        }
    }

    public void g() {
        k(null, null);
        com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.video.player.e.a.6
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.j != null) {
                    a.this.j.a();
                }
            }
        });
    }

    public void m(View view, int[] iArr) {
        b(view, iArr, false);
    }

    private void e(int[] iArr) {
        View c;
        com.opos.cmn.an.f.a.b("AdShowController", "showInterRetainEndPage()==>");
        com.opos.mobad.template.a aVar = this.m.e;
        if (aVar == null || this.v || (c = aVar.c()) == null) {
            return;
        }
        this.m.f9715a.a();
        c.setVisibility(0);
        q();
    }

    private boolean m() {
        MaterialData materialData;
        return (this.h == null || (materialData = this.i) == null || materialData.Q() != 1 || this.m.d == null) ? false : true;
    }

    public void a(int i, String str, AdItemData adItemData, MaterialData materialData, Map<String, String> map) {
        e.a(this.g, adItemData != null ? adItemData.g() : "", adItemData, materialData, true, String.valueOf(s()), e.a(f.b(i, com.opos.mobad.j.a.c.c(map)), str, map));
    }

    @Override // com.opos.mobad.template.a.InterfaceC0977a
    public void b(View view, int[] iArr) {
        com.opos.cmn.an.f.a.b("AdShowController", "onAppSafeClick");
        Activity activity = this.f;
        if (activity == null || activity.isFinishing()) {
            com.opos.cmn.an.f.a.a("AdShowController", "illegal activity");
            return;
        }
        AppPrivacyData T = this.h.T();
        if (T == null || TextUtils.isEmpty(T.b)) {
            com.opos.cmn.an.f.a.a("AdShowController", "illegal url");
        } else {
            this.m.f9715a.a();
            this.m.b.a(this.f.getString(R.string.opos_mob_privacy_title), T.b, new e.b() { // from class: com.opos.mobad.video.player.e.a.15
                @Override // com.opos.mobad.ui.b.e.b
                public void a() {
                    a.this.t();
                }
            });
        }
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void c(int i) {
        super.c(i);
        p();
    }

    public void d(int i) {
        this.s = i;
        if (this.p == null) {
            return;
        }
        j();
        this.m.f9715a.a(this.p);
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void g(View view, int[] iArr) {
        super.g(view, iArr);
        i();
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void h(View view, int[] iArr) {
        super.h(view, iArr);
        i();
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void l(View view, int[] iArr) {
        if (this.s != 0) {
            com.opos.cmn.an.f.a.b("AdShowController", "vip click but disable");
        } else if (this.c.d()) {
            m(view, iArr);
        }
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void a(int i, int[] iArr) {
        try {
            if (i == 2) {
                c(iArr);
            } else if (i == 3) {
                t();
                a((View) null, iArr, com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_INTERSTITIAL_RETAIN);
                p();
            } else if (i == 4) {
                b((View) null, iArr, true);
            } else if (i != 6) {
            } else {
                a((View) null, iArr, com.opos.mobad.cmn.func.b.a.OUT_COUPONS);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("AdShowController", "onInteractionClick()", e);
        }
    }

    public void b(View view, int[] iArr, final boolean z) {
        try {
            super.e(view, iArr);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("AdShowController", "onCloseClick()", e);
        }
        final com.opos.mobad.video.player.f.d dVar = this.l;
        com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.video.player.e.a.5
            @Override // java.lang.Runnable
            public void run() {
                com.opos.mobad.video.player.f.d dVar2;
                try {
                    if (a.this.j != null) {
                        a.this.j.a();
                    }
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.c("AdShowController", "onClose", e2);
                }
                if (!z || (dVar2 = dVar) == null) {
                    return;
                }
                dVar2.c();
            }
        });
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void c(long j, long j2) {
        super.c(j, j2);
        d dVar = this.t;
        if (dVar != null) {
            dVar.b(j, j2);
        }
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void d(long j, long j2) {
        super.d(j, j2);
        d dVar = this.t;
        if (dVar != null) {
            dVar.a(j, j2);
        }
        this.r = j2;
        i();
        a(j);
    }

    private void a(long j) {
        InteractiveData ad;
        com.opos.cmn.an.f.a.b("AdShowController", "showLightInteractiveIfNeed:" + j);
        if (this.m.h == null || this.z != null || (ad = this.i.ad()) == null || j < ad.f8525a) {
            return;
        }
        this.m.h.a(this.f);
        n nVar = new n(com.opos.mobad.d.c.c.a(), new Runnable() { // from class: com.opos.mobad.video.player.e.a.14
            @Override // java.lang.Runnable
            public void run() {
                a.this.m.h.c();
            }
        });
        this.z = nVar;
        nVar.a(ad.b);
    }

    private void b(AdItemData adItemData, MaterialData materialData) {
        if (this.m.e != null) {
            if (this.i.R() == null) {
                this.p.l(materialData.f());
                this.p.k(materialData.g());
                this.p.j(com.opos.mobad.model.a.a(this.g.b(), this.h, materialData, this.o));
                List<MaterialFileData> e = materialData.e();
                if (e != null && !e.isEmpty()) {
                    for (MaterialFileData materialFileData : e) {
                        this.p.b(materialFileData.a(), materialFileData.b());
                    }
                }
                List<MaterialFileData> h = materialData.h();
                if (h != null && !h.isEmpty()) {
                    this.p.h(h.get(0).a(), h.get(0).b());
                }
            }
            this.p.i("EXT_PARAM_KEY_TYPE_LINK", g.a(adItemData, materialData) ? "1" : "0");
            this.p.i("EXT_PARAM_KEY_TYPE_INTER_EXIT_ANI", "1");
            this.p.i("EXT_PARAM_KEY_TYPE_INTER_STATUSBAR", com.opos.cmn.an.h.f.a.a(this.f) ? "0" : "1");
            this.m.e.a(this.p);
            this.m.e.c().setVisibility(8);
        }
    }

    @Override // com.opos.mobad.template.a.InterfaceC0977a
    public void c(View view, int[] iArr) {
        com.opos.cmn.an.f.a.b("AdShowController", "onAppPermissionClick");
        Activity activity = this.f;
        if (activity == null || activity.isFinishing()) {
            com.opos.cmn.an.f.a.a("AdShowController", "illegal activity");
            return;
        }
        AppPrivacyData T = this.h.T();
        if (T == null || TextUtils.isEmpty(T.f8519a)) {
            com.opos.cmn.an.f.a.a("AdShowController", "illegal url");
        } else {
            this.m.f9715a.a();
            this.m.b.a(this.f.getString(R.string.opos_mob_permission_title), T.f8519a, new e.b() { // from class: com.opos.mobad.video.player.e.a.2
                @Override // com.opos.mobad.ui.b.e.b
                public void a() {
                    a.this.t();
                }
            });
        }
    }

    @Override // com.opos.mobad.template.a.InterfaceC0977a
    public void d(View view, int[] iArr) {
        com.opos.cmn.an.f.a.b("AdShowController", "onAppIntroduceClick");
        Activity activity = this.f;
        if (activity == null || activity.isFinishing()) {
            com.opos.cmn.an.f.a.a("AdShowController", "illegal activity");
            return;
        }
        AppPrivacyData T = this.h.T();
        if (T == null || TextUtils.isEmpty(T.f)) {
            com.opos.cmn.an.f.a.a("AdShowController", "illegal url");
        } else {
            this.m.f9715a.a();
            this.m.b.a(this.f.getString(R.string.opos_mob_app_desc_title), T.f, new e.b() { // from class: com.opos.mobad.video.player.e.a.3
                @Override // com.opos.mobad.ui.b.e.b
                public void a() {
                    a.this.t();
                }
            });
        }
    }

    private void d(int[] iArr) {
        if (!this.g.n().l()) {
            com.opos.cmn.an.f.a.b("AdShowController", "not allow show close");
            c(iArr);
            return;
        }
        CharSequence b = this.c.b(this.r);
        if (TextUtils.isEmpty(b)) {
            c(iArr);
        } else {
            this.m.f9715a.a();
            this.m.b.a(b);
        }
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void a(long j, long j2) {
        super.a(j, j2);
        d dVar = this.t;
        if (dVar != null) {
            dVar.c(j, j2);
        }
        this.p.d(2);
        this.p.i("EXT_PARAM_KEY_COUNTDOWN", this.c.b() ? "0" : this.c.d(this.r));
        this.p.f(this.c.c(this.r));
        this.m.f9715a.a(this.p);
        this.q = true;
        k();
    }

    public void b(AdItemData adItemData, String str) {
        com.opos.cmn.an.f.a.b("AdShowController", "notifyInstallComplete");
        this.c.b(adItemData, str);
        this.o = true;
        com.opos.mobad.template.d.f fVar = this.p;
        if (fVar == null) {
            return;
        }
        fVar.d(com.opos.mobad.model.a.a(this.g.b(), adItemData, this.i, this.o, false, this.c.b()));
        i();
        this.p.j(com.opos.mobad.model.a.a(this.g.b(), adItemData, this.i, this.o, true, this.c.b()));
        this.m.d.a(this.p);
    }

    public void c(int[] iArr) {
        m(null, iArr);
    }

    public void a(Configuration configuration) {
        com.opos.mobad.template.a aVar = this.m.f9715a;
        if (aVar instanceof ad) {
            ((ad) aVar).i();
        }
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void b(Map<String, String> map) {
        String str;
        InterfaceC1013a interfaceC1013a;
        int i = 0;
        try {
            i = Integer.parseInt(map.get(br.f.m));
            str = map.get(FileDownloadModel.ERR_MSG);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("AdShowController", "onError", e);
            str = "";
        }
        String c = com.opos.mobad.j.a.c.c(map);
        com.opos.cmn.an.f.a.b("AdShowController", "onError code=", Integer.valueOf(i), ", msg=", str);
        if (!this.x && this.r <= 0 && com.opos.mobad.video.player.f.c.a(this.w) && com.opos.mobad.video.player.f.c.a(i, str, c) && (interfaceC1013a = this.y) != null) {
            this.x = true;
            interfaceC1013a.a(i, str, map);
            return;
        }
        super.b(map);
        d dVar = this.t;
        if (dVar != null) {
            dVar.a(i, str);
        }
        this.m.b.b();
    }

    private void b(boolean z) {
        if (this.q) {
            return;
        }
        this.p.d(z ? 1 : 0);
        this.m.f9715a.a(this.p);
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void a(View view, int i, boolean z) {
        com.opos.cmn.an.f.a.b("AdShowController", "onViewMockEventIntercept->view:" + view.getClass().getName() + ";clickMockEvent:" + i + ";disAllowClick:" + z);
        com.opos.mobad.m.a aVar = this.f8474a;
        if (aVar != null) {
            aVar.a(view, i, z);
        }
    }

    @Override // com.opos.mobad.template.a.InterfaceC0977a
    public void a(View view, int[] iArr) {
        b bVar = this.m;
        if (bVar.c != null) {
            bVar.f9715a.a();
            b bVar2 = this.m;
            bVar2.c.a(bVar2.f9715a.c());
        }
    }

    public boolean b(View view, int[] iArr, com.opos.mobad.cmn.func.b.a aVar) {
        boolean z = this.m.g;
        boolean a2 = super.a(view, iArr, aVar);
        if (z && !a2 && aVar == com.opos.mobad.cmn.func.b.a.VIDEO && !this.q) {
            if (this.B) {
                this.m.f9715a.b();
            } else {
                this.m.f9715a.a();
            }
            this.B = !this.B;
        }
        return a2;
    }

    @Override // com.opos.mobad.m.f, com.opos.mobad.template.a.InterfaceC0977a
    public void a(View view, int[] iArr, boolean z) {
        this.p.d(!z ? 1 : 0);
        this.m.f9715a.a(this.p);
    }

    @Override // com.opos.mobad.m.f
    public void a(j jVar, Object... objArr) {
        if (this.c.b()) {
            this.p.d(com.opos.mobad.model.a.a(this.g.b(), this.h, this.i, this.o, false, true));
            this.p.c(0);
            this.p.i("EXT_PARAM_KEY_COUNTDOWN", "0");
            this.m.f9715a.a(this.p);
        }
        super.a(jVar, objArr);
    }

    public void a(AdItemData adItemData, MaterialData materialData) {
        com.opos.cmn.an.f.a.b("AdShowController", "doShow");
        h();
        this.p = com.opos.mobad.model.a.a(this.g.b(), this.g, adItemData, materialData, this.o, this.m.f9715a.e());
        j();
        this.p.i("EXT_PARAM_KEY_SHOW_ENDPAGE", m() ? "1" : "0");
        this.p.g(this.c.a(this.g.b(), adItemData, false));
        this.p.i("EXT_PARAM_KEY_TYPE_INTER_STATUSBAR", com.opos.cmn.an.h.f.a.a(this.f) ? "0" : "1");
        this.m.f9715a.a(this.p);
        com.opos.mobad.template.a aVar = this.m.d;
        if (aVar != null) {
            aVar.a(this.p);
            this.m.d.c().setVisibility(8);
        }
        b(adItemData, materialData);
        this.B = false;
        this.q = false;
    }

    public void a(AdItemData adItemData, String str) {
        this.c.a(adItemData, str);
        i();
    }

    public void a(InterfaceC1013a interfaceC1013a) {
        this.y = interfaceC1013a;
    }

    @Override // com.opos.mobad.template.a.InterfaceC0977a
    public void a(Map<String, String> map) {
        super.a(this.m.f9715a.c(), map);
    }

    private void a(boolean z) {
        if (z) {
            try {
                if (1 != com.opos.cmn.an.h.b.a.b(this.g.b())) {
                    if (com.opos.cmn.an.h.b.a.b(this.g.b()) == 0) {
                    }
                }
                b(false);
                return;
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("AdShowController", "", (Throwable) e);
                return;
            }
        }
        b(true);
    }

    public boolean a(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 24) {
                a(false);
            } else if (i == 25) {
                a(true);
            }
            return false;
        }
        if (o()) {
            t();
            p();
            return true;
        }
        com.opos.mobad.video.player.c.a aVar = this.m.h;
        if (aVar == null || !aVar.b()) {
            d((int[]) null);
        }
        return true;
    }

    @Override // com.opos.mobad.m.f
    public boolean a(View view, int[] iArr, com.opos.mobad.cmn.func.b.a aVar) {
        int i;
        this.u = true;
        boolean b = b(view, iArr, aVar);
        if (b && ((i = this.w) == 2 || i == 3)) {
            com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.video.player.e.a.7
                @Override // java.lang.Runnable
                public void run() {
                    a.this.g();
                    com.opos.cmn.an.f.a.a("AdShowController", "close ad after click");
                }
            }, 500L);
        }
        return b;
    }

    public boolean a(final AdItemData adItemData, final MaterialData materialData, int i, com.opos.mobad.video.player.c cVar) {
        this.h = adItemData;
        this.i = materialData;
        this.o = com.opos.cmn.an.h.d.a.d(this.g.b(), this.i.i());
        this.j = cVar;
        long s = materialData.s();
        int e = this.m.f9715a.e();
        com.opos.mobad.template.a aVar = this.m.d;
        a(adItemData, materialData, s, e, aVar != null ? aVar.e() : 0, adItemData.a());
        b(i);
        this.x = false;
        if (System.currentTimeMillis() > adItemData.u()) {
            com.opos.cmn.an.f.a.b("AdShowController", "show() exp time");
            a(10003);
            return false;
        }
        if (this.m.f && adItemData.t() == 2 && !com.opos.cmn.an.h.c.a.e(this.g.b()) && com.opos.mobad.video.player.f.e.a(adItemData)) {
            this.m.b.b(new b.a() { // from class: com.opos.mobad.video.player.e.a.13
                @Override // com.opos.mobad.video.player.b.a
                public void a() {
                    com.opos.mobad.video.player.f.e.a(false);
                    a.this.a(adItemData, materialData);
                }

                @Override // com.opos.mobad.video.player.b.a
                public void b() {
                    a.this.f();
                }
            });
            return true;
        }
        a(adItemData, materialData);
        return true;
    }
}
