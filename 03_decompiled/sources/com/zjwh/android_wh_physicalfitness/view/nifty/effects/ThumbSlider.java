package com.zjwh.android_wh_physicalfitness.view.nifty.effects;

import android.R;
import android.view.View;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.view.ViewHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ThumbSlider extends BaseEffect {
    long e;
    View iconView;
    long m;
    View msgView;
    long s;

    public ThumbSlider() {
        long j = this.mDuration;
        this.s = (j - 200) / 2;
        this.m = 200L;
        this.e = (j - 200) / 2;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public long getAnimDuration(long duration) {
        return (duration * 2) + 200;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setInAnimation(View view) {
        View findViewById = view.findViewById(R.id.icon);
        this.iconView = findViewById;
        if (findViewById != null) {
            View findViewById2 = view.findViewById(R.id.message);
            this.msgView = findViewById2;
            ViewHelper.setAlpha(findViewById2, 0.0f);
            ViewHelper.setPivotX(this.msgView, 0.0f);
            ViewHelper.setPivotY(this.msgView, 0.0f);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.msgView, "scaleX", 0.0f, 0.5f, 1.0f, 1.1f, 1.0f).setDuration(this.s * 2);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.msgView, "alpha", 1.0f).setDuration(this.s * 2);
            duration.setStartDelay(this.s + this.m);
            duration2.setStartDelay(this.s + this.m);
            getAnimatorSet().playTogether(ObjectAnimator.ofFloat(this.iconView, "scaleX", 0.0f, 0.5f, 1.0f, 0.9f, 1.0f, 1.2f, 1.0f).setDuration(this.s), ObjectAnimator.ofFloat(this.iconView, "scaleY", 0.0f, 0.5f, 1.0f, 1.2f, 1.0f, 0.9f, 1.0f).setDuration(this.s), duration, duration2);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect
    public void setOutAnimation(View view) {
        View findViewById = view.findViewById(R.id.icon);
        this.iconView = findViewById;
        if (findViewById != null) {
            this.msgView = view.findViewById(R.id.message);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.iconView, "scaleX", 1.0f, 1.2f, 1.0f, 0.9f, 1.0f, 0.5f, 0.0f).setDuration(this.e * 2);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.iconView, "scaleY", 1.0f, 0.9f, 1.0f, 1.2f, 1.0f, 0.5f, 0.0f).setDuration(this.e * 2);
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.iconView, "alpha", 1.0f, 0.0f).setDuration(this.e * 2);
            duration.setStartDelay(this.e + this.m);
            duration2.setStartDelay(this.e + this.m);
            duration3.setStartDelay(this.e + this.m);
            getAnimatorSet().playTogether(ObjectAnimator.ofFloat(this.msgView, "scaleX", 1.0f, 1.1f, 1.0f, 0.5f, 0.0f).setDuration(this.e), duration, duration2, duration3);
        }
    }
}
