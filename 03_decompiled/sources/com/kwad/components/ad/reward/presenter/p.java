package com.kwad.components.ad.reward.presenter;

import androidx.annotation.Nullable;
import com.kwad.components.core.page.DownloadLandPageActivity;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p extends b {
    private com.kwad.components.core.playable.a sd;
    private PlayableSource wD;
    private final com.kwad.components.ad.reward.e.j wE = new com.kwad.components.ad.reward.e.k() { // from class: com.kwad.components.ad.reward.presenter.p.1
        @Override // com.kwad.components.ad.reward.e.k, com.kwad.components.ad.reward.e.j
        public final void a(PlayableSource playableSource, @Nullable com.kwad.components.ad.reward.e.n nVar) {
            p.this.wD = playableSource;
            if (p.this.sd != null && p.this.sd.vy()) {
                p.this.sd.e(playableSource);
                com.kwad.components.ad.reward.g gVar = p.this.tM;
                if (gVar != null) {
                    gVar.d(playableSource);
                    p.this.tM.C(true);
                    if (p.this.tM.sc.ln()) {
                        p.this.tM.sc.lo().pause();
                    }
                }
                com.kwad.components.ad.reward.a.gn().b(playableSource);
                return;
            }
            if (p.this.sd != null) {
                p.this.sd.iR();
            }
            if (nVar != null) {
                nVar.ik();
                com.kwad.sdk.core.d.c.d("RewardPlayablePresenter", "onEnterPlayable outer handled");
            } else if (com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(p.this.tM.mAdTemplate))) {
                DownloadLandPageActivity.launch(p.this.getActivity(), p.this.tM.mAdTemplate, true);
            }
        }

        @Override // com.kwad.components.ad.reward.e.k, com.kwad.components.ad.reward.e.j
        public final void dm() {
            p.this.sd.iR();
            com.kwad.components.ad.reward.g gVar = p.this.tM;
            if (gVar != null) {
                gVar.d((PlayableSource) null);
                if (p.this.tM.sc.ln()) {
                    p.this.tM.sc.lo().resume();
                }
            }
        }
    };

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.reward.g gVar = this.tM;
        com.kwad.components.core.playable.a aVar = gVar.sd;
        this.sd = aVar;
        if (aVar == null) {
            return;
        }
        aVar.a(gVar.mAdTemplate, gVar.mRootContainer, gVar.mApkDownloadHelper);
        com.kwad.components.ad.reward.monitor.d.a(this.tM.sr, "playable");
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
        com.kwad.components.ad.reward.g gVar2 = this.tM;
        com.kwad.components.ad.reward.monitor.d.a(gVar2.mAdTemplate, gVar2.sr, "playable", com.kwad.sdk.core.response.b.a.bV(eM));
        this.sd.vx();
        this.sd.a(new as.b() { // from class: com.kwad.components.ad.reward.presenter.p.2
            @Override // com.kwad.components.core.webview.jshandler.as.b
            public final void a(as.a aVar2) {
                if (aVar2.isSuccess()) {
                    return;
                }
                AdInfo eM2 = com.kwad.sdk.core.response.b.e.eM(p.this.tM.mAdTemplate);
                long loadTime = p.this.tM.sd.getLoadTime();
                if (loadTime == -1) {
                    return;
                }
                com.kwad.components.ad.reward.g gVar3 = p.this.tM;
                com.kwad.components.ad.reward.monitor.d.a(gVar3.mAdTemplate, gVar3.sr, "playable", com.kwad.sdk.core.response.b.a.bV(eM2), System.currentTimeMillis() - loadTime, 3);
            }
        });
        this.sd.a(new KsAdWebView.e() { // from class: com.kwad.components.ad.reward.presenter.p.3
            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageFinished() {
                AdInfo eM2 = com.kwad.sdk.core.response.b.e.eM(p.this.tM.mAdTemplate);
                long loadTime = p.this.tM.sd.getLoadTime();
                if (loadTime == -1) {
                    return;
                }
                com.kwad.components.ad.reward.monitor.d.a(p.this.tM.sr, "playable", com.kwad.sdk.core.response.b.a.bV(eM2), System.currentTimeMillis() - loadTime);
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onReceivedHttpError(int i, String str, String str2) {
                com.kwad.components.ad.reward.g gVar3 = p.this.tM;
                AdTemplate adTemplate = gVar3.mAdTemplate;
                com.kwad.components.ad.reward.monitor.d.a(adTemplate, gVar3.sr, "playable", com.kwad.sdk.core.response.b.a.bV(com.kwad.sdk.core.response.b.e.eM(adTemplate)), System.currentTimeMillis() - p.this.tM.sd.getLoadTime(), 2);
            }
        });
        com.kwad.components.ad.reward.a.gn().a(this.wE);
    }

    public final void e(@Nullable PlayableSource playableSource) {
        com.kwad.components.core.playable.a aVar = this.sd;
        if (aVar != null) {
            if (playableSource != null) {
                aVar.e(playableSource);
            } else {
                aVar.e(this.wD);
            }
        }
    }

    public final void iR() {
        com.kwad.components.core.playable.a aVar = this.sd;
        if (aVar != null) {
            aVar.iR();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ((KsAdWebView) findViewById(R.id.ksad_playable_webview)).setVisibility(4);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.core.playable.a aVar = this.sd;
        if (aVar == null) {
            return;
        }
        aVar.vw();
        this.sd.iR();
        com.kwad.components.ad.reward.a.gn().b(this.wE);
    }
}
