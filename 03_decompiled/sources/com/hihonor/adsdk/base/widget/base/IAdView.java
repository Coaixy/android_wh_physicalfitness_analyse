package com.hihonor.adsdk.base.widget.base;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.callback.DislikeItemClickListener;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface IAdView {
    void release();

    void setAdCloseView(AdFlagCloseView adFlagCloseView);

    void setDislikeItemClickListener(DislikeItemClickListener dislikeItemClickListener);
}
