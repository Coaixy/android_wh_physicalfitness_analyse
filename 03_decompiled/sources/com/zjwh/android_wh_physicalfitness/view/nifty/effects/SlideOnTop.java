package com.zjwh.android_wh_physicalfitness.view.nifty.effects;

import android.view.View;
import com.nineoldandroids.animation.ObjectAnimator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SlideOnTop extends BaseEffect {
    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public long getAnimDuration(long duration) {
        return duration;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setInAnimation(View view) {
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "translationY", -view.getWidth(), -10.0f, -20.0f, -5.0f, -10.0f, 0.0f).setDuration(this.mDuration));
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setOutAnimation(View view) {
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "translationY", 0.0f, -10.0f, -5.0f, -view.getWidth()).setDuration(this.mDuration));
    }
}
