package com.byazt.ck;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.byazt.gnl.k;
import com.byazt.lr.l;

@com.byazt.od.st(st = {0, 1, 1379, 1690})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DislikeView extends View {
    public Paint dm;
    public Paint eb;
    public int ix;
    public RectF k;
    public int l;
    public int lg;
    public float mi;
    public Paint re;
    public k st;

    public DislikeView(Context context) {
        super(context);
        st();
    }

    private void st() {
        Paint paint = new Paint();
        this.eb = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.dm = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.re = paint3;
        paint3.setAntiAlias(true);
        setBackgroundColor(0);
    }

    @Override // android.view.View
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

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setBackgroundColor(0);
        RectF rectF = this.k;
        float f = this.mi;
        canvas.drawRoundRect(rectF, f, f, this.re);
        RectF rectF2 = this.k;
        float f2 = this.mi;
        canvas.drawRoundRect(rectF2, f2, f2, this.eb);
        int i = this.ix;
        int i2 = this.l;
        canvas.drawLine(i * 0.3f, i2 * 0.3f, i * 0.7f, i2 * 0.7f, this.dm);
        int i3 = this.ix;
        int i4 = this.l;
        canvas.drawLine(i3 * 0.7f, i4 * 0.3f, i3 * 0.3f, i4 * 0.7f, this.dm);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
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
        this.ix = i;
        this.l = i2;
        int i5 = this.lg;
        this.k = new RectF(i5, i5, this.ix - i5, this.l - i5);
        k kVar = this.st;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void setBgColor(int i) {
        this.re.setStyle(Paint.Style.FILL);
        this.re.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.dm.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.dm.setStrokeWidth(i);
    }

    public void setRadius(float f) {
        this.mi = f;
    }

    public void setStrokeColor(int i) {
        this.eb.setStyle(Paint.Style.STROKE);
        this.eb.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.eb.setStrokeWidth(i);
        this.lg = i;
    }

    public void st(l lVar) {
        this.st = lVar;
    }
}
