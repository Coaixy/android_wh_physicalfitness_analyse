package com.kwad.components.ad.interstitial;

import androidx.annotation.NonNull;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.response.model.AdResultData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    public static KsInterstitialAd f(@NonNull AdResultData adResultData) {
        int fe = com.kwad.sdk.core.response.b.e.fe(com.kwad.sdk.core.response.b.c.r(adResultData));
        return fe != 1 ? fe != 2 ? new b(adResultData) : new com.kwad.components.ad.interstitial.e.a(false, adResultData) : new com.kwad.components.ad.interstitial.e.a(true, adResultData);
    }
}
