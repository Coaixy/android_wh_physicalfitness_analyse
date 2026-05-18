package com.byazt.zp;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ft.m;
import com.byazt.hd.x;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1761})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ShakeAnimationView extends LinearLayout {
    public st dm;
    public x eb;
    public TextView ix;
    public ImageView k;
    public TextView l;
    public LinearLayout lg;
    public m m;
    public TextView mi;
    public TextView re;
    public int st;
    public boolean v;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1464})
    /* renamed from: com.byazt.zp.ShakeAnimationView$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShakeAnimationView.this.k != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new ix(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.zp.ShakeAnimationView.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        ShakeAnimationView.this.postDelayed(new Runnable() { // from class: com.byazt.zp.ShakeAnimationView.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ShakeAnimationView.this.k.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                ShakeAnimationView.this.k.startAnimation(rotateAnimation);
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 793})
    public static class ix implements Interpolator {
        private ix() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * (-2.0f)) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }

        public /* synthetic */ ix(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public interface st {
        void st(boolean z);
    }

    public ShakeAnimationView(Context context, View view, m mVar, boolean z, int i) {
        super(context);
        this.m = mVar;
        this.v = z;
        this.st = i;
        st(context, view);
    }

    public LinearLayout getShakeLayout() {
        return this.lg;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.eb == null) {
                this.eb = new x(getContext().getApplicationContext(), 1, this.v);
            }
            this.eb.st(new x.st() { // from class: com.byazt.zp.ShakeAnimationView.2
                @Override // com.byazt.hd.x.st
                public void st(int i) {
                    boolean st2 = ShakeAnimationView.this.eb != null ? ShakeAnimationView.this.eb.st() : false;
                    if (i == 1 && ShakeAnimationView.this.isShown() && ShakeAnimationView.this.dm != null) {
                        ShakeAnimationView.this.dm.st(st2);
                    }
                }
            });
            if (this.m != null) {
                this.eb.st(r0.st());
                this.eb.l(this.m.mi());
                this.eb.l(this.m.ix());
                this.eb.eb(this.m.k());
                this.eb.ix(this.m.l());
                this.eb.re(this.m.eb());
                this.eb.st(this.m.re());
                this.eb.ix(this.m.dm());
                this.eb.st(this.st);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x xVar = this.eb;
        if (xVar != null) {
            xVar.ix(this.st);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        x xVar = this.eb;
        if (xVar != null) {
            if (z) {
                xVar.st(this.st);
            } else {
                xVar.ix(this.st);
            }
        }
    }

    public void setOnShakeViewListener(st stVar) {
        this.dm = stVar;
    }

    public void setShakeText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.re.setText(str);
        } else {
            this.re.setVisibility(8);
            this.mi.setVisibility(8);
        }
    }

    public void st(Context context, View view) {
        addView(view);
        this.lg = (LinearLayout) findViewById(2097610727);
        this.k = (ImageView) findViewById(2097610725);
        this.ix = (TextView) findViewById(2097610724);
        this.l = (TextView) findViewById(2097610726);
        this.re = (TextView) findViewById(2097610723);
        this.mi = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.lg.setBackground(gradientDrawable);
    }

    public void st() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }
}
