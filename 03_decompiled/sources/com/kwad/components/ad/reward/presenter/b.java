package com.kwad.components.ad.reward.presenter;

import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends Presenter {
    public AdTemplate mAdTemplate;
    public com.kwad.components.ad.reward.g tM;

    @Override // com.kwad.sdk.mvp.Presenter
    public void at() {
        super.at();
        com.kwad.components.ad.reward.g gVar = (com.kwad.components.ad.reward.g) Sr();
        this.tM = gVar;
        this.mAdTemplate = gVar.mAdTemplate;
    }

    public final void iH() {
        this.tM.iH();
    }

    public final boolean iI() {
        return com.kwad.sdk.core.response.b.a.bh(com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate));
    }
}
