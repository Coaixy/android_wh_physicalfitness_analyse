package com.byazt.ka;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.ImageView;
import com.byazt.od.st;

@st(st = {0, 1, 160, 2206})
@SuppressLint({"AppCompatCustomView"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ShadowImageView extends ImageView {
    public RectF ix;
    public Paint st;

    public ShadowImageView(Context context) {
        super(context);
        st();
    }

    private void st() {
        Paint paint = new Paint();
        this.st = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.st.setColor(Color.parseColor("#99333333"));
        this.st.setAntiAlias(true);
        this.st.setStrokeWidth(0.0f);
        this.ix = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.ix;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.st);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.ix.right == getMeasuredWidth() && this.ix.bottom == getMeasuredHeight()) {
            return;
        }
        this.ix.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }
}
