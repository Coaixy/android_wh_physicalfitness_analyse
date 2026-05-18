package com.tianmu.biz.widget.sway;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.tianmu.biz.utils.z;
import com.tianmu.c.g.j1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TeetertotterProgressBar extends View {

    /* renamed from: a, reason: collision with root package name */
    private final Paint f10472a;
    private final int b;
    private float c;

    public TeetertotterProgressBar(Context context) {
        super(context);
        this.f10472a = new Paint(1);
        int a2 = z.a(24);
        this.b = a2;
        this.c = a2;
        a();
    }

    private void a() {
        this.f10472a.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f10472a.setColor(Color.parseColor("#4D000000"));
        canvas.drawCircle(this.c, getHeight() / 2.0f, this.c, this.f10472a);
        canvas.drawCircle(getWidth() - this.c, getHeight() / 2.0f, this.c, this.f10472a);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
    }

    public TeetertotterProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10472a = new Paint(1);
        int a2 = z.a(24);
        this.b = a2;
        this.c = a2;
        a(context, attributeSet);
        a();
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j1.c.f10599a);
        this.c = obtainStyledAttributes.getDimension(j1.c.b, this.b);
        obtainStyledAttributes.recycle();
    }

    public TeetertotterProgressBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f10472a = new Paint(1);
        int a2 = z.a(24);
        this.b = a2;
        this.c = a2;
        a(context, attributeSet);
        a();
    }
}
