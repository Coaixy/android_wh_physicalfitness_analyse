package com.bytedance.sdk.openadsdk.core.activity.base;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.iv.tp;
import com.byazt.jmo.BottomGradientHintView;
import com.byazt.qc.SSWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTSevenScreenWebPageActivity extends TTWebPageActivity {

    /* renamed from: a, reason: collision with root package name */
    private GestureDetector f3956a;
    private float aa;
    private View an;
    private float au;
    private float b;
    private BottomGradientHintView d;
    private int gu;
    private GestureDetector ja;
    private float jz;
    private float n;
    private long o;
    private FrameLayout oj;
    private boolean oy;
    private boolean qm;
    private View rt;
    private boolean tf;
    private int tp;
    private int uh;
    private int zw;
    private boolean by = false;
    private boolean j = false;
    private boolean yq = false;
    private int nh = 0;
    private Rect s = new Rect();
    private Rect sp = new Rect();
    private Rect px = new Rect();
    private boolean ds = true;

    private void f() {
        if (this.yq || !this.by) {
            return;
        }
        this.yq = true;
        ValueAnimator ofInt = ValueAnimator.ofInt(ax(), this.uh);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.15
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.ix(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.16
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.j = false;
                TTSevenScreenWebPageActivity.this.yq = false;
                TTSevenScreenWebPageActivity.this.b = r2.uh;
            }
        });
        ofInt.start();
        st(tp.l(this, 20.0f));
    }

    private void iy() {
        if (this.yq || this.j) {
            return;
        }
        this.yq = true;
        ValueAnimator ofInt = ValueAnimator.ofInt(ax(), 0);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.ix(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.j = true;
                TTSevenScreenWebPageActivity.this.yq = false;
                TTSevenScreenWebPageActivity.this.b = 0.0f;
                if (TTSevenScreenWebPageActivity.this.d != null) {
                    TTSevenScreenWebPageActivity.this.d.setVisibility(8);
                }
                TTSevenScreenWebPageActivity.this.st(0.0f);
            }
        });
        ofInt.start();
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity
    public int m() {
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.ar.BaseLandingPageActivity, com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BottomGradientHintView bottomGradientHintView = this.d;
        if (bottomGradientHintView != null) {
            bottomGradientHintView.ix();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ax() {
        return ((FrameLayout.LayoutParams) this.an.getLayoutParams()).topMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.yq = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (TTSevenScreenWebPageActivity.this.rt != null) {
                    TTSevenScreenWebPageActivity.this.rt.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                if (TTSevenScreenWebPageActivity.this.d != null) {
                    TTSevenScreenWebPageActivity.this.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTSevenScreenWebPageActivity.this.rt != null) {
                    TTSevenScreenWebPageActivity.this.rt.setVisibility(8);
                }
                if (TTSevenScreenWebPageActivity.this.d != null) {
                    TTSevenScreenWebPageActivity.this.d.setVisibility(8);
                }
            }
        });
        ofFloat.start();
        ValueAnimator ofInt = ValueAnimator.ofInt(ax(), this.tp);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.ix(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.by = false;
                TTSevenScreenWebPageActivity.this.j = false;
                TTSevenScreenWebPageActivity.this.yq = false;
                TTSevenScreenWebPageActivity.this.finish();
            }
        });
        ofInt.start();
    }

    private void ek() {
        this.yq = true;
        this.rt.setVisibility(0);
        this.d.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (TTSevenScreenWebPageActivity.this.rt != null) {
                    TTSevenScreenWebPageActivity.this.rt.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                if (TTSevenScreenWebPageActivity.this.d != null) {
                    TTSevenScreenWebPageActivity.this.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTSevenScreenWebPageActivity.this.d != null) {
                    TTSevenScreenWebPageActivity.this.d.st();
                }
            }
        });
        ofFloat.start();
        ValueAnimator ofInt = ValueAnimator.ofInt(this.tp, this.uh);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.ix(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.by = true;
                TTSevenScreenWebPageActivity.this.yq = false;
                TTSevenScreenWebPageActivity.this.b = r3.uh;
                if (TTSevenScreenWebPageActivity.this.d != null) {
                    TTSevenScreenWebPageActivity.this.d.setVisibility(0);
                }
            }
        });
        ofInt.start();
        st(tp.l(this, 20.0f));
    }

    private void sl() {
        int i = getResources().getDisplayMetrics().heightPixels;
        this.tp = i;
        this.zw = i;
        this.uh = (int) (i * 0.3f);
        this.gu = tp.l(this, 55.0f);
        this.nh = tp.l(this, 44.0f);
    }

    private void t() {
        this.f3956a = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.12
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (!TTSevenScreenWebPageActivity.this.by || TTSevenScreenWebPageActivity.this.yq) {
                    return false;
                }
                TTSevenScreenWebPageActivity.this.e();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (!TTSevenScreenWebPageActivity.this.by || TTSevenScreenWebPageActivity.this.yq) {
                    return false;
                }
                TTSevenScreenWebPageActivity.this.e();
                return true;
            }
        });
        this.ja = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.17
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                if (!TTSevenScreenWebPageActivity.this.by || TTSevenScreenWebPageActivity.this.yq) {
                    return true;
                }
                TTSevenScreenWebPageActivity.this.jz = motionEvent.getY();
                TTSevenScreenWebPageActivity.this.b = r2.ax();
                return true;
            }
        });
        this.rt.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.18
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTSevenScreenWebPageActivity.this.by) {
                    return TTSevenScreenWebPageActivity.this.f3956a.onTouchEvent(motionEvent);
                }
                return false;
            }
        });
        this.an.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.19
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTSevenScreenWebPageActivity.this.by) {
                    return TTSevenScreenWebPageActivity.this.ja.onTouchEvent(motionEvent);
                }
                return false;
            }
        });
        SSWebView sSWebView = this.i;
        if (sSWebView != null) {
            sSWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.20
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTSevenScreenWebPageActivity.this.by && !TTSevenScreenWebPageActivity.this.j && !TTSevenScreenWebPageActivity.this.tf && !TTSevenScreenWebPageActivity.this.oy && !TTSevenScreenWebPageActivity.this.qm) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1) {
                                if (action == 2) {
                                    return true;
                                }
                                if (action != 3) {
                                    return false;
                                }
                            }
                            long currentTimeMillis = System.currentTimeMillis() - TTSevenScreenWebPageActivity.this.o;
                            float abs = Math.abs(motionEvent.getX() - TTSevenScreenWebPageActivity.this.aa);
                            float abs2 = Math.abs(motionEvent.getY() - TTSevenScreenWebPageActivity.this.n);
                            int l = tp.l(TTSevenScreenWebPageActivity.this.eb, 5.0f);
                            if (currentTimeMillis < 200) {
                                float f = l;
                                if (abs < f && abs2 < f) {
                                    return false;
                                }
                            }
                            return true;
                        }
                        TTSevenScreenWebPageActivity.this.o = System.currentTimeMillis();
                        TTSevenScreenWebPageActivity.this.aa = motionEvent.getX();
                        TTSevenScreenWebPageActivity.this.n = motionEvent.getY();
                    }
                    return false;
                }
            });
            this.i.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.21
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    TTSevenScreenWebPageActivity.this.ds = i2 == 0;
                }
            });
        }
        ImageView imageView = this.ax;
        if (imageView != null) {
            imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.22
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.performClick();
                    }
                    return true;
                }
            });
        }
        ImageView imageView2 = this.ek;
        if (imageView2 != null) {
            imageView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.23
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.performClick();
                    }
                    return true;
                }
            });
        }
        TextView textView = this.iy;
        if (textView != null) {
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.performClick();
                    }
                    return true;
                }
            });
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public boolean dm() {
        if (!super.dm()) {
            e();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.ar.BaseLandingPageActivity
    public View mi() {
        sl();
        this.an = super.mi();
        FrameLayout frameLayout = new FrameLayout(this);
        this.oj = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.rt = new View(this);
        this.rt.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.rt.setBackgroundColor(Integer.MIN_VALUE);
        this.rt.setAlpha(0.0f);
        this.rt.setVisibility(8);
        this.oj.addView(this.rt);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = this.uh;
        this.an.setLayoutParams(layoutParams);
        this.an.setBackgroundColor(-1);
        this.oj.addView(this.an);
        return this.oj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.ar.BaseLandingPageActivity
    public void re() {
        super.re();
        t();
        ek();
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity
    public LinearLayout v() {
        return new LinearLayout(this.eb) { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.1
            @Override // android.view.ViewGroup
            public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                return TTSevenScreenWebPageActivity.this.l(motionEvent);
            }

            @Override // android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                if (TTSevenScreenWebPageActivity.this.yq || !TTSevenScreenWebPageActivity.this.by || TTSevenScreenWebPageActivity.this.tf || TTSevenScreenWebPageActivity.this.oy || TTSevenScreenWebPageActivity.this.qm) {
                    return false;
                }
                return TTSevenScreenWebPageActivity.this.k(motionEvent) || super.onTouchEvent(motionEvent);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.ar.BaseLandingPageActivity
    public void eb() {
        super.eb();
        this.d = new BottomGradientHintView(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, tp.l(this, 80.0f));
        layoutParams.gravity = 80;
        this.d.setVisibility(8);
        this.d.setAlpha(0.0f);
        this.oj.addView(this.d, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                ix((int) Math.min(Math.max(this.b + (motionEvent.getY() - this.jz), 0.0f), this.tp));
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        int ax = ax();
        if (!this.j) {
            int i = ax - this.uh;
            if (i > this.gu) {
                e();
                return true;
            }
            if (Math.abs(i) > this.gu) {
                iy();
                return true;
            }
            f();
            return true;
        }
        if (ax > this.gu) {
            f();
            return true;
        }
        this.j = false;
        iy();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(MotionEvent motionEvent) {
        ImageView imageView = this.ax;
        if (imageView != null) {
            imageView.getHitRect(this.s);
        }
        ImageView imageView2 = this.ek;
        if (imageView2 != null) {
            imageView2.getHitRect(this.sp);
        }
        TextView textView = this.iy;
        if (textView != null) {
            textView.getHitRect(this.px);
        }
        this.tf = this.s.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        this.oy = this.sp.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        boolean contains = this.px.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        this.qm = contains;
        if (this.tf || this.oy || contains || this.yq || !this.by) {
            return false;
        }
        return this.j ? st(motionEvent) : ix(motionEvent);
    }

    private boolean ix(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.o = System.currentTimeMillis();
            this.aa = motionEvent.getX();
            this.n = motionEvent.getY();
            this.jz = motionEvent.getY();
            this.au = 0.0f;
        } else if (action == 2) {
            float abs = Math.abs(motionEvent.getX() - this.aa);
            float abs2 = Math.abs(motionEvent.getY() - this.n);
            float l = tp.l(this.eb, 5.0f);
            if (abs > l || abs2 > l) {
                z = true;
            }
        }
        BottomGradientHintView bottomGradientHintView = this.d;
        if (bottomGradientHintView != null && bottomGradientHintView.getVisibility() == 0) {
            this.d.setVisibility(8);
        }
        return z;
    }

    private boolean st(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.jz = motionEvent.getY();
            this.au = 0.0f;
            return false;
        }
        if (action != 2) {
            return false;
        }
        float y = motionEvent.getY() - this.jz;
        this.au = y;
        return this.ds && y > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final float f) {
        View view = this.an;
        if (view != null) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.14
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            });
            this.an.setClipToOutline(true);
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void l() {
        super.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i) {
        View view = this.an;
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        this.an.setLayoutParams(layoutParams);
        this.b = i;
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void k() {
        st("detail_skip");
        e();
    }
}
