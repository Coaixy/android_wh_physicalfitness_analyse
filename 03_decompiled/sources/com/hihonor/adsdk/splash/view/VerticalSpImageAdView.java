package com.hihonor.adsdk.splash.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.splash.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class VerticalSpImageAdView extends BaseSplashAdView {
    public VerticalSpImageAdView(Context context) {
        super(context);
    }

    @Override // com.hihonor.adsdk.splash.view.BaseSplashAdView
    public int getContentView() {
        return R.layout.honor_ads_view_splash_image_ad;
    }

    @Override // com.hihonor.adsdk.splash.view.BaseSplashAdView
    public void m() {
        BaseAd baseAd = this.f5028a;
        if (baseAd != null) {
            setImageView(baseAd);
        }
    }

    public VerticalSpImageAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VerticalSpImageAdView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
