package com.acse.ottn;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class j0 extends c0 {
    public int d;
    public int e;
    public int f;

    public j0(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int d = this.f1891a.d();
        if (d <= 1) {
            return;
        }
        float f = 0.0f;
        int i = 0;
        while (i < d) {
            this.b.setColor(this.f1891a.a() == i ? this.f1891a.j() : this.f1891a.g());
            int k = this.f1891a.a() == i ? this.f1891a.k() : this.f1891a.h();
            float f2 = this.f1891a.a() == i ? this.e : this.d;
            canvas.drawCircle(f + f2, this.f, f2, this.b);
            f += k + this.f1891a.e();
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
        this.d = this.f1891a.h() / 2;
        int k = this.f1891a.k() / 2;
        this.e = k;
        this.f = Math.max(k, this.d);
        int i3 = d - 1;
        setMeasuredDimension((this.f1891a.e() * i3) + this.f1891a.k() + (this.f1891a.h() * i3), Math.max(this.f1891a.h(), this.f1891a.k()));
    }

    public j0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public j0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = this.f1891a.h() / 2;
        this.e = this.f1891a.k() / 2;
    }
}
