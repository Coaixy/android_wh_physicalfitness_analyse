package com.kwad.components.ad.splashscreen.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsSplashSlidePathView extends ImageView {
    private Path Md;
    private Paint Me;
    private float Mf;
    private float Mg;
    private float Mh;
    private float Mi;
    private int Mj;
    private a Mk;
    private GestureDetector Ml;

    public interface a {
        void a(float f, float f2, float f3, float f4);

        void c(MotionEvent motionEvent);
    }

    public KsSplashSlidePathView(Context context) {
        super(context);
        this.Mj = Color.parseColor("#66ffffff");
        init();
    }

    private void b(float f, float f2) {
        float abs = Math.abs(f - this.Mh);
        float abs2 = Math.abs(f2 - this.Mi);
        if (abs >= 3.0f || abs2 >= 3.0f) {
            Path path = this.Md;
            float f3 = this.Mh;
            float f4 = this.Mi;
            path.quadTo(f3, f4, (f + f3) / 2.0f, (f2 + f4) / 2.0f);
            this.Mh = f;
            this.Mi = f2;
        }
    }

    private void d(MotionEvent motionEvent) {
        if (this.Ml.onTouchEvent(motionEvent)) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Md.reset();
            this.Mf = motionEvent.getX();
            float y = motionEvent.getY();
            this.Mg = y;
            float f = this.Mf;
            this.Mh = f;
            this.Mi = y;
            this.Md.moveTo(f, y);
            invalidate();
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return;
            }
            b(motionEvent.getX(), motionEvent.getY());
            invalidate();
            return;
        }
        this.Md.reset();
        invalidate();
        a aVar = this.Mk;
        if (aVar != null) {
            aVar.a(this.Mf, this.Mg, motionEvent.getX(), motionEvent.getY());
        }
    }

    private void init() {
        this.Md = new Path();
        Paint paint = new Paint();
        this.Me = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.Me.setStrokeWidth(com.kwad.sdk.c.a.a.a(getContext(), 15.0f));
        this.Me.setStyle(Paint.Style.STROKE);
        this.Me.setColor(this.Mj);
        this.Me.setDither(true);
        this.Ml = new GestureDetector(new GestureDetector.OnGestureListener() { // from class: com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.1
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                if (KsSplashSlidePathView.this.Mk == null) {
                    return false;
                }
                KsSplashSlidePathView.this.Mk.c(motionEvent);
                return true;
            }
        });
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.Md, this.Me);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        d(motionEvent);
        return true;
    }

    public void setOnSlideTouchListener(a aVar) {
        this.Mk = aVar;
    }

    public KsSplashSlidePathView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Mj = Color.parseColor("#66ffffff");
        init();
    }
}
