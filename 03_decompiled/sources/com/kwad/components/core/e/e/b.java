package com.kwad.components.core.e.e;

import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends Presenter {
    protected c QY;
    protected AdInfo mAdInfo;

    @Override // com.kwad.sdk.mvp.Presenter
    public void at() {
        super.at();
        c cVar = (c) Sr();
        this.QY = cVar;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(cVar.QX.getAdTemplate());
    }
}
