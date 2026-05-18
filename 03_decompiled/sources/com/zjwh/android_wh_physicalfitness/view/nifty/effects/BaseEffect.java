package com.zjwh.android_wh_physicalfitness.view.nifty.effects;

import android.view.View;
import com.nineoldandroids.animation.AnimatorSet;
import com.nineoldandroids.view.ViewHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class BaseEffect {
    public static final int DURATION = 700;
    public long mDuration = DURATION;
    private AnimatorSet mAnimatorSet = new AnimatorSet();

    public abstract long getAnimDuration(long duration);

    public AnimatorSet getAnimatorSet() {
        return this.mAnimatorSet;
    }

    public long getDuration() {
        return getAnimDuration(this.mDuration);
    }

    public void in(View view) {
        reset(view);
        setInAnimation(view);
        this.mAnimatorSet.start();
    }

    public void out(View view) {
        reset(view);
        setOutAnimation(view);
        this.mAnimatorSet.start();
    }

    public void reset(View view) {
        ViewHelper.setPivotX(view, view.getWidth() / 2.0f);
        ViewHelper.setPivotY(view, view.getHeight() / 2.0f);
    }

    public BaseEffect setDuration(long duration) {
        this.mDuration = duration;
        return this;
    }

    public abstract void setInAnimation(View view);

    public abstract void setOutAnimation(View view);
}
