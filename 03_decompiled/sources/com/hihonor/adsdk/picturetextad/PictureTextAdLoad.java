package com.hihonor.adsdk.picturetextad;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.IAdLoad;
import com.hihonor.adsdk.base.api.feed.PictureTextAdLoadListener;
import com.hihonor.adsdk.base.mediation.core.imp.AdManager;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class PictureTextAdLoad {
    private final IAdLoad<PictureTextAdLoadListener> adLoad;

    @Keep
    public static class Builder {
        private final IAdLoad<PictureTextAdLoadListener> adLoad = new AdManager(new e(), new c());

        public PictureTextAdLoad build() {
            return new PictureTextAdLoad(this);
        }

        public Builder setAdSlot(AdSlot adSlot) {
            this.adLoad.setAdSlot(adSlot);
            return this;
        }

        public Builder setPictureTextAdLoadListener(PictureTextAdLoadListener pictureTextAdLoadListener) {
            this.adLoad.setAdLoadListener(pictureTextAdLoadListener);
            return this;
        }
    }

    public void loadAd() {
        this.adLoad.loadAd();
    }

    private PictureTextAdLoad(Builder builder) {
        this.adLoad = builder.adLoad;
    }
}
