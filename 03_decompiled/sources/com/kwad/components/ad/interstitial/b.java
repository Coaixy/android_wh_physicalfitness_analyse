package com.kwad.components.ad.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.b implements com.kwad.components.core.internal.api.a, KsInterstitialAd {
    private com.kwad.components.core.internal.api.c bz;
    private c kO;
    private d kP;

    @NonNull
    private final AdResultData mAdResultData;

    @NonNull
    private final AdTemplate mAdTemplate;

    public b(@NonNull AdResultData adResultData) {
        super(adResultData);
        this.bz = new com.kwad.components.core.internal.api.c();
        this.mAdResultData = adResultData;
        this.mAdTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void setAdInteractionListener(@NonNull KsInterstitialAd.AdInteractionListener adInteractionListener) {
        if (this.kO == null) {
            this.kO = new c() { // from class: com.kwad.components.ad.interstitial.b.1
                @Override // com.kwad.components.ad.interstitial.c, com.kwad.components.ad.fullscreen.h
                public final void onAdShow() {
                    super.onAdShow();
                    com.kwad.components.ad.interstitial.report.a.eQ().v(b.this.mAdTemplate);
                    b.this.bz.h(b.this);
                }

                @Override // com.kwad.components.ad.interstitial.c, com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                public final void onPageDismiss() {
                    super.onPageDismiss();
                    com.kwad.components.ad.interstitial.report.a.eQ().w(b.this.mAdTemplate);
                    b.this.bz.i(b.this);
                }
            };
        }
        this.kO.a(adInteractionListener);
        d dVar = this.kP;
        if (dVar != null) {
            dVar.setAdInteractionListener(this.kO);
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void showInterstitialAd(Activity activity, @Nullable KsVideoPlayConfig ksVideoPlayConfig) {
        com.kwad.components.ad.interstitial.report.c.eU().y(this.mAdTemplate);
        if (com.kwad.sdk.core.config.e.Jm() && (activity == null || activity.isFinishing())) {
            com.kwad.sdk.core.c.b.LQ();
            activity = com.kwad.sdk.core.c.b.getCurrentActivity();
        }
        if (activity == null || activity.isFinishing()) {
            com.kwad.sdk.core.d.c.e("InterstitialAdControl", "showInterstitialAd activity must not be null");
            com.kwad.components.ad.interstitial.report.realtime.a.eY();
            com.kwad.components.ad.interstitial.report.realtime.a.G(this.mAdTemplate);
            com.kwad.components.ad.interstitial.report.c eU = com.kwad.components.ad.interstitial.report.c.eU();
            AdTemplate adTemplate = this.mAdTemplate;
            com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSw;
            eU.a(adTemplate, eVar.errorCode, eVar.msg);
            return;
        }
        if (!l.Gq().Fw()) {
            com.kwad.components.ad.interstitial.report.c eU2 = com.kwad.components.ad.interstitial.report.c.eU();
            AdTemplate adTemplate2 = this.mAdTemplate;
            com.kwad.sdk.core.network.e eVar2 = com.kwad.sdk.core.network.e.aSx;
            eU2.a(adTemplate2, eVar2.errorCode, eVar2.msg);
            com.kwad.sdk.core.d.c.e("InterstitialAdControl", "showInterstitialAd please init sdk first");
            return;
        }
        if (ksVideoPlayConfig == null) {
            ksVideoPlayConfig = new KsVideoPlayConfig.Builder().build();
        }
        com.kwad.sdk.commercial.convert.c.cc(this.mAdTemplate);
        this.mAdTemplate.adShowStartTimeStamp = SystemClock.elapsedRealtime();
        if (ksVideoPlayConfig.isVideoSoundEnable()) {
            this.mAdTemplate.mInitVoiceStatus = 2;
        } else {
            this.mAdTemplate.mInitVoiceStatus = 1;
        }
        com.kwad.sdk.a.a.c.Hh().bB(true);
        if (this.kP == null) {
            try {
                d dVar = new d(activity, this.mAdResultData, ksVideoPlayConfig, this.kO);
                this.kP = dVar;
                dVar.show();
                com.kwad.components.ad.interstitial.c.b.J(activity);
            } catch (Throwable th) {
                com.kwad.components.ad.interstitial.report.realtime.a.eY();
                com.kwad.components.ad.interstitial.report.realtime.a.a(th.getMessage(), this.mAdTemplate);
            }
            com.kwad.components.ad.interstitial.report.c.eU().z(this.mAdTemplate);
        }
    }
}
