package com.hihonor.adsdk.common.uikit.hwprogressbar.graphics.drawable;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Keep;
import com.hihonor.adsdk.common.b.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class HwLoadingDrawableImpl extends BitmapDrawable implements Animatable {

    /* renamed from: a, reason: collision with root package name */
    private static final float f4956a = 0.0f;
    private static final int b = 60;
    private static final float c = 0.0f;
    private static final float d = 0.1f;
    private static final float e = 0.6944444f;
    private static final int f = 255;
    private static final int g = 127;
    private static final int h = 30;
    private static final String hnadsn = "HwLoadingDrawable";
    private static final int hnadso = 250;
    private static final int hnadsp = -10066330;
    private static final int hnadsq = 1000;
    private static final float hnadsr = 60.0f;
    private static final float hnadss = 0.0f;
    private static final float hnadst = 10.0f;
    private static final float hnadsu = 33.076923f;
    private static final float hnadsv = 60.0f;
    private static final float hnadsw = 23.076923f;
    private static final float hnadsx = 0.0f;
    private static final float hnadsy = 0.0f;
    private static final float hnadsz = 2.0f;
    private static final int i = 360;
    private static final int j = 12;
    private static final int k = 5;
    private static final int l = 1;
    private static final int m = 0;
    private static final int n = 128;
    private int hnadsd;
    private float hnadse;
    private ValueAnimator hnadsf;
    private Paint hnadsg;
    private float hnadsh;
    private float hnadsi;
    private float hnadsj;
    private float hnadsk;
    private float hnadsl;
    private Interpolator hnadsm;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (valueAnimator == null) {
                return;
            }
            HwLoadingDrawableImpl.this.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public HwLoadingDrawableImpl(Resources resources, int i2) {
        this(resources, i2, hnadsp);
    }

    private static Bitmap hnadsa(int i2) {
        if (i2 > 250) {
            i2 = 250;
        } else if (i2 <= 0) {
            i2 = 1;
        }
        return Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
    }

    private void hnadsb(int i2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.hnadsf = ofFloat;
        ofFloat.setDuration(1000L);
        this.hnadsf.setRepeatCount(-1);
        this.hnadsf.setInterpolator(new LinearInterpolator());
        Paint paint = new Paint();
        this.hnadsg = paint;
        this.hnadsi = 0.0f;
        this.hnadsj = 0.0f;
        this.hnadsd = i2;
        paint.setColor(i2);
        this.hnadsg.setAntiAlias(true);
        this.hnadsf.addUpdateListener(new a());
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (canvas == null) {
            b.hnadse(hnadsn, "draw: canvas is null", new Object[0]);
            return;
        }
        this.hnadsg.setColor(this.hnadsd);
        if (this.hnadse * 60.0f >= 60.0f) {
            this.hnadse = 0.0f;
        }
        canvas.save();
        for (int i2 = 0; i2 < 12; i2++) {
            float f2 = (this.hnadse * 60.0f) + (i2 * 5);
            this.hnadsg.setAlpha(((int) hnadsa(f2, false)) + 127);
            canvas.drawCircle(this.hnadsk, this.hnadsl, this.hnadsh + (((float) hnadsa(f2, true)) * this.hnadsh), this.hnadsg);
            canvas.rotate(-30.0f, this.hnadsi, this.hnadsj);
        }
        canvas.restore();
    }

    public void hnadsc(int i2) {
        this.hnadsd = i2;
    }

    public void hnadsd(int i2) {
        this.hnadsf.setDuration(i2);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ValueAnimator valueAnimator = this.hnadsf;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        hnadsb();
    }

    @Keep
    public void setProgress(float f2) {
        this.hnadse = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        ValueAnimator valueAnimator = this.hnadsf;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            return;
        }
        this.hnadsf.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        ValueAnimator valueAnimator = this.hnadsf;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.hnadsf.end();
    }

    public HwLoadingDrawableImpl(Resources resources, int i2, int i3) {
        super(resources, hnadsa(i2));
        this.hnadse = 0.0f;
        this.hnadsm = new com.hihonor.adsdk.common.e.d.a.a(0.33f, 0.0f, 0.67f, 1.0f);
        hnadsb(i3);
    }

    private float hnadsa() {
        Rect bounds = getBounds();
        float f2 = (bounds.left + bounds.right) / 2.0f;
        this.hnadsi = f2;
        float f3 = (bounds.top + bounds.bottom) / 2.0f;
        this.hnadsj = f3;
        return f2 < f3 ? f2 : f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0050 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private double hnadsa(float r5, boolean r6) {
        /*
            r4 = this;
            r0 = 1114636288(0x42700000, float:60.0)
            float r5 = r5 % r0
            r1 = 0
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r2 = 1092616192(0x41200000, float:10.0)
            if (r1 < 0) goto L1a
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 >= 0) goto L1a
            android.view.animation.Interpolator r0 = r4.hnadsm
            r1 = 1036831949(0x3dcccccd, float:0.1)
            float r5 = r5 * r1
            float r5 = r0.getInterpolation(r5)
        L18:
            double r0 = (double) r5
            goto L4e
        L1a:
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r2 = 1107578565(0x42044ec5, float:33.076923)
            if (r1 < 0) goto L37
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 >= 0) goto L37
            android.view.animation.Interpolator r0 = r4.hnadsm
            r1 = -1120829877(0xffffffffbd317e4b, float:-0.043333333)
            float r5 = r5 * r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 + r1
            r1 = 1054727646(0x3eddddde, float:0.43333334)
            float r5 = r5 + r1
            float r5 = r0.getInterpolation(r5)
            goto L18
        L37:
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r2 = 0
            if (r1 < 0) goto L43
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L43
        L41:
            r0 = r2
            goto L4e
        L43:
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r0 = "HwLoadingDrawable"
            java.lang.String r1 = "invalid tempFrame"
            com.hihonor.adsdk.common.b.b.hnadse(r0, r1, r5)
            goto L41
        L4e:
            if (r6 == 0) goto L51
            return r0
        L51:
            r5 = 4638707616191610880(0x4060000000000000, double:128.0)
            double r0 = r0 * r5
            int r5 = (int) r0
            double r5 = (double) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.adsdk.common.uikit.hwprogressbar.graphics.drawable.HwLoadingDrawableImpl.hnadsa(float, boolean):double");
    }

    private void hnadsb() {
        float hnadsa = hnadsa() * e;
        this.hnadsh = 0.1f * hnadsa;
        this.hnadsk = this.hnadsi;
        this.hnadsl = this.hnadsj - hnadsa;
    }
}
