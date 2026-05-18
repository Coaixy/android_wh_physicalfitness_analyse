package com.hihonor.adsdk.picturetextad;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.BaseAdImpl;
import com.hihonor.adsdk.base.api.feed.PictureTextAdLoadListener;
import com.hihonor.adsdk.base.api.feed.PictureTextExpressAd;
import com.hihonor.adsdk.base.bean.BaseAdInfo;
import com.hihonor.adsdk.base.bean.BaseAdInfoResp;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.common.f.a0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
final class e extends com.hihonor.adsdk.base.api.b<PictureTextAdLoadListener> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4985a = "PictureTextAdLoadImpl";

    private void a(final List<PictureTextExpressAd> list) {
        a0.hnadsc(new Runnable() { // from class: com.hihonor.adsdk.picturetextad.OooO00o
            @Override // java.lang.Runnable
            public final void run() {
                e.this.b(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list) {
        if (this.hnadsb != 0) {
            ((PictureTextAdLoadListener) this.hnadsb).onAdLoaded(list);
            this.hnadsb = null;
        }
    }

    @Override // com.hihonor.adsdk.base.api.b
    public void hnadsa(int i, String str, BaseAdInfoResp baseAdInfoResp) {
        Video video;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (BaseAdInfo baseAdInfo : baseAdInfoResp.getList()) {
            BaseAdImpl baseAdImpl = new BaseAdImpl(baseAdInfo);
            if ((baseAdImpl.getSubType() == 11 || baseAdImpl.getSubType() == 12) && (video = baseAdImpl.getVideo()) != null) {
                hnadsc(video.getVideoUrl());
            }
            PictureTextExpressAdImpl pictureTextExpressAdImpl = new PictureTextExpressAdImpl(baseAdInfo);
            pictureTextExpressAdImpl.setRenderType(this.hnadsa.getRenderType());
            arrayList.add(pictureTextExpressAdImpl);
            arrayList2.add(baseAdInfo.getAdId());
        }
        a(arrayList);
        a(baseAdInfoResp, arrayList2);
        hnadsn();
        AdSlot adSlot = this.hnadsa;
        hnadsa(baseAdInfoResp, adSlot != null ? adSlot.getDataType() : 0);
    }

    @Override // com.hihonor.adsdk.base.api.b
    public int hnadsb() {
        return 2;
    }

    @Override // com.hihonor.adsdk.base.api.b
    public boolean hnadsh() {
        return false;
    }

    @Override // com.hihonor.adsdk.base.api.b
    public boolean hnadsk() {
        com.hihonor.adsdk.common.b.b.hnadsc(f4985a, "isSupportPreCache: false", new Object[0]);
        return false;
    }

    private void a(BaseAdInfoResp baseAdInfoResp, List<String> list) {
        String hnadsa = com.hihonor.adsdk.base.j.c.hnadsa(baseAdInfoResp);
        String hnadsb = com.hihonor.adsdk.base.j.c.hnadsb(baseAdInfoResp);
        com.hihonor.adsdk.base.bean.b hnadsb2 = hnadsb(hnadsa);
        new com.hihonor.adsdk.base.g.j.d.j1.f(hnadsb2, list, hnadsa, com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsb2, hnadsb)).hnadse();
    }
}
