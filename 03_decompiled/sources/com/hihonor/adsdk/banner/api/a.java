package com.hihonor.adsdk.banner.api;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.BaseAdImpl;
import com.hihonor.adsdk.base.api.banner.BannerAdLoadListener;
import com.hihonor.adsdk.base.api.banner.BannerExpressAd;
import com.hihonor.adsdk.base.bean.BaseAdInfo;
import com.hihonor.adsdk.base.bean.BaseAdInfoResp;
import com.hihonor.adsdk.common.f.a0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class a extends com.hihonor.adsdk.base.api.b<BannerAdLoadListener> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4935a = "BannerAdLoadImpl";

    private void a(final BannerExpressAd bannerExpressAd) {
        a0.hnadsc(new Runnable() { // from class: com.hihonor.adsdk.banner.api.OooO00o
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(bannerExpressAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(BannerExpressAd bannerExpressAd) {
        if (this.hnadsb != 0) {
            ((BannerAdLoadListener) this.hnadsb).onLoadSuccess(bannerExpressAd);
            this.hnadsb = null;
        }
    }

    @Override // com.hihonor.adsdk.base.api.b
    public void hnadsa(int i, String str, BaseAdInfoResp baseAdInfoResp) {
        BannerExpressAd bannerExpressAdImpl;
        com.hihonor.adsdk.common.b.b.hnadsa(f4935a, (Object) ("onAdLoaded#errorCode=" + i));
        if (baseAdInfoResp == null || baseAdInfoResp.getList() == null || baseAdInfoResp.getList().size() < 1) {
            return;
        }
        BaseAdInfo hnadsb = hnadsb(baseAdInfoResp);
        ArrayList arrayList = new ArrayList();
        if (a()) {
            com.hihonor.adsdk.common.b.b.hnadsc(f4935a, "轮播请求", new Object[0]);
            bannerExpressAdImpl = c.a().a(this.hnadsa.getSlotId());
            if (bannerExpressAdImpl == null) {
                com.hihonor.adsdk.common.b.b.hnadse(f4935a, "bannerExpressAd == null", new Object[0]);
                return;
            } else {
                bannerExpressAdImpl.setBaseAdInfo(hnadsb);
                if (hnadsb.getIsCarousel() != 1) {
                    c.a().b(this.hnadsa.getSlotId(), bannerExpressAdImpl);
                }
            }
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(f4935a, "首次请求", new Object[0]);
            bannerExpressAdImpl = new BannerExpressAdImpl(hnadsb);
            bannerExpressAdImpl.setRenderType(this.hnadsa.getRenderType());
            bannerExpressAdImpl.setWidth(this.hnadsa.getWidth());
            bannerExpressAdImpl.setHeight(this.hnadsa.getHeight());
            arrayList.add(new BaseAdImpl(hnadsb).getAdId());
            if (hnadsb.getIsCarousel() == 1) {
                com.hihonor.adsdk.common.b.b.hnadsc(f4935a, "需要轮播，记录对应的信息", new Object[0]);
                c.a().a(this.hnadsa.getSlotId(), this.hnadsa);
                c.a().a(this.hnadsa.getSlotId(), bannerExpressAdImpl);
            }
        }
        a(bannerExpressAdImpl);
        hnadsn();
        a(baseAdInfoResp, arrayList);
        AdSlot adSlot = this.hnadsa;
        hnadsa(baseAdInfoResp, adSlot != null ? adSlot.getDataType() : 0);
    }

    @Override // com.hihonor.adsdk.base.api.b
    public int hnadsb() {
        return 1;
    }

    @Override // com.hihonor.adsdk.base.api.b
    public boolean hnadsk() {
        com.hihonor.adsdk.common.b.b.hnadsc(f4935a, "isSupportPreCache: false", new Object[0]);
        return false;
    }

    private void a(BaseAdInfoResp baseAdInfoResp, List<String> list) {
        String hnadsa = com.hihonor.adsdk.base.j.c.hnadsa(baseAdInfoResp);
        String hnadsb = com.hihonor.adsdk.base.j.c.hnadsb(baseAdInfoResp);
        com.hihonor.adsdk.base.bean.b hnadsb2 = hnadsb(hnadsa);
        new com.hihonor.adsdk.base.g.j.d.j1.f(hnadsb2, list, hnadsa, com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsb2, hnadsb)).hnadse();
    }

    private boolean a() {
        AdSlot adSlot = this.hnadsa;
        return adSlot != null && com.hihonor.adsdk.base.b.hnadsa(adSlot) == 1;
    }

    @Override // com.hihonor.adsdk.base.api.b
    public void hnadsa(String str, String str2, boolean z) {
        super.hnadsa(str, str2, z);
        com.hihonor.adsdk.common.b.b.hnadsc(f4935a, "onFail", new Object[0]);
        if (a()) {
            BannerExpressAd a2 = c.a().a(this.hnadsa.getSlotId());
            if (a2 == null) {
                com.hihonor.adsdk.common.b.b.hnadse(f4935a, "bannerExpressAd == null", new Object[0]);
                return;
            }
            BannerView bannerView = (BannerView) a2.getExpressAdView();
            if (bannerView == null) {
                com.hihonor.adsdk.common.b.b.hnadse(f4935a, "bannerView is null", new Object[0]);
            } else {
                bannerView.c();
            }
        }
    }
}
