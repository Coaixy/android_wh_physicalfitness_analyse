package com.zjwh.android_wh_physicalfitness.view.nifty.effects;

import android.view.View;
import com.nineoldandroids.animation.ObjectAnimator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Scale extends BaseEffect {
    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public long getAnimDuration(long duration) {
        return duration;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setInAnimation(View view) {
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "translationY", (-view.getHeight()) / 2, 0.0f).setDuration(this.mDuration), ObjectAnimator.ofFloat(view, "scaleX", 0.3f, 0.5f, 1.0f).setDuration(this.mDuration), ObjectAnimator.ofFloat(view, "scaleY", 0.3f, 0.5f, 1.0f, 1.1f, 1.0f).setDuration(this.mDuration), ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration((this.mDuration * 3) / 2));
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setOutAnimation(View view) {
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "translationY", 0.0f, (-view.getHeight()) / 2).setDuration(this.mDuration), ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.5f, 0.0f).setDuration(this.mDuration), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.5f, 0.0f).setDuration(this.mDuration), ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration((this.mDuration * 3) / 2));
    }
}
