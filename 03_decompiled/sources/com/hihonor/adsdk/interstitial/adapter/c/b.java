package com.hihonor.adsdk.interstitial.adapter.c;

import android.app.Activity;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.j.j;
import com.hihonor.adsdk.common.video.AdVideoSize;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends a {
    private static final String F = "InterstitialVideoTemplateFourAdapter";

    private Boolean[] A() {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        return new Boolean[]{bool, bool, bool2, bool2};
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.c.a, com.hihonor.adsdk.interstitial.adapter.a
    public void a(BaseAd baseAd, Activity activity) {
        super.a(baseAd, activity);
        l();
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.c.a
    public void k() {
        super.k();
        r();
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.c.a
    public void n() {
        int b;
        int i;
        if (Objects.isNull(this.b)) {
            com.hihonor.adsdk.common.b.b.hnadsc(F, "initVideoLayout mContext is null", new Object[0]);
            return;
        }
        if (Objects.isNull(this.h)) {
            com.hihonor.adsdk.common.b.b.hnadsc(F, "initVideoLayout adPlayerView is null", new Object[0]);
            return;
        }
        if (Objects.isNull(this.i)) {
            com.hihonor.adsdk.common.b.b.hnadsc(F, "initVideoLayout mVideo is null", new Object[0]);
            return;
        }
        AdVideoSize adVideoSize = new AdVideoSize(this.i.getVideoWidth(), this.i.getVideoHeight());
        float e = com.hihonor.adsdk.interstitial.e.e(this.f4967a);
        this.h.setPlayerViewCornersByPortrait(12);
        this.h.setPartCornerRadius(A());
        if (j.hnadsl() && !j.hnadsj()) {
            com.hihonor.adsdk.common.b.b.hnadsc(F, "setAdVideoLayoutSize device is foldingScreenFull", new Object[0]);
            b = (com.hihonor.adsdk.interstitial.e.b() * 70) / 100;
            i = (int) (b / e);
            this.h.setVideoViewSize(adVideoSize, 1, b);
        } else if (j.hnadsf(HnAds.get().getContext())) {
            com.hihonor.adsdk.common.b.b.hnadsc(F, "setAdVideoLayoutSize device is pad", new Object[0]);
            b = (com.hihonor.adsdk.interstitial.e.b() * 60) / 100;
            i = (int) (b / e);
            this.h.setVideoViewSize(adVideoSize, 1, b);
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(F, "setAdVideoLayoutSize device is phone", new Object[0]);
            if (com.hihonor.adsdk.interstitial.e.h(this.f4967a)) {
                i = ((com.hihonor.adsdk.interstitial.e.a() * 4) / 5) - a();
                b = (int) (i * e);
                this.h.setVideoViewSize(adVideoSize, 2, i);
            } else {
                b = (com.hihonor.adsdk.interstitial.e.b() * 9) / 10;
                i = (int) (b / e);
                this.h.setVideoViewSize(adVideoSize, 1, b);
            }
        }
        a(this.d, b, i);
        j();
        c();
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.c.a
    public void x() {
        v();
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.c.a
    public void a(long j, long j2, long j3) {
        super.a(j, j2, j3);
        c(j, j2, j3);
    }
}
