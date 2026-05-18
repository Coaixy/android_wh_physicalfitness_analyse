package com.kwad.components.ad.reward.e;

import com.kwad.components.ad.reward.monitor.RewardInteractionCallbackType;
import com.kwad.components.ad.reward.monitor.RewardMonitorInfo;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i extends c {
    private static String uW = "IS_FRAUD";
    private static String uX = "IS_FRAUD_ERROR_CODE";
    private AdTemplate mAdTemplate;
    private com.kwad.components.ad.reward.g tM;
    private String uU;
    private Map<String, Object> uV = new HashMap();

    private String getUniqueId() {
        return this.uU;
    }

    private KsRewardVideoAd.RewardAdInteractionListener ij() {
        return f.M(getUniqueId());
    }

    public final void Q(String str) {
        this.uU = str;
    }

    @Override // com.kwad.components.ad.reward.e.c, com.kwad.components.ad.reward.e.b
    public void cW() {
        super.cW();
        KsRewardVideoAd.RewardAdInteractionListener ij = ij();
        if (ij != null) {
            ij.onAdClicked();
        }
        com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.AD_CLICK, this.mAdTemplate, (com.kwad.sdk.g.a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.ad.reward.e.c, com.kwad.components.ad.reward.e.b
    public void i(boolean z) {
        super.i(z);
        KsRewardVideoAd.RewardAdInteractionListener ij = ij();
        if (ij != null) {
            ij.onPageDismiss();
        }
        com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.PAGE_DISMISS, this.mAdTemplate, (com.kwad.sdk.g.a<RewardMonitorInfo>) null);
    }

    public final boolean ii() {
        KsRewardVideoAd.RewardAdInteractionListener ij = ij();
        if (ij != null) {
            if (com.kwad.sdk.core.response.b.a.dm(com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate))) {
                this.uV.put(uW, Boolean.valueOf(this.tM.sz == 3));
                this.uV.put(uX, Integer.valueOf(this.tM.sA));
                com.kwad.components.ad.reward.g gVar = this.tM;
                com.kwad.components.ad.reward.monitor.d.d(gVar.mAdTemplate, gVar.sz, gVar.sA);
            }
            try {
                ij.onRewardVerify(this.uV);
            } catch (Throwable unused) {
            }
            ij.onRewardVerify();
        }
        com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.REWARD_VERIFY, this.mAdTemplate, (com.kwad.sdk.g.a<RewardMonitorInfo>) null);
        return ij != null;
    }

    @Override // com.kwad.components.ad.reward.e.c, com.kwad.components.ad.reward.e.b
    public void onRewardVerify() {
        super.onRewardVerify();
    }

    @Override // com.kwad.components.ad.reward.e.c, com.kwad.components.ad.reward.e.b
    public final void onVideoPlayEnd() {
        super.onVideoPlayEnd();
        KsRewardVideoAd.RewardAdInteractionListener ij = ij();
        if (ij != null) {
            ij.onVideoPlayEnd();
        }
        com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.VIDEO_PLAY_END, this.mAdTemplate, (com.kwad.sdk.g.a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.ad.reward.e.c, com.kwad.components.ad.reward.e.b
    public final void onVideoPlayError(int i, int i2) {
        super.onVideoPlayError(i, i2);
        KsRewardVideoAd.RewardAdInteractionListener ij = ij();
        if (ij != null) {
            ij.onVideoPlayError(i, i2);
        }
        com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.VIDEO_PLAY_ERROR, this.mAdTemplate, (com.kwad.sdk.g.a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.ad.reward.e.c, com.kwad.components.ad.reward.e.b
    public final void onVideoPlayStart() {
        super.onVideoPlayStart();
        KsRewardVideoAd.RewardAdInteractionListener ij = ij();
        if (ij != null) {
            ij.onVideoPlayStart();
        }
        com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.VIDEO_PLAY_START, this.mAdTemplate, (com.kwad.sdk.g.a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.ad.reward.e.c, com.kwad.components.ad.reward.e.b
    public final void onVideoSkipToEnd(long j) {
        super.onVideoSkipToEnd(j);
        try {
            KsRewardVideoAd.RewardAdInteractionListener ij = ij();
            if (ij != null) {
                ij.onVideoSkipToEnd(j);
            }
            com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.VIDEO_SKIP_TO_END, this.mAdTemplate, (com.kwad.sdk.g.a<RewardMonitorInfo>) null);
        } catch (Throwable unused) {
        }
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    public final void setCallerContext(com.kwad.components.ad.reward.g gVar) {
        this.tM = gVar;
    }

    public final boolean i(final int i, final int i2) {
        KsRewardVideoAd.RewardAdInteractionListener ij = ij();
        if (ij != null) {
            ij.onRewardStepVerify(i, i2);
        }
        com.kwad.components.ad.reward.monitor.d.a(true, (com.kwad.components.ad.reward.monitor.a) RewardInteractionCallbackType.REWARD_STEP_VERIFY, this.mAdTemplate, new com.kwad.sdk.g.a<RewardMonitorInfo>() { // from class: com.kwad.components.ad.reward.e.i.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.g.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(RewardMonitorInfo rewardMonitorInfo) {
                rewardMonitorInfo.setTaskType(i).setTaskStep(i2);
            }
        });
        return ij != null;
    }
}
