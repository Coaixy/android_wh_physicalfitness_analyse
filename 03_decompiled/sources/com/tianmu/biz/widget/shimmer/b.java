package com.tianmu.biz.widget.shimmer;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f10469a = new a(this);
    private final Paint b;
    private final Rect c;
    private final Matrix d;

    @Nullable
    private ValueAnimator e;

    @Nullable
    private com.tianmu.biz.widget.shimmer.a f;

    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final b f10470a;

        public a(b bVar) {
            this.f10470a = bVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f10470a.invalidateSelf();
        }
    }

    public b() {
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Rect();
        this.d = new Matrix();
        paint.setAntiAlias(true);
    }

    private float a(float f, float f2, float f3) {
        return ((f2 - f) * f3) + f;
    }

    private void e() {
        com.tianmu.biz.widget.shimmer.a aVar;
        Shader radialGradient;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (width == 0 || height == 0 || (aVar = this.f) == null) {
            return;
        }
        int b = aVar.b(width);
        int a2 = this.f.a(height);
        com.tianmu.biz.widget.shimmer.a aVar2 = this.f;
        boolean z = true;
        if (aVar2.f != 1) {
            int i = aVar2.c;
            if (i != 1 && i != 3) {
                z = false;
            }
            if (z) {
                b = 0;
            }
            if (!z) {
                a2 = 0;
            }
            radialGradient = new LinearGradient(0.0f, 0.0f, b, a2, aVar2.b, aVar2.f10467a, Shader.TileMode.CLAMP);
        } else {
            float f = a2 / 2.0f;
            float max = (float) (Math.max(b, a2) / Math.sqrt(2.0d));
            com.tianmu.biz.widget.shimmer.a aVar3 = this.f;
            radialGradient = new RadialGradient(b / 2.0f, f, max, aVar3.b, aVar3.f10467a, Shader.TileMode.CLAMP);
        }
        this.b.setShader(radialGradient);
    }

    private void f() {
        boolean z;
        if (this.f == null) {
            return;
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            z = valueAnimator.isStarted();
            this.e.cancel();
            this.e.removeAllUpdateListeners();
        } else {
            z = false;
        }
        com.tianmu.biz.widget.shimmer.a aVar = this.f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (aVar.t / aVar.s) + 1.0f);
        this.e = ofFloat;
        ofFloat.setRepeatMode(this.f.r);
        this.e.setRepeatCount(this.f.q);
        ValueAnimator valueAnimator2 = this.e;
        com.tianmu.biz.widget.shimmer.a aVar2 = this.f;
        valueAnimator2.setDuration(aVar2.t + aVar2.s);
        this.e.addUpdateListener(this.f10469a);
        if (z) {
            this.e.start();
        }
    }

    public void b() {
        com.tianmu.biz.widget.shimmer.a aVar;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator == null || valueAnimator.isStarted() || (aVar = this.f) == null || !aVar.o || getCallback() == null) {
            return;
        }
        this.e.start();
    }

    public void c() {
        if (this.e == null || a() || getCallback() == null) {
            return;
        }
        this.e.start();
    }

    public void d() {
        if (this.e == null || !a()) {
            return;
        }
        this.e.cancel();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        float a2;
        float a3;
        if (this.f == null || this.b.getShader() == null) {
            return;
        }
        float tan = (float) Math.tan(Math.toRadians(this.f.m));
        float height = this.c.height() + (this.c.width() * tan);
        float width = this.c.width() + (tan * this.c.height());
        ValueAnimator valueAnimator = this.e;
        float f = 0.0f;
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        int i = this.f.c;
        if (i != 1) {
            if (i == 2) {
                a3 = a(width, -width, animatedFraction);
            } else if (i != 3) {
                a3 = a(-width, width, animatedFraction);
            } else {
                a2 = a(height, -height, animatedFraction);
            }
            f = a3;
            a2 = 0.0f;
        } else {
            a2 = a(-height, height, animatedFraction);
        }
        this.d.reset();
        this.d.setRotate(this.f.m, this.c.width() / 2.0f, this.c.height() / 2.0f);
        this.d.postTranslate(f, a2);
        this.b.getShader().setLocalMatrix(this.d);
        canvas.drawRect(this.c, this.b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        com.tianmu.biz.widget.shimmer.a aVar = this.f;
        return (aVar == null || !(aVar.n || aVar.p)) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.c.set(0, 0, rect.width(), rect.height());
        e();
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public void a(@Nullable com.tianmu.biz.widget.shimmer.a aVar) {
        this.f = aVar;
        if (aVar != null) {
            this.b.setXfermode(new PorterDuffXfermode(aVar.p ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        e();
        f();
        invalidateSelf();
    }

    public boolean a() {
        ValueAnimator valueAnimator = this.e;
        return valueAnimator != null && valueAnimator.isStarted();
    }
}
