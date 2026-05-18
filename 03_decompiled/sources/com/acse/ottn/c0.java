package com.acse.ottn;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c0 extends View implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public v1 f1891a;
    public Paint b;
    public float c;

    public c0(Context context) {
        this(context, null);
    }

    @Override // com.acse.ottn.u1
    public void a(int i, int i2) {
        this.f1891a.d(i);
        this.f1891a.a(i2);
        requestLayout();
    }

    @Override // com.acse.ottn.u1
    public v1 getIndicatorConfig() {
        return this.f1891a;
    }

    @Override // com.acse.ottn.u1
    @NonNull
    public View getIndicatorView() {
        if (this.f1891a.l()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            int b = this.f1891a.b();
            if (b == 0) {
                layoutParams.gravity = 8388691;
            } else if (b == 1) {
                layoutParams.gravity = 81;
            } else if (b == 2) {
                layoutParams.gravity = 8388693;
            }
            layoutParams.leftMargin = this.f1891a.f().f2245a;
            layoutParams.rightMargin = this.f1891a.f().c;
            layoutParams.topMargin = this.f1891a.f().b;
            layoutParams.bottomMargin = this.f1891a.f().d;
            setLayoutParams(layoutParams);
        }
        return this;
    }

    @Override // com.acse.ottn.c3
    public void onPageScrollStateChanged(int i) {
    }

    @Override // com.acse.ottn.c3
    public void onPageScrolled(int i, float f, int i2) {
        this.c = f;
        invalidate();
    }

    @Override // com.acse.ottn.c3
    public void onPageSelected(int i) {
        this.f1891a.a(i);
        invalidate();
    }

    public c0(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c0(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1891a = new v1();
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setColor(this.f1891a.g());
    }
}
