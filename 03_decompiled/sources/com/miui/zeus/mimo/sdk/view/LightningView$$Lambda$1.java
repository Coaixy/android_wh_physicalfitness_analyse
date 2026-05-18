package com.miui.zeus.mimo.sdk.view;

import android.animation.ValueAnimator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final /* synthetic */ class LightningView$$Lambda$1 implements ValueAnimator.AnimatorUpdateListener {
    private final LightningView arg$1;

    private LightningView$$Lambda$1(LightningView lightningView) {
        this.arg$1 = lightningView;
    }

    public static ValueAnimator.AnimatorUpdateListener lambdaFactory$(LightningView lightningView) {
        return new LightningView$$Lambda$1(lightningView);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.arg$1.a(valueAnimator);
    }
}
