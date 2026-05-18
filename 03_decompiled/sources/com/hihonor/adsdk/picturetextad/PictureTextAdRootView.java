package com.hihonor.adsdk.picturetextad;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.api.feed.PictureTextExpressAd;
import com.hihonor.adsdk.base.widget.base.AdRootView;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class PictureTextAdRootView extends AdRootView<PictureTextExpressAdImpl> {
    public PictureTextAdRootView(Context context) {
        super(context);
    }

    public void setAd(PictureTextExpressAd pictureTextExpressAd) {
        if (pictureTextExpressAd instanceof PictureTextExpressAdImpl) {
            bindAd((PictureTextExpressAdImpl) pictureTextExpressAd);
            requestLayout();
        }
    }

    public PictureTextAdRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
