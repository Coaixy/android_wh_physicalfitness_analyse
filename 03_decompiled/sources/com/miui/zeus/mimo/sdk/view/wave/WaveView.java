package com.miui.zeus.mimo.sdk.view.wave;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Keep;
import com.amap.api.services.core.AMapException;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class WaveView extends View implements y7 {
    public ObjectAnimator A;
    public ObjectAnimator B;
    public ValueAnimator C;
    public float D;
    public float E;

    /* renamed from: a, reason: collision with root package name */
    public float f6976a;
    public float b;
    public float c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final Path t;
    public final Path u;
    public final Path v;
    public float w;
    public float x;
    public float y;
    public ObjectAnimator z;

    public WaveView(Context context) {
        this(context, null);
    }

    private int getMaxHalfWaveHeight() {
        return Math.max(Math.max(((int) this.f6976a) / 2, ((int) this.b) / 2), (((int) this.c) / 2) + 20);
    }

    private int getMaxWaveHeight() {
        int max = Math.max(((int) this.f6976a) / 2, ((int) this.b) / 2);
        return Math.max(max, (((int) this.c) / 2) + 20) + max;
    }

    private int getMinWaveHeight() {
        return getMaxWaveHeight() + getRotateOffsetValue();
    }

    private int getRotateOffsetValue() {
        return (int) ((this.h * Math.tan(Math.toRadians(this.D + 2.0f))) / 2.0d);
    }

    public final void a() {
        b();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, s.d(new byte[]{81, 69, 11, 12, SignedBytes.MAX_POWER_OF_TWO, 111, 0, 19, 87, Byte.MAX_VALUE, 81, 0, 68, 82, 16}, "77db48"), 0.0f, 1600);
        this.z = ofFloat;
        ofFloat.setDuration(2500L);
        this.z.setRepeatCount(-1);
        this.z.setInterpolator(new LinearInterpolator());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, s.d(new byte[]{9, 8, 80, 87, 95, 80, 54, 4, 68, 85, 120, 0, 2, Ascii.DC2, 81, 71}, "da4335"), 0.0f, AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING);
        this.A = ofFloat2;
        ofFloat2.setDuration(2750L);
        this.A.setRepeatCount(-1);
        this.A.setInterpolator(new LinearInterpolator());
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, s.d(new byte[]{90, 2, 90, 93, 50, 0, Ascii.ETB, 0, 125, 86, 81, Ascii.NAK, 93, Ascii.ETB}, "8c96ea"), 0.0f, 2000);
        this.B = ofFloat3;
        ofFloat3.setDuration(3000L);
        this.B.setRepeatCount(-1);
        this.B.setInterpolator(new LinearInterpolator());
        float f = this.D;
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(-f, 0.0f, f);
        this.C = ofFloat4;
        ofFloat4.setDuration(2500L);
        this.C.setRepeatCount(-1);
        this.C.setRepeatMode(2);
        this.C.setInterpolator(new AccelerateDecelerateInterpolator());
        this.C.addUpdateListener(WaveView$$Lambda$1.lambdaFactory$(this));
        setLayerType(1, null);
        this.z.start();
        this.A.start();
        this.B.start();
        this.C.start();
    }

    public final void b() {
        ObjectAnimator objectAnimator = this.z;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.A;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimator3 = this.B;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_OTHER;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.rotate(this.E, getWidth() / 2.0f, 0.0f);
        this.v.reset();
        this.v.moveTo(this.o + this.y, this.n - 20);
        int i = 0;
        int i2 = 0;
        while (i2 <= this.h + 2000) {
            float f = 2000;
            float f2 = f / 4.0f;
            float f3 = f / 2.0f;
            this.v.rQuadTo(f2, -this.c, f3, 0.0f);
            this.v.rQuadTo(f2, this.c, f3, 0.0f);
            i2 += 2000;
        }
        this.v.lineTo(this.o + (i2 * 2000), this.i);
        this.v.lineTo(this.o, this.i);
        this.v.close();
        canvas.drawPath(this.v, this.r);
        canvas.restore();
        canvas.save();
        canvas.rotate(this.E + 1.0f, getWidth() / 2.0f, 0.0f);
        this.u.reset();
        this.u.moveTo(this.m + this.x, this.l);
        int i3 = 0;
        while (i3 <= this.h + AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING) {
            Path path = this.u;
            float f4 = AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING;
            float f5 = f4 / 4.0f;
            float f6 = f4 / 2.0f;
            path.rQuadTo(f5, -this.b, f6, 0.0f);
            this.u.rQuadTo(f5, this.b, f6, 0.0f);
            i3 += AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING;
        }
        this.u.lineTo(this.m + (i3 * AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING), this.i);
        this.u.lineTo(this.m, this.i);
        this.u.close();
        canvas.drawPath(this.u, this.q);
        canvas.restore();
        canvas.save();
        canvas.rotate(this.E + 2.0f, getWidth() / 2.0f, 0.0f);
        this.t.reset();
        this.t.moveTo(this.k + this.w, this.j);
        while (i <= this.h + 1600) {
            float f7 = 1600;
            float f8 = f7 / 4.0f;
            float f9 = f7 / 2.0f;
            this.t.rQuadTo(f8, this.f6976a, f9, 0.0f);
            this.t.rQuadTo(f8, -this.f6976a, f9, 0.0f);
            i += 1600;
        }
        this.t.lineTo(this.k + (i * 1600), this.i + getRotateOffsetValue() + getMaxHalfWaveHeight());
        this.t.lineTo(this.k, this.i + getRotateOffsetValue() + getMaxHalfWaveHeight());
        this.t.close();
        canvas.drawPath(this.t, this.p);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h = i;
        this.i = i2;
        if (i > 1200) {
            this.D = 0.12f;
        }
        int i5 = i2 / 2;
        int i6 = this.g;
        if (i6 == 0) {
            i5 = getMaxHalfWaveHeight() + getRotateOffsetValue();
        } else if (i6 != 1 && i6 == 2) {
            i5 = (i2 - getMaxHalfWaveHeight()) - getRotateOffsetValue();
        }
        this.k = -1600;
        this.j = i5;
        this.m = -1800;
        this.l = i5;
        this.o = -2000;
        this.n = i5;
    }

    @Keep
    public void setBackWaveOffset(float f) {
        this.y = f;
        invalidate();
    }

    @Keep
    public void setFrontWaveOffset(float f) {
        this.w = f;
        invalidate();
    }

    @Keep
    public void setMiddleWaveOffset(float f) {
        this.x = f;
        invalidate();
    }

    public void setWavePositionLevel(int i) {
        this.g = i;
        requestLayout();
    }

    public WaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    public WaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6976a = 40.0f;
        this.b = 60.0f;
        this.c = 60.0f;
        this.d = Color.parseColor(s.d(new byte[]{Ascii.ESC, 81, 82, 9, 13, 118, 89}, "8ab143"));
        this.e = Color.parseColor(s.d(new byte[]{Ascii.NAK, 2, 86, 38, 14, 35, 37}, "67ad7e"));
        this.f = Color.parseColor(s.d(new byte[]{70, 36, 8, 116, 82, 32, 34}, "ef01bf"));
        this.g = 1;
        this.p = new Paint();
        this.q = new Paint();
        this.r = new Paint();
        this.s = new Paint();
        this.t = new Path();
        this.u = new Path();
        this.v = new Path();
        this.w = -1600;
        this.x = -1800;
        this.y = (-2000) + (2000 / 4.0f);
        this.D = 3.0f;
        this.E = 0.0f;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.c);
        this.d = obtainStyledAttributes.getColor(a0.Y1, this.d);
        this.e = obtainStyledAttributes.getColor(a0.C3, this.e);
        this.f = obtainStyledAttributes.getColor(a0.o1, this.f);
        this.g = obtainStyledAttributes.getInt(a0.w2, 0);
        obtainStyledAttributes.recycle();
        int i = w8.f6983a;
        this.f6976a = Math.round(context.getResources().getDisplayMetrics().density * 14.5f);
        this.b = Math.round(context.getResources().getDisplayMetrics().density * 21.8f);
        this.c = Math.round(context.getResources().getDisplayMetrics().density * 21.8f);
        this.p.setColor(this.d);
        this.p.setStrokeWidth(3.0f);
        this.p.setAntiAlias(true);
        Paint paint = this.p;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        this.q.setColor(this.e);
        this.q.setStrokeWidth(3.0f);
        this.q.setAntiAlias(true);
        this.q.setStyle(style);
        this.r.setColor(this.f);
        this.r.setStrokeWidth(3.0f);
        this.r.setAntiAlias(true);
        this.r.setStyle(style);
        this.s.setAntiAlias(true);
        this.s.setColor(Color.parseColor(s.d(new byte[]{Ascii.SYN, 123, 89, 5, 0, 2, 81}, "59a502")));
        this.s.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(3.0f);
    }
}
