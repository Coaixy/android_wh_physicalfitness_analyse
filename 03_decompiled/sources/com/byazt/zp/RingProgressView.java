package com.byazt.zp;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 2123})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RingProgressView extends View {
    public ValueAnimator eb;
    public Paint ix;
    public float k;
    public RectF l;
    public boolean mi;
    public int re;
    public Context st;

    public RingProgressView(Context context) {
        super(context);
        this.re = 1500;
        this.st = context;
        Paint paint = new Paint();
        this.ix = paint;
        paint.setAntiAlias(true);
        this.ix.setStyle(Paint.Style.STROKE);
        this.ix.setStrokeWidth(10.0f);
        this.ix.setColor(Color.parseColor("#80FFFFFF"));
        this.l = new RectF();
    }

    public void ix() {
        ValueAnimator valueAnimator = this.eb;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void l() {
        this.mi = true;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mi) {
            return;
        }
        canvas.drawArc(this.l, 270.0f, this.k, false, this.ix);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.l.set(5.0f, 5.0f, i - 5, i2 - 5);
    }

    public void setDuration(int i) {
        this.re = i;
    }

    public void st() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.eb = ofFloat;
        ofFloat.setDuration(this.re);
        this.eb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.zp.RingProgressView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingProgressView.this.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RingProgressView.this.requestLayout();
            }
        });
        this.eb.start();
    }
}
