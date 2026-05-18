package com.byazt.mp;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.byazt.hd.i;

@com.byazt.od.st(st = {0, 1, 77, 890})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CycleCountDownView extends View {
    public final Rect ab;
    public Paint ax;
    public String by;
    public Bitmap c;
    public float dm;
    public boolean dw;
    public float e;
    public float eb;
    public Paint ek;
    public ValueAnimator f;
    public ValueAnimator g;
    public boolean gi;
    public boolean i;
    public int ix;
    public AnimatorSet iy;
    public String j;
    public boolean jf;
    public float k;
    public int l;
    public float lg;
    public int m;
    public boolean mi;
    public final Rect mp;
    public Bitmap p;
    public ValueAnimator q;
    public final RectF qj;
    public int re;
    public Paint sl;
    public int st;
    public Paint t;
    public String ut;
    public boolean v;
    public float vr;
    public final Rect wy;
    public Bitmap x;
    public final Rect y;
    public String yq;
    public final Rect z;

    public CycleCountDownView(Context context) {
        super(context);
        this.st = Color.parseColor("#FFDA7B");
        this.ix = Color.parseColor("#4D000000");
        this.l = Color.parseColor("#ffffff");
        this.re = 270;
        this.mi = false;
        this.dm = 5.0f;
        this.lg = 0.0f;
        this.m = 0;
        this.v = false;
        this.e = 0.0f;
        this.jf = false;
        this.i = false;
        this.dw = false;
        this.gi = false;
        this.qj = new RectF();
        this.z = new Rect();
        this.ab = new Rect();
        this.wy = new Rect();
        this.mp = new Rect();
        this.y = new Rect();
        this.vr = 1.0f;
        this.k = st(4.0f);
        this.eb = st(34.0f);
        this.re %= 360;
        ix();
        l();
        setBackgroundColor(-16711681);
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.q = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e, this.vr);
        this.q = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.q.setDuration(1000L);
        this.q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.mp.CycleCountDownView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CycleCountDownView.this.e = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                CycleCountDownView.this.postInvalidate();
            }
        });
        return this.q;
    }

    private int getMinLine() {
        return Math.min(getMeasuredHeight(), getMeasuredWidth());
    }

    private int k() {
        return (int) ((((this.k / 2.0f) + this.eb) * 2.0f) + st(4.0f));
    }

    private void l() {
        this.p = i.k(getContext(), "tt_reward_chest_gift2");
        this.x = i.k(getContext(), "tt_reward_chest_gift_open2");
        this.c = st(getContext(), "tt_reward_chest_btn_bg");
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            AnimatorSet animatorSet = this.iy;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.iy = null;
            }
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.g = null;
            }
            ValueAnimator valueAnimator2 = this.f;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f = null;
            }
            ValueAnimator valueAnimator3 = this.q;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.q = null;
            }
            this.e = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        st(canvas);
        l(canvas);
        ix(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = k();
        }
        if (mode2 != 1073741824) {
            size2 = k();
        }
        st(size, size2);
        setMeasuredDimension(size, size2);
        RectF rectF = this.qj;
        float f = this.eb;
        rectF.left = -f;
        rectF.right = f;
        rectF.top = -f;
        rectF.bottom = f;
        Rect rect = this.z;
        rect.left = 0;
        rect.top = 0;
        Bitmap bitmap = this.p;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.z;
        Bitmap bitmap2 = this.p;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
        Rect rect3 = this.ab;
        rect3.left = 0;
        rect3.top = 0;
        Bitmap bitmap3 = this.x;
        rect3.right = bitmap3 != null ? bitmap3.getWidth() : 0;
        Rect rect4 = this.ab;
        Bitmap bitmap4 = this.x;
        rect4.bottom = bitmap4 != null ? bitmap4.getHeight() : 0;
        int minLine = getMinLine();
        Rect rect5 = this.wy;
        int i3 = -minLine;
        int i4 = i3 / 2;
        rect5.left = i4;
        rect5.top = i4;
        int i5 = minLine / 2;
        rect5.right = i5;
        rect5.bottom = i5;
        Rect rect6 = this.mp;
        rect6.left = 0;
        rect6.top = 0;
        rect6.right = this.c.getWidth();
        this.mp.bottom = this.c.getHeight();
        Rect rect7 = this.y;
        rect7.left = i3 / 3;
        rect7.top = minLine / 8;
        int i6 = minLine / 3;
        rect7.right = i6;
        rect7.bottom = i6;
        this.ax.setTextSize(((i6 - r0) / 2) - ix(2.0f));
    }

    public void setBoxFinish(Bitmap bitmap) {
        this.x = bitmap;
        this.gi = true;
        Rect rect = this.ab;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.ab;
        Bitmap bitmap2 = this.x;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
    }

    public void setBoxImage(Bitmap bitmap) {
        this.p = bitmap;
        this.dw = true;
        Rect rect = this.z;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.z;
        Bitmap bitmap2 = this.p;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
    }

    public void setCanSkip(boolean z) {
        this.v = z;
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
        Paint paint4 = new Paint(1);
        this.ek = paint4;
        paint4.setFilterBitmap(true);
        this.ek.setDither(true);
    }

    private void l(Canvas canvas) {
        float f;
        canvas.save();
        float f2 = this.e * 360.0f;
        if (this.mi) {
            f = this.re - f2;
        } else {
            f = this.re;
        }
        float f3 = f;
        canvas.drawCircle(0.0f, 0.0f, this.eb, this.t);
        canvas.drawArc(this.qj, f3, f2, false, this.sl);
        canvas.restore();
    }

    private void st(int i, int i2) {
        this.eb = (Math.min(i, i2) / 2.0f) - this.k;
    }

    private void st(Canvas canvas) {
        Bitmap bitmap;
        canvas.save();
        boolean z = false;
        if (this.m <= 0 && (bitmap = this.x) != null) {
            boolean z2 = this.dw;
            if (!(z2 && this.gi) && (z2 || this.gi)) {
                bitmap = this.p;
            } else {
                z = true;
            }
        } else {
            bitmap = this.p;
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, z ? this.ab : this.z, this.wy, this.ek);
        }
        canvas.restore();
    }

    private float st(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public void st() {
        AnimatorSet animatorSet = this.iy;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.iy.cancel();
            this.iy = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.iy = animatorSet2;
        animatorSet2.playTogether(getArcAnim());
        this.iy.setInterpolator(new LinearInterpolator());
        this.iy.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.mp.CycleCountDownView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                CycleCountDownView.this.jf = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (CycleCountDownView.this.jf) {
                    CycleCountDownView.this.jf = false;
                } else {
                    CycleCountDownView.this.i = true;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        this.iy.start();
    }

    private void ix(Canvas canvas) {
        String str;
        canvas.save();
        canvas.drawBitmap(this.c, this.mp, this.y, this.ek);
        Paint.FontMetrics fontMetrics = this.ax.getFontMetrics();
        float f = (fontMetrics.bottom - fontMetrics.top) / 2.0f;
        if (TextUtils.isEmpty(this.yq)) {
            str = this.ut + this.m + this.by;
        } else if (this.m <= 0) {
            str = this.yq;
        } else {
            str = this.ut + this.m + this.by;
        }
        if (this.v) {
            str = str + "｜" + this.j;
        }
        canvas.drawText(str, 0.0f, ((getMinLine() / 3.0f) - (getMinLine() / 9.0f)) + (f / 2.0f), this.ax);
        canvas.restore();
    }

    public void st(int i, int i2, int i3) {
        float f = i;
        this.dm = f;
        float f2 = i2;
        this.lg = f2;
        this.m = i3;
        this.vr = f2 / f;
        st();
    }

    private Bitmap st(Context context, String str) {
        Drawable l = i.l(context, str);
        Bitmap createBitmap = Bitmap.createBitmap(l.getIntrinsicWidth(), l.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        l.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        l.draw(canvas);
        return createBitmap;
    }

    private float ix(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    public void st(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        this.ut = str;
        this.by = TextUtils.isEmpty(str2) ? "" : str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = "跳过";
        }
        this.j = str3;
        if (TextUtils.isEmpty(str2)) {
            str4 = "";
        }
        this.yq = str4;
    }
}
