package com.kwad.components.ad.reward.presenter.b;

import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.n.o;
import com.kwad.components.ad.reward.n.r;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.b implements com.kwad.components.ad.reward.presenter.platdetail.actionbar.a {

    /* renamed from: se, reason: collision with root package name */
    private RewardActionBarControl f6463se;
    private m wq = new m() { // from class: com.kwad.components.ad.reward.presenter.b.c.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            if (c.this.tM != null && c.this.tM.mAdTemplate != null && c.this.tM.mAdTemplate.mLiveDetailRewardFromAdLive != null) {
                c.this.tM.mAdTemplate.mLiveDetailRewardFromAdLive.hasRewardTime = j2 / 1000;
            }
            c.this.iM();
        }
    };

    @Nullable
    private o xM;

    /* JADX INFO: Access modifiers changed from: private */
    public void iM() {
        this.f6463se.Q(false);
    }

    @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.a
    public final void a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        g gVar = this.tM;
        this.f6463se = gVar.f6461se;
        gVar.sc.a(this.wq);
        AdTemplate adTemplate = this.tM.mAdTemplate;
        AdInfo eM = e.eM(adTemplate);
        if (com.kwad.sdk.core.response.b.a.cW(eM)) {
            if (this.xM == null) {
                this.xM = new o(this.tM);
            }
            this.xM.b(this.tM.mRootContainer, com.kwad.sdk.core.response.b.a.bj(eM));
            this.xM.b(r.ad(adTemplate));
            findViewById(R.id.ksad_reward_origin_live_root).setVisibility(8);
        }
        this.tM.f6461se.a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.wq);
        this.tM.f6461se.b(this);
        o oVar = this.xM;
        if (oVar != null) {
            oVar.onUnbind();
        }
    }
}
