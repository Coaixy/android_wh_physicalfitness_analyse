package com.hihonor.adsdk.interstitial.g;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.j.j;
import com.hihonor.adsdk.common.f.k;
import com.hihonor.adsdk.common.f.u;
import com.hihonor.adsdk.interstitial.R;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e extends a {
    private static final String o = "InterstitialTextAreaTemplateTwo";

    @Override // com.hihonor.adsdk.interstitial.g.a
    public void a(Context context, BaseAd baseAd, boolean z, View view) {
        super.a(context, baseAd, z, view);
        if (u.hnadsk()) {
            view.setBackground(k.hnadsa(context, R.drawable.honor_ads_radius_bg_left));
        } else {
            view.setBackground(k.hnadsa(context, R.drawable.honor_ads_radius_bg_right));
        }
    }

    @Override // com.hihonor.adsdk.interstitial.g.a
    public void a(FrameLayout frameLayout, View view) {
        int b;
        float b2;
        float b3;
        super.a(frameLayout, view);
        if (Objects.isNull(this.b)) {
            com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize mBaseAd is null", new Object[0]);
            return;
        }
        float d = com.hihonor.adsdk.interstitial.e.d(this.b);
        if (j.hnadsl() && !j.hnadsj()) {
            com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize device is foldingScreenFull", new Object[0]);
            b = (((com.hihonor.adsdk.interstitial.e.b() * 90) / 100) * 25) / 100;
            b2 = com.hihonor.adsdk.interstitial.e.b() * 90.0f;
        } else {
            if (j.hnadsf(HnAds.get().getContext())) {
                com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize device is pad", new Object[0]);
                b = (((com.hihonor.adsdk.interstitial.e.b() * 90) / 100) * 30) / 100;
                b3 = ((com.hihonor.adsdk.interstitial.e.b() * 90.0f) / 100.0f) * 70.0f;
                int i = (int) ((b3 / 100.0f) / d);
                b(frameLayout, b);
                a(frameLayout, i);
            }
            com.hihonor.adsdk.common.b.b.hnadsc(o, "setAdTextAreaSize device is phone", new Object[0]);
            b = (((com.hihonor.adsdk.interstitial.e.b() * 85) / 100) * 25) / 100;
            b2 = com.hihonor.adsdk.interstitial.e.b() * 85.0f;
        }
        b3 = (b2 / 100.0f) * 75.0f;
        int i2 = (int) ((b3 / 100.0f) / d);
        b(frameLayout, b);
        a(frameLayout, i2);
    }

    @Override // com.hihonor.adsdk.interstitial.g.a
    public int a(BaseAd baseAd) {
        if (com.hihonor.adsdk.interstitial.e.f(baseAd)) {
            return R.layout.honor_ads_interstitial_template_two_or_three_picture_text_download;
        }
        return R.layout.honor_ads_interstitial_template_two_or_three_picture_text_non_download;
    }

    @Override // com.hihonor.adsdk.interstitial.g.a
    public FrameLayout.LayoutParams a() {
        return new FrameLayout.LayoutParams(-1, -1);
    }
}
