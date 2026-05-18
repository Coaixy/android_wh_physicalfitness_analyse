package com.byazt.as;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.byazt.iv.tp;
import com.byazt.od.st;

@st(st = {0, 1, 2230, 2231})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DoubleColorBallAnimationView extends View {
    public int ax;
    public int dm;
    public long e;
    public final float eb;
    public boolean ek;
    public float f;
    public float g;
    public final float ix;
    public int iy;
    public float jf;
    public final float k;
    public final float l;
    public Paint lg;
    public final PorterDuffXfermode m;
    public int mi;
    public float q;
    public final long re;
    public boolean sl;
    public final float st;
    public boolean t;
    public float v;

    public DoubleColorBallAnimationView(Context context) {
        this(context, null);
    }

    private void eb() {
        this.e = -1L;
        if (this.iy <= 0) {
            setProgressBarInfo(tp.l(getContext(), 60.0f));
        }
        int min = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.iy > min && min > 0) {
            setProgressBarInfo(min);
        }
        if (this.lg == null) {
            this.lg = k();
        }
        this.t = true;
    }

    private Paint k() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    private float st(float f) {
        return ((double) f) < 0.5d ? 2.0f * f * f : ((f * 2.0f) * (2.0f - f)) - 1.0f;
    }

    public void ix() {
        eb();
        this.ek = true;
        this.sl = true;
        postInvalidate();
    }

    public void l() {
        this.ek = false;
        this.t = false;
        this.v = 0.0f;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if ((st() || !this.sl) && this.t) {
            if (this.sl) {
                long nanoTime = System.nanoTime() / 1000000;
                if (this.e < 0) {
                    this.e = nanoTime;
                }
                float f = (nanoTime - this.e) / 400.0f;
                this.v = f;
                int i = (int) f;
                r1 = ((this.ax + i) & 1) == 1;
                this.v = f - i;
            }
            try {
                float st = st(this.v);
                int i2 = this.iy;
                int saveLayer = canvas.saveLayer(0.0f, 0.0f, i2, i2, this.lg, 31);
                float f2 = (this.jf * st) + this.g;
                float f3 = ((double) st) < 0.5d ? st * 2.0f : 2.0f - (st * 2.0f);
                float f4 = this.q;
                float f5 = (0.25f * f3 * f4) + f4;
                this.lg.setColor(r1 ? this.dm : this.mi);
                canvas.drawCircle(f2, this.f, f5, this.lg);
                float f6 = this.iy - f2;
                float f7 = this.q;
                float f8 = f7 - ((f3 * 0.375f) * f7);
                this.lg.setColor(r1 ? this.mi : this.dm);
                this.lg.setXfermode(this.m);
                canvas.drawCircle(f6, this.f, f8, this.lg);
                this.lg.setXfermode(null);
                canvas.restoreToCount(saveLayer);
            } catch (Throwable unused) {
            }
            postInvalidateDelayed(17L);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.iy <= min || min <= 0) {
            return;
        }
        setProgressBarInfo(min);
    }

    public void setCycleBias(int i) {
        this.ax = i;
    }

    public void setProgress(float f) {
        if (!this.t) {
            eb();
        }
        this.v = f;
        this.ek = false;
        this.sl = false;
        postInvalidate();
    }

    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.iy = i;
            this.f = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.q = f;
            float f2 = (i * 0.16f) + f;
            this.g = f2;
            this.jf = i - (f2 * 2.0f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            ix();
        } else {
            l();
        }
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean st() {
        return this.ek;
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.st = 0.25f;
        this.ix = 0.375f;
        this.l = 0.16f;
        this.k = 0.32f;
        this.eb = 400.0f;
        this.re = 17L;
        this.mi = -119723;
        this.dm = -14289682;
        this.m = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.sl = false;
        this.t = false;
        this.ax = 0;
        this.ek = false;
        this.e = -1L;
        this.iy = -1;
    }
}
