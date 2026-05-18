package com.opos.mobad.template.cmn;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends View {

    /* renamed from: a, reason: collision with root package name */
    private Paint f8840a;
    private LinearGradient b;
    private int[] c;
    private float[] d;
    private float e;
    private float f;

    public g(Context context, int[] iArr, float[] fArr) {
        super(context);
        this.f = 10.0f;
        this.c = iArr;
        this.d = fArr;
        Paint paint = new Paint();
        this.f8840a = paint;
        paint.setAntiAlias(true);
    }

    public g a(float f) {
        this.e = f;
        return this;
    }

    public g b(float f) {
        this.f = f;
        this.f8840a.setStrokeWidth(f);
        return this;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.c == null || this.d == null) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredHeight(), this.c, this.d, Shader.TileMode.CLAMP);
        this.b = linearGradient;
        this.f8840a.setShader(linearGradient);
        float f = this.f / 2.0f;
        RectF rectF = new RectF(f, f, getMeasuredWidth() - f, getMeasuredHeight() - f);
        float f2 = this.e;
        canvas.drawRoundRect(rectF, f2, f2, this.f8840a);
    }

    public g a(Paint.Style style) {
        this.f8840a.setStyle(style);
        return this;
    }
}
