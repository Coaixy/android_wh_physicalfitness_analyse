package com.hihonor.adsdk.interstitial.f;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.BaseAdImpl;
import com.hihonor.adsdk.base.api.interstitial.InterstitialAdLoadListener;
import com.hihonor.adsdk.base.api.interstitial.InterstitialExpressAd;
import com.hihonor.adsdk.base.bean.BaseAdInfo;
import com.hihonor.adsdk.base.bean.BaseAdInfoResp;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.base.g.j.d.j1.f;
import com.hihonor.adsdk.base.j.c;
import com.hihonor.adsdk.common.f.a0;
import com.hihonor.adsdk.interstitial.InterstitialExpressAdImpl;
import com.hihonor.adsdk.interstitial.f.a;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a extends com.hihonor.adsdk.base.api.b<InterstitialAdLoadListener> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4974a = "InterstitialAdLoadImpl";

    private void a(final InterstitialExpressAd interstitialExpressAd) {
        a0.hnadsc(new Runnable() { // from class: wa1
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(interstitialExpressAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(InterstitialExpressAd interstitialExpressAd) {
        if (this.hnadsb != 0) {
            ((InterstitialAdLoadListener) this.hnadsb).onAdLoaded(interstitialExpressAd);
            this.hnadsb = null;
        }
    }

    @Override // com.hihonor.adsdk.base.api.b
    public void hnadsa(int i, String str, BaseAdInfoResp baseAdInfoResp) {
        Video video;
        BaseAdInfo hnadsb = hnadsb(baseAdInfoResp);
        a(new InterstitialExpressAdImpl(null, hnadsb));
        BaseAdImpl baseAdImpl = new BaseAdImpl(hnadsb);
        if (baseAdImpl.getSubType() == 14 && (video = baseAdImpl.getVideo()) != null) {
            hnadsc(video.getVideoUrl());
        }
        hnadsn();
        a(baseAdInfoResp, hnadsb.getAdId());
        AdSlot adSlot = this.hnadsa;
        hnadsa(baseAdInfoResp, adSlot != null ? adSlot.getDataType() : 0);
    }

    @Override // com.hihonor.adsdk.base.api.b
    public int hnadsb() {
        return 5;
    }

    @Override // com.hihonor.adsdk.base.api.b
    public boolean hnadsk() {
        com.hihonor.adsdk.common.b.b.hnadsc(f4974a, "isSupportPreCache: false", new Object[0]);
        return false;
    }

    private void a(BaseAdInfoResp baseAdInfoResp, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        String hnadsa = c.hnadsa(baseAdInfoResp);
        String hnadsb = c.hnadsb(baseAdInfoResp);
        com.hihonor.adsdk.base.bean.b hnadsb2 = hnadsb(hnadsa);
        new f(hnadsb2, arrayList, hnadsa, com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsb2, hnadsb)).hnadse();
    }
}
