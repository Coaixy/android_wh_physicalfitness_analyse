package com.byazt.so;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EditText;
import com.byazt.gnl.k;

@com.byazt.od.st(st = {0, 1, 677, 2103})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UGEditText extends EditText {
    public k st;

    public UGEditText(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.st;
        if (kVar != null) {
            int[] st = kVar.st(i, i2);
            super.onMeasure(st[0], st[1]);
        } else {
            super.onMeasure(i, i2);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.st;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void st(k kVar) {
        this.st = kVar;
    }
}
