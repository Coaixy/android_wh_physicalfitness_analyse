package com.kwad.components.ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class c extends KSFrameLayout {
    private Animator qw;
    private boolean qx;

    public c(@NonNull Context context) {
        this(context, null, 0);
    }

    public void a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
        Animator animator = this.qw;
        if (animator != null) {
            animator.cancel();
        }
    }

    @MainThread
    public final void fT() {
        Animator animator = this.qw;
        if (animator != null) {
            animator.cancel();
            this.qw = null;
        }
        Animator fU = fU();
        this.qw = fU;
        if (fU != null) {
            fU.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.widget.c.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    super.onAnimationCancel(animator2);
                    c.this.nM();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (c.this.qx) {
                        return;
                    }
                    c.this.getInteractionView().postDelayed(new bi() { // from class: com.kwad.components.ad.splashscreen.widget.c.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            if (c.this.qw != null) {
                                c.this.qw.start();
                            }
                        }
                    }, c.this.getAnimationDelayTime());
                }
            });
            this.qw.start();
        }
    }

    public abstract Animator fU();

    public abstract int getAnimationDelayTime();

    public abstract View getInteractionView();

    public abstract void nL();

    public abstract void nM();

    public final void nN() {
        this.qx = true;
        Animator animator = this.qw;
        if (animator != null) {
            animator.cancel();
        }
    }

    public c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.qx = false;
        a(context, attributeSet, i);
        nL();
    }
}
