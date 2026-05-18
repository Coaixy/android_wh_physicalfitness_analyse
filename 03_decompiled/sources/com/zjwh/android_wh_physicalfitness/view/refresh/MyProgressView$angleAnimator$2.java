package com.zjwh.android_wh_physicalfitness.view.refresh;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.cdo.oaps.ad.Launcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyProgressView$angleAnimator$2 extends Lambda implements Function0<ValueAnimator> {
    final /* synthetic */ MyProgressView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyProgressView$angleAnimator$2(MyProgressView myProgressView) {
        super(0);
        this.this$0 = myProgressView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(MyProgressView this$0, ValueAnimator it) {
        boolean z;
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        z = this$0.isRepeat;
        if (z) {
            f3 = this$0.maxAngle;
            float f4 = 100;
            f2 = ((-(1 - floatValue)) * (f3 - f4)) - f4;
        } else {
            f = this$0.maxAngle;
            float f5 = 100;
            f2 = (floatValue * (f - f5)) + f5;
        }
        this$0.angle = f2;
        this$0.invalidate();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ValueAnimator invoke() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final MyProgressView myProgressView = this.this$0;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zjwh.android_wh_physicalfitness.view.refresh.OooO00o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MyProgressView$angleAnimator$2.invoke$lambda$1$lambda$0(MyProgressView.this, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.zjwh.android_wh_physicalfitness.view.refresh.MyProgressView$angleAnimator$2$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animation) {
                boolean z;
                float f;
                float f2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                MyProgressView myProgressView2 = MyProgressView.this;
                z = myProgressView2.isRepeat;
                myProgressView2.isRepeat = !z;
                MyProgressView myProgressView3 = MyProgressView.this;
                f = myProgressView3.startAngle;
                f2 = MyProgressView.this.angle;
                myProgressView3.startAngle = f + f2;
            }
        });
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(800L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        return ofFloat;
    }
}
