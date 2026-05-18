package com.github.florent37.viewanimator;

import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.github.florent37.viewanimator.AnimationListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.ArgbEvaluator;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.animation.ValueAnimator;
import com.nineoldandroids.view.ViewHelper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class AnimationBuilder {
    private final List<Animator> animatorList = new ArrayList();
    protected boolean nextValueWillBeDp = false;
    private final ViewAnimator viewAnimator;
    private final View[] views;
    protected boolean waitForHeight;

    public AnimationBuilder(ViewAnimator viewAnimator, View... viewArr) {
        this.viewAnimator = viewAnimator;
        this.views = viewArr;
    }

    public ViewAnimator accelerate() {
        return this.viewAnimator.interpolator(new AccelerateInterpolator());
    }

    public AnimationBuilder add(Animator animator) {
        this.animatorList.add(animator);
        return this;
    }

    public AnimationBuilder alpha(float... fArr) {
        return property("alpha", fArr);
    }

    public AnimationBuilder andAnimate(View... viewArr) {
        return this.viewAnimator.addAnimationBuilder(viewArr);
    }

    public AnimationBuilder backgroundColor(int... iArr) {
        for (View view : this.views) {
            ObjectAnimator ofInt = ObjectAnimator.ofInt(view, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, iArr);
            ofInt.setEvaluator(new ArgbEvaluator());
            this.animatorList.add(ofInt);
        }
        return this;
    }

    public List<Animator> createAnimators() {
        return this.animatorList;
    }

    public AnimationBuilder custom(final AnimationListener.Update update, float... fArr) {
        for (final View view : this.views) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(getValues(fArr));
            if (update != null) {
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.github.florent37.viewanimator.AnimationBuilder.1
                    @Override // com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        update.update(view, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                });
            }
            add(ofFloat);
        }
        return this;
    }

    public ViewAnimator descelerate() {
        return this.viewAnimator.interpolator(new DecelerateInterpolator());
    }

    public AnimationBuilder dp() {
        this.nextValueWillBeDp = true;
        return this;
    }

    public ViewAnimator duration(long j) {
        return this.viewAnimator.duration(j);
    }

    public float[] getValues(float... fArr) {
        if (!this.nextValueWillBeDp) {
            return fArr;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = toPx(fArr[i]);
        }
        return fArr2;
    }

    public View getView() {
        return this.views[0];
    }

    public View[] getViews() {
        return this.views;
    }

    public AnimationBuilder height(float... fArr) {
        return custom(new AnimationListener.Update() { // from class: com.github.florent37.viewanimator.AnimationBuilder.2
            @Override // com.github.florent37.viewanimator.AnimationListener.Update
            public void update(View view, float f) {
                view.getLayoutParams().height = (int) f;
                view.requestLayout();
            }
        }, fArr);
    }

    public ViewAnimator interpolator(Interpolator interpolator) {
        return this.viewAnimator.interpolator(interpolator);
    }

    public boolean isWaitForHeight() {
        return this.waitForHeight;
    }

    public ViewAnimator onEnd(AnimationListener.Stop stop) {
        return onStop(stop);
    }

    public ViewAnimator onStart(AnimationListener.Start start) {
        return this.viewAnimator.onStart(start);
    }

    public ViewAnimator onStop(AnimationListener.Stop stop) {
        return this.viewAnimator.onStop(stop);
    }

    public AnimationBuilder pivotX(float f) {
        for (View view : this.views) {
            ViewHelper.setPivotX(view, f);
        }
        return this;
    }

    public AnimationBuilder pivotY(float f) {
        for (View view : this.views) {
            ViewHelper.setPivotY(view, f);
        }
        return this;
    }

    public AnimationBuilder property(String str, float... fArr) {
        for (View view : this.views) {
            this.animatorList.add(ObjectAnimator.ofFloat(view, str, getValues(fArr)));
        }
        return this;
    }

    public AnimationBuilder rotation(float... fArr) {
        return property("rotation", fArr);
    }

    public AnimationBuilder rotationX(float... fArr) {
        return property("rotationX", fArr);
    }

    public AnimationBuilder rotationY(float... fArr) {
        return property("rotationY", fArr);
    }

    public AnimationBuilder scale(float... fArr) {
        scaleX(fArr);
        scaleY(fArr);
        return this;
    }

    public AnimationBuilder scaleX(float... fArr) {
        return property("scaleX", fArr);
    }

    public AnimationBuilder scaleY(float... fArr) {
        return property("scaleY", fArr);
    }

    public ViewAnimator start() {
        return this.viewAnimator.start();
    }

    public ViewAnimator startDelay(long j) {
        return this.viewAnimator.startDelay(j);
    }

    public AnimationBuilder textColor(int... iArr) {
        for (View view : this.views) {
            if (view instanceof TextView) {
                ObjectAnimator ofInt = ObjectAnimator.ofInt(view, "textColor", iArr);
                ofInt.setEvaluator(new ArgbEvaluator());
                this.animatorList.add(ofInt);
            }
        }
        return this;
    }

    public AnimationBuilder thenAnimate(View... viewArr) {
        return this.viewAnimator.thenAnimate(viewArr);
    }

    public float toDp(float f) {
        return f / this.views[0].getContext().getResources().getDisplayMetrics().density;
    }

    public float toPx(float f) {
        return f * this.views[0].getContext().getResources().getDisplayMetrics().density;
    }

    public AnimationBuilder translationX(float... fArr) {
        return property("translationX", fArr);
    }

    public AnimationBuilder translationY(float... fArr) {
        return property("translationY", fArr);
    }

    public AnimationBuilder waitForHeight() {
        this.waitForHeight = true;
        return this;
    }

    public AnimationBuilder width(float... fArr) {
        return custom(new AnimationListener.Update() { // from class: com.github.florent37.viewanimator.AnimationBuilder.3
            @Override // com.github.florent37.viewanimator.AnimationListener.Update
            public void update(View view, float f) {
                view.getLayoutParams().width = (int) f;
                view.requestLayout();
            }
        }, fArr);
    }
}
