package com.kwad.sdk.core.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ScaleAnimSeekBar extends View {
    private Rect baA;
    private Rect baB;
    private Drawable baC;
    private boolean baD;
    private boolean baE;
    private boolean baF;
    private boolean baG;
    private boolean baH;
    private WeakReference<a> baI;
    private boolean baJ;
    private boolean baK;
    private ValueAnimator baL;
    private ValueAnimator baM;
    private ValueAnimator baN;
    private float baO;
    private float baP;
    private float baQ;
    private float baR;
    private int baS;
    private boolean baT;
    private Paint bae;
    private int baf;
    private int bag;
    private int bah;
    private int bai;
    private int baj;
    private int bak;
    private int bal;
    private int bam;
    private boolean ban;
    private int bao;
    private int bap;
    private int baq;
    private int bar;
    private int bas;
    private int bat;
    private int bau;
    private GradientDrawable bav;
    private GradientDrawable baw;
    private GradientDrawable bax;
    private Rect bay;
    private Rect baz;

    public interface a {
        void a(ScaleAnimSeekBar scaleAnimSeekBar);

        void a(ScaleAnimSeekBar scaleAnimSeekBar, boolean z);

        void zU();
    }

    public ScaleAnimSeekBar(Context context) {
        this(context, null);
    }

    private void E(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (this.baJ) {
            this.bao = (int) (i - ((this.baS * 2) * (this.baP - this.baO)));
        } else {
            this.bao = i - (this.baS * 2);
        }
        Rect rect = this.bay;
        int i3 = this.bam;
        int i4 = -i3;
        rect.top = i4;
        rect.bottom = -i4;
        boolean z = this.ban;
        rect.left = (z ? -i : -this.bao) / 2;
        rect.right = z ? i / 2 : this.bao / 2;
        Rect rect2 = this.baz;
        int i5 = -i3;
        rect2.top = i5;
        rect2.bottom = -i5;
        rect2.left = (z ? -i : -this.bao) / 2;
        int i6 = this.bao;
        rect2.right = (-i6) / 2;
        Rect rect3 = this.baA;
        rect3.top = -i3;
        rect3.bottom = -rect2.top;
        rect3.left = (z ? -i : -i6) / 2;
        rect3.right = (-i6) / 2;
        Rect rect4 = this.baB;
        int i7 = this.bai;
        rect4.top = -i7;
        rect4.bottom = i7;
        rect4.left = ((-i6) / 2) - i7;
        rect4.right = ((-i6) / 2) + i7;
        setThumbDrawable(this.baC);
        setProgress(this.baq);
        setSecondaryProgress(this.bas);
    }

    private void bL(boolean z) {
        if (this.baJ) {
            if (z) {
                bM(true);
                bN(true);
            } else {
                bM(false);
                bN(false);
            }
        }
    }

    private void bM(boolean z) {
        float f = this.baO;
        float f2 = z ? this.baP : 1.0f;
        ValueAnimator valueAnimator = this.baL;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.baL = valueAnimator2;
            valueAnimator2.setDuration(250L);
            this.baL.setInterpolator(new LinearInterpolator());
            this.baL.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    ScaleAnimSeekBar.this.baO = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar.this.requestLayout();
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.baL.setFloatValues(f, f2);
        this.baL.start();
    }

    private void bN(boolean z) {
        float f = this.baQ;
        float f2 = z ? this.baR : 1.0f;
        ValueAnimator valueAnimator = this.baM;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.baM = valueAnimator2;
            valueAnimator2.setDuration(250L);
            this.baM.setInterpolator(new LinearInterpolator());
            this.baM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    ScaleAnimSeekBar.this.baQ = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar.this.requestLayout();
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.baM.setFloatValues(f, f2);
        this.baM.start();
    }

    private void cm(Context context) {
        this.baJ = true;
        this.baS = com.kwad.sdk.c.a.a.a(context, 10.0f);
        this.bai = com.kwad.sdk.c.a.a.a(context, 3.0f);
        this.bap = com.kwad.sdk.c.a.a.a(context, 20.0f);
        this.baC = null;
        this.baK = false;
        this.bam = com.kwad.sdk.c.a.a.a(context, 0.5f);
        this.bal = com.kwad.sdk.c.a.a.a(context, 1.0f);
        this.baf = 654311423;
        this.bag = -1;
        this.bah = 1090519039;
        this.baj = 0;
        this.bak = 100;
        this.ban = false;
    }

    private void d(Canvas canvas) {
        canvas.save();
        Drawable drawable = this.baC;
        if (drawable != null) {
            drawable.setBounds(this.baB);
            this.baC.draw(canvas);
        } else {
            this.bae.setColor(this.bag);
            canvas.drawCircle(this.baB.centerX(), this.baB.centerY(), (this.baB.width() * this.baO) / 2.0f, this.bae);
        }
        canvas.restore();
    }

    private float eG(int i) {
        int i2 = this.bao;
        int i3 = this.baj;
        return ((i2 * (i - i3)) / (this.bak - i3)) - (i2 / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int eH(int i) {
        int i2 = this.bao;
        return i > i2 / 2 ? this.bak : i < (-i2) / 2 ? this.baj : Math.round(((i + (i2 / 2.0f)) * (this.bak - this.baj)) / i2) + this.baj;
    }

    private a getOnSeekBarChangedListener() {
        WeakReference<a> weakReference = this.baI;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean h(float f, float f2) {
        int i;
        int i2;
        Rect rect = this.baB;
        int i3 = rect.left;
        int i4 = rect.right;
        if (i3 >= i4 || (i = rect.top) >= (i2 = rect.bottom)) {
            return false;
        }
        float f3 = this.baO;
        int i5 = this.bap;
        return f >= (((float) i3) * f3) - ((float) i5) && f <= (((float) i4) * f3) + ((float) i5) && f2 >= (((float) i) * f3) - ((float) i5) && f2 <= (((float) i2) * f3) + ((float) i5);
    }

    private boolean i(float f, float f2) {
        int i;
        int i2;
        Rect rect = this.bay;
        int i3 = rect.left;
        int i4 = rect.right;
        if (i3 >= i4 || (i = rect.top) >= (i2 = rect.bottom)) {
            return false;
        }
        float f3 = this.baQ;
        int i5 = this.bap;
        return f >= (((float) i3) * f3) - ((float) i5) && f <= (((float) i4) * f3) + ((float) i5) && f2 >= (((float) i) * f3) - ((float) i5) && f2 <= (((float) i2) * f3) + ((float) i5);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            cm(context);
        }
        Paint paint = new Paint();
        this.bae = paint;
        paint.setStyle(Paint.Style.FILL);
        this.bae.setAntiAlias(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.bav = gradientDrawable;
        gradientDrawable.setShape(0);
        this.bav.setColor(this.baf);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.baw = gradientDrawable2;
        gradientDrawable2.setShape(0);
        this.baw.setColor(this.bag);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.bax = gradientDrawable3;
        gradientDrawable3.setShape(0);
        this.bax.setColor(this.bah);
        this.bay = new Rect();
        this.baz = new Rect();
        this.baB = new Rect();
        this.baA = new Rect();
        this.baq = this.baj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(float f) {
        Rect rect = this.baB;
        int i = this.bai;
        rect.left = (int) (f - i);
        rect.right = (int) (i + f);
        this.baz.right = (int) f;
        invalidate();
    }

    private float p(float f) {
        float f2 = this.bao / 2;
        if (f > f2) {
            return f2;
        }
        float f3 = -f2;
        return f < f3 ? f3 : f;
    }

    public final void bK(boolean z) {
        this.baT = z;
        bL(z);
    }

    public int getMaxProgress() {
        return this.bak;
    }

    public int getProgress() {
        return this.baq;
    }

    public int getProgressLength() {
        return this.bao;
    }

    public int getProgressX() {
        return (int) (getX() + (this.bai * this.baP));
    }

    public int getSecondaryProgress() {
        return this.bas;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.bau / 2, this.bat / 2);
        a(canvas, this.bay, this.bav);
        a(canvas, this.baA, this.bax);
        a(canvas, this.baz, this.baw);
        if (this.baT) {
            d(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            this.bau = size;
        } else {
            this.bau = getWidth();
        }
        if (mode2 == 1073741824) {
            this.bat = size2;
        } else {
            this.bat = getHeight();
        }
        E(this.bau, this.bat);
        setMeasuredDimension(this.bau, this.bat);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX() - (this.bau / 2);
        float y = motionEvent.getY() - (this.bat / 2);
        ViewParent parent = getParent();
        a onSeekBarChangedListener = getOnSeekBarChangedListener();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.baH = false;
                if (this.baE || this.baD) {
                    this.baE = false;
                    this.baD = false;
                    a(eH((int) x), this.baK, true);
                    if (onSeekBarChangedListener != null) {
                        onSeekBarChangedListener.a(this);
                    }
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else if (action == 2 && (this.baD || this.baE)) {
                a(eH((int) x), false, true);
            }
        } else {
            if (!this.baG) {
                return super.onTouchEvent(motionEvent);
            }
            if (h(x, y)) {
                bL(true);
                this.baD = true;
                this.baH = true;
                if (onSeekBarChangedListener != null) {
                    onSeekBarChangedListener.zU();
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if (i(x, y)) {
                bL(true);
                this.baE = true;
                if (onSeekBarChangedListener != null) {
                    onSeekBarChangedListener.zU();
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return true;
    }

    public void setMaxProgress(int i) {
        this.bak = i;
    }

    public void setMinProgress(int i) {
        this.baj = i;
        if (this.baq < i) {
            this.baq = i;
        }
    }

    public void setOnSeekBarChangeListener(a aVar) {
        this.baI = new WeakReference<>(aVar);
    }

    public void setProgress(int i) {
        a(i, false, false);
    }

    public void setProgressBackgroundColor(@ColorInt int i) {
        this.baf = i;
        this.bav.setColor(i);
    }

    public void setProgressColor(@ColorInt int i) {
        this.bag = i;
        this.baw.setColor(i);
    }

    public void setSecondaryProgress(int i) {
        int i2 = this.baj;
        if (i <= i2 || i >= (i2 = this.bak)) {
            i = i2;
        }
        this.bas = i;
        this.baA.right = (int) p(eG(i));
        invalidate();
    }

    public void setSecondaryProgressColor(@ColorInt int i) {
        this.bah = i;
        this.bax.setColor(i);
    }

    public void setThumbDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.baC = drawable;
    }

    public void setThumbEnable(boolean z) {
        this.baG = z;
    }

    public void setThumbScale(float f) {
        this.baO = f;
    }

    public void setThumbTouchOffset(int i) {
        this.bap = i;
        invalidate();
    }

    public ScaleAnimSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void i(boolean z, int i) {
        if (!z) {
            this.baq = i;
            o(p(eG(i)));
            return;
        }
        float p = p(eG(this.baq));
        float p2 = p(eG(i));
        ValueAnimator valueAnimator = this.baN;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.baN = valueAnimator2;
            valueAnimator2.setDuration(300L);
            this.baN.setInterpolator(new Interpolator() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.1
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f - 1.0f;
                    return (f2 * f2 * f2) + 1.0f;
                }
            });
            this.baN.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar scaleAnimSeekBar = ScaleAnimSeekBar.this;
                    scaleAnimSeekBar.baq = scaleAnimSeekBar.eH((int) floatValue);
                    ScaleAnimSeekBar.this.o(floatValue);
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.baN.setFloatValues(p, p2);
        this.baN.start();
    }

    public ScaleAnimSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bak = 100;
        this.ban = false;
        this.baC = null;
        this.baD = false;
        this.baE = false;
        this.baF = false;
        this.baG = true;
        this.baJ = true;
        this.baK = false;
        this.baO = 1.0f;
        this.baP = 1.34f;
        this.baQ = 1.0f;
        this.baR = 2.0f;
        init(context, attributeSet);
    }

    private void a(Canvas canvas, Rect rect, GradientDrawable gradientDrawable) {
        canvas.save();
        Rect rect2 = new Rect();
        float f = rect.top;
        float f2 = this.baQ;
        rect2.top = (int) (f * f2);
        rect2.bottom = (int) (rect.bottom * f2);
        rect2.left = rect.left;
        rect2.right = rect.right;
        gradientDrawable.setBounds(rect2);
        gradientDrawable.setCornerRadius(this.bal * this.baQ);
        gradientDrawable.draw(canvas);
        canvas.restore();
    }

    private void a(int i, boolean z, boolean z2) {
        int i2 = this.baj;
        if (i <= i2 || i >= (i2 = this.bak)) {
            i = i2;
        }
        i(z, i);
        a onSeekBarChangedListener = getOnSeekBarChangedListener();
        if (onSeekBarChangedListener != null && this.bar != this.baq) {
            this.baF = z2;
            onSeekBarChangedListener.a(this, z2);
            this.baF = false;
        }
        this.bar = this.baq;
    }
}
