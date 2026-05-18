package com.byazt.ax;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import com.google.android.exoplayer2.ExoPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 1374})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ShineButton extends Button {
    public ValueAnimator eb;
    public LinearGradient ix;
    public float k;
    public Matrix l;
    public float re;
    public Paint st;

    public ShineButton(Context context) {
        super(context);
        this.st = new Paint(1);
        this.l = new Matrix();
        this.k = 0.0f;
        this.re = 0.3f;
        st(context);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.eb;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.eb.removeAllListeners();
            this.eb.removeAllUpdateListeners();
            this.eb = null;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Matrix matrix = this.l;
        float f = this.k;
        matrix.setTranslate(f, f);
        this.ix.setLocalMatrix(this.l);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.st);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2 * this.re;
        float f2 = -f;
        LinearGradient linearGradient = new LinearGradient(f2, f2, f, f, new int[]{0, Color.parseColor("#88ffffff"), Color.parseColor("#88ffffff"), 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.ix = linearGradient;
        this.st.setShader(linearGradient);
        st();
    }

    private void st(Context context) {
        this.st.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.st.setColor(-1);
    }

    private void st() {
        ValueAnimator valueAnimator = this.eb;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.eb.removeAllListeners();
            this.eb.removeAllUpdateListeners();
            this.eb = null;
        }
        float sqrt = (float) Math.sqrt((getWidth() * getWidth()) + (getHeight() * getHeight()));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(-sqrt, sqrt);
        this.eb = ofFloat;
        ofFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        this.eb.setRepeatCount(-1);
        this.eb.setInterpolator(new LinearInterpolator());
        this.eb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ax.ShineButton.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ShineButton.this.k = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                ShineButton.this.invalidate();
            }
        });
        this.eb.start();
    }
}
