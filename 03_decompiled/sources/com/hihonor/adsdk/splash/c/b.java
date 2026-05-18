package com.hihonor.adsdk.splash.c;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.BaseAdImpl;
import com.hihonor.adsdk.base.api.splash.SplashAdLoadListener;
import com.hihonor.adsdk.base.api.splash.SplashExpressAd;
import com.hihonor.adsdk.base.bean.BaseAdInfo;
import com.hihonor.adsdk.base.bean.BaseAdInfoResp;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.base.g.j.d.j1.f;
import com.hihonor.adsdk.base.j.c;
import com.hihonor.adsdk.common.f.a0;
import com.hihonor.adsdk.splash.SplashExpressAdImpl;
import com.hihonor.adsdk.splash.c.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends com.hihonor.adsdk.base.api.b<SplashAdLoadListener> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5027a = "SplashAdLoadImpl";

    private void a(final SplashExpressAd splashExpressAd) {
        a0.hnadsc(new Runnable() { // from class: uf1
            @Override // java.lang.Runnable
            public final void run() {
                b.this.b(splashExpressAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(SplashExpressAd splashExpressAd) {
        if (this.hnadsb != 0) {
            ((SplashAdLoadListener) this.hnadsb).onLoadSuccess(splashExpressAd);
            this.hnadsb = null;
        }
    }

    @Override // com.hihonor.adsdk.base.api.b
    public void hnadsa(int i, String str, BaseAdInfoResp baseAdInfoResp) {
        Video video;
        if (baseAdInfoResp == null || baseAdInfoResp.getList() == null || baseAdInfoResp.getList().size() < 1) {
            return;
        }
        BaseAdInfo hnadsb = hnadsb(baseAdInfoResp);
        SplashExpressAd splashExpressAdImpl = new SplashExpressAdImpl(hnadsb, baseAdInfoResp.isCachedData(), hnadsc());
        splashExpressAdImpl.setRenderType(this.hnadsa.getRenderType());
        a(splashExpressAdImpl);
        BaseAdImpl baseAdImpl = new BaseAdImpl(hnadsb);
        if ((baseAdImpl.getSubType() == 12 || baseAdImpl.getSubType() == 11) && (video = baseAdImpl.getVideo()) != null) {
            hnadsc(video.getVideoUrl());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(baseAdImpl.getAdId());
        a(baseAdInfoResp, arrayList);
        hnadsn();
        AdSlot adSlot = this.hnadsa;
        hnadsa(baseAdInfoResp, adSlot != null ? adSlot.getDataType() : 0);
    }

    @Override // com.hihonor.adsdk.base.api.b
    public int hnadsb() {
        return 3;
    }

    @Override // com.hihonor.adsdk.base.api.b
    public boolean hnadsk() {
        com.hihonor.adsdk.common.b.b.hnadsc(f5027a, "isSupportPreCache: true", new Object[0]);
        return true;
    }

    @Override // com.hihonor.adsdk.base.api.b, com.hihonor.adsdk.base.api.IAdLoad
    public void loadAd() {
        super.loadAd();
    }

    private void a(BaseAdInfoResp baseAdInfoResp, List<String> list) {
        String hnadsa = c.hnadsa(baseAdInfoResp);
        String hnadsb = c.hnadsb(baseAdInfoResp);
        com.hihonor.adsdk.base.bean.b hnadsb2 = hnadsb(hnadsa);
        new f(hnadsb2, list, hnadsa, com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsb2, hnadsb)).hnadse();
    }
}
