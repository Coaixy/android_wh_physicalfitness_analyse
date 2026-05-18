package com.igexin.push.a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d extends ImageView {
    private static final int e = 1000;

    /* renamed from: a, reason: collision with root package name */
    Movie f5995a;
    long b;
    int c;
    volatile boolean d;
    private float f;
    private float g;
    private float h;

    public d(Context context) {
        super(context, null);
        this.d = true;
    }

    private void a(Canvas canvas) {
        this.f5995a.setTime(this.c);
        canvas.save();
        float f = this.h;
        canvas.scale(f, f);
        Movie movie = this.f5995a;
        float f2 = this.f;
        float f3 = this.h;
        movie.draw(canvas, f2 / f3, this.g / f3);
        canvas.restore();
    }

    private void b() {
        if (this.d) {
            this.d = false;
            if (this.f5995a != null) {
                this.b = SystemClock.uptimeMillis() - this.c;
                invalidate();
            }
        }
    }

    private void c() {
        if (this.d) {
            return;
        }
        this.d = true;
        if (this.f5995a != null) {
            invalidate();
        }
    }

    private void d() {
        if (getVisibility() == 0) {
            postInvalidateOnAnimation();
        }
    }

    private void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.b == 0) {
            this.b = uptimeMillis;
        }
        int duration = this.f5995a.duration();
        if (duration == 0) {
            duration = 1000;
        }
        this.c = (int) ((uptimeMillis - this.b) % duration);
    }

    private void setGifMovie$304a7d5c(Movie movie) {
        this.f5995a = movie;
        this.b = 0L;
        this.c = 0;
        setLayerType(1, null);
        setImageDrawable(null);
        requestLayout();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f5995a != null) {
            if (this.d) {
                a(canvas);
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            if (this.b == 0) {
                this.b = uptimeMillis;
            }
            int duration = this.f5995a.duration();
            if (duration == 0) {
                duration = 1000;
            }
            this.c = (int) ((uptimeMillis - this.b) % duration);
            a(canvas);
            d();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f5995a != null) {
            int width = getWidth();
            int height = getHeight();
            this.h = 1.0f / Math.max(width != 0 ? this.f5995a.width() / width : 1.0f, height != 0 ? this.f5995a.height() / height : 1.0f);
            this.f = (width - ((int) (r6 * r8))) / 2.0f;
            this.g = (height - ((int) (r7 * r8))) / 2.0f;
        }
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        d();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        d();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        d();
    }

    private d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
    }

    private boolean a() {
        return !this.d;
    }
}
