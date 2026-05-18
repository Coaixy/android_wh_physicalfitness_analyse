package com.kwad.components.ad.reward.presenter;

import com.kwad.components.offline.api.core.adlive.listener.AdLiveCallerContextListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k extends b {
    private final AdLiveCallerContextListener wh = new AdLiveCallerContextListener() { // from class: com.kwad.components.ad.reward.presenter.k.1
        @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveCallerContextListener
        public final boolean isCloseDialogShowing() {
            return com.kwad.components.ad.reward.g.b(k.this.tM);
        }
    };
    private final com.kwad.components.core.n.a.a wi = new com.kwad.components.core.n.a.b() { // from class: com.kwad.components.ad.reward.presenter.k.2
        @Override // com.kwad.components.core.n.a.b, com.kwad.components.core.n.a.a
        public final void c(com.kwad.components.core.proxy.f fVar) {
            super.c(fVar);
            if (k.this.tM.sc.ln()) {
                k.this.tM.sc.lo().onResume();
                if (com.kwad.components.core.t.a.aN(k.this.tM.mContext).wC()) {
                    k.this.tM.e(false, false);
                }
            }
        }

        @Override // com.kwad.components.core.n.a.b, com.kwad.components.core.n.a.a
        public final void d(com.kwad.components.core.proxy.f fVar) {
            super.d(fVar);
            if (k.this.tM.sc.ln()) {
                k.this.tM.sc.lo().onPause();
            }
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        if (this.tM.sc.ln()) {
            this.tM.sc.lo().registerAdLiveCallerContextListener(this.wh);
            this.tM.aaL.add(this.wi);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        if (this.tM.sc.ln()) {
            this.tM.sc.lo().unRegisterAdLiveCallerContextListener(this.wh);
            this.tM.aaL.remove(this.wi);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
