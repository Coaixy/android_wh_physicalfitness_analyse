package com.hihonor.adsdk.base.api.banner;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.api.BaseExpressAd;
import com.hihonor.adsdk.base.bean.BaseAdInfo;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface BannerExpressAd extends BaseExpressAd {
    void refresh();

    void setBaseAdInfo(BaseAdInfo baseAdInfo);

    void setHeight(int i);

    void setIntervalTime(long j);

    void setWidth(int i);
}
