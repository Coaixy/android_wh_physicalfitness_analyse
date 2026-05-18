package com.byazt.bs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.byazt.hv.jf;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 716, 1537})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TTCountdownViewForCircle extends View implements k {
    public boolean ax;
    public ValueAnimator c;
    public int dm;
    public ValueAnimator dw;
    public Paint e;
    public float eb;
    public boolean ek;
    public Paint f;
    public float g;
    public ValueAnimator gi;
    public RectF i;
    public int ix;
    public Paint iy;
    public float jf;
    public int k;
    public int l;
    public boolean lg;
    public float m;
    public float mi;
    public st p;
    public Paint q;
    public boolean qj;
    public float re;
    public float sl;
    public int st;
    public String t;
    public float v;
    public AnimatorSet x;
    public AtomicBoolean z;

    public TTCountdownViewForCircle(Context context) {
        this(context, null);
    }

    private void eb() {
        float f = this.mi;
        this.i = new RectF(-f, -f, f, f);
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.dw;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.dw = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g, 0.0f);
        this.dw = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.dw.setDuration((long) (st(this.g, this.m) * 1000.0f));
        this.dw.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.bs.TTCountdownViewForCircle.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownViewForCircle.this.g = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownViewForCircle.this.invalidate();
            }
        });
        return this.dw;
    }

    private ValueAnimator getNumAnim() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.c = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.jf, 0.0f);
        this.c = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.c.setDuration((long) (st(this.jf, this.v) * 1000.0f));
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.bs.TTCountdownViewForCircle.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownViewForCircle.this.jf = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownViewForCircle.this.invalidate();
            }
        });
        return this.c;
    }

    private void k() {
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(this.st);
        this.e.setStrokeWidth(this.eb);
        this.e.setAntiAlias(true);
        Paint paint2 = this.e;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.iy = paint3;
        paint3.setColor(this.l);
        this.iy.setAntiAlias(true);
        this.iy.setStrokeWidth(this.eb);
        this.iy.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint(1);
        this.f = paint4;
        paint4.setColor(this.ix);
        this.f.setAntiAlias(true);
        this.f.setStrokeWidth(this.eb / 2.0f);
        this.f.setStyle(style);
        Paint paint5 = new Paint(1);
        this.q = paint5;
        paint5.setColor(this.k);
        this.f.setAntiAlias(true);
        this.q.setTextSize(this.re);
        this.q.setTextAlign(Paint.Align.CENTER);
    }

    private void mi() {
        try {
            AnimatorSet animatorSet = this.x;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.x = null;
            }
            ValueAnimator valueAnimator = this.gi;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.gi = null;
            }
            ValueAnimator valueAnimator2 = this.c;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.c = null;
            }
            ValueAnimator valueAnimator3 = this.dw;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.dw = null;
            }
            this.g = 1.0f;
            this.jf = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
    }

    private int re() {
        return (int) ((((this.eb / 2.0f) + this.mi) * 2.0f) + st(4.0f));
    }

    public st getCountdownListener() {
        return this.p;
    }

    @Override // com.byazt.bs.k
    public View getView() {
        return this;
    }

    public void l() {
        AnimatorSet animatorSet;
        try {
            if (this.ek || (animatorSet = this.x) == null) {
                return;
            }
            animatorSet.resume();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        mi();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        ix(canvas);
        st(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = re();
        }
        if (mode2 != 1073741824) {
            size2 = re();
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.z.set(z);
        if (this.ek) {
            return;
        }
        if (this.z.get()) {
            l();
        } else {
            ix();
        }
    }

    @Override // com.byazt.bs.k
    public void setCountDownTime(int i) {
        float f = i;
        this.v = f;
        this.m = f;
        mi();
    }

    @Override // com.byazt.bs.k
    public void setCountdownListener(st stVar) {
        this.p = stVar;
        this.z.get();
    }

    public float st(float f, float f2) {
        return f * f2;
    }

    public TTCountdownViewForCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public float st(float f, int i) {
        return i * f;
    }

    public TTCountdownViewForCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.st = Color.parseColor("#fce8b6");
        this.ix = Color.parseColor("#f0f0f0");
        this.l = Color.parseColor("#ffffff");
        this.k = Color.parseColor("#7c7c7c");
        this.eb = 2.0f;
        this.re = 12.0f;
        this.mi = 18.0f;
        this.dm = 270;
        this.lg = false;
        this.m = 5.0f;
        this.v = 5.0f;
        this.sl = 0.8f;
        this.t = "跳过";
        this.ax = false;
        this.ek = false;
        this.g = 1.0f;
        this.jf = 1.0f;
        this.qj = false;
        this.z = new AtomicBoolean(true);
        this.eb = st(2.0f);
        this.mi = st(18.0f);
        this.re = ix(12.0f);
        this.dm %= 360;
        k();
        eb();
    }

    private void ix(Canvas canvas) {
        float f;
        canvas.save();
        float st = st(this.g, 360);
        if (this.lg) {
            f = this.dm - st;
        } else {
            f = this.dm;
        }
        float f2 = f;
        canvas.drawCircle(0.0f, 0.0f, this.mi, this.iy);
        canvas.drawCircle(0.0f, 0.0f, this.mi, this.f);
        canvas.drawArc(this.i, f2, st, false, this.e);
        canvas.restore();
    }

    private void st(Canvas canvas) {
        canvas.save();
        Paint.FontMetrics fontMetrics = this.q.getFontMetrics();
        String eg = jf.ix().eg();
        this.t = eg;
        if (TextUtils.isEmpty(eg)) {
            this.t = "跳过";
        }
        canvas.drawText(this.t, 0.0f, 0.0f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.q);
        canvas.restore();
    }

    private float ix(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    @Override // com.byazt.bs.k
    public void st() {
        if (this.ek) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.x.cancel();
            this.x = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        animatorSet2.playTogether(getNumAnim(), getArcAnim());
        this.x.setInterpolator(new LinearInterpolator());
        this.x.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.bs.TTCountdownViewForCircle.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TTCountdownViewForCircle.this.qj = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTCountdownViewForCircle.this.qj) {
                    TTCountdownViewForCircle.this.qj = false;
                } else if (TTCountdownViewForCircle.this.p != null) {
                    TTCountdownViewForCircle.this.p.st();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        try {
            Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
            declaredField.setAccessible(true);
            if (declaredField.getFloat(null) < 1.0f) {
                declaredField.setFloat(null, 1.0f);
            }
        } catch (Throwable unused) {
        }
        this.x.start();
        if (this.z.get()) {
            return;
        }
        ix();
    }

    public void ix() {
        try {
            AnimatorSet animatorSet = this.x;
            if (animatorSet != null) {
                animatorSet.pause();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.bs.k
    public void st(boolean z) {
        this.ek = z;
        if (z) {
            mi();
        }
    }

    private float st(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }
}
