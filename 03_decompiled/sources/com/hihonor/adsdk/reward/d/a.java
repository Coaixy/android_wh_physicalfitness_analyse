package com.hihonor.adsdk.reward.d;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.BaseAdImpl;
import com.hihonor.adsdk.base.api.reward.RewardAdLoadListener;
import com.hihonor.adsdk.base.api.reward.RewardExpressAd;
import com.hihonor.adsdk.base.bean.BaseAdInfo;
import com.hihonor.adsdk.base.bean.BaseAdInfoResp;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.base.g.j.d.j1.f;
import com.hihonor.adsdk.base.j.c;
import com.hihonor.adsdk.common.f.a0;
import com.hihonor.adsdk.reward.RewardExpressAdImpl;
import com.hihonor.adsdk.reward.d.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends com.hihonor.adsdk.base.api.b<RewardAdLoadListener> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5002a = "RewardAdLoadImpl";

    private void a(final RewardExpressAd rewardExpressAd) {
        a0.hnadsc(new Runnable() { // from class: za1
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(rewardExpressAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(RewardExpressAd rewardExpressAd) {
        if (this.hnadsb != 0) {
            ((RewardAdLoadListener) this.hnadsb).onLoadSuccess(rewardExpressAd);
            this.hnadsb = null;
        }
    }

    @Override // com.hihonor.adsdk.base.api.b
    public void hnadsa(int i, String str, BaseAdInfoResp baseAdInfoResp) {
        String str2;
        double d;
        Video video;
        if (baseAdInfoResp == null || baseAdInfoResp.getList() == null || baseAdInfoResp.getList().size() < 1) {
            return;
        }
        BaseAdInfo hnadsb = hnadsb(baseAdInfoResp);
        BaseAdImpl baseAdImpl = new BaseAdImpl(hnadsb);
        if (baseAdImpl.getSubType() == 13 && (video = baseAdImpl.getVideo()) != null) {
            hnadsc(video.getVideoUrl());
        }
        ArrayList arrayList = new ArrayList();
        AdSlot adSlot = this.hnadsa;
        if (adSlot != null) {
            str2 = adSlot.getRewardName();
            d = this.hnadsa.getRewardAmount();
        } else {
            str2 = "";
            d = 0.0d;
        }
        a(new RewardExpressAdImpl(null, hnadsb, d, str2));
        arrayList.add(hnadsb.getAdId());
        a(baseAdInfoResp, arrayList);
        hnadsn();
        AdSlot adSlot2 = this.hnadsa;
        hnadsa(baseAdInfoResp, adSlot2 != null ? adSlot2.getDataType() : 0);
    }

    @Override // com.hihonor.adsdk.base.api.b
    public int hnadsb() {
        return 4;
    }

    @Override // com.hihonor.adsdk.base.api.b
    public boolean hnadsk() {
        com.hihonor.adsdk.common.b.b.hnadsc(f5002a, "isSupportPreCache: false", new Object[0]);
        return false;
    }

    private void a(BaseAdInfoResp baseAdInfoResp, List<String> list) {
        String hnadsa = c.hnadsa(baseAdInfoResp);
        String hnadsb = c.hnadsb(baseAdInfoResp);
        com.hihonor.adsdk.base.bean.b hnadsb2 = hnadsb(hnadsa);
        new f(hnadsb2, list, hnadsa, com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsb2, hnadsb)).hnadse();
    }
}
