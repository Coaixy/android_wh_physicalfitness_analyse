package com.kwad.components.ad.splashscreen.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimationDrawable;
import androidx.annotation.NonNull;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends AnimationDrawable {
    private Bitmap LD;
    private Bitmap LE;
    private Bitmap LF;
    private Bitmap LG;
    private Bitmap LH;
    private Bitmap LI;
    private int LJ;
    private RectF LK;
    private Paint LL;
    private Paint LM;
    private PorterDuffXfermode LN;
    private final int LO;
    private final int LP;
    private float LQ;
    private float LR;
    private RectF LS;
    private Paint LT;
    private int LU;
    private int LV;
    private ValueAnimator LW;
    private final float LX = 6.0f;
    private final float LY = 11.0f;
    private float LZ;
    private float Ma;
    private int Mb;
    private Context mContext;

    public d(Context context, int i) {
        this.mContext = context;
        this.LO = com.kwad.sdk.c.a.a.a(context, 51.0f);
        this.LP = com.kwad.sdk.c.a.a.a(context, 61.0f);
        this.Mb = i;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(float f) {
        if (f <= 6.0f) {
            float f2 = f / 6.0f;
            int i = this.Mb;
            if (i == 0) {
                RectF rectF = this.LS;
                float f3 = this.LV * (1.0f - f2);
                rectF.top = f3;
                this.LK.offsetTo(rectF.left + this.LR, f3 + this.LQ);
                this.Ma = (f2 * 30.0f) + 290.0f;
                return;
            }
            if (i == 1) {
                RectF rectF2 = this.LS;
                float f4 = 1.0f - f2;
                float f5 = this.LU * f4;
                rectF2.left = f5;
                this.LK.offsetTo(f5 + this.LR, rectF2.top + this.LQ);
                this.Ma = f4 * 30.0f;
                return;
            }
            if (i != 2) {
                return;
            }
            RectF rectF3 = this.LS;
            float f6 = this.LU * f2;
            rectF3.right = f6;
            this.LK.offsetTo(f6 + this.LR, rectF3.top + this.LQ);
            this.Ma = (f2 * 30.0f) + 330.0f;
        }
    }

    private void init() {
        this.LD = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ksad_splash_hand);
        this.LE = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ksad_splash_hand_lt);
        this.LF = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ksad_splash_hand_lb);
        this.LG = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ksad_splash_hand_rt);
        this.LH = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ksad_splash_hand_rb);
        Bitmap decodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ksad_splash_side_bg);
        int i = this.Mb;
        if (i == 0) {
            this.LI = decodeResource;
        } else if (i == 1) {
            Matrix matrix = new Matrix();
            matrix.postRotate(270.0f);
            this.LI = Bitmap.createBitmap(decodeResource, 0, 0, decodeResource.getWidth(), decodeResource.getHeight(), matrix, true);
        } else if (i == 2) {
            Matrix matrix2 = new Matrix();
            matrix2.postRotate(90.0f);
            this.LI = Bitmap.createBitmap(decodeResource, 0, 0, decodeResource.getWidth(), decodeResource.getHeight(), matrix2, true);
        }
        this.LJ = com.kwad.sdk.c.a.a.a(this.mContext, 10.0f);
        this.LT = new Paint(1);
        int i2 = this.Mb;
        if (i2 == 0) {
            this.LV = (int) this.mContext.getResources().getDimension(R.dimen.ksad_splash_hand_bgh);
            int dimension = (int) this.mContext.getResources().getDimension(R.dimen.ksad_splash_hand_bgw);
            this.LU = dimension;
            this.LQ = (-this.LP) * 0.22f;
            this.LR = dimension * 0.08f;
        } else if (i2 == 1) {
            this.LV = (int) this.mContext.getResources().getDimension(R.dimen.ksad_splash_hand_bgw);
            this.LU = (int) this.mContext.getResources().getDimension(R.dimen.ksad_splash_hand_bgh);
            this.LQ = this.LV * 0.09f;
            this.LR = (-this.LO) * 0.2f;
        } else if (i2 == 2) {
            this.LV = (int) this.mContext.getResources().getDimension(R.dimen.ksad_splash_hand_bgw);
            this.LU = (int) this.mContext.getResources().getDimension(R.dimen.ksad_splash_hand_bgh);
            this.LQ = this.LV * 0.09f;
            this.LR = (-this.LO) * 0.5f;
        }
        this.LS = new RectF(0.0f, 0.0f, this.LU, this.LV);
        this.LL = new Paint(3);
        Paint paint = new Paint(3);
        this.LM = paint;
        paint.setDither(true);
        float f = this.LS.right;
        this.LK = new RectF(f - this.LO, 0.0f, f, this.LP);
        this.LN = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 6.0f, 11.0f);
        this.LW = ofFloat;
        ofFloat.setDuration(1100L);
        this.LW.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.splashscreen.widget.d.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.this.LZ = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d dVar = d.this;
                dVar.e(dVar.LZ);
                d.this.invalidateSelf();
            }
        });
        this.LW.setRepeatCount(-1);
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (this.LS == null) {
            return;
        }
        canvas.save();
        canvas.translate((getIntrinsicWidth() - this.LU) / 2, (getIntrinsicHeight() - this.LV) / 2);
        float f = this.LZ;
        if (f <= 6.0f) {
            this.LT.setAlpha((int) ((f * 255.0f) / 6.0f));
            this.LM.setAlpha(255);
        } else {
            int i = (int) ((1.0f - ((f - 6.0f) / 5.0f)) * 255.0f);
            this.LT.setAlpha(i);
            this.LM.setAlpha(i);
        }
        int save = canvas.save();
        int saveLayer = canvas.saveLayer(this.LS, this.LT, 31);
        try {
            canvas.drawBitmap(this.LI, (Rect) null, this.LS, this.LT);
        } catch (Throwable unused) {
        }
        canvas.rotate(this.Ma, this.LK.centerX(), this.LK.centerY());
        this.LL.setXfermode(this.LN);
        int i2 = this.Mb;
        if (i2 == 0) {
            canvas.drawBitmap(this.LG, (Rect) null, this.LK, this.LL);
            canvas.drawBitmap(this.LH, (Rect) null, this.LK, this.LL);
        } else if (i2 == 1) {
            canvas.drawBitmap(this.LE, (Rect) null, this.LK, this.LL);
            canvas.drawBitmap(this.LF, (Rect) null, this.LK, this.LL);
        }
        canvas.drawBitmap(this.LD, (Rect) null, this.LK, this.LL);
        canvas.restoreToCount(saveLayer);
        canvas.rotate(this.Ma, this.LK.centerX(), this.LK.centerY());
        canvas.drawBitmap(this.LD, (Rect) null, this.LK, this.LM);
        canvas.restoreToCount(save);
        canvas.restore();
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.LV + this.LP + this.LJ;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.LU + this.LO;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ValueAnimator valueAnimator = this.LW;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.LW;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void stop() {
        ValueAnimator valueAnimator = this.LW;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
