package com.kwad.components.ad.reward.presenter;

import android.view.ViewStub;
import android.widget.FrameLayout;
import com.kwad.components.ad.reward.RewardRenderResult;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b {
    private com.kwad.components.core.video.m jL = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.reward.presenter.a.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            a.this.tM.sH = j2;
        }
    };
    private DetailVideoView mDetailVideoView;

    public a(com.kwad.components.ad.reward.g gVar) {
        this.tM = gVar;
        this.mAdTemplate = gVar.mAdTemplate;
    }

    private boolean iA() {
        return com.kwad.sdk.core.response.b.e.O(this.mAdTemplate);
    }

    private boolean iz() {
        return com.kwad.sdk.core.response.b.e.m(this.mAdTemplate, com.kwad.components.ad.reward.a.b.l(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)));
    }

    private void n(com.kwad.components.ad.reward.g gVar) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        com.kwad.components.ad.reward.m.e eVar = gVar.sc;
        if (com.kwad.sdk.core.response.b.a.bh(eM)) {
            com.kwad.components.ad.reward.m.b bVar = new com.kwad.components.ad.reward.m.b(this.mAdTemplate);
            eVar.a(3, bVar);
            gVar.a(bVar);
        } else {
            com.kwad.components.ad.reward.m.d dVar = new com.kwad.components.ad.reward.m.d(gVar, this.mDetailVideoView);
            eVar.a(1, dVar);
            gVar.a(dVar);
        }
        eVar.a(this.jL);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        getContext();
        boolean z = !as.VD();
        if ((iz() || iA()) && z) {
            this.mDetailVideoView.setForce(true);
        }
        this.mDetailVideoView.g(true, com.kwad.sdk.core.config.e.Kt());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_native_container_stub);
        if (viewStub != null) {
            viewStub.inflate();
        }
        this.mDetailVideoView = (DetailVideoView) findViewById(R.id.ksad_video_player);
        n(this.tM);
        if (RewardRenderResult.DEFAULT.equals(this.tM.gZ())) {
            com.kwad.components.ad.reward.g.a(getContext(), this.tM, (FrameLayout) findViewById(R.id.ksad_reward_play_layout));
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        com.kwad.components.ad.reward.m.e eVar = this.tM.sc;
        if (eVar != null) {
            eVar.b(this.jL);
        }
    }
}
