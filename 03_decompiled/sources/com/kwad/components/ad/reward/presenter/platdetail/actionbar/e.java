package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kwad.components.ad.reward.n.n;
import com.kwad.components.ad.reward.n.r;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.t.m;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends com.kwad.components.ad.reward.presenter.b implements RewardActionBarControl.c {
    private ViewGroup mRootContainer;
    private KsLogoView wm;
    private n yO;
    private int yP;
    private FrameLayout.LayoutParams yQ;
    private n.a yR;

    public e(ViewGroup viewGroup, n.a aVar) {
        this.mRootContainer = viewGroup;
        this.yR = aVar;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.f6461se.a(this);
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
        this.yP = this.wm.getVisibility();
        this.yQ = d.a(getContext(), eM, this.wm, R.dimen.ksad_reward_order_logo_margin_bottom, !this.tM.sc.ln());
        n nVar = new n(this.mRootContainer, new com.kwad.components.ad.reward.n.a(getContext(), this.tM) { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.e.1
            @Override // com.kwad.components.ad.reward.n.a, com.kwad.components.ad.reward.n.b
            public final void jA() {
                e.this.tM.a(1, e.this.getContext(), 10, 2);
            }

            @Override // com.kwad.components.ad.reward.n.a, com.kwad.components.ad.reward.n.b
            public final void jz() {
                e.this.tM.a(1, e.this.getContext(), 10, 2);
            }
        });
        this.yO = nVar;
        nVar.a(this.yR);
        this.yO.b(r.ad(this.tM.mAdTemplate));
        m.a(new com.kwad.components.core.widget.e(), this.yO.hW());
    }

    @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.c
    public final void e(a aVar) {
        this.mRootContainer.setVisibility(0);
        RewardActionBarControl.a(aVar, this.mRootContainer, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_ORDER);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.wm = (KsLogoView) findViewById(R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.wm.setVisibility(this.yP);
        FrameLayout.LayoutParams layoutParams = this.yQ;
        if (layoutParams != null) {
            this.wm.setLayoutParams(layoutParams);
        }
    }
}
