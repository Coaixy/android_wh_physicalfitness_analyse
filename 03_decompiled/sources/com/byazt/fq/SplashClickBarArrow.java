package com.byazt.fq;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.iv.tp;

@com.byazt.od.st(st = {0, 1, 268, 1720})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SplashClickBarArrow extends FrameLayout {
    public SplashDiffuseView dm;
    public ImageView eb;
    public RelativeLayout ix;
    public ImageView k;
    public ImageView l;
    public RelativeLayout lg;
    public boolean m;
    public ImageView mi;
    public FrameLayout re;
    public AnimatorSet sl;
    public ImageView st;
    public int v;

    @com.byazt.od.st(st = {0, 1, 268, 2326})
    public static class st implements Interpolator {
        private st() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.38f ? f * 2.631579f : (f * (-1.6129032f)) + 1.6129032f;
        }
    }

    public SplashClickBarArrow(Context context) {
        super(context);
        this.m = true;
        this.sl = new AnimatorSet();
        ix(context);
    }

    public Animator getAnimator() {
        return this.sl;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            AnimatorSet animatorSet = this.sl;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        } catch (Exception e) {
            ax.l(e.getMessage());
        }
    }

    private void ix(Context context) {
        View st2 = st(getContext());
        if (st2 == null) {
            return;
        }
        addView(st2);
        SplashDiffuseView splashDiffuseView = new SplashDiffuseView(getContext());
        this.dm = splashDiffuseView;
        this.re.addView(splashDiffuseView, 0);
        ViewGroup.LayoutParams layoutParams = this.dm.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.dm.setVisibility(4);
    }

    private void l() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mi, "scaleX", 1.0f, 0.9f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.fq.SplashClickBarArrow.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (SplashClickBarArrow.this.m) {
                    SplashClickBarArrow.this.dm.st();
                }
                SplashClickBarArrow.this.m = !r2.m;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(SplashClickBarArrow.this.mi, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                SplashClickBarArrow.this.mi.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mi, "scaleY", 1.0f, 0.9f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.sl.playTogether(ofFloat, ofFloat2);
        this.sl.setStartDelay(1000L);
    }

    public void st(int i) {
        this.v = i;
        st();
    }

    private View st(Context context) {
        Resources resources = context.getResources();
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setClipChildren(false);
        frameLayout.setLayoutParams(layoutParams);
        this.st = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        this.st.setId(2114387592);
        layoutParams2.gravity = 16;
        st(context, "tt_splash_click_bar_go", this.st, true);
        this.st.setLayoutParams(layoutParams2);
        frameLayout.addView(this.st);
        tp.st((View) this.st, 8);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.ix = relativeLayout;
        relativeLayout.setId(2114387591);
        new FrameLayout.LayoutParams(-2, -2).gravity = 16;
        this.ix.setPadding(tp.l(context, 4.0f), 0, 0, 0);
        frameLayout.addView(this.ix);
        tp.st((View) this.ix, 8);
        ImageView imageView = new ImageView(context);
        this.l = imageView;
        imageView.setId(2114387590);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.l.setAlpha(0.0f);
        st(context, "tt_splash_arrow", this.l, false);
        this.l.setLayoutParams(layoutParams3);
        this.ix.addView(this.l);
        ImageView imageView2 = new ImageView(context);
        this.k = imageView2;
        imageView2.setId(2114387589);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.k.setAlpha(0.0f);
        st(context, "tt_splash_arrow", this.k, true);
        this.k.setLayoutParams(layoutParams4);
        this.ix.addView(this.k);
        ImageView imageView3 = new ImageView(context);
        this.eb = imageView3;
        imageView3.setId(2114387588);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.eb.setAlpha(0.0f);
        st(context, "tt_splash_arrow", this.eb, true);
        this.eb.setLayoutParams(layoutParams5);
        this.ix.addView(this.eb);
        View view = new View(context);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics())));
        this.ix.addView(view);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.re = frameLayout2;
        frameLayout2.setId(2114387587);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        this.re.setClipChildren(false);
        this.re.setLayoutParams(layoutParams6);
        frameLayout.addView(this.re);
        tp.st((View) this.re, 8);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.lg = relativeLayout2;
        relativeLayout2.setId(2114387586);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -1);
        this.lg.setClipChildren(false);
        this.lg.setLayoutParams(layoutParams7);
        this.re.addView(this.lg);
        ImageView imageView4 = new ImageView(context);
        this.mi = imageView4;
        imageView4.setId(2114387585);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 50.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 50.0f, resources.getDisplayMetrics()));
        st(context, "tt_splash_hand", this.mi, false);
        this.mi.setLayoutParams(layoutParams8);
        this.lg.addView(this.mi);
        tp.st((View) this.mi, 4);
        return frameLayout;
    }

    private void ix() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f);
        ofFloat.setInterpolator(new st());
        ofFloat.setDuration(1300L);
        ofFloat.setStartDelay(700L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.l, "translationX", 0.0f, tp.l(getContext(), 20.0f));
        ofFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ofFloat2.setDuration(1300L);
        ofFloat2.setStartDelay(700L);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(1);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.k, "alpha", 0.0f, 1.0f);
        ofFloat3.setInterpolator(new st());
        ofFloat3.setDuration(1300L);
        ofFloat3.setStartDelay(500L);
        ofFloat3.setRepeatCount(-1);
        ofFloat3.setRepeatMode(1);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.k, "translationX", tp.l(getContext(), 23.0f));
        ofFloat4.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ofFloat4.setDuration(1300L);
        ofFloat4.setStartDelay(500L);
        ofFloat4.setRepeatCount(-1);
        ofFloat4.setRepeatMode(1);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.eb, "alpha", 0.0f, 1.0f);
        ofFloat5.setInterpolator(new st());
        ofFloat5.setDuration(1300L);
        ofFloat5.setStartDelay(200L);
        ofFloat5.setRepeatCount(-1);
        ofFloat5.setRepeatMode(1);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.eb, "translationX", tp.l(getContext(), 25.0f));
        ofFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ofFloat6.setDuration(1300L);
        ofFloat6.setStartDelay(200L);
        ofFloat6.setRepeatCount(-1);
        ofFloat6.setRepeatMode(1);
        this.sl.playTogether(ofFloat, ofFloat3, ofFloat5, ofFloat2, ofFloat4, ofFloat6);
    }

    private void st() {
        this.st.setVisibility(8);
        this.ix.setVisibility(8);
        int i = this.v;
        if (i == 1) {
            this.ix.setVisibility(0);
            ix();
            return;
        }
        if (i == 2) {
            this.re.setVisibility(0);
            post(new Runnable() { // from class: com.byazt.fq.SplashClickBarArrow.1
                @Override // java.lang.Runnable
                public void run() {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) SplashClickBarArrow.this.lg.getLayoutParams();
                    layoutParams.topMargin = (int) ((SplashClickBarArrow.this.dm.getMeasuredHeight() / 2.0f) - tp.l(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.leftMargin = (int) ((SplashClickBarArrow.this.dm.getMeasuredWidth() / 2.0f) - tp.l(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.bottomMargin = (int) (((-SplashClickBarArrow.this.dm.getMeasuredHeight()) / 2.0f) + tp.l(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.rightMargin = (int) (((-SplashClickBarArrow.this.dm.getMeasuredWidth()) / 2.0f) + tp.l(SplashClickBarArrow.this.getContext(), 5.0f));
                    SplashClickBarArrow.this.lg.setLayoutParams(layoutParams);
                }
            });
            l();
        } else {
            if (i == 3 || i == 4 || i == 5 || i == 7) {
                return;
            }
            this.st.setVisibility(0);
        }
    }

    private void st(final Context context, final String str, final ImageView imageView, final boolean z) {
        com.byazt.hd.lg.l().post(new Runnable() { // from class: com.byazt.fq.SplashClickBarArrow.3
            @Override // java.lang.Runnable
            public void run() {
                final Drawable l = i.l(context, str);
                com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.fq.SplashClickBarArrow.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Drawable drawable;
                        try {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            ImageView imageView2 = imageView;
                            if (imageView2 == null || (drawable = l) == null) {
                                return;
                            }
                            if (z) {
                                imageView2.setBackground(drawable);
                            } else {
                                imageView2.setImageDrawable(drawable);
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        });
    }
}
