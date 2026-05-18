package com.byazt.up;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

@com.byazt.od.st(st = {0, 1, 1584, 1585})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ClipImageView extends ImageView {
    public float[] eb;
    public Path ix;
    public Paint k;
    public RectF l;
    public boolean st;

    public ClipImageView(Context context) {
        super(context);
        this.st = true;
        st(context);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.st) {
            this.ix.reset();
            this.l.set(0.0f, 0.0f, getWidth(), getHeight());
            float[] fArr = this.eb;
            if (fArr != null) {
                this.ix.addRoundRect(this.l, fArr, Path.Direction.CW);
            }
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            canvas.clipPath(this.ix);
            Paint paint = this.k;
            if (paint != null) {
                canvas.drawPath(this.ix, paint);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = new Paint(1);
        this.k = paint;
        paint.setStyle(Paint.Style.FILL);
        this.k.setColor(i);
    }

    public void setClip(boolean z) {
        this.st = z;
    }

    public void setRadius(float[] fArr) {
        if (fArr == null || fArr.length != 8) {
            return;
        }
        this.eb = fArr;
    }

    public void setRoundRadius(int i) {
        if (i > 0) {
            float f = i;
            setRadius(new float[]{f, f, f, f, f, f, f, f});
        }
    }

    public void st(Context context) {
        this.ix = new Path();
        this.l = new RectF();
    }

    public ClipImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.st = true;
        st(context);
    }

    public ClipImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.st = true;
        st(context);
    }
}
