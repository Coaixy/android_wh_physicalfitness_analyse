package com.byazt.zp;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.hd.i;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 2260})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BluePressInteractView extends FrameLayout {
    public int dm;
    public View eb;
    public ObjectAnimator ix;
    public View k;
    public boolean l;
    public int lg;
    public Context m;
    public ImageView mi;
    public View re;
    public AnimatorSet st;

    public BluePressInteractView(Context context, int i, int i2) {
        super(context);
        this.l = false;
        this.st = new AnimatorSet();
        this.dm = i;
        this.lg = i2;
        this.m = context;
        l();
        k();
    }

    private void k() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.k, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.k, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.eb, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.eb, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.re, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.re, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.mi, "rotation", 0.0f, -20.0f, 0.0f);
        this.ix = ofFloat7;
        ofFloat7.setDuration(1000L);
        this.st.setDuration(1500L);
        this.st.setInterpolator(new AccelerateDecelerateInterpolator());
        this.st.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4).with(ofFloat5).with(ofFloat6);
        this.st.addListener(new Animator.AnimatorListener() { // from class: com.byazt.zp.BluePressInteractView.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                BluePressInteractView.this.l = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (BluePressInteractView.this.l) {
                    return;
                }
                BluePressInteractView.this.ix.start();
                BluePressInteractView.this.st.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void l() {
        View view = new View(this.m);
        this.k = view;
        view.setBackground(st("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (this.dm * 0.45d), (int) (this.lg * 0.45d));
        layoutParams.gravity = 17;
        this.k.setLayoutParams(layoutParams);
        addView(this.k);
        View view2 = new View(this.m);
        this.eb = view2;
        view2.setBackground(st("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (this.dm * 0.25d), (int) (this.lg * 0.25d));
        layoutParams2.gravity = 17;
        this.eb.setLayoutParams(layoutParams2);
        addView(this.eb);
        View view3 = new View(this.m);
        this.re = view3;
        view3.setBackground(st("#807BBEFF", "#FF7BBEFF"));
        int i = this.dm;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (i * 0.25d), (int) (i * 0.25d));
        layoutParams3.gravity = 17;
        this.re.setLayoutParams(layoutParams3);
        addView(this.re);
        ImageView imageView = new ImageView(this.m);
        this.mi = imageView;
        imageView.setImageResource(i.eb(getContext(), "tt_blue_hand"));
        this.mi.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (this.dm * 0.62d), (int) (this.lg * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.mi.setLayoutParams(layoutParams4);
        addView(this.mi);
    }

    public void ix() {
        this.l = true;
        ObjectAnimator objectAnimator = this.ix;
        if (objectAnimator == null || this.st == null) {
            return;
        }
        objectAnimator.cancel();
        this.st.cancel();
    }

    private GradientDrawable st(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    public void st() {
        this.l = false;
        ObjectAnimator objectAnimator = this.ix;
        if (objectAnimator == null || this.st == null) {
            return;
        }
        objectAnimator.start();
        this.st.start();
    }
}
