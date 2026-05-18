package com.kwad.components.ad.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.core.e.a.h;
import com.kwad.components.core.proxy.g;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bx;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends g {
    private com.kwad.components.ad.interstitial.h.a kS;
    private boolean kT;
    private com.kwad.components.ad.interstitial.g.b kU;

    @NonNull
    private final KsAdVideoPlayConfig kV;
    private KsInterstitialAd.AdInteractionListener kW;
    private final com.kwad.components.core.widget.g kX;
    private final AdResultData mAdResultData;
    private final AdTemplate mAdTemplate;
    public long mStartRenderTime;
    private bx mTimerHelper;

    public d(@NonNull Activity activity, @NonNull AdResultData adResultData, KsVideoPlayConfig ksVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener) {
        super(activity);
        this.mStartRenderTime = -1L;
        this.kX = new com.kwad.components.core.widget.g() { // from class: com.kwad.components.ad.interstitial.d.1
            @Override // com.kwad.components.core.widget.g
            public final void k(boolean z) {
                if (d.this.kT) {
                    Activity activity2 = d.this.mActivity;
                    com.kwad.sdk.core.c.b.LQ();
                    if (activity2 == com.kwad.sdk.core.c.b.getCurrentActivity()) {
                        com.kwad.sdk.core.adlog.c.l(d.this.mAdTemplate, z ? 2 : 1);
                        d.this.dz();
                    }
                }
            }
        };
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        this.kW = adInteractionListener;
        this.kV = new KsAdVideoPlayConfig.Builder().videoSoundEnable(ksVideoPlayConfig != null && ksVideoPlayConfig.isVideoSoundEnable()).dataFlowAutoStart(com.kwad.components.ad.interstitial.b.b.dJ()).build();
        this.mAdResultData = adResultData;
        this.mAdTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
    }

    private void dA() {
        com.kwad.components.ad.interstitial.g.b bVar = new com.kwad.components.ad.interstitial.g.b(this.kS, 100);
        this.kU = bVar;
        bVar.a(new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.ad.interstitial.d.2
            @Override // com.kwad.sdk.core.j.c
            public final void bt() {
                d.this.getTimerHelper().WV();
            }

            @Override // com.kwad.sdk.core.j.c
            public final void bu() {
                d.this.getTimerHelper().WW();
            }
        });
        this.kU.zZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dz() {
        com.kwad.components.ad.interstitial.h.a bVar = e(this.mAdResultData) ? new com.kwad.components.ad.interstitial.aggregate.b(this.mContext) : new com.kwad.components.ad.interstitial.h.c(this.mContext);
        this.kS = bVar;
        bVar.a(this.mAdResultData, this, this.kV, this.kW, 0);
        this.Dz.removeAllViews();
        this.Dz.addView(this.kS);
        dA();
    }

    private static boolean e(AdResultData adResultData) {
        return com.kwad.sdk.core.response.b.c.u(adResultData);
    }

    @Override // com.kwad.components.core.proxy.g, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
            com.kwad.sdk.a.a.c.Hh().Hk();
            KsInterstitialAd.AdInteractionListener adInteractionListener = this.kW;
            if (adInteractionListener != null) {
                adInteractionListener.onPageDismiss();
            }
            com.kwad.components.ad.interstitial.h.a aVar = this.kS;
            if ((aVar instanceof com.kwad.components.ad.interstitial.h.c) && !((com.kwad.components.ad.interstitial.h.c) aVar).ff() && com.kwad.sdk.core.response.b.a.cX(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate))) {
                com.kwad.sdk.core.adlog.c.p(this.mAdTemplate, (int) Math.ceil(getTimerHelper().getTime() / 1000.0f));
            }
            h.pn();
            com.kwad.components.core.g.a.a(com.kwad.sdk.commercial.e.bw(this.mAdTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.g
    public final float dx() {
        return 0.0f;
    }

    @Override // com.kwad.components.core.proxy.g
    public final ViewGroup dy() {
        com.kwad.components.core.widget.f fVar = new com.kwad.components.core.widget.f(this.mContext);
        fVar.setOrientationChangeListener(this.kX);
        return fVar;
    }

    @Override // com.kwad.components.core.proxy.g
    public final int getLayoutId() {
        return 0;
    }

    public final bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            this.mTimerHelper = new bx();
        }
        return this.mTimerHelper;
    }

    @Override // com.kwad.components.core.proxy.g
    public final void h(View view) {
        h.a(getWindow());
        dz();
        com.kwad.components.ad.interstitial.report.c.eU().A(this.mAdTemplate);
        com.kwad.sdk.commercial.convert.c.cd(this.mAdTemplate);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (com.kwad.components.ad.interstitial.b.b.dN()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.kwad.components.ad.interstitial.g.b bVar = this.kU;
        if (bVar != null) {
            bVar.release();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.kT = z;
        com.kwad.components.ad.interstitial.h.a aVar = this.kS;
        if (aVar != null) {
            if (z) {
                aVar.dC();
            } else {
                aVar.dD();
            }
        }
    }

    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.kW = adInteractionListener;
        com.kwad.components.ad.interstitial.h.a aVar = this.kS;
        if (aVar != null) {
            aVar.setAdInteractionListener(adInteractionListener);
        }
    }
}
