package com.byazt.zp;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.qh.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 2337})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PressInteractView extends FrameLayout {
    public boolean eb;
    public ImageView ix;
    public AnimatorSet k;
    public SplashDiffuseView l;
    public TextView re;
    public Context st;

    public PressInteractView(Context context) {
        super(context);
        this.eb = true;
        this.st = context;
        this.k = new AnimatorSet();
        l();
        k();
        post(new Runnable() { // from class: com.byazt.zp.PressInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                int st = (int) dm.st(PressInteractView.this.st, 50.0f);
                int st2 = (int) dm.st(PressInteractView.this.st, 50.0f);
                if (PressInteractView.this.l.getMeasuredHeight() > 0) {
                    st = PressInteractView.this.l.getMeasuredHeight();
                }
                if (PressInteractView.this.l.getMeasuredWidth() > 0) {
                    st2 = PressInteractView.this.l.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressInteractView.this.ix.getLayoutParams();
                layoutParams.topMargin = ((int) ((st / 2.0f) - dm.st(PressInteractView.this.getContext(), 5.0f))) + ((int) dm.st(PressInteractView.this.st, 40.0f));
                layoutParams.leftMargin = ((int) ((st2 / 2.0f) - dm.st(PressInteractView.this.getContext(), 5.0f))) + ((int) dm.st(PressInteractView.this.st, 20.0f));
                layoutParams.bottomMargin = (int) (((-st) / 2.0f) + dm.st(PressInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-st2) / 2.0f) + dm.st(PressInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressInteractView.this.ix.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.re.setVisibility(0);
        this.re.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.re.setTextColor(i);
    }

    private void k() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ix, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat.setDuration(600L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.zp.PressInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressInteractView.this.eb) {
                    PressInteractView.this.l.st();
                }
                PressInteractView.this.eb = !r2.eb;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(PressInteractView.this.ix, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                PressInteractView.this.ix.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.ix, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat2.setDuration(600L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.k.playTogether(ofFloat, ofFloat2);
    }

    private void l() {
        this.l = new SplashDiffuseView(this.st);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) dm.st(this.st, 50.0f), (int) dm.st(this.st, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) dm.st(this.st, 40.0f);
        int st = (int) dm.st(this.st, 20.0f);
        layoutParams.leftMargin = st;
        layoutParams.setMarginStart(st);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.l, layoutParams);
        this.ix = new ImageView(this.st);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) dm.st(this.st, 78.0f), (int) dm.st(this.st, 78.0f));
        this.ix.setImageResource(i.eb(this.st, "tt_splash_hand"));
        addView(this.ix, layoutParams2);
        TextView textView = new TextView(this.st);
        this.re = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) dm.st(this.st, 10.0f);
        addView(this.re, layoutParams3);
        this.re.setVisibility(8);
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
