package com.byazt.jw;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

@com.byazt.od.st(st = {0, 1, 54, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends Drawable {
    public int ix;
    public RectF k;
    public int l;
    public Paint st;

    public l(int i, int i2) {
        this.l = i;
        this.ix = i2;
        Paint paint = new Paint();
        this.st = paint;
        paint.setColor(0);
        this.st.setAntiAlias(true);
        this.st.setShadowLayer(i2, 0.0f, 0.0f, -16777216);
        this.st.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.k;
        int i = this.l;
        canvas.drawRoundRect(rectF, i, i, this.st);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.st.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = this.ix;
        this.k = new RectF(i + i5, i2 + i5, i3 - i5, i4 - i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.st.setColorFilter(colorFilter);
    }
}
