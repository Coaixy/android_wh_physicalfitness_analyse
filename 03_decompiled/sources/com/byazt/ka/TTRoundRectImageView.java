package com.byazt.ka;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.byazt.od.st;

@st(st = {0, 1, 160, 1202})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTRoundRectImageView extends ImageView {
    public int ix;
    public Matrix k;
    public int l;
    public Paint st;

    public TTRoundRectImageView(Context context) {
        this(context, null);
    }

    private Bitmap st(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return createBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        Bitmap st = st(drawable);
        if (st == null) {
            super.onDraw(canvas);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(st, tileMode, tileMode);
        float max = (st.getWidth() == getWidth() && st.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / st.getWidth(), (getHeight() * 1.0f) / st.getHeight());
        this.k.setScale(max, max);
        bitmapShader.setLocalMatrix(this.k);
        this.st.setShader(bitmapShader);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.ix, this.l, this.st);
    }

    public void setXRound(int i) {
        this.ix = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.l = i;
        postInvalidate();
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ix = 25;
        this.l = 25;
        Paint paint = new Paint();
        this.st = paint;
        paint.setAntiAlias(true);
        this.st.setFilterBitmap(true);
        this.k = new Matrix();
    }

    public TTRoundRectImageView(Context context, int i, int i2) {
        this(context);
        this.ix = i;
        this.l = i2;
    }
}
