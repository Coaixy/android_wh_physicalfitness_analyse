package com.kwad.components.ad.reward.presenter;

import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {
    public static boolean z(com.kwad.components.ad.reward.g gVar) {
        com.kwad.components.core.playable.a aVar;
        AdTemplate adTemplate = gVar.mAdTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if ((com.kwad.sdk.core.response.b.a.bO(eM) && (aVar = gVar.sd) != null && aVar.vy()) || com.kwad.components.ad.reward.a.b.l(eM) || adTemplate.mXiaomiAppStoreDetailViewOpen) {
            return false;
        }
        if (com.kwad.components.ad.reward.a.b.hS()) {
            return true;
        }
        return com.kwad.sdk.core.response.b.a.aJ(eM) && com.kwad.sdk.core.response.b.a.ax(eM);
    }
}
