package com.zjwh.android_wh_physicalfitness.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView;
import com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView$createAnimator$1$2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/zjwh/android_wh_physicalfitness/view/AnimatedMarqueeTextView$createAnimator$1$2", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AnimatedMarqueeTextView$createAnimator$1$2 implements Animator.AnimatorListener {
    final /* synthetic */ AnimatedMarqueeTextView this$0;

    public AnimatedMarqueeTextView$createAnimator$1$2(AnimatedMarqueeTextView animatedMarqueeTextView) {
        this.this$0 = animatedMarqueeTextView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
    
        r1 = r1.mAnimator;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationRepeat$lambda$0(com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView r1) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView.access$getMIsMarqueeActive$p(r1)
            if (r0 == 0) goto L14
            android.animation.ValueAnimator r1 = com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView.access$getMAnimator$p(r1)
            if (r1 == 0) goto L14
            r1.resume()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView$createAnimator$1$2.onAnimationRepeat$lambda$0(com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView):void");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@NotNull Animator animation) {
        long j;
        long j2;
        ValueAnimator valueAnimator;
        Intrinsics.checkNotNullParameter(animation, "animation");
        j = this.this$0.mPauseDuration;
        if (j > 0) {
            final AnimatedMarqueeTextView animatedMarqueeTextView = this.this$0;
            Runnable runnable = new Runnable() { // from class: oOOoOOO0
                @Override // java.lang.Runnable
                public final void run() {
                    AnimatedMarqueeTextView$createAnimator$1$2.onAnimationRepeat$lambda$0(AnimatedMarqueeTextView.this);
                }
            };
            j2 = this.this$0.mPauseDuration;
            animatedMarqueeTextView.postDelayed(runnable, j2);
            valueAnimator = this.this$0.mAnimator;
            if (valueAnimator != null) {
                valueAnimator.pause();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }
}
