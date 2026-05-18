package com.miui.zeus.mimo.sdk;

import android.animation.Animator;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class x7 implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DownloadButtonICP f6989a;

    public x7(DownloadButtonICP downloadButtonICP) {
        this.f6989a = downloadButtonICP;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(@NonNull Animator animator) {
        this.f6989a.setScaleX(1.0f);
        this.f6989a.setScaleY(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NonNull Animator animator) {
        this.f6989a.setScaleX(1.0f);
        this.f6989a.setScaleY(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(@NonNull Animator animator) {
    }
}
