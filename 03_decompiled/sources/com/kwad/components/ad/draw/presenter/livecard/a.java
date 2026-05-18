package com.kwad.components.ad.draw.presenter.livecard;

import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveHandleClickListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.draw.b.a {
    private AdLiveHandleClickListener eh = new AdLiveHandleClickListener() { // from class: com.kwad.components.ad.draw.presenter.livecard.a.1
        @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveHandleClickListener
        public final void handleAdLiveClick(int i) {
            if (i == 1) {
                a.this.dG.a(1, a.this.getContext(), AdEventType.AD_INIT_FAIL, 1);
            } else if (i == 2) {
                a.this.dG.a(1, a.this.getContext(), 117, 2);
            }
        }
    };

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        IAdLiveOfflineView iAdLiveOfflineView = this.dG.dK;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.registerClickListener(this.eh);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        IAdLiveOfflineView iAdLiveOfflineView = this.dG.dK;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.unRegisterClickListener(this.eh);
        }
    }
}
