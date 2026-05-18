package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LiveGradientBackgroundView extends View {
    private static final float[] Zo = {0.0f, 1.0f};
    private Path Zp;
    private LinearGradient Zq;
    private int[] Zr;
    private float[] Zs;
    private Paint Zt;
    private float Zu;
    private LinearGradient Zv;
    private int[] Zw;
    private float[] Zx;
    private float Zy;
    private com.kwad.sdk.g.b<RectF, RectF> Zz;
    private Paint mPaint;

    public LiveGradientBackgroundView(Context context) {
        this(context, null);
    }

    private void init() {
        this.mPaint = new Paint();
        this.Zt = new Paint();
        this.mPaint.setAntiAlias(true);
        this.Zt.setAntiAlias(true);
        this.Zr = new int[]{1716650237, 859570429};
        this.Zs = Zo;
    }

    private void td() {
        this.Zp = null;
        postInvalidateDelayed(20L);
    }

    private void te() {
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (height - getPaddingTop()) - getPaddingBottom();
        if (this.Zp == null) {
            RectF rectF = new RectF(0.0f, 0.0f, paddingLeft, paddingTop);
            Path path = new Path();
            this.Zp = path;
            float f = this.Zy;
            path.addRoundRect(rectF, f, f, Path.Direction.CCW);
            RectF apply = this.Zz.apply(rectF);
            float f2 = apply.left;
            float f3 = apply.top;
            float f4 = apply.right;
            float f5 = apply.bottom;
            int[] iArr = this.Zr;
            float[] fArr = this.Zs;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.Zq = new LinearGradient(f2, f3, f4, f5, iArr, fArr, tileMode);
            if (this.Zw == null || this.Zx == null) {
                this.Zv = null;
            } else {
                this.Zv = new LinearGradient(apply.left, apply.top, apply.right, apply.bottom, this.Zw, this.Zx, tileMode);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.Zp == null) {
            te();
        }
        canvas.save();
        this.mPaint.setShader(this.Zq);
        this.mPaint.setStyle(Paint.Style.FILL);
        canvas.clipPath(this.Zp);
        canvas.drawPath(this.Zp, this.mPaint);
        LinearGradient linearGradient = this.Zv;
        if (linearGradient != null) {
            this.Zt.setShader(linearGradient);
            this.Zt.setStyle(Paint.Style.STROKE);
            this.Zt.setStrokeWidth(this.Zu);
            canvas.drawPath(this.Zp, this.Zt);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        td();
    }

    public void setBackgroundCornerRadius(float f) {
        this.Zy = f;
        td();
    }

    public void setBorderWidth(float f) {
        this.Zu = f;
        td();
    }

    public void setGradientRectFMapper(com.kwad.sdk.g.b<RectF, RectF> bVar) {
        this.Zz = bVar;
        td();
    }

    public LiveGradientBackgroundView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LiveGradientBackgroundView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Zu = com.kwad.sdk.c.a.a.a(getContext(), 1.0f) + 0.0f;
        this.Zy = 100.0f;
        this.Zz = new com.kwad.sdk.g.b<RectF, RectF>() { // from class: com.kwad.components.core.innerEc.live.widget.LiveGradientBackgroundView.1
            private static RectF a(RectF rectF) {
                return rectF;
            }

            @Override // com.kwad.sdk.g.b
            public final /* synthetic */ RectF apply(RectF rectF) {
                return a(rectF);
            }
        };
        init();
    }
}
