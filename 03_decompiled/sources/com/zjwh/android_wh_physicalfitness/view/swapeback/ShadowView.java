package com.zjwh.android_wh_physicalfitness.view.swapeback;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ShadowView extends View {
    private int[] colors;
    private final float density;
    private boolean isShowShadowBar;
    private int mLinearShaderWidth;
    private final Paint mShadowBarPaint;
    private int mShadowColor;
    private float[] positions;

    public ShadowView(Context context) {
        this(context, true, true);
    }

    private int getShadowAlpha(float ratio) {
        int sqrt = (int) (((1.25f - Math.sqrt(1.5625f - (ratio * ratio))) * 255.0d) + 0.5d);
        if (sqrt <= 0) {
            return 0;
        }
        if (sqrt >= 255) {
            return 255;
        }
        return sqrt;
    }

    private float getShadowPosition(int alpha) {
        double pow = 1.5625f - Math.pow(1.25f - (alpha / 255.0f), 2.0d);
        if (pow <= 0.0d) {
            return 0.0f;
        }
        if (pow >= 1.0d) {
            return 1.0f;
        }
        return (float) Math.sqrt(pow);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isShowShadowBar) {
            canvas.save();
            canvas.clipRect(getRight() - (this.density * 22.0f), getTop(), getRight(), getBottom());
            canvas.drawPaint(this.mShadowBarPaint);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (getWidth() != this.mLinearShaderWidth) {
            this.mLinearShaderWidth = getWidth();
            int i = this.mLinearShaderWidth;
            this.mShadowBarPaint.setShader(new LinearGradient(i - (this.density * 22.0f), 0.0f, i, 0.0f, this.colors, this.positions, Shader.TileMode.CLAMP));
        }
    }

    public void setShadowVisiable(boolean showShadowBar, boolean showBackground) {
        setShowColor(this.mShadowColor, showShadowBar, showBackground);
    }

    public void setShowColor(int shadowColor, boolean showShadowBar, boolean showBackground) {
        this.mShadowColor = shadowColor | (-16777216);
        this.isShowShadowBar = showShadowBar;
        if (showShadowBar) {
            for (int i = 0; i < this.colors.length; i++) {
                int shadowAlpha = getShadowAlpha(i * 0.1f);
                this.colors[i] = this.mShadowColor & ((shadowAlpha << 24) | ViewCompat.MEASURED_SIZE_MASK);
                this.positions[i] = getShadowPosition(shadowAlpha);
            }
        }
        setBackground(showBackground ? new ColorDrawable(this.mShadowColor & 1728053247) : null);
    }

    public ShadowView(Context context, boolean showShadowBar, boolean showBackground) {
        super(context);
        this.colors = new int[11];
        this.positions = new float[11];
        this.density = context.getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        this.mShadowBarPaint = paint;
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setSubpixelText(true);
        setShowColor(-16777216, showShadowBar, showBackground);
    }
}
