package com.kwad.components.ad.interstitial.e;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.kwad.components.ad.fullscreen.g;
import com.kwad.components.ad.interstitial.c;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdResultData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.b implements com.kwad.components.core.internal.api.a, KsInterstitialAd {
    private final boolean mg;
    private g mh;
    private com.kwad.components.ad.interstitial.b mi;

    @NonNull
    private final c mj;

    public a(boolean z, @NonNull AdResultData adResultData) {
        super(adResultData);
        this.mg = z;
        if (z) {
            this.mh = new g(adResultData);
        } else {
            this.mi = new com.kwad.components.ad.interstitial.b(adResultData);
        }
        this.mj = new c();
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.mj.a(adInteractionListener);
        if (this.mg) {
            this.mh.setFullScreenVideoAdInteractionListener(this.mj);
        } else {
            this.mi.setAdInteractionListener(this.mj);
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void showInterstitialAd(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        if (this.mg) {
            this.mh.showFullScreenVideoAd(activity, ksVideoPlayConfig);
        } else {
            this.mi.showInterstitialAd(activity, ksVideoPlayConfig);
        }
    }
}
