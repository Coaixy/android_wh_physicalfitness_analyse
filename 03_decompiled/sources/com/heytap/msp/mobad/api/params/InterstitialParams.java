package com.heytap.msp.mobad.api.params;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class InterstitialParams {
    public final InterstitialScene interstitialScene;

    public static class Builder {
        private InterstitialScene interstitialScene;

        public InterstitialParams build() {
            return new InterstitialParams(this);
        }

        public Builder scene(InterstitialScene interstitialScene) {
            this.interstitialScene = interstitialScene;
            return this;
        }
    }

    public enum InterstitialScene {
        NORMAL,
        INSTANT_EXIT
    }

    public InterstitialParams(Builder builder) {
        this.interstitialScene = builder.interstitialScene;
    }
}
