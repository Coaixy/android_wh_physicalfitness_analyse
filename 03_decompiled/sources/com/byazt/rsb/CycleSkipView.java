package com.byazt.rsb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 1043})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CycleSkipView extends View {
    public Paint ax;
    public float dm;
    public AnimatorSet e;
    public float eb;
    public float ek;
    public ValueAnimator f;
    public boolean g;
    public float i;
    public int ix;
    public ValueAnimator iy;
    public final RectF jf;
    public float k;
    public int l;
    public float lg;
    public int m;
    public boolean mi;
    public ValueAnimator q;
    public int re;
    public Paint sl;
    public int st;
    public Paint t;
    public boolean v;

    public CycleSkipView(Context context) {
        super(context);
        this.st = Color.parseColor("#f9e8b9");
        this.ix = Color.parseColor("#ffffff");
        this.l = Color.parseColor("#7b7b7b");
        this.re = 270;
        this.mi = false;
        this.dm = 5.0f;
        this.lg = 0.0f;
        this.m = 0;
        this.v = true;
        this.ek = 0.0f;
        this.g = false;
        this.jf = new RectF();
        this.i = 1.0f;
        this.k = st(2.0f);
        this.eb = st(10.0f);
        this.re %= 360;
        ix();
        setBackgroundColor(-16711681);
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.ek, this.i);
        this.f = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.f.setDuration(1000L);
        this.f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.rsb.CycleSkipView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CycleSkipView.this.ek = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                CycleSkipView.this.postInvalidate();
            }
        });
        return this.f;
    }

    private int getMinLine() {
        return Math.min(getMeasuredHeight(), getMeasuredWidth());
    }

    private void ix() {
        Paint paint = new Paint(1);
        this.sl = paint;
        paint.setColor(this.st);
        this.sl.setStrokeWidth(this.k);
        this.sl.setAntiAlias(true);
        this.sl.setStrokeCap(Paint.Cap.ROUND);
        this.sl.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(this.ix);
        this.t.setAntiAlias(true);
        this.t.setStrokeWidth(this.k);
        this.t.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.ax = paint3;
        paint3.setColor(this.l);
        this.ax.setTextAlign(Paint.Align.CENTER);
    }

    private int l() {
        return (int) ((((this.k / 2.0f) + this.eb) * 2.0f) + st(4.0f));
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            AnimatorSet animatorSet = this.e;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.e = null;
            }
            ValueAnimator valueAnimator = this.q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.q = null;
            }
            ValueAnimator valueAnimator2 = this.iy;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.iy = null;
            }
            ValueAnimator valueAnimator3 = this.f;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.f = null;
            }
            this.ek = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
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
            size = l();
        }
        if (mode2 != 1073741824) {
            size2 = l();
        }
        ix(size, size2);
        setMeasuredDimension(size, size2);
        RectF rectF = this.jf;
        float f = this.eb;
        rectF.left = -f;
        rectF.right = f;
        rectF.top = -f;
        rectF.bottom = f;
        this.ax.setTextSize(getMinLine() / 3.0f);
    }

    private void st(Canvas canvas) {
        canvas.save();
        Paint.FontMetrics fontMetrics = this.ax.getFontMetrics();
        canvas.drawText("跳过", 0.0f, (getMinLine() / 3.0f) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f), this.ax);
        canvas.restore();
    }

    private float st(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public void st() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.e.cancel();
            this.e = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(getArcAnim());
        this.e.setInterpolator(new LinearInterpolator());
        this.e.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.rsb.CycleSkipView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                CycleSkipView.this.g = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (CycleSkipView.this.g) {
                    CycleSkipView.this.g = false;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        this.e.start();
    }

    private void ix(int i, int i2) {
        this.eb = (Math.min(i, i2) / 2.0f) - this.k;
    }

    private void ix(Canvas canvas) {
        float f;
        float max;
        float f2;
        canvas.save();
        float f3 = this.ek * 360.0f;
        if (this.mi) {
            if (this.v) {
                f = this.re;
                f3 = -f3;
            } else {
                f = this.re - f3;
            }
        } else {
            if (this.v) {
                float f4 = this.re + 360;
                max = Math.max(0.0f, 360.0f - f3);
                f2 = f4;
                canvas.drawCircle(0.0f, 0.0f, this.eb, this.t);
                canvas.drawArc(this.jf, f2, max, false, this.sl);
                canvas.restore();
            }
            f = this.re;
        }
        max = f3;
        f2 = f;
        canvas.drawCircle(0.0f, 0.0f, this.eb, this.t);
        canvas.drawArc(this.jf, f2, max, false, this.sl);
        canvas.restore();
    }

    public void st(int i, int i2) {
        if (i == 0) {
            return;
        }
        float f = i;
        this.dm = f;
        float f2 = i2;
        this.lg = f2;
        this.m = i - i2;
        this.i = f2 / f;
        st();
    }
}
