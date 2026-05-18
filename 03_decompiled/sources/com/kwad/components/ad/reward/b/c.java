package com.kwad.components.ad.reward.b;

import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.ad.reward.b.b;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.b implements b.a {
    private AdTemplate mAdTemplate;
    private boolean qk = false;

    private static boolean m(AdInfo adInfo) {
        AdProductInfo da = com.kwad.sdk.core.response.b.a.da(adInfo);
        return (!com.kwad.components.ad.reward.a.b.j(adInfo) || da == null || da.isCouponListEmpty()) ? false : true;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.mAdTemplate = this.tM.mAdTemplate;
    }

    @Override // com.kwad.components.ad.reward.b.b.a
    public final void ia() {
        this.tM.a(1, getContext(), 29, 1);
    }

    public final void showDialog() {
        com.kwad.sdk.core.d.c.d("RewardCouponDialogPresenter", "onBind hasShown : " + this.qk);
        if (this.qk) {
            return;
        }
        AdInfo eM = e.eM(this.mAdTemplate);
        ViewGroup viewGroup = (ViewGroup) this.tM.mRootContainer.findViewById(R.id.ksad_reward_order_coupon_list);
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        View view = viewGroup;
        if (childCount > 0) {
            view = viewGroup.getChildAt(0);
        }
        final int[] M = com.kwad.sdk.c.a.a.M(view);
        if (!m(eM) || M == null) {
            return;
        }
        view.post(new bi() { // from class: com.kwad.components.ad.reward.b.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.core.d.c.d("RewardCouponDialogPresenter", "targetView x: " + M[0] + ", y: " + M[1]);
                b.a(c.this.getActivity(), c.this.mAdTemplate, c.this, M);
                c.a(c.this, true);
            }
        });
    }

    public static /* synthetic */ boolean a(c cVar, boolean z) {
        cVar.qk = true;
        return true;
    }
}
