package com.byazt.jw;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.component.sdk.annotation.ColorInt;

@com.byazt.od.st(st = {0, 1, 54, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends GradientDrawable {
    public final Paint ix;
    public Path st;

    public ix() {
        this.st = new Path();
        Paint paint = new Paint(1);
        this.ix = paint;
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.st;
        if (path == null || path.isEmpty()) {
            st(canvas);
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.ix, 31);
        st(canvas);
        this.ix.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.st, this.ix);
        this.ix.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    public void st(Canvas canvas) {
        super.draw(canvas);
    }

    public void update(int i, int i2, int i3, int i4) {
        this.st.addRect(i, i2, i3, i4, Path.Direction.CW);
        invalidateSelf();
    }

    public ix(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        super(orientation, iArr);
        this.st = new Path();
        Paint paint = new Paint(1);
        this.ix = paint;
        paint.setColor(-1);
    }
}
