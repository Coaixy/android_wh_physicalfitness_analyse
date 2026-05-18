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

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1025})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class HandLongPressView extends FrameLayout {
    public boolean eb;
    public ImageView ix;
    public AnimatorSet k;
    public CircleRippleView l;
    public TextView re;
    public Context st;

    public HandLongPressView(Context context) {
        super(context);
        this.eb = true;
        this.st = context;
        this.k = new AnimatorSet();
        l();
        k();
        post(new Runnable() { // from class: com.byazt.zp.HandLongPressView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) HandLongPressView.this.ix.getLayoutParams();
                layoutParams.topMargin = ((int) ((HandLongPressView.this.l.getMeasuredHeight() / 2.0f) - dm.st(HandLongPressView.this.getContext(), 5.0f))) + ((int) dm.st(HandLongPressView.this.st, 20.0f));
                layoutParams.leftMargin = ((int) ((HandLongPressView.this.l.getMeasuredWidth() / 2.0f) - dm.st(HandLongPressView.this.getContext(), 5.0f))) + ((int) dm.st(HandLongPressView.this.st, 20.0f));
                layoutParams.bottomMargin = (int) (((-HandLongPressView.this.l.getMeasuredHeight()) / 2.0f) + dm.st(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-HandLongPressView.this.l.getMeasuredWidth()) / 2.0f) + dm.st(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                HandLongPressView.this.ix.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.re.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.re.setTextColor(i);
    }

    private void k() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ix, "scaleX", 1.0f, 0.8f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.zp.HandLongPressView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (HandLongPressView.this.eb) {
                    HandLongPressView.this.l.st();
                    HandLongPressView.this.l.setAlpha(1.0f);
                } else {
                    HandLongPressView.this.l.ix();
                    HandLongPressView.this.l.setAlpha(0.0f);
                }
                HandLongPressView.this.eb = !r2.eb;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(HandLongPressView.this.ix, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                HandLongPressView.this.ix.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.ix, "scaleY", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.k.playTogether(ofFloat, ofFloat2);
    }

    private void l() {
        this.l = new CircleRippleView(this.st);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) dm.st(this.st, 80.0f), (int) dm.st(this.st, 80.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) dm.st(this.st, 20.0f);
        int st = (int) dm.st(this.st, 20.0f);
        layoutParams.leftMargin = st;
        layoutParams.setMarginStart(st);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.l, layoutParams);
        this.l.st();
        this.ix = new ImageView(this.st);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) dm.st(this.st, 80.0f), (int) dm.st(this.st, 80.0f));
        this.ix.setImageResource(i.eb(this.st, "tt_splash_hand"));
        addView(this.ix, layoutParams2);
        TextView textView = new TextView(this.st);
        this.re = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) dm.st(this.st, 10.0f);
        addView(this.re, layoutParams3);
    }

    public void ix() {
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        CircleRippleView circleRippleView = this.l;
        if (circleRippleView != null) {
            circleRippleView.ix();
        }
    }

    public void st() {
        this.k.start();
    }
}
