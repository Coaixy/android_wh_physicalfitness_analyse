package com.zjwh.android_wh_physicalfitness.view.nifty.effects;

import android.view.View;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.view.ViewHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Flip extends BaseEffect {
    long e;
    long s;

    public Flip() {
        long j = this.mDuration;
        this.s = j;
        this.e = j;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public long getAnimDuration(long duration) {
        return duration;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setInAnimation(View view) {
        ViewHelper.setPivotX(view, view.getWidth() / 2);
        ViewHelper.setPivotY(view, 0.0f);
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "rotationX", -90.0f, 0.0f).setDuration(this.s), ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration((this.s * 3) / 2));
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setOutAnimation(View view) {
        ViewHelper.setPivotX(view, view.getWidth() / 2);
        ViewHelper.setPivotY(view, 0.0f);
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "rotationX", 0.0f, -90.0f).setDuration(this.e), ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration((this.e * 3) / 2));
    }
}
