package com.byazt.zp;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.hd.i;
import com.byazt.qh.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1711})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PressButtonInteractView extends FrameLayout {
    public boolean eb;
    public ImageView ix;
    public AnimatorSet k;
    public SplashDiffuseView l;
    public Context st;

    public PressButtonInteractView(Context context) {
        super(context);
        this.eb = true;
        this.st = context;
        this.k = new AnimatorSet();
        l();
        k();
        post(new Runnable() { // from class: com.byazt.zp.PressButtonInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressButtonInteractView.this.ix.getLayoutParams();
                layoutParams.topMargin = (int) ((PressButtonInteractView.this.l.getMeasuredHeight() / 2.0f) - dm.st(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((PressButtonInteractView.this.l.getMeasuredWidth() / 2.0f) - dm.st(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-PressButtonInteractView.this.l.getMeasuredHeight()) / 2.0f) + dm.st(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-PressButtonInteractView.this.l.getMeasuredWidth()) / 2.0f) + dm.st(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressButtonInteractView.this.ix.setLayoutParams(layoutParams);
            }
        });
    }

    private void k() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ix, "scaleX", 1.0f, 0.9f);
        ofFloat.setDuration(800L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.zp.PressButtonInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressButtonInteractView.this.eb) {
                    PressButtonInteractView.this.l.st();
                }
                PressButtonInteractView.this.eb = !r2.eb;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(PressButtonInteractView.this.ix, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                ofFloat2.start();
                PressButtonInteractView.this.ix.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.ix, "scaleY", 1.0f, 0.9f);
        ofFloat2.setDuration(800L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.k.playTogether(ofFloat, ofFloat2);
    }

    private void l() {
        this.l = new SplashDiffuseView(this.st);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) dm.st(this.st, 40.0f), (int) dm.st(this.st, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.l, layoutParams);
        this.ix = new ImageView(this.st);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) dm.st(this.st, 62.0f), (int) dm.st(this.st, 62.0f));
        layoutParams2.gravity = 16;
        this.ix.setImageResource(i.eb(this.st, "tt_splash_hand"));
        addView(this.ix, layoutParams2);
    }

    public void ix() {
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        SplashDiffuseView splashDiffuseView = this.l;
        if (splashDiffuseView != null) {
            splashDiffuseView.ix();
        }
        ImageView imageView = this.ix;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void st() {
        this.k.start();
    }
}
