package com.byazt.jm;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

@com.byazt.od.st(st = {0, 1, 329, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends Drawable {
    public int ix;
    public float l;
    public Paint st;

    public st(int i) {
        this.ix = i;
        Paint paint = new Paint();
        this.st = paint;
        paint.setAntiAlias(true);
        this.st.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float f = this.ix / 2.0f;
        float f2 = centerX - ((3.0f * f) / 4.0f);
        float f3 = centerX + (f / 4.0f);
        float f4 = f3 - f2;
        canvas.drawLine(f2, centerY + (this.l / 4.0f), f3, centerY - f4, this.st);
        canvas.drawLine(f2, centerY - (this.l / 4.0f), f3, f4 + centerY, this.st);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (this.ix * 1.3d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (this.ix * 1.3d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.st.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.st.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.st.setColorFilter(colorFilter);
    }

    public void st(int i) {
        this.st.setColor(i);
    }

    public void st(float f) {
        this.st.setStrokeWidth(f);
        this.l = f;
    }
}
