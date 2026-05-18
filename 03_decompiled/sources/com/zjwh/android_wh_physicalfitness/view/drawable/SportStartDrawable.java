package com.zjwh.android_wh_physicalfitness.view.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SportStartDrawable extends Drawable implements Animatable {
    private int mAlpha;
    private float mOffset;
    private Paint mPaint;
    private Paint mPaintAlpha;
    private float mProgress;
    private int mRadius;
    private int mWidth;
    private int originalRadius;
    private volatile boolean isRunning = false;
    private final InvalidationHandler handler = new InvalidationHandler(this);

    public interface ISportStartDrawable {
        void changeStartDrawable(Boolean isStart);
    }

    public static class InvalidationHandler extends Handler {
        private final WeakReference<SportStartDrawable> mDrawableRef;

        public InvalidationHandler(SportStartDrawable gifDrawable) {
            super(Looper.getMainLooper());
            this.mDrawableRef = new WeakReference<>(gifDrawable);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            SportStartDrawable sportStartDrawable = this.mDrawableRef.get();
            if (sportStartDrawable == null || msg.what != 0) {
                return;
            }
            sportStartDrawable.invalidateSelf();
        }
    }

    public SportStartDrawable(int width) {
        this.mWidth = width;
        int dip2px = DensityUtil.dip2px(80.0f);
        this.mRadius = dip2px;
        int i = width - dip2px;
        this.originalRadius = i;
        float f = i;
        this.mProgress = f;
        this.mAlpha = 255;
        this.mOffset = f / 128.0f;
        initPaint();
    }

    private void initPaint() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(-15348347);
        Paint paint2 = new Paint();
        this.mPaintAlpha = paint2;
        paint2.setAntiAlias(true);
        this.mPaintAlpha.setColor(-15348347);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        float f = this.mProgress;
        if (f > 0.0f) {
            this.mProgress = f - this.mOffset;
            int i = this.mAlpha - 2;
            this.mAlpha = i;
            if (i < 0) {
                this.mAlpha = 0;
            }
        } else {
            this.mProgress = this.originalRadius;
            this.mAlpha = 255;
        }
        this.mPaintAlpha.setAlpha(this.mAlpha);
        int i2 = this.mWidth;
        canvas.drawCircle(i2 / 2.0f, i2 / 2.0f, this.mRadius / 2.0f, this.mPaint);
        int i3 = this.mWidth;
        canvas.drawCircle(i3 >> 1, i3 >> 1, (i3 >> 1) - this.mProgress, this.mPaintAlpha);
        if (this.isRunning) {
            this.handler.sendEmptyMessageAtTime(0, 0L);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.isRunning;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.handler.sendEmptyMessageAtTime(0, 0L);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.isRunning = false;
        this.mAlpha = 255;
        this.mProgress = this.originalRadius;
        this.handler.removeMessages(0);
    }
}
