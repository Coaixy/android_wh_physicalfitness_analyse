package com.acse.ottn;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class o3 extends c0 {
    public RectF d;

    public o3(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int d = this.f1891a.d();
        if (d <= 1) {
            return;
        }
        int i = 0;
        float f = 0.0f;
        while (i < d) {
            this.b.setColor(this.f1891a.a() == i ? this.f1891a.j() : this.f1891a.g());
            this.d.set(f, 0.0f, (this.f1891a.a() == i ? this.f1891a.k() : this.f1891a.h()) + f, this.f1891a.c());
            f += r4 + this.f1891a.e();
            canvas.drawRoundRect(this.d, this.f1891a.i(), this.f1891a.i(), this.b);
            i++;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int d = this.f1891a.d();
        if (d <= 1) {
            return;
        }
        int i3 = d - 1;
        setMeasuredDimension((this.f1891a.e() * i3) + (this.f1891a.h() * i3) + this.f1891a.k(), this.f1891a.c());
    }

    public o3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public o3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new RectF();
    }
}
