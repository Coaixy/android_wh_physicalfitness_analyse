package com.kwad.components.ad.reward.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class JinniuCouponLayout extends LinearLayout {
    private RectF EA;
    private RectF EB;
    private Path ED;
    private float Ew;
    private Rect Ex;
    private RectF Ey;
    private RectF Ez;

    @ColorInt
    private int endColor;
    private Paint mPaint;
    private float mRadius;

    @ColorInt
    private int startColor;

    public JinniuCouponLayout(Context context) {
        super(context);
        this.mPaint = new Paint();
        this.Ew = 4.0f;
        this.mRadius = 10.0f;
        this.Ex = new Rect();
        this.Ey = new RectF();
        this.Ez = new RectF();
        this.EA = new RectF();
        this.EB = new RectF();
        this.ED = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        a(context, null, 0);
    }

    private void a(Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_JinniuCouponLayout, i, 0);
        this.mRadius = obtainStyledAttributes.getDimension(R.styleable.ksad_JinniuCouponLayout_ksad_outerRadius, 4.0f);
        this.Ew = obtainStyledAttributes.getDimension(R.styleable.ksad_JinniuCouponLayout_ksad_verticalRadius, 10.0f);
        obtainStyledAttributes.recycle();
        this.mPaint.setAntiAlias(true);
    }

    private void setGradientPaint(RectF rectF) {
        this.mPaint.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, this.startColor, this.endColor, Shader.TileMode.CLAMP));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.Ex.setEmpty();
        getDrawingRect(this.Ex);
        this.Ey.set(this.Ex);
        if (getChildCount() > 1) {
            View childAt = getChildAt(0);
            RectF rectF = this.Ez;
            if (rectF == null) {
                this.Ez = new RectF();
            } else {
                rectF.setEmpty();
            }
            RectF rectF2 = this.EA;
            if (rectF2 == null) {
                this.EA = new RectF();
            } else {
                rectF2.setEmpty();
            }
            float measuredWidth = childAt.getMeasuredWidth();
            Rect rect = this.Ex;
            float f = rect.left + measuredWidth;
            RectF rectF3 = this.Ez;
            int i = rect.top;
            float f2 = this.Ew;
            rectF3.set(f, i - f2, (2.0f * f2) + f, i + f2);
            RectF rectF4 = this.EA;
            RectF rectF5 = this.Ez;
            float f3 = rectF5.left;
            int i2 = this.Ex.bottom;
            float f4 = this.Ew;
            rectF4.set(f3, i2 - f4, rectF5.right, i2 + f4);
            a(this.ED, this.Ey, this.Ez, this.EA);
            setGradientPaint(this.Ey);
            canvas.drawPath(this.ED, this.mPaint);
        }
        super.dispatchDraw(canvas);
    }

    private void a(Path path, RectF rectF, RectF rectF2, RectF rectF3) {
        path.reset();
        RectF rectF4 = this.Ey;
        path.moveTo(rectF4.left, rectF4.top + this.mRadius);
        this.EB.set(rectF);
        RectF rectF5 = this.EB;
        float f = rectF5.top;
        float f2 = this.mRadius;
        rectF5.bottom = f + (f2 * 2.0f);
        rectF5.right = rectF5.left + (f2 * 2.0f);
        path.arcTo(rectF5, 180.0f, 90.0f);
        path.lineTo(rectF2.left, rectF2.top);
        path.arcTo(rectF2, -180.0f, -180.0f);
        path.lineTo(rectF.width() - this.mRadius, rectF.top);
        this.EB.set(rectF);
        RectF rectF6 = this.EB;
        float f3 = rectF6.right;
        float f4 = this.mRadius;
        rectF6.left = f3 - (f4 * 2.0f);
        rectF6.bottom = rectF6.top + (f4 * 2.0f);
        path.arcTo(rectF6, 270.0f, 90.0f);
        this.EB.set(rectF);
        RectF rectF7 = this.EB;
        float f5 = rectF7.right;
        float f6 = this.mRadius;
        rectF7.left = f5 - (f6 * 2.0f);
        rectF7.top = rectF7.bottom - (f6 * 2.0f);
        path.arcTo(rectF7, 0.0f, 90.0f);
        path.lineTo(rectF3.right, rectF3.bottom);
        path.arcTo(rectF3, 0.0f, -180.0f);
        path.lineTo(rectF.left + this.mRadius, rectF.bottom);
        this.EB.set(rectF);
        RectF rectF8 = this.EB;
        float f7 = rectF8.left;
        float f8 = this.mRadius;
        rectF8.right = f7 + (f8 * 2.0f);
        rectF8.top = rectF8.bottom - (f8 * 2.0f);
        path.arcTo(rectF8, 90.0f, 90.0f);
    }

    public JinniuCouponLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaint = new Paint();
        this.Ew = 4.0f;
        this.mRadius = 10.0f;
        this.Ex = new Rect();
        this.Ey = new RectF();
        this.Ez = new RectF();
        this.EA = new RectF();
        this.EB = new RectF();
        this.ED = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        a(context, attributeSet, 0);
    }

    public JinniuCouponLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.Ew = 4.0f;
        this.mRadius = 10.0f;
        this.Ex = new Rect();
        this.Ey = new RectF();
        this.Ez = new RectF();
        this.EA = new RectF();
        this.EB = new RectF();
        this.ED = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        a(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public JinniuCouponLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPaint = new Paint();
        this.Ew = 4.0f;
        this.mRadius = 10.0f;
        this.Ex = new Rect();
        this.Ey = new RectF();
        this.Ez = new RectF();
        this.EA = new RectF();
        this.EB = new RectF();
        this.ED = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        a(context, attributeSet, i);
    }
}
