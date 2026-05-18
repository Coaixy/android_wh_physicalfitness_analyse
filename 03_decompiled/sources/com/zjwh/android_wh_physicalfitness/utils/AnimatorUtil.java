package com.zjwh.android_wh_physicalfitness.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.os.Handler;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.zjwh.android_wh_physicalfitness.utils.AnimatorUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AnimatorUtil {
    private static AnimatorUtil animatorUtil;

    public static AnimatorUtil getInstance() {
        if (animatorUtil == null) {
            animatorUtil = new AnimatorUtil();
        }
        return animatorUtil;
    }

    public static ValueAnimator getValueAnimator(int min, int max, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator ofInt = ValueAnimator.ofInt(min, max);
        ofInt.setDuration(3000L);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.addUpdateListener(animatorUpdateListener);
        ofInt.setRepeatCount(-1);
        ofInt.setRepeatMode(2);
        ofInt.start();
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startScaleAnimator$0(View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setScaleX(floatValue);
        view.setScaleY(floatValue);
    }

    public static ObjectAnimator startAlphaAnimator(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.1f, 1.0f, 0.1f);
        ofFloat.setDuration(3000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(2);
        ofFloat.start();
        return ofFloat;
    }

    @TargetApi(21)
    public static void startCircularReveal(View view, int centerX, int centerY, float startRadius, float endRadius, Animator.AnimatorListener listener) {
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, centerX, centerY, startRadius, endRadius);
        createCircularReveal.setDuration(400L);
        createCircularReveal.setInterpolator(new AccelerateDecelerateInterpolator());
        createCircularReveal.addListener(listener);
        createCircularReveal.start();
    }

    public static AnimatorSet startHeartAnimator(View view, float scale) {
        return startHeartAnimator(view, scale, null);
    }

    public static void startScaleAnimator(final View view, float startScale, float endScale, int duration) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(startScale, endScale);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oOo00ooO
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimatorUtil.lambda$startScaleAnimator$0(view, valueAnimator);
            }
        });
        ofFloat.setDuration(duration);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.start();
    }

    public static void startTranslateAnimator(View view, float fromX, float toX) {
        TranslateAnimation translateAnimation = new TranslateAnimation(fromX, toX, 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        view.startAnimation(translateAnimation);
    }

    public static void startTranslateYAnimator(View view, int fromY, int toY, Runnable runnable) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, fromY, 1, toY);
        translateAnimation.setDuration(300L);
        view.startAnimation(translateAnimation);
        if (runnable != null) {
            new Handler().postDelayed(runnable, 300L);
        }
    }

    public void scaleViewAnimator(View view, int time, int count) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(time);
        scaleAnimation.setRepeatCount(count);
        scaleAnimation.setFillAfter(true);
        view.startAnimation(scaleAnimation);
    }

    public static AnimatorSet startHeartAnimator(View view, float scale, Runnable runnable) {
        return startHeartAnimator(view, scale, 300, runnable);
    }

    public static AnimatorSet startHeartAnimator(View view) {
        return startHeartAnimator(view, 1.125f);
    }

    public static AnimatorSet startHeartAnimator(View view, Runnable runnable) {
        return startHeartAnimator(view, 1.125f, runnable);
    }

    public static AnimatorSet startHeartAnimator(View view, float scale, int duration, Runnable runnable) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, scale, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, scale, 1.0f);
        long j = duration;
        animatorSet.setDuration(j);
        animatorSet.play(ofFloat).with(ofFloat2);
        animatorSet.start();
        if (runnable != null) {
            new Handler().postDelayed(runnable, j);
        }
        return animatorSet;
    }
}
