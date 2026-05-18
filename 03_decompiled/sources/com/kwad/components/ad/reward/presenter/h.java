package com.kwad.components.ad.reward.presenter;

import android.text.TextUtils;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends b implements com.kwad.sdk.app.a {
    private AdInfo mAdInfo;

    @Override // com.kwad.sdk.app.a
    public final void T(String str) {
        if (TextUtils.equals(com.kwad.sdk.core.response.b.a.aC(this.mAdInfo), str)) {
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
            if (com.kwad.sdk.core.response.b.a.aS(eM) && com.kwad.sdk.core.response.b.a.aR(eM) == 1) {
                return;
            }
            com.kwad.components.ad.reward.e.b bVar = this.tM.sb;
            if (bVar != null) {
                bVar.onRewardVerify();
            }
            this.tM.sc.pause();
            this.tM.gR();
        }
    }

    @Override // com.kwad.sdk.app.a
    public final void U(String str) {
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
        com.kwad.sdk.app.b.HK().a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.app.b.HK().b(this);
    }
}
