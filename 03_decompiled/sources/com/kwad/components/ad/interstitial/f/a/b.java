package com.kwad.components.ad.interstitial.f.a;

import android.app.Activity;
import android.app.Dialog;
import android.os.Vibrator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.h.a.a.b;
import com.kwad.components.ad.interstitial.f.c;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.ak;
import com.kwad.components.core.webview.jshandler.aq;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bb;
import com.kwad.components.core.webview.jshandler.bk;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b;
import com.kwad.components.core.webview.tachikoma.b.g;
import com.kwad.components.core.webview.tachikoma.b.n;
import com.kwad.components.core.webview.tachikoma.b.q;
import com.kwad.components.core.webview.tachikoma.c.l;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.c.y;
import com.kwad.components.core.webview.tachikoma.e;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.g.d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.cb;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends a {
    private static long nG = 400;
    private FrameLayout dc;
    private d hf;
    private Vibrator hh;
    private az iG;

    @Nullable
    private com.kwad.components.ad.h.a.a.b nF;
    private boolean nI;
    private e nJ;
    private boolean nH = false;
    private final c.b mZ = new c.b() { // from class: com.kwad.components.ad.interstitial.f.a.b.1
        @Override // com.kwad.components.ad.interstitial.f.c.b
        public final void c(long j, long j2) {
            com.kwad.components.ad.interstitial.report.a.eQ().b(b.this.mp.mAdTemplate, j, j2);
            if (b.this.nJ != null) {
                com.kwad.components.core.webview.tachikoma.c.a aVar = new com.kwad.components.core.webview.tachikoma.c.a();
                aVar.atC = b.this.mp.mr ? 1 : 0;
                b.this.nJ.b(aVar);
            }
        }
    };
    private com.kwad.sdk.core.j.c fv = new com.kwad.sdk.core.j.d() { // from class: com.kwad.components.ad.interstitial.f.a.b.9
        @Override // com.kwad.sdk.core.j.d, com.kwad.sdk.core.j.c
        public final void bt() {
            if (b.this.iG != null && !b.this.nH) {
                b.a(b.this, true);
                b.this.iG.yw();
                b.this.iG.yx();
            }
            if (b.this.iG != null) {
                b.this.iG.yA();
            }
            if (b.this.nF != null) {
                b.this.nF.fX();
            }
            if (!b.this.nI) {
                b.this.mp.lc.getTimerHelper().startTiming();
            }
            if (b.this.nI || b.this.mp.mt || b.this.mp.kW == null) {
                return;
            }
            b.this.mp.kW.onAdShow();
            com.kwad.components.ad.interstitial.report.c.eU().a(b.this.mp.mAdTemplate, 3);
            b.b(b.this, true);
        }

        @Override // com.kwad.sdk.core.j.d, com.kwad.sdk.core.j.c
        public final void bu() {
            if (b.this.iG != null) {
                b.this.iG.yB();
            }
            if (b.this.nF != null) {
                b.this.nF.fW();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void cF() {
        if (getContext() != null) {
            this.hh = (Vibrator) getContext().getSystemService("vibrator");
        }
        float dD = com.kwad.sdk.core.response.b.b.dD(this.mp.mAdTemplate);
        if (this.hf == null) {
            d dVar = new d(dD);
            this.hf = dVar;
            dVar.a(new com.kwad.sdk.core.g.b() { // from class: com.kwad.components.ad.interstitial.f.a.b.7
                @Override // com.kwad.sdk.core.g.b
                public final void a(double d) {
                    if (cb.r(b.this.getTKContainer(), 100)) {
                        b.this.d(d);
                    }
                    by.a(new bi() { // from class: com.kwad.components.ad.interstitial.f.a.b.7.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            b.this.hf.NB();
                        }
                    }, null, 500L);
                }

                @Override // com.kwad.sdk.core.g.b
                public final void cd() {
                }
            });
        }
        this.hf.m(dD);
        this.hf.ca(getContext());
    }

    private com.kwad.components.core.webview.tachikoma.c eF() {
        return new com.kwad.components.core.webview.tachikoma.c() { // from class: com.kwad.components.ad.interstitial.f.a.b.14
            @Override // com.kwad.components.core.webview.tachikoma.c, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                com.kwad.components.core.webview.tachikoma.c.c cVar2 = new com.kwad.components.core.webview.tachikoma.c.c();
                cVar2.atE = com.kwad.components.ad.interstitial.d.a.dS();
                cVar.b(cVar2);
            }
        };
    }

    private e eG() {
        return new e() { // from class: com.kwad.components.ad.interstitial.f.a.b.15
            @Override // com.kwad.components.core.webview.tachikoma.e, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                com.kwad.components.core.webview.tachikoma.c.a aVar = new com.kwad.components.core.webview.tachikoma.c.a();
                aVar.atC = b.this.mp.mr ? 1 : 0;
                cVar.b(aVar);
            }
        };
    }

    private g eH() {
        l lVar = new l();
        lVar.atL = this.mp.mD;
        return new g(lVar);
    }

    private com.kwad.components.ad.h.a.a.a eI() {
        final com.kwad.components.ad.h.a.a.a aVar = new com.kwad.components.ad.h.a.a.a();
        this.mp.my.add(new c.d() { // from class: com.kwad.components.ad.interstitial.f.a.b.16
            @Override // com.kwad.components.ad.interstitial.f.c.d
            public final void ed() {
                aVar.fV();
            }
        });
        return aVar;
    }

    private bk eJ() {
        bk bkVar = new bk(getContext(), this.mp.mAdTemplate);
        bkVar.a(new bk.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.3
            @Override // com.kwad.components.core.webview.jshandler.bk.a
            public final boolean eO() {
                com.kwad.components.core.page.a.launch(b.this.getContext(), b.this.mp.mAdTemplate);
                b.this.mp.a(true, -1, null);
                by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.interstitial.f.a.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.ex();
                    }
                }, 0L);
                return false;
            }
        });
        return bkVar;
    }

    @NonNull
    private n eK() {
        return new n() { // from class: com.kwad.components.ad.interstitial.f.a.b.4
            @Override // com.kwad.components.core.webview.tachikoma.b.w, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull final com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                by.runOnUiThreadDelay(new bi() { // from class: com.kwad.components.ad.interstitial.f.a.b.4.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        com.kwad.components.core.webview.tachikoma.c.d dVar = new com.kwad.components.core.webview.tachikoma.c.d();
                        dVar.atF = aq.isWifiConnected(b.this.getContext()) || b.this.mp.bZ.isDataFlowAutoStart() || b.u(b.this.mp.mAdTemplate);
                        cVar.b(dVar);
                    }
                }, 0L);
            }
        };
    }

    @NonNull
    private ak eL() {
        return new ak(new ak.b() { // from class: com.kwad.components.ad.interstitial.f.a.b.5
            @Override // com.kwad.components.core.webview.jshandler.ak.b
            public final void a(final ak.a aVar) {
                if (b.this.mp.lc != null) {
                    b.this.mp.gc.post(new bi() { // from class: com.kwad.components.ad.interstitial.f.a.b.5.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            if (aVar.type == 0 && !b.this.mp.mr && !b.this.mp.f6455ms && com.kwad.components.ad.interstitial.g.a.e(b.this.mp)) {
                                b.this.mp.f6455ms = true;
                                com.kwad.components.ad.interstitial.c.b.K(b.this.getContext());
                                return;
                            }
                            b.this.eN();
                            c cVar = b.this.mp;
                            ak.a aVar2 = aVar;
                            cVar.a(aVar2.type == 3, aVar2.aqg, null);
                            b.this.ex();
                        }
                    });
                }
            }
        });
    }

    private x eM() {
        return new x() { // from class: com.kwad.components.ad.interstitial.f.a.b.6
            @Override // com.kwad.components.core.webview.jshandler.x
            public final void b(y yVar) {
                super.b(yVar);
                if (b.this.mp.mt || b.this.mp.kW == null) {
                    return;
                }
                b.this.mp.kW.onVideoPlayStart();
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void c(y yVar) {
                super.c(yVar);
                if (b.this.mp.mt || b.this.mp.kW == null) {
                    return;
                }
                b.this.mp.kW.onVideoPlayEnd();
            }

            @Override // com.kwad.components.core.webview.jshandler.x
            public final void d(y yVar) {
                super.d(yVar);
                b.this.mp.mAdTemplate.setmCurPlayTime(yVar.qT);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eN() {
        az azVar = this.iG;
        if (azVar != null) {
            azVar.yy();
            this.iG.yz();
        }
        com.kwad.components.ad.h.a.a.b bVar = this.nF;
        if (bVar != null) {
            bVar.fW();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ex() {
        c cVar = this.mp;
        if (cVar == null) {
            return;
        }
        com.kwad.components.ad.interstitial.d dVar = cVar.lc;
        if (dVar != null && a(dVar)) {
            this.mp.lc.dismiss();
        }
        try {
            KsInterstitialAd.AdInteractionListener adInteractionListener = this.mp.kW;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClosed();
            }
        } catch (Throwable th) {
            com.kwad.components.core.d.a.reportSdkCaughtException(th);
        }
    }

    private aq.a getOpenNewPageListener() {
        return new aq.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.8
            @Override // com.kwad.components.core.webview.jshandler.aq.a
            public final void a(com.kwad.components.core.webview.a.b bVar) {
                AdWebViewActivityProxy.launch(b.this.getContext(), new AdWebViewActivityProxy.a.C0726a().aW(bVar.title).aX(bVar.url).aQ(true).q(b.this.mp.mAdResultData).tZ());
            }
        };
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aA() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void aB() {
    }

    @Override // com.kwad.components.ad.interstitial.f.a.a, com.kwad.components.ad.interstitial.f.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        com.kwad.components.ad.interstitial.report.c.eU().B(this.mp.mAdTemplate);
        com.kwad.components.core.webview.tachikoma.f.g gVar = this.mp.mw;
        if (gVar != null) {
            gVar.a(getTkTemplateId(), 0L, 0L, 0L);
        }
        if (this.iG != null && this.mp.kU.af()) {
            this.nH = true;
            this.iG.yw();
            this.iG.yx();
        }
        this.mp.kU.a(this.fv);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final FrameLayout getTKContainer() {
        return this.dc;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_interstitial";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.ek(this.mp.mAdTemplate);
    }

    @Override // com.kwad.components.ad.interstitial.f.a.a, com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.ksad_tk_view);
        this.dc = frameLayout;
        frameLayout.setVisibility(0);
    }

    @Override // com.kwad.components.ad.interstitial.f.a.a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.nH = false;
        this.nI = false;
        by.b(getContext(), this.hh);
        d dVar = this.hf;
        if (dVar != null) {
            dVar.cb(getContext());
        }
        com.kwad.components.ad.interstitial.g.b bVar = this.mp.kU;
        if (bVar != null) {
            bVar.b(this.fv);
        }
        this.mp.b(this.mZ);
    }

    public static /* synthetic */ boolean b(b bVar, boolean z) {
        bVar.nI = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(double d) {
        this.mp.a(new c.C0654c(getContext()).m(true).c(d).L(2).a(this.mp.gc.getTouchCoords()).M(157));
        by.vibrate(getContext(), this.hh, nG);
    }

    public static boolean u(@NonNull AdTemplate adTemplate) {
        File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(com.kwad.sdk.core.response.b.a.M(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
        return cM != null && cM.exists();
    }

    public static /* synthetic */ boolean a(b bVar, boolean z) {
        bVar.nH = true;
        return true;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        this.dc.setVisibility(8);
        com.kwad.components.core.webview.tachikoma.f.g gVar = this.mp.mw;
        if (gVar != null) {
            getTkTemplateId();
            gVar.v(getTKReaderScene());
        }
    }

    @Override // com.kwad.components.ad.interstitial.f.a.a, com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        super.a(tVar, bVar);
        com.kwad.components.ad.h.a.a.b I = com.kwad.components.ad.h.a.a.b.I(this.mp.mAdTemplate);
        this.nF = I;
        if (I != null) {
            I.a(new b.InterfaceC0648b() { // from class: com.kwad.components.ad.interstitial.f.a.b.10
                @Override // com.kwad.components.ad.h.a.a.b.InterfaceC0648b
                public final void Q(int i) {
                    if (i == com.kwad.components.ad.h.a.a.b.qJ) {
                        b.this.mp.c(b.this.getContext(), b.this.mp.mAdTemplate);
                        b.this.mp.a(true, -1, null);
                    }
                    b.this.ex();
                }
            });
            tVar.c(this.nF);
            this.nF.au();
        }
        tVar.c(eL());
        tVar.c(new com.kwad.components.core.webview.jshandler.aq(getOpenNewPageListener()));
        if (com.kwad.sdk.core.response.b.b.dR(com.kwad.sdk.core.response.b.e.eM(this.mp.mAdTemplate))) {
            tVar.c(new bb(new bb.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.11
                @Override // com.kwad.components.core.webview.jshandler.bb.a
                public final void cL() {
                    b.this.cF();
                }
            }));
        }
        tVar.c(eK());
        tVar.c(eJ());
        tVar.c(eH());
        tVar.c(a(bVar));
        tVar.c(eM());
        tVar.c(eI());
        tVar.c(new q() { // from class: com.kwad.components.ad.interstitial.f.a.b.12
            @Override // com.kwad.components.core.webview.tachikoma.b.q, com.kwad.sdk.core.webview.c.a
            public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                super.a(str, cVar);
                com.kwad.components.core.t.n.i(b.this.getContext(), b.this.mp.mAdTemplate);
            }
        });
        this.nJ = eG();
        this.mp.a(this.mZ);
        tVar.c(this.nJ);
        tVar.c(new com.kwad.components.core.webview.tachikoma.b(new b.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.13
            @Override // com.kwad.components.core.webview.tachikoma.b.a
            public final void eP() {
                com.kwad.components.ad.interstitial.d.a.L(b.this.getContext());
            }
        }));
        tVar.c(eF());
    }

    @Override // com.kwad.components.ad.interstitial.f.a.a, com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        super.a(azVar);
        this.iG = azVar;
    }

    @NonNull
    private z a(com.kwad.sdk.core.webview.b bVar) {
        return new z(bVar, this.mp.mApkDownloadHelper, new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.2
            @Override // com.kwad.sdk.core.webview.d.a.a
            public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
                if (aVar != null) {
                    com.kwad.components.ad.interstitial.report.a.eQ().a(b.this.mp.mAdTemplate, aVar.bcj, aVar.mO);
                    b.this.mp.mr = true;
                    b.this.mp.c(aVar.bcj, aVar.mO);
                    if (b.this.mp.lc == null || !com.kwad.components.ad.interstitial.d.b.t(b.this.mp.mAdTemplate)) {
                        return;
                    }
                    b.this.mp.a(false, -1, b.this.mp.cx);
                    b.this.mp.lc.dismiss();
                    b.this.mp.aa();
                }
            }
        });
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float f;
        float f2;
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        FrameLayout frameLayout = this.dc;
        if (frameLayout != null) {
            f = frameLayout.getHeight();
            f2 = this.dc.getWidth();
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        if (f != 0.0f && f2 != 0.0f) {
            aVar.width = (int) ((f2 / bA) + 0.5f);
            aVar.height = (int) ((f / bA) + 0.5f);
        } else {
            aVar.width = (int) ((bt.getScreenWidth(getContext()) / bA) + 0.5f);
            aVar.height = (int) ((bt.getScreenHeight(getContext()) / bA) + 0.5f);
        }
    }

    @Override // com.kwad.components.ad.interstitial.f.a.a, com.kwad.components.core.webview.tachikoma.j
    public final void a(u uVar) {
        super.a(uVar);
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.mp.kW;
        if (adInteractionListener != null) {
            adInteractionListener.onSkippedAd();
        }
        c.a aVar = this.mp.mu;
        if (aVar != null) {
            aVar.a(-1L, -1L, false);
        }
    }

    private static boolean a(Dialog dialog) {
        Activity ownerActivity = dialog.getOwnerActivity();
        return (ownerActivity == null || ownerActivity.isFinishing()) ? false : true;
    }

    @Override // com.kwad.components.ad.interstitial.f.a.a, com.kwad.components.core.webview.tachikoma.j
    public final void a(WebCloseStatus webCloseStatus) {
        this.mp.a(webCloseStatus.closeType == 2, -1, null);
        ex();
    }
}
