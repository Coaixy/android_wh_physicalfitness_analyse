package com.hihonor.adsdk.banner.api;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.api.banner.BannerExpressAd;
import com.hihonor.adsdk.base.widget.base.AdRootView;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class BannerAdRootView extends AdRootView<BannerExpressAdImpl> {
    public BannerAdRootView(Context context) {
        super(context);
    }

    @Override // com.hihonor.adsdk.base.widget.base.AdRootView, com.hihonor.adsdk.base.widget.base.BaseAdView
    public void initView() {
    }

    public void setAd(BannerExpressAd bannerExpressAd) {
        if (bannerExpressAd instanceof BannerExpressAdImpl) {
            bindAd((BannerExpressAdImpl) bannerExpressAd);
            requestLayout();
        }
    }

    public BannerAdRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
