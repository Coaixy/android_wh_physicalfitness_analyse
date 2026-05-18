package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.view.MimoGiftBoxView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoGiftBoxView f6724a;

    public g7(MimoGiftBoxView mimoGiftBoxView) {
        this.f6724a = mimoGiftBoxView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        this.f6724a.b.setTranslationX(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
