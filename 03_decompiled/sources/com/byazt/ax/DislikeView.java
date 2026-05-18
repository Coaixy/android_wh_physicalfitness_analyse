package com.byazt.ax;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 1690})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DislikeView extends View {
    public int dm;
    public Paint eb;
    public int ix;
    public Paint k;
    public RectF l;
    public Paint mi;
    public int re;
    public int st;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.l;
        int i = this.re;
        canvas.drawRoundRect(rectF, i, i, this.eb);
        RectF rectF2 = this.l;
        int i2 = this.re;
        canvas.drawRoundRect(rectF2, i2, i2, this.k);
        int i3 = this.st;
        int i4 = this.ix;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.mi);
        int i5 = this.st;
        int i6 = this.ix;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.mi);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.st = i;
        this.ix = i2;
        int i5 = this.dm;
        this.l = new RectF(i5, i5, this.st - i5, this.ix - i5);
    }

    public void setBgColor(int i) {
        this.eb.setStyle(Paint.Style.FILL);
        this.eb.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.mi.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.mi.setStrokeWidth(i);
    }

    public void setRadius(int i) {
        this.re = i;
    }

    public void setStrokeColor(int i) {
        this.k.setStyle(Paint.Style.STROKE);
        this.k.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.k.setStrokeWidth(i);
        this.dm = i;
    }
}
