package com.acse.ottn;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v3 extends c0 {
    public v3(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f1891a.d() <= 1) {
            return;
        }
        this.b.setColor(this.f1891a.g());
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), this.f1891a.c()), this.f1891a.i(), this.f1891a.i(), this.b);
        this.b.setColor(this.f1891a.j());
        canvas.drawRoundRect(new RectF(this.f1891a.a() * this.f1891a.k(), 0.0f, r0 + this.f1891a.k(), this.f1891a.c()), this.f1891a.i(), this.f1891a.i(), this.b);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int d = this.f1891a.d();
        if (d <= 1) {
            return;
        }
        setMeasuredDimension(this.f1891a.k() * d, this.f1891a.c());
    }

    public v3(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public v3(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b.setStyle(Paint.Style.FILL);
    }
}
