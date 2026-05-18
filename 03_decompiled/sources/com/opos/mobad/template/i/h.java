package com.opos.mobad.template.i;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h extends View {

    /* renamed from: a, reason: collision with root package name */
    private Paint f9515a;
    private LinearGradient b;
    private int[] c;
    private float[] d;

    public h(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f9515a = paint;
        paint.setAntiAlias(true);
    }

    public h a(Paint.Style style) {
        this.f9515a.setStyle(style);
        return this;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.c == null || this.d == null) {
            return;
        }
        float measuredHeight = getMeasuredHeight();
        int[] iArr = this.c;
        float[] fArr = this.d;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, measuredHeight, iArr, fArr, tileMode);
        this.b = linearGradient;
        this.f9515a.setShader(linearGradient);
        canvas.drawCircle(0.0f, com.opos.cmn.an.h.f.a.a(getContext(), 180.0f), com.opos.cmn.an.h.f.a.a(getContext(), 30.0f) + r2, this.f9515a);
        LinearGradient linearGradient2 = new LinearGradient(getMeasuredWidth(), getMeasuredHeight(), 0.0f, 0.0f, this.c, this.d, tileMode);
        this.b = linearGradient2;
        this.f9515a.setShader(linearGradient2);
        canvas.drawCircle(getMeasuredWidth(), getMeasuredHeight() - r2, r2 + com.opos.cmn.an.h.f.a.a(getContext(), 30.0f), this.f9515a);
    }

    public void a(int[] iArr, float[] fArr) {
        this.c = iArr;
        this.d = fArr;
    }
}
