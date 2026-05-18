package com.kwad.components.ad.reward.presenter;

import androidx.annotation.Nullable;
import com.kwad.components.core.j.a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends b implements a.InterfaceC0720a {
    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        boolean LT = com.kwad.sdk.core.local.a.LT();
        com.kwad.sdk.core.d.c.d("RewardInnerAdLoadPresenter", "onBind localCheckResult: " + LT);
        SceneImpl sceneImpl = this.mAdTemplate.mAdScene;
        if (sceneImpl == null || !LT) {
            return;
        }
        com.kwad.components.core.j.a.a(sceneImpl, this);
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void e(@Nullable List<com.kwad.components.core.j.c> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.kwad.sdk.core.d.c.d("RewardInnerAdLoadPresenter", "onInnerAdLoad: " + list.size());
        AdTemplate adTemplate = list.get(0).getAdTemplate();
        boolean da = com.kwad.sdk.core.response.b.b.da(adTemplate);
        List<a.InterfaceC0720a> gY = this.tM.gY();
        if (da) {
            com.kwad.sdk.core.local.a.g(com.kwad.sdk.core.response.b.b.cX(adTemplate), com.kwad.sdk.core.response.b.b.cY(adTemplate));
            if (gY != null) {
                Iterator<a.InterfaceC0720a> it = gY.iterator();
                while (it.hasNext()) {
                    it.next().e(list);
                }
            }
        }
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void onError(int i, String str) {
        List<a.InterfaceC0720a> gY = this.tM.gY();
        if (gY != null) {
            Iterator<a.InterfaceC0720a> it = gY.iterator();
            while (it.hasNext()) {
                it.next().onError(i, str);
            }
        }
    }

    @Override // com.kwad.components.core.j.a.InterfaceC0720a
    public final void onRequestResult(int i) {
        List<a.InterfaceC0720a> gY = this.tM.gY();
        if (gY != null) {
            Iterator<a.InterfaceC0720a> it = gY.iterator();
            while (it.hasNext()) {
                it.next().onRequestResult(i);
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
