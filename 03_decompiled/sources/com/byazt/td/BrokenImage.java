package com.byazt.td;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.byazt.gnl.k;
import com.bytedance.component.sdk.annotation.Keep;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.util.Random;

@com.byazt.od.st(st = {0, 1, 85, 2057})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BrokenImage extends View {
    public final Random ax;
    public boolean dm;
    public float e;
    public int eb;
    public float ek;
    public final Paint ix;
    public int k;
    public final Path l;
    public boolean lg;
    public Rect m;
    public Point[][] mi;
    public Bitmap re;
    public Rect sl;
    public k st;
    public int t;
    public Rect v;

    public BrokenImage(Context context) {
        super(context);
        this.ix = new Paint();
        this.l = new Path();
        this.dm = false;
        this.lg = true;
        this.t = 0;
        this.ax = new SecureRandom();
    }

    private void ix(int i, int i2) {
        this.l.reset();
        Path path = this.l;
        Point point = this.mi[i][i2];
        path.moveTo(point.x, point.y);
        Path path2 = this.l;
        int i3 = i2 + 1;
        Point point2 = this.mi[i][i3];
        path2.lineTo(point2.x, point2.y);
        Path path3 = this.l;
        int i4 = i + 1;
        Point point3 = this.mi[i4][i3];
        path3.lineTo(point3.x, point3.y);
        Path path4 = this.l;
        Point point4 = this.mi[i4][i2];
        path4.lineTo(point4.x, point4.y);
        this.l.close();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.re == null || this.sl == null) {
            return;
        }
        if (this.dm) {
            for (int i = 0; i < this.eb; i++) {
                int i2 = 0;
                while (i2 < this.k) {
                    canvas.save();
                    int i3 = this.t;
                    int i4 = i3 < 5 ? -i3 : i3 - 5;
                    Point[][] pointArr = this.mi;
                    int i5 = i2 + 1;
                    int max = Math.max(pointArr[i][i5].x, pointArr[i + 1][i5].x);
                    Point[][] pointArr2 = this.mi;
                    canvas.translate((((max + Math.min(pointArr2[i][i2].x, pointArr2[r7][i2].x)) / 2) - this.ek) * 0.01f * this.t * 0.05f, r7 * i4);
                    canvas.save();
                    ix(i, i2);
                    canvas.clipPath(this.l);
                    canvas.drawBitmap(this.re, this.v, this.sl, this.ix);
                    canvas.restore();
                    canvas.restore();
                    i2 = i5;
                }
            }
        }
        if (!this.lg || this.m == null || (rect = this.v) == null) {
            return;
        }
        canvas.drawBitmap(this.re, rect, this.sl, this.ix);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.sl = new Rect(0, 0, i, i2);
        this.ek = i / 2.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.ek = motionEvent.getX();
            this.e = motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBitmap(Bitmap bitmap) {
        this.re = bitmap;
        this.m = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.v = new Rect(0, 0, this.re.getWidth(), this.re.getHeight());
        invalidate();
    }

    @Keep
    public void setBrokenProgress(int i) {
        this.t = i;
        invalidate();
    }

    public void st(int i, int i2) {
        this.k = i;
        this.eb = i2;
        this.sl = new Rect(0, 0, getWidth(), getHeight());
        int width = getWidth() / i;
        int height = getHeight() / i2;
        this.mi = (Point[][]) Array.newInstance((Class<?>) Point.class, i2 + 1, i + 1);
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 * width;
                int i6 = i3 * height;
                Rect rect = new Rect(i5, i6, i5 + width, i6 + height);
                if (i3 == 0 || i4 == 0) {
                    this.mi[i3][i4] = new Point(rect.left, rect.top);
                }
                if (i3 == 0 || i4 == i - 1) {
                    this.mi[i3][i4 + 1] = new Point(rect.right, rect.top);
                }
                int i7 = i2 - 1;
                if (i3 == i7 || i4 == 0) {
                    this.mi[i3 + 1][i4] = new Point(rect.left, rect.bottom);
                }
                if (i3 == i7 || i4 == i - 1) {
                    this.mi[i3 + 1][i4 + 1] = new Point(rect.right, rect.bottom);
                } else {
                    this.mi[i3 + 1][i4 + 1] = new Point((int) (rect.right + ((this.ax.nextFloat() - 0.5f) * width)), (int) (rect.bottom + ((this.ax.nextFloat() - 0.5f) * height)));
                }
            }
        }
        this.dm = true;
        invalidate();
    }

    public void st(int i) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "brokenProgress", 0, getHeight());
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.setDuration(i <= 0 ? 600L : i);
        ofInt.start();
        this.lg = false;
    }

    public void st(k kVar) {
        this.st = kVar;
    }
}
