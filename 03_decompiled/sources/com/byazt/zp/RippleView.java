package com.byazt.zp;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1424})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RippleView extends View {
    public float dm;
    public Paint eb;
    public float ix;
    public ValueAnimator k;
    public ValueAnimator l;
    public Animator.AnimatorListener lg;
    public int m;
    public float mi;
    public long re;
    public float st;

    public RippleView(Context context, int i) {
        super(context);
        this.re = 300L;
        this.mi = 0.0f;
        this.m = i;
        st();
    }

    public void ix() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.dm);
        this.l = ofFloat;
        ofFloat.setDuration(this.re);
        this.l.setInterpolator(new LinearInterpolator());
        this.l.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.zp.RippleView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.mi = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        this.l.start();
    }

    public void l() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.dm, 0.0f);
        this.k = ofFloat;
        ofFloat.setDuration(this.re);
        this.k.setInterpolator(new LinearInterpolator());
        this.k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.zp.RippleView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.mi = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.lg;
        if (animatorListener != null) {
            this.k.addListener(animatorListener);
        }
        this.k.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.st, this.ix, this.mi, this.eb);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.st = i / 2.0f;
        this.ix = i2 / 2.0f;
        this.dm = (float) (Math.hypot(i, i2) / 2.0d);
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.lg = animatorListener;
    }

    public void st() {
        Paint paint = new Paint(1);
        this.eb = paint;
        paint.setStyle(Paint.Style.FILL);
        this.eb.setColor(this.m);
    }
}
