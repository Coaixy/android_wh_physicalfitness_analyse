package com.kwad.components.ad.c.c;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.ad.c.b.a;
import com.kwad.components.ad.c.g;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.request.j;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.components.core.widget.a;
import com.kwad.sdk.R;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.l;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends a {
    private com.kwad.components.ad.c.b.a cL;
    private com.kwad.components.ad.c.b.a cM;
    private FrameLayout cN;
    private boolean cO;
    private boolean cP;
    private boolean cQ;
    private long cR;
    private boolean cT;
    boolean cX;
    private long startTime;
    private Handler handler = new Handler();
    private boolean cS = false;
    private boolean cU = true;
    private bi cV = new bi() { // from class: com.kwad.components.ad.c.c.c.1
        @Override // com.kwad.sdk.utils.bi
        public final void doTask() {
            if (c.this.cU) {
                c.this.cR = System.currentTimeMillis() - c.this.startTime;
                if (!c.this.cP || (c.this.cR >= e.Kz() && com.kwad.sdk.core.response.b.a.dz(com.kwad.sdk.core.response.b.e.eM(c.this.cK.mAdTemplate)))) {
                    c.this.aw();
                    c.this.cQ = true;
                    c.b(c.this, true);
                    if (c.this.cR >= e.Kz()) {
                        c.this.startTime = System.currentTimeMillis();
                    }
                }
                if (com.kwad.sdk.core.response.b.a.dz(com.kwad.sdk.core.response.b.e.eM(c.this.cK.mAdTemplate))) {
                    c.this.handler.postDelayed(this, 1000L);
                }
            }
        }
    };
    private int cW = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public void au() {
        this.handler.removeCallbacksAndMessages(this.cV);
        this.handler.post(this.cV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        this.handler.removeCallbacksAndMessages(this.cV);
    }

    @Override // com.kwad.components.ad.c.c.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.cN = (FrameLayout) findViewById(R.id.ksad_banner_base_content);
        this.startTime = System.currentTimeMillis();
        au();
        b(this.cN);
    }

    public final void aw() {
        if (this.cQ || this.cK.bO.isEmpty()) {
            return;
        }
        try {
            com.kwad.components.ad.c.b.a aVar = new com.kwad.components.ad.c.b.a(getContext(), this.cK.bO.get(this.cW), new a.InterfaceC0638a() { // from class: com.kwad.components.ad.c.c.c.3
                @Override // com.kwad.components.ad.c.b.a.InterfaceC0638a
                public final void a(final int i, int i2, final AdTemplate adTemplate) {
                    a.C0705a a2 = new a.C0705a(c.this.getContext()).aF(adTemplate).ax(true).b(new d(adTemplate)).au(false).aD(i2).aC(i).a(new a.b() { // from class: com.kwad.components.ad.c.c.c.3.1
                        @Override // com.kwad.components.core.e.d.a.b
                        public final void onAdClicked() {
                            com.kwad.sdk.core.adlog.c.a aVar2 = new com.kwad.sdk.core.adlog.c.a();
                            a.C0779a c0779a = new a.C0779a();
                            aVar2.Ql = c0779a;
                            c0779a.templateId = "101";
                            aVar2.mO = i;
                            com.kwad.sdk.core.adlog.c.a(adTemplate, aVar2, (JSONObject) null);
                        }
                    });
                    com.kwad.components.core.e.d.a.a(a2);
                    if (com.kwad.components.core.e.d.a.c(a2)) {
                        return;
                    }
                    c.this.cK.Z();
                }

                @Override // com.kwad.components.ad.c.b.a.InterfaceC0638a
                public final void as() {
                    c.this.cK.c(0, "onMediaPlayError");
                }

                @Override // com.kwad.components.ad.c.b.a.InterfaceC0638a
                public final void d(AdTemplate adTemplate) {
                    if (!c.this.cS) {
                        try {
                            com.kwad.components.ad.c.b bVar = c.this.cK;
                            if (bVar.bP > 0) {
                                com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(bVar.mAdTemplate), 1, SystemClock.elapsedRealtime() - c.this.cK.bP);
                            }
                        } catch (Throwable th) {
                            ServiceProvider.reportSdkCaughtException(th);
                        }
                        c.d(c.this, true);
                    }
                    if (adTemplate.mPvReported) {
                        return;
                    }
                    com.kwad.sdk.core.adlog.c.b bVar2 = new com.kwad.sdk.core.adlog.c.b();
                    a.C0779a c0779a = new a.C0779a();
                    c0779a.templateId = "101";
                    c0779a.aKH = com.kwad.sdk.core.response.b.a.dz(com.kwad.sdk.core.response.b.e.eM(c.this.cK.mAdTemplate)) ? 1 : 2;
                    bVar2.b(c0779a);
                    com.kwad.components.core.t.b.wE().a(adTemplate, null, bVar2);
                    c.this.cK.Y();
                }

                @Override // com.kwad.components.ad.c.b.a.InterfaceC0638a
                public final void e(AdTemplate adTemplate) {
                    com.kwad.sdk.core.adlog.c.h(adTemplate, (JSONObject) null);
                    c.this.cK.aa();
                    c.this.cK.bL.removeAllViews();
                    c.this.handler.removeCallbacksAndMessages(null);
                    c.this.onDestroy();
                }
            });
            aVar.a(this.cK.bN);
            com.kwad.components.ad.c.b bVar = this.cK;
            bVar.b(bVar.bO.get(this.cW));
            if (this.cO) {
                this.cM = aVar;
                this.cN.addView(aVar);
                this.cM.ao();
                this.handler.postDelayed(new bi() { // from class: com.kwad.components.ad.c.c.c.5
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        if (c.this.cL != null) {
                            c.this.cN.removeView(c.this.cL);
                        }
                        c.this.cQ = false;
                    }
                }, 500L);
                this.cO = false;
            } else {
                this.cL = aVar;
                this.cN.addView(aVar);
                this.cL.ao();
                this.handler.postDelayed(new bi() { // from class: com.kwad.components.ad.c.c.c.4
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        if (c.this.cM != null) {
                            c.this.cN.removeView(c.this.cM);
                        }
                        c.this.cQ = false;
                    }
                }, 500L);
                this.cO = true;
            }
            int i = this.cW + 1;
            this.cW = i;
            if (i == this.cK.bO.size()) {
                ax();
                this.cW = 0;
            }
            if (!this.cX) {
                this.cX = true;
                return;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(aVar, "translationX", this.cN.getWidth(), 0.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        } catch (Exception e) {
            com.kwad.components.core.d.a.reportSdkCaughtException(e);
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
    }

    public final void ax() {
        SceneImpl covert = SceneImpl.covert(g.ca);
        covert.setBidResponse(null);
        covert.setBidResponseV2(null);
        com.kwad.sdk.commercial.convert.e.c(covert);
        boolean b = t.wT().b(covert, "loadBannerAd");
        covert.setAdStyle(5);
        KsAdLoadManager.M().a(new a.C0736a().e(new ImpInfo(covert)).aZ(b).a(new j() { // from class: com.kwad.components.ad.c.c.c.7
            @Override // com.kwad.components.core.request.j
            @WorkerThread
            public final void ai() {
            }
        }).a(new com.kwad.components.core.request.d() { // from class: com.kwad.components.ad.c.c.c.6
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.c
            public final void a(@NonNull AdResultData adResultData, boolean z) {
                c.this.cK.bO = adResultData.getAdTemplateList();
                if (c.this.cK.bO.isEmpty()) {
                    onError(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg);
                    l.as("bannerAd_", "数据为空");
                }
            }

            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
            public final void onError(int i, String str) {
                c.this.handler.postDelayed(new bi() { // from class: com.kwad.components.ad.c.c.c.6.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        if (c.this.cT) {
                            c.this.cQ = true;
                        } else {
                            c.this.ax();
                            c.e(c.this, true);
                        }
                    }
                }, e.Kz());
            }
        }).wc());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacksAndMessages(null);
    }

    public static /* synthetic */ boolean d(c cVar, boolean z) {
        cVar.cS = true;
        return true;
    }

    public static /* synthetic */ boolean e(c cVar, boolean z) {
        cVar.cT = true;
        return true;
    }

    public static /* synthetic */ boolean b(c cVar, boolean z) {
        cVar.cP = true;
        return true;
    }

    private void b(ViewGroup viewGroup) {
        if (e.Kb() || e.Ka() < 0.0f) {
            return;
        }
        com.kwad.components.core.widget.a aVar = new com.kwad.components.core.widget.a(viewGroup.getContext(), viewGroup);
        viewGroup.addView(aVar);
        aVar.setViewCallback(new a.InterfaceC0751a() { // from class: com.kwad.components.ad.c.c.c.2
            @Override // com.kwad.components.core.widget.a.InterfaceC0751a
            public final void ac() {
            }

            @Override // com.kwad.components.core.widget.a.InterfaceC0751a
            public final void ad() {
            }

            @Override // com.kwad.components.core.widget.a.InterfaceC0751a
            public final void ay() {
            }

            @Override // com.kwad.components.core.widget.a.InterfaceC0751a
            public final void c(View view) {
                c.this.au();
            }

            @Override // com.kwad.components.core.widget.a.InterfaceC0751a
            public final void onWindowFocusChanged(boolean z) {
                if (!z) {
                    c.this.cU = false;
                    c.this.av();
                } else {
                    c.this.cU = true;
                    c.this.startTime = System.currentTimeMillis() - c.this.cR;
                    c.this.au();
                }
            }
        });
        aVar.zL();
    }
}
