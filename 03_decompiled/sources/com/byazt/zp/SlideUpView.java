package com.byazt.zp;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hd.ax;
import com.byazt.qh.dm;
import com.byazt.xf.k;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 909})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SlideUpView extends RelativeLayout {
    public AnimatorSet dm;
    public TextView eb;
    public ImageView ix;
    public TextView k;
    public ImageView l;
    public AnimatorSet lg;
    public String m;
    public AnimatorSet mi;
    public AnimatorSet re;
    public ImageView st;
    public int v;

    public SlideUpView(Context context) {
        super(context);
        this.re = new AnimatorSet();
        this.mi = new AnimatorSet();
        this.dm = new AnimatorSet();
        this.lg = new AnimatorSet();
        this.v = 100;
        st(context);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.re;
    }

    public void l() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.st, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.st, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.st, "translationY", 0.0f, dm.st(getContext(), -this.v));
        ofFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) dm.st(getContext(), this.v));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.zp.SlideUpView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SlideUpView.this.l != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SlideUpView.this.l.getLayoutParams();
                    layoutParams.height = num.intValue();
                    SlideUpView.this.l.setLayoutParams(layoutParams);
                }
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.l, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.ix, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.ix, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.ix, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.ix, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.ix, "translationY", 0.0f, dm.st(getContext(), -this.v));
        ofFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.mi.setDuration(50L);
        this.lg.setDuration(1500L);
        this.dm.setDuration(50L);
        this.mi.playTogether(ofFloat2, ofFloat7, ofFloat5);
        this.dm.playTogether(ofFloat, ofFloat6, ofFloat8, ofFloat9, ofFloat4);
        this.lg.playTogether(ofFloat3, ofInt, ofFloat10);
        this.re.playSequentially(this.dm, this.lg, this.mi);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ix();
    }

    public void setGuideText(String str) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.eb != null) {
            if (TextUtils.isEmpty(str)) {
                this.eb.setText("");
            } else {
                this.eb.setText(str);
            }
        }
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
            AnimatorSet animatorSet3 = this.mi;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.lg;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            ax.l(e.getMessage());
        }
    }

    public void st(Context context) {
        if (context == null) {
            context = k.getContext();
        }
        if ("5".equals(this.m)) {
            addView(com.byazt.ky.st.re(context));
            this.v = (int) (this.v * 1.25d);
        } else {
            addView(com.byazt.ky.st.eb(context));
        }
        this.st = (ImageView) findViewById(2097610734);
        this.ix = (ImageView) findViewById(2097610735);
        this.k = (TextView) findViewById(2097610730);
        this.l = (ImageView) findViewById(2097610733);
        this.eb = (TextView) findViewById(2097610731);
    }

    public SlideUpView(Context context, String str) {
        super(context);
        this.re = new AnimatorSet();
        this.mi = new AnimatorSet();
        this.dm = new AnimatorSet();
        this.lg = new AnimatorSet();
        this.v = 100;
        setClipChildren(false);
        this.m = str;
        st(context);
    }

    public void st() {
        l();
        this.re.start();
        this.re.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.zp.SlideUpView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideUpView.this.postDelayed(new Runnable() { // from class: com.byazt.zp.SlideUpView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SlideUpView.this.re.start();
                    }
                }, 200L);
            }
        });
    }
}
