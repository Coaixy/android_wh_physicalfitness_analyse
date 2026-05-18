package com.byazt.zp;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.qh.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 2356})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SlideRightView extends FrameLayout {
    public AnimatorSet dm;
    public TextView eb;
    public ImageView ix;
    public ImageView k;
    public ImageView l;
    public AnimatorSet lg;
    public AnimatorSet mi;
    public AnimatorSet re;
    public Context st;

    public SlideRightView(Context context) {
        super(context);
        this.re = new AnimatorSet();
        this.mi = new AnimatorSet();
        this.dm = new AnimatorSet();
        this.lg = new AnimatorSet();
        this.st = context;
        l();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setGuideText(String str) {
        this.eb.setText(str);
    }

    private void k() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ix, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.l, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.l, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.k, "alpha", 0.0f, 1.0f);
        this.dm.setDuration(300L);
        this.dm.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.ix, "translationX", 0.0f, dm.st(getContext(), 90.0f));
        ofFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) dm.st(getContext(), 90.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.zp.SlideRightView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) SlideRightView.this.k.getLayoutParams();
                layoutParams.width = num.intValue();
                SlideRightView.this.k.setLayoutParams(layoutParams);
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.l, "translationX", 0.0f, dm.st(getContext(), 90.0f));
        ofFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.lg.setDuration(1500L);
        this.lg.playTogether(ofFloat5, ofInt, ofFloat6);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.ix, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.k, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.l, "alpha", 1.0f, 0.0f);
        this.mi.setDuration(50L);
        this.mi.playTogether(ofFloat7, ofFloat8, ofFloat9);
        this.re.playSequentially(this.dm, this.lg, this.mi);
    }

    private void l() {
        ImageView imageView = new ImageView(this.st);
        this.k = imageView;
        imageView.setBackgroundResource(i.eb(this.st, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) dm.st(this.st, 30.0f);
        addView(this.k, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.st);
        this.l = imageView2;
        imageView2.setImageResource(i.eb(this.st, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) dm.st(this.st, 50.0f), (int) dm.st(this.st, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) dm.st(this.st, 30.0f);
        addView(this.l, layoutParams2);
        ImageView imageView3 = new ImageView(this.st);
        this.ix = imageView3;
        imageView3.setImageResource(i.eb(this.st, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) dm.st(this.st, 80.0f), (int) dm.st(this.st, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) dm.st(this.st, 30.0f);
        addView(this.ix, layoutParams3);
        TextView textView = new TextView(this.st);
        this.eb = textView;
        textView.setTextColor(-1);
        this.eb.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.eb, layoutParams4);
        post(new Runnable() { // from class: com.byazt.zp.SlideRightView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) SlideRightView.this.ix.getLayoutParams();
                layoutParams5.topMargin = (int) ((SlideRightView.this.l.getMeasuredHeight() / 2.0f) - dm.st(SlideRightView.this.getContext(), 7.0f));
                int st = (-SlideRightView.this.l.getMeasuredWidth()) + ((int) dm.st(SlideRightView.this.st, 30.0f));
                layoutParams5.leftMargin = st;
                layoutParams5.setMarginStart(st);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                SlideRightView.this.ix.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) SlideRightView.this.k.getLayoutParams();
                layoutParams6.topMargin = (int) ((SlideRightView.this.l.getMeasuredHeight() / 2.0f) - dm.st(SlideRightView.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) ((SlideRightView.this.l.getMeasuredWidth() / 2.0f) + ((int) dm.st(SlideRightView.this.st, 30.0f)));
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                SlideRightView.this.k.setLayoutParams(layoutParams6);
            }
        });
    }

    public void ix() {
        try {
            AnimatorSet animatorSet = this.re;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.dm;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.lg;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.mi;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }

    public void st() {
        k();
        this.re.start();
        this.re.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.zp.SlideRightView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideRightView.this.postDelayed(new Runnable() { // from class: com.byazt.zp.SlideRightView.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SlideRightView.this.re.start();
                    }
                }, 200L);
            }
        });
    }
}
