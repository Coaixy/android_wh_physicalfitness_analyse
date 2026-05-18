package com.hihonor.adsdk.picturetextad;

import com.hihonor.adsdk.base.api.feed.PictureTextAdLoadListener;
import com.hihonor.adsdk.base.api.feed.PictureTextExpressAd;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class b extends com.hihonor.adsdk.base.mediation.core.imp.c<PictureTextExpressAd, a> {
    private static final String b = "NaManager";

    /* renamed from: a, reason: collision with root package name */
    private final PictureTextAdLoadListener f4981a;

    public b(PictureTextAdLoadListener pictureTextAdLoadListener) {
        this.f4981a = pictureTextAdLoadListener;
    }

    @Override // com.hihonor.adsdk.base.mediation.core.imp.c
    public void hnadsa(List<PictureTextExpressAd> list) {
        com.hihonor.adsdk.common.b.b.hnadsc(b, "#callBackSuccess", new Object[0]);
        if (this.f4981a != null) {
            hnadsa((List) list, false);
            this.f4981a.onAdLoaded(list);
        }
        d.a().a(this.hnadsa.getSlotId());
    }

    @Override // com.hihonor.adsdk.base.mediation.core.imp.c
    public int hnadsd() {
        return 2;
    }

    @Override // com.hihonor.adsdk.base.mediation.core.imp.c
    public void hnadsa(String str, String str2) {
        com.hihonor.adsdk.common.b.b.hnadsc(b, "callBackFail errorCode:" + str + "; errorMsg:" + str2, new Object[0]);
        if (this.f4981a != null) {
            hnadsb(str, str2);
            this.f4981a.onFailed(str, str2);
        }
        d.a().a(this.hnadsa.getSlotId());
    }
}
