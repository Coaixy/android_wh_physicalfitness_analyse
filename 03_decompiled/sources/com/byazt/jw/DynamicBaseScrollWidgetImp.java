package com.byazt.jw;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.byazt.ft.dm;
import com.google.android.exoplayer2.ExoPlayer;

@com.byazt.od.st(st = {0, 1, 54, 1942})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicBaseScrollWidgetImp extends DynamicBaseWidgetImp implements eb {
    public int g;
    public ObjectAnimator ix;
    public Runnable jf;
    public ObjectAnimator st;

    public DynamicBaseScrollWidgetImp(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.g = 0;
        this.jf = new Runnable() { // from class: com.byazt.jw.DynamicBaseScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicBaseScrollWidgetImp.this.lg();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        final View childAt = getChildAt(this.g);
        final View childAt2 = getChildAt((this.g + 1) % getChildCount());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(this.dm + getChildAt(this.g).getHeight())) / 2);
        this.st = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.st.addListener(new Animator.AnimatorListener() { // from class: com.byazt.jw.DynamicBaseScrollWidgetImp.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (this.dm + childAt2.getHeight()) / 2, 0.0f);
        this.ix = ofFloat2;
        ofFloat2.setInterpolator(new LinearInterpolator());
        this.ix.addListener(new Animator.AnimatorListener() { // from class: com.byazt.jw.DynamicBaseScrollWidgetImp.3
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
                childAt2.setVisibility(0);
            }
        });
        this.st.setDuration(500L);
        this.ix.setDuration(500L);
        this.st.start();
        this.ix.start();
        int i = this.g + 1;
        this.g = i;
        this.g = i % getChildCount();
        postDelayed(this.jf, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // com.byazt.jw.DynamicBaseWidget, com.byazt.jw.eb
    public void ix() {
        removeCallbacks(this.jf);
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
        postDelayed(this.jf, 2500L);
    }
}
