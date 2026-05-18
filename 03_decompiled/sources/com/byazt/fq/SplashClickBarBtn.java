package com.byazt.fq;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hd.x;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.tmb.aa;
import com.byazt.tmb.zw;
import com.byazt.ya.LottieAnimationView;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 268, 1850})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SplashClickBarBtn extends RelativeLayout {
    public int ab;
    public Rect ax;
    public float c;
    public LinearLayout dm;
    public float dw;
    public final AnimatorSet e;
    public LottieAnimationView eb;
    public Paint ek;
    public final ValueAnimator f;
    public int[] g;
    public JSONObject gi;
    public x i;
    public aa ix;
    public final ValueAnimator iy;
    public boolean jf;
    public TextView k;
    public TextView l;
    public SplashClickBarArrow lg;
    public SlideUpView m;
    public RelativeLayout mi;
    public zw mp;
    public com.byazt.rv.st p;
    public LinearGradient q;
    public JSONObject qj;
    public RelativeLayout re;
    public AnimatorSet sl;
    public GradientDrawable st;
    public Path t;
    public RockView v;
    public int wy;
    public float x;
    public JSONObject z;

    public SplashClickBarBtn(Context context, zw zwVar) {
        super(context);
        this.ix = new aa();
        this.e = new AnimatorSet();
        this.iy = new ValueAnimator();
        this.f = new ValueAnimator();
        this.g = new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#47FFFFFF"), Color.parseColor("#00FFFFFF")};
        this.jf = false;
        this.x = 13.0f;
        this.dw = 50.0f;
        this.mp = zwVar;
        eb();
    }

    private void m() {
        aa aaVar = this.ix;
        if (aaVar == null || aaVar.lg() != 5) {
            return;
        }
        postDelayed(new Runnable() { // from class: com.byazt.fq.SplashClickBarBtn.7
            @Override // java.lang.Runnable
            public void run() {
                if (SplashClickBarBtn.this.m == null) {
                    return;
                }
                SplashClickBarBtn.this.m.st();
                final AnimatorSet slideUpAnimatorSet = SplashClickBarBtn.this.m.getSlideUpAnimatorSet();
                if (slideUpAnimatorSet == null) {
                    return;
                }
                slideUpAnimatorSet.start();
                slideUpAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.byazt.fq.SplashClickBarBtn.7.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SplashClickBarBtn.this.postDelayed(new Runnable() { // from class: com.byazt.fq.SplashClickBarBtn.7.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                slideUpAnimatorSet.start();
                            }
                        }, 200L);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        }, 500L);
    }

    public Animator getAnimator() {
        return this.e;
    }

    public x getShakeUtils() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lg();
        post(new Runnable() { // from class: com.byazt.fq.SplashClickBarBtn.4
            @Override // java.lang.Runnable
            public void run() {
                SplashClickBarBtn.this.st();
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x xVar = this.i;
        if (xVar != null) {
            zw zwVar = this.mp;
            xVar.ix(zwVar != null ? zwVar.dm() : 0);
        }
        AnimatorSet animatorSet = this.sl;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.e;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        SlideUpView slideUpView = this.m;
        if (slideUpView != null) {
            slideUpView.ix();
        }
        LottieAnimationView lottieAnimationView = this.eb;
        if (lottieAnimationView != null) {
            lottieAnimationView.re();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        re();
        super.onDraw(canvas);
        if (this.iy.isRunning()) {
            this.ek.setShader(this.q);
            canvas.drawRoundRect(new RectF(this.ax), tp.l(getContext(), 50.0f), tp.l(getContext(), 50.0f), this.ek);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        x xVar = this.i;
        if (xVar != null) {
            if (z) {
                zw zwVar = this.mp;
                xVar.st(zwVar != null ? zwVar.dm() : 0);
            } else {
                zw zwVar2 = this.mp;
                xVar.ix(zwVar2 != null ? zwVar2.dm() : 0);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.st.setColor(i);
        setBackgroundDrawable(this.st);
    }

    public void setCalculationMethod(int i) {
        this.ab = i;
    }

    public void setCalculationTwistMethod(int i) {
        this.wy = i;
    }

    public void setDeepShakeValue(float f) {
        this.c = f;
    }

    public void setShakeInteractConf(JSONObject jSONObject) {
        this.qj = jSONObject;
    }

    public void setShakeValue(float f) {
        this.x = f;
    }

    public void setTwistConfig(JSONObject jSONObject) {
        this.gi = jSONObject;
    }

    public void setTwistInteractConf(JSONObject jSONObject) {
        this.z = jSONObject;
    }

    public void setWriggleValue(float f) {
        this.dw = f;
    }

    private void dm() {
        Point point = new Point(0, 0);
        Point point2 = new Point(getMeasuredWidth(), 0);
        Point point3 = new Point(getMeasuredWidth(), getMeasuredHeight());
        Point point4 = new Point(0, getMeasuredHeight());
        this.t.moveTo(point.x, point.y);
        this.t.lineTo(point2.x, point2.y);
        this.t.lineTo(point3.x, point3.y);
        this.t.lineTo(point4.x, point4.y);
        this.t.close();
        this.ax = getBackground().getBounds();
        final int l = tp.l(getContext(), 36.0f);
        final int l2 = tp.l(getContext(), 45.0f);
        this.iy.setIntValues(point.x - l, point2.x + l);
        this.iy.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        this.iy.setDuration(1600L);
        this.iy.setStartDelay(1300L);
        this.iy.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.fq.SplashClickBarBtn.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SplashClickBarBtn.this.q = new LinearGradient(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0.0f, r11 + l, l2, SplashClickBarBtn.this.g, (float[]) null, Shader.TileMode.CLAMP);
                SplashClickBarBtn.this.postInvalidate();
            }
        });
        this.e.playTogether(this.iy);
    }

    private void eb() {
        View st = st(getContext());
        if (st == null) {
            return;
        }
        addView(st);
        SplashClickBarArrow splashClickBarArrow = new SplashClickBarArrow(getContext());
        this.lg = splashClickBarArrow;
        this.re.addView(splashClickBarArrow);
        this.lg.setClipChildren(false);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.lg.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.addRule(1, this.mi.getId());
        this.st = st(Color.parseColor("#57000000"));
        this.t = new Path();
        Paint paint = new Paint();
        this.ek = paint;
        paint.isAntiAlias();
    }

    private void lg() {
        if (this.ix != null && isShown()) {
            if (this.ix.lg() == 4 || this.ix.lg() == 7) {
                if (this.i == null) {
                    if (this.ix.lg() == 4) {
                        this.i = new x(jf.getContext(), 1, com.byazt.hv.dm.iy().eb());
                    } else if (this.ix.lg() == 7) {
                        this.i = new x(jf.getContext(), 2, com.byazt.hv.dm.iy().eb());
                    }
                }
                this.i.st(this.x);
                this.i.l(this.c);
                this.i.ix(this.dw);
                this.i.st(this.gi);
                this.i.l(this.qj);
                this.i.ix(this.z);
                this.i.eb(this.ab);
                this.i.re(this.wy);
                this.i.st(new x.st() { // from class: com.byazt.fq.SplashClickBarBtn.3
                    @Override // com.byazt.hd.x.st
                    public void st(int i) {
                        if (SplashClickBarBtn.this.p == null || !SplashClickBarBtn.this.isShown()) {
                            return;
                        }
                        if (SplashClickBarBtn.this.i.st() && SplashClickBarBtn.this.mp != null) {
                            com.byazt.ewo.re.k = true;
                        }
                        if (i == 1) {
                            if (SplashClickBarBtn.this.ix.lg() == 4) {
                                ((com.byazt.cbt.st) SplashClickBarBtn.this.p.st(com.byazt.cbt.st.class)).st();
                                SplashClickBarBtn.this.p.onClick(SplashClickBarBtn.this);
                                return;
                            }
                            return;
                        }
                        if (i == 2 && SplashClickBarBtn.this.ix.lg() == 7) {
                            ((com.byazt.cbt.st) SplashClickBarBtn.this.p.st(com.byazt.cbt.st.class)).ix();
                            SplashClickBarBtn.this.p.onClick(SplashClickBarBtn.this);
                        }
                    }
                });
                x xVar = this.i;
                zw zwVar = this.mp;
                xVar.st(zwVar != null ? zwVar.dm() : 0);
            }
        }
    }

    private void mi() {
        int parseColor = Color.parseColor("#57000000");
        int parseColor2 = Color.parseColor(this.ix.m());
        this.st.setColor(parseColor);
        this.f.setIntValues(parseColor, parseColor2);
        this.f.setEvaluator(new ArgbEvaluator());
        this.f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.fq.SplashClickBarBtn.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SplashClickBarBtn.this.st.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                SplashClickBarBtn splashClickBarBtn = SplashClickBarBtn.this;
                splashClickBarBtn.setBackgroundDrawable(splashClickBarBtn.st);
            }
        });
        this.f.setDuration(300L);
        this.f.setStartDelay(800L);
        this.f.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        this.e.playTogether(this.f);
    }

    private void re() {
        if (this.jf) {
            return;
        }
        this.jf = true;
        int lg = this.ix.lg();
        if (lg == 1 || lg == 2) {
            dm();
            mi();
        }
    }

    public void ix() {
        if (this.ix.lg() != 3) {
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.05f, 1.0f, 1.05f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        scaleAnimation.setInterpolator(new PathInterpolator(0.41f, 0.23f, 0.25f, 1.0f));
        scaleAnimation.setDuration(600L);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(-1);
        startAnimation(scaleAnimation);
    }

    public void k() {
        if (this.ix.lg() != 7) {
            return;
        }
        postDelayed(new Runnable() { // from class: com.byazt.fq.SplashClickBarBtn.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (SplashClickBarBtn.this.eb != null) {
                        SplashClickBarBtn.this.eb.st();
                    }
                } catch (Exception unused) {
                }
            }
        }, 500L);
    }

    public void l() {
        RockView rockView;
        if (this.ix.lg() == 4 && (rockView = this.v) != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rockView, "alpha", 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
            postDelayed(new Runnable() { // from class: com.byazt.fq.SplashClickBarBtn.5
                @Override // java.lang.Runnable
                public void run() {
                    if (SplashClickBarBtn.this.v != null) {
                        SplashClickBarBtn.this.v.st();
                    }
                }
            }, 500L);
        }
    }

    private View st(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        relativeLayout.setClipChildren(false);
        layoutParams.addRule(14);
        relativeLayout.setId(2114387577);
        relativeLayout.setLayoutParams(layoutParams);
        this.re = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.re.setId(2114387576);
        this.re.setClipChildren(false);
        layoutParams2.addRule(13);
        this.re.setLayoutParams(layoutParams2);
        relativeLayout.addView(this.re);
        this.v = new RockView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        this.v.setId(2114387575);
        layoutParams3.addRule(14);
        this.v.setLayoutParams(layoutParams3);
        tp.st((View) this.v, 8);
        this.re.addView(this.v);
        this.mi = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        this.mi.setId(2114387574);
        this.mi.setClipChildren(false);
        layoutParams4.addRule(13);
        this.mi.setGravity(17);
        this.mi.setLayoutParams(layoutParams4);
        this.re.addView(this.mi);
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(2, 2114387573);
        layoutParams5.addRule(14);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams5);
        this.mi.addView(linearLayout);
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        this.eb = lottieAnimationView;
        lottieAnimationView.setId(2114387572);
        this.eb.setAnimation("lottie_json/twist_multi_angle.json");
        this.eb.setImageAssetsFolder("images/");
        this.eb.st(true);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 100.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 100.0f, resources.getDisplayMetrics()));
        layoutParams6.bottomMargin = tp.l(context, 4.0f);
        layoutParams6.gravity = 17;
        this.eb.setLayoutParams(layoutParams6);
        linearLayout.addView(this.eb);
        tp.st((View) this.eb, 8);
        SlideUpView slideUpView = new SlideUpView(context);
        this.m = slideUpView;
        slideUpView.setId(2114387569);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 200.0f, resources.getDisplayMetrics()));
        layoutParams7.topMargin = tp.l(context, -140.0f);
        this.m.setLayoutParams(layoutParams7);
        linearLayout.addView(this.m);
        tp.st((View) this.m, 8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.dm = linearLayout2;
        linearLayout2.setId(2114387573);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(12);
        this.dm.setGravity(17);
        this.dm.setOrientation(1);
        this.dm.setLayoutParams(layoutParams8);
        this.mi.addView(this.dm);
        TextView textView = new TextView(context);
        this.k = textView;
        textView.setId(2114387568);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        this.k.setSingleLine();
        this.k.setText(i.st(context, "tt_splash_click_bar_text"));
        this.k.setTextColor(-1);
        this.k.setTextSize(20.0f);
        this.k.setTypeface(Typeface.defaultFromStyle(1));
        this.k.setLayoutParams(layoutParams9);
        this.dm.addView(this.k);
        tp.st((View) this.k, 8);
        TextView textView2 = new TextView(context);
        this.l = textView2;
        textView2.setId(2114387567);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        this.l.setShadowLayer(2.0f, 0.0f, 0.5f, i.lg(context, "tt_splash_click_bar_text_shadow"));
        this.l.setSingleLine();
        this.l.setText(i.st(context, "tt_splash_click_bar_text"));
        this.l.setTextColor(-1);
        this.l.setTextSize(15.0f);
        this.l.setTypeface(Typeface.defaultFromStyle(1));
        this.l.setLayoutParams(layoutParams10);
        this.dm.addView(this.l);
        tp.st((View) this.l, 8);
        return relativeLayout;
    }

    private GradientDrawable st(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setSize(32, 12);
        gradientDrawable.setStroke(1, -2130706433);
        gradientDrawable.setCornerRadius(tp.l(jf.getContext(), 50.0f));
        return gradientDrawable;
    }

    public void st(aa aaVar) {
        if (aaVar == null) {
            return;
        }
        this.ix = aaVar;
        if (aaVar.lg() == 4) {
            this.v.st(this.ix);
            return;
        }
        TextView textView = this.l;
        if (textView != null) {
            textView.setVisibility(0);
            this.l.setText(TextUtils.isEmpty(this.ix.ix()) ? "点击跳转至详情页或第三方应用" : this.ix.ix());
            if (this.ix.sl() != null) {
                this.l.setTextSize(2, this.ix.sl().ix());
            }
        }
        if (this.k != null && this.ix.t() != null) {
            this.k.setTextSize(2, this.ix.t().ix());
        }
        this.st.setColor(Color.parseColor("#57000000"));
        this.lg.st(this.ix.lg());
        int lg = this.ix.lg();
        if (lg == 1 || lg == 2) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.sl = animatorSet;
            animatorSet.playTogether(getAnimator(), this.lg.getAnimator());
        } else if (lg == 3) {
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.k.setText(this.ix.v());
            }
            TextView textView3 = this.l;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.defaultFromStyle(0));
            }
            this.st = st(Color.parseColor(this.ix.m()));
        } else {
            if (lg == 4) {
                return;
            }
            if (lg == 5) {
                SlideUpView slideUpView = this.m;
                if (slideUpView != null) {
                    slideUpView.setVisibility(0);
                }
                LinearLayout linearLayout = this.dm;
                if (linearLayout != null) {
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    layoutParams.width = -1;
                    this.dm.setLayoutParams(layoutParams);
                }
                TextView textView4 = this.k;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    this.k.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                    if (TextUtils.isEmpty(this.ix.v())) {
                        this.k.setText("向上滑动");
                    } else {
                        this.k.setText(this.ix.v());
                    }
                }
                TextView textView5 = this.l;
                if (textView5 != null) {
                    textView5.setText(TextUtils.isEmpty(this.ix.ix()) ? "滑动查看详情" : this.ix.ix());
                    this.l.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                    return;
                }
                return;
            }
            if (lg != 7) {
                this.st.setStroke(0, -16777216);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.sl = animatorSet2;
                animatorSet2.playTogether(getAnimator(), this.lg.getAnimator());
                try {
                    setBackgroundColor(Color.parseColor(this.ix.m()));
                } catch (Throwable unused) {
                    setBackgroundColor(Color.parseColor("#008DEA"));
                }
            } else {
                TextView textView6 = this.k;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                    this.k.setText(this.ix.v());
                    this.k.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                }
                TextView textView7 = this.l;
                if (textView7 != null) {
                    textView7.setTypeface(Typeface.defaultFromStyle(0));
                    this.l.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                }
                LottieAnimationView lottieAnimationView = this.eb;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(0);
                    return;
                }
                return;
            }
        }
        setBackgroundDrawable(this.st);
    }

    public void st() {
        AnimatorSet animatorSet = this.sl;
        if (animatorSet != null) {
            animatorSet.start();
        }
        ix();
        l();
        k();
        m();
    }

    public void st(com.byazt.rv.st stVar) {
        this.p = stVar;
        if (this.ix.lg() == 4 || this.ix.lg() == 7 || this.ix.lg() == 5 || stVar == null) {
            return;
        }
        stVar.st(this);
        setOnClickListener(stVar);
        setOnTouchListener(stVar);
        setId(2114387633);
    }
}
