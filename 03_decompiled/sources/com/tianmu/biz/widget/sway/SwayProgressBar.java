package com.tianmu.biz.widget.sway;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.tianmu.biz.utils.z;
import com.tianmu.c.g.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SwayProgressBar extends View {

    /* renamed from: a, reason: collision with root package name */
    private final Paint f10471a;
    private final Path b;
    private final Path c;
    private final float d;
    private RectF e;
    private float f;
    private float g;
    private int h;
    private Bitmap i;
    private Bitmap j;
    private Bitmap k;
    private Bitmap l;

    public SwayProgressBar(Context context) {
        super(context);
        this.f10471a = new Paint(1);
        this.b = new Path();
        this.c = new Path();
        this.d = z.a(40);
        this.g = 24.0f;
        this.h = 0;
        a();
    }

    private void a() {
        this.f10471a.setStrokeWidth(z.a(5));
        this.f10471a.setStrokeCap(Paint.Cap.ROUND);
        this.f10471a.setStyle(Paint.Style.STROKE);
        BitmapFactory.Options options = new BitmapFactory.Options();
        this.i = BitmapFactory.decodeResource(getResources(), b.f10570a, options);
        this.j = BitmapFactory.decodeResource(getResources(), b.b, options);
        this.k = BitmapFactory.decodeResource(getResources(), b.c, options);
        this.l = BitmapFactory.decodeResource(getResources(), b.d, options);
    }

    private float getCurrentPercent() {
        return this.f / this.g;
    }

    private float getCurrentProgressPath() {
        float currentPercent = (getCurrentPercent() * 106.0f) / 2.0f;
        return this.h == 1 ? currentPercent : -currentPercent;
    }

    private RectF getOval() {
        RectF rectF = this.e;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF((getWidth() / 2.0f) - this.d, (getHeight() / 2.0f) - this.d, (getWidth() / 2.0f) + this.d, (getHeight() / 2.0f) + this.d);
        this.e = rectF2;
        return rectF2;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        float f;
        float f2;
        Bitmap bitmap2;
        this.f10471a.setColor(Color.parseColor("#6F7170"));
        canvas.drawPath(this.b, this.f10471a);
        float width = (float) ((getWidth() / 2.0f) - (this.d * Math.sin(Math.toRadians(53.0d))));
        float height = (float) ((getHeight() / 2.0f) - (this.d * Math.cos(Math.toRadians(53.0d))));
        int width2 = this.i.getWidth();
        int height2 = this.i.getHeight();
        float width3 = (float) ((getWidth() / 2.0f) + (this.d * Math.sin(Math.toRadians(53.0d))));
        float height3 = (float) ((getHeight() / 2.0f) - (this.d * Math.cos(Math.toRadians(53.0d))));
        if (getCurrentPercent() == 1.0f && this.h == 0) {
            bitmap = this.k;
        } else {
            if (getCurrentPercent() == 1.0f && this.h == 1) {
                f = width2 / 2.0f;
                f2 = height2 / 2.0f;
                canvas.drawBitmap(this.i, width - f, height - f2, this.f10471a);
                bitmap2 = this.l;
                canvas.drawBitmap(bitmap2, width3 - f, height3 - f2, this.f10471a);
                this.c.reset();
                this.c.addArc(getOval(), 270.0f, getCurrentProgressPath());
                this.f10471a.setColor(Color.parseColor("#ffffff"));
                canvas.drawPath(this.c, this.f10471a);
            }
            bitmap = this.i;
        }
        f = width2 / 2.0f;
        f2 = height2 / 2.0f;
        canvas.drawBitmap(bitmap, width - f, height - f2, this.f10471a);
        bitmap2 = this.j;
        canvas.drawBitmap(bitmap2, width3 - f, height3 - f2, this.f10471a);
        this.c.reset();
        this.c.addArc(getOval(), 270.0f, getCurrentProgressPath());
        this.f10471a.setColor(Color.parseColor("#ffffff"));
        canvas.drawPath(this.c, this.f10471a);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.b.reset();
        RectF rectF = new RectF((getWidth() / 2.0f) - this.d, (getHeight() / 2.0f) - this.d, (getWidth() / 2.0f) + this.d, (getHeight() / 2.0f) + this.d);
        this.e = rectF;
        this.b.addArc(rectF, 217.0f, 106.0f);
    }

    public void setCurrentProgress(float f) {
        this.f = f;
    }

    public void setMaxProgress(float f) {
        this.g = f;
    }

    public void setOrientation(int i) {
        this.h = i;
    }

    public SwayProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10471a = new Paint(1);
        this.b = new Path();
        this.c = new Path();
        this.d = z.a(40);
        this.g = 24.0f;
        this.h = 0;
        a();
    }

    public SwayProgressBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f10471a = new Paint(1);
        this.b = new Path();
        this.c = new Path();
        this.d = z.a(40);
        this.g = 24.0f;
        this.h = 0;
        a();
    }
}
