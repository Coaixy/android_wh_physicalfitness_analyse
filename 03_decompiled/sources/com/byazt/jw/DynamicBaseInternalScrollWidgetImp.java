package com.byazt.jw;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.byazt.ft.dm;
import com.google.android.exoplayer2.ExoPlayer;

@com.byazt.od.st(st = {0, 1, 54, 1825})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicBaseInternalScrollWidgetImp extends DynamicBaseWidgetImp implements eb {
    public int g;
    public Runnable i;
    public ObjectAnimator ix;
    public boolean jf;
    public ObjectAnimator st;

    public DynamicBaseInternalScrollWidgetImp(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.g = 0;
        this.jf = false;
        this.i = new Runnable() { // from class: com.byazt.jw.DynamicBaseInternalScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicBaseInternalScrollWidgetImp.this.lg();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        final View childAt;
        final View childAt2 = getChildAt(this.g);
        int i = this.g;
        if (i == 0) {
            this.jf = false;
        }
        if (i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.g + 1)).getChildCount() <= 0) {
            this.jf = true;
            childAt = getChildAt(this.g - 1);
            this.st = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.mi + getChildAt(this.g).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.g + 1);
            this.st = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.mi + getChildAt(this.g).getWidth())) / 2);
        }
        this.st.setInterpolator(new LinearInterpolator());
        this.st.addListener(new Animator.AnimatorListener() { // from class: com.byazt.jw.DynamicBaseInternalScrollWidgetImp.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        if (this.jf) {
            this.ix = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.mi + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.ix = ObjectAnimator.ofFloat(childAt, "translationX", (this.mi + childAt.getWidth()) / 2, 0.0f);
        }
        this.ix.setInterpolator(new LinearInterpolator());
        this.ix.addListener(new Animator.AnimatorListener() { // from class: com.byazt.jw.DynamicBaseInternalScrollWidgetImp.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }
        });
        this.st.setDuration(500L);
        this.ix.setDuration(500L);
        this.st.start();
        this.ix.start();
        if (this.jf) {
            this.g--;
        } else {
            this.g++;
        }
        postDelayed(this.i, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // com.byazt.jw.DynamicBaseWidget, com.byazt.jw.eb
    public void ix() {
        removeCallbacks(this.i);
        ObjectAnimator objectAnimator = this.st;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.st.cancel();
        }
        ObjectAnimator objectAnimator2 = this.ix;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.ix.cancel();
        }
        super.ix();
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.dm - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.i, 2500L);
    }
}
