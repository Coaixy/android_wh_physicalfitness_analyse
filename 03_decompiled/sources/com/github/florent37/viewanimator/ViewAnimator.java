package com.github.florent37.viewanimator;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import com.github.florent37.viewanimator.AnimationListener;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class ViewAnimator {
    AnimatorSet animatorSet;
    AnimationListener.Start startListener;
    AnimationListener.Stop stopListener;
    List<AnimationBuilder> animationList = new ArrayList();
    Long duration = null;
    Long startDelay = null;
    Interpolator interpolator = null;
    View waitForThisViewHeight = null;
    ViewAnimator prev = null;
    ViewAnimator next = null;

    public static AnimationBuilder animate(View... viewArr) {
        return new ViewAnimator().addAnimationBuilder(viewArr);
    }

    public AnimationBuilder addAnimationBuilder(View... viewArr) {
        AnimationBuilder animationBuilder = new AnimationBuilder(this, viewArr);
        this.animationList.add(animationBuilder);
        return animationBuilder;
    }

    public void cancel() {
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewAnimator viewAnimator = this.next;
        if (viewAnimator != null) {
            viewAnimator.cancel();
            this.next = null;
        }
    }

    public AnimatorSet createAnimatorSet() {
        ArrayList arrayList = new ArrayList();
        Iterator<AnimationBuilder> it = this.animationList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().createAnimators());
        }
        Iterator<AnimationBuilder> it2 = this.animationList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AnimationBuilder next = it2.next();
            if (next.isWaitForHeight()) {
                this.waitForThisViewHeight = next.getView();
                break;
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        Long l = this.duration;
        if (l != null) {
            animatorSet.setDuration(l.longValue());
        }
        Long l2 = this.startDelay;
        if (l2 != null) {
            animatorSet.setDuration(l2.longValue());
        }
        Interpolator interpolator = this.interpolator;
        if (interpolator != null) {
            animatorSet.setInterpolator(interpolator);
        }
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.github.florent37.viewanimator.ViewAnimator.1
            @Override // com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AnimationListener.Stop stop = ViewAnimator.this.stopListener;
                if (stop != null) {
                    stop.onStop();
                }
                ViewAnimator viewAnimator = ViewAnimator.this.next;
                if (viewAnimator != null) {
                    viewAnimator.prev = null;
                    viewAnimator.start();
                }
            }

            @Override // com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                AnimationListener.Start start = ViewAnimator.this.startListener;
                if (start != null) {
                    start.onStart();
                }
            }
        });
        return animatorSet;
    }

    public ViewAnimator duration(long j) {
        this.duration = Long.valueOf(j);
        return this;
    }

    public ViewAnimator interpolator(Interpolator interpolator) {
        this.interpolator = interpolator;
        return this;
    }

    public ViewAnimator onStart(AnimationListener.Start start) {
        this.startListener = start;
        return this;
    }

    public ViewAnimator onStop(AnimationListener.Stop stop) {
        this.stopListener = stop;
        return this;
    }

    public ViewAnimator start() {
        ViewAnimator viewAnimator = this.prev;
        if (viewAnimator != null) {
            viewAnimator.start();
        } else {
            AnimatorSet createAnimatorSet = createAnimatorSet();
            this.animatorSet = createAnimatorSet;
            View view = this.waitForThisViewHeight;
            if (view != null) {
                view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.github.florent37.viewanimator.ViewAnimator.2
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        ViewAnimator.this.animatorSet.start();
                        ViewAnimator.this.waitForThisViewHeight.getViewTreeObserver().removeOnPreDrawListener(this);
                        return false;
                    }
                });
            } else {
                createAnimatorSet.start();
            }
        }
        return this;
    }

    public ViewAnimator startDelay(long j) {
        this.startDelay = Long.valueOf(j);
        return this;
    }

    public AnimationBuilder thenAnimate(View... viewArr) {
        ViewAnimator viewAnimator = new ViewAnimator();
        this.next = viewAnimator;
        viewAnimator.prev = this;
        return viewAnimator.addAnimationBuilder(viewArr);
    }
}
