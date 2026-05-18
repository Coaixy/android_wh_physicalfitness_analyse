package com.hihonor.adsdk.interstitial.g;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.j.j;
import com.hihonor.adsdk.common.f.k;
import com.hihonor.adsdk.interstitial.R;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c extends a {
    private static final String o = "InterstitialTextAreaTemplateOne";

    @Override // com.hihonor.adsdk.interstitial.g.a
    public void a(Context context, BaseAd baseAd, boolean z, View view) {
        super.a(context, baseAd, z, view);
        view.setBackground(k.hnadsa(context, R.drawable.honor_ads_radius_bg_bottom));
    }

    @Override // com.hihonor.adsdk.interstitial.g.a
    public void a(FrameLayout frameLayout, View view) {
        int b;
        double ceil;
        super.a(frameLayout, view);
        if (Objects.isNull(this.b)) {
            com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize mBaseAd is null", new Object[0]);
            return;
        }
        float d = com.hihonor.adsdk.interstitial.e.d(this.b);
        if (j.hnadsl() && !j.hnadsj()) {
            com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize device is foldingScreenFull", new Object[0]);
            ceil = Math.ceil((((com.hihonor.adsdk.interstitial.e.a() * 80) / 100) - frameLayout.getHeight()) * d);
        } else if (j.hnadsf(HnAds.get().getContext())) {
            com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize device is pad", new Object[0]);
            ceil = Math.ceil((((com.hihonor.adsdk.interstitial.e.a() * 80) / 100) - frameLayout.getHeight()) * d);
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize device is phone", new Object[0]);
            b = (com.hihonor.adsdk.interstitial.e.b() * 80) / 100;
            b(frameLayout, b);
        }
        b = (int) ceil;
        b(frameLayout, b);
    }

    @Override // com.hihonor.adsdk.interstitial.g.a
    public int a(BaseAd baseAd) {
        if (com.hihonor.adsdk.interstitial.e.f(baseAd)) {
            return R.layout.honor_ads_interstitial_template_one_picture_text_download;
        }
        return R.layout.honor_ads_interstitial_template_one_picture_text_non_download;
    }

    @Override // com.hihonor.adsdk.interstitial.g.a
    public FrameLayout.LayoutParams a() {
        return super.a();
    }
}
