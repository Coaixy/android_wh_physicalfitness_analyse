package com.byazt.ax;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 2069})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ShakeButton extends Button {
    public ValueAnimator st;

    public ShakeButton(Context context) {
        super(context);
    }

    private void st() {
        ValueAnimator valueAnimator = this.st;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.st.removeAllListeners();
            this.st.removeAllUpdateListeners();
            this.st = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.st = ofFloat;
        ofFloat.setDuration(1300L);
        this.st.setInterpolator(new LinearInterpolator());
        this.st.setRepeatCount(-1);
        this.st.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ax.ShakeButton.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float animatedFraction = valueAnimator2.getAnimatedFraction();
                ShakeButton.this.setRotation((float) ((1.0f - animatedFraction) * 6.0f * Math.cos(animatedFraction * 10.0f * 3.141592653589793d)));
            }
        });
        this.st.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.ax.ShakeButton.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                super.onAnimationEnd(animator);
                ShakeButton.this.setRotation(6.0f);
            }
        });
        this.st.start();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        st();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.st;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.st.removeAllListeners();
            this.st.removeAllUpdateListeners();
            this.st = null;
        }
    }
}
