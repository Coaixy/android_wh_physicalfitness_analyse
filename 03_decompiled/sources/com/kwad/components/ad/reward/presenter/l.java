package com.kwad.components.ad.reward.presenter;

import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.n.g;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l extends b implements com.kwad.components.ad.reward.presenter.platdetail.actionbar.a {

    /* renamed from: se, reason: collision with root package name */
    private RewardActionBarControl f6464se;

    @Nullable
    private com.kwad.components.ad.reward.n.g wk;
    private KsLogoView wm;

    @Nullable
    private com.kwad.components.ad.reward.n.l wn;
    private boolean wl = false;
    private com.kwad.components.core.video.m jL = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.reward.presenter.l.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            l.this.iM();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void iM() {
        if (this.wl) {
            return;
        }
        com.kwad.components.ad.reward.n.g gVar = this.wk;
        if (gVar == null) {
            this.f6464se.Q(false);
        } else {
            gVar.a(new g.a() { // from class: com.kwad.components.ad.reward.presenter.l.2
                @Override // com.kwad.components.ad.reward.n.g.a
                public final void iN() {
                    l.this.f6464se.Q(true);
                }
            }, 500L);
        }
        this.wl = true;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.reward.g gVar = this.tM;
        this.f6464se = gVar.f6461se;
        gVar.sc.a(this.jL);
        AdTemplate adTemplate = this.tM.mAdTemplate;
        boolean z = com.kwad.sdk.core.response.b.b.dP(adTemplate).displayWeakCard;
        this.tM.B(z);
        if (z) {
            if (this.wk == null) {
                this.wk = new com.kwad.components.ad.reward.n.g(this.tM);
            }
            this.wk.h((AdBaseFrameLayout) findViewById(R.id.ksad_root_container));
            this.wk.b(com.kwad.components.ad.reward.n.r.ad(adTemplate));
        }
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (com.kwad.sdk.core.response.b.a.cI(adTemplate)) {
            if (this.wn == null) {
                this.wn = new com.kwad.components.ad.reward.n.l(this.tM);
            }
            this.wn.j(this.tM.mRootContainer);
            this.wn.b(com.kwad.components.ad.reward.n.r.ad(adTemplate));
            com.kwad.components.ad.reward.presenter.platdetail.actionbar.d.a(getContext(), eM, this.wm, R.dimen.ksad_live_subscribe_card_logo_margin_bottom, false);
        }
        this.tM.f6461se.a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.wm = (KsLogoView) findViewById(R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.jL);
        this.tM.f6461se.b(this);
        com.kwad.components.ad.reward.n.l lVar = this.wn;
        if (lVar != null) {
            lVar.onUnbind();
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.a
    public final void a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
        com.kwad.components.ad.reward.n.l lVar = this.wn;
        if (lVar != null) {
            lVar.lA();
        }
    }
}
