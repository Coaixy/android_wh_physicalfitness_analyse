package com.zjwh.android_wh_physicalfitness.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CircleDoneSuccessView extends View {
    private final int defaultSize;
    private float mBaseLeftHookOffset;
    private float mBaseRightHookOffset;
    private String mCircleColor;
    private float mCrossEndX;
    private float mCrossEndY;
    private float mCrossOffset;
    private float mCrossSize;
    private float mCrossStartX;
    private float mCrossStartY;
    private final int mDuration;
    private float mEndLeftHookOffset;
    private float mEndRightHookOffset;
    private float mHookOffset;
    private float mHookSize;
    private float mHookStartY;
    private int mInnerCircleAlpha;
    private boolean mIsShowCrossError;
    private Paint mPaint;
    private Path mPath;
    private RectF mRectF;
    private boolean mReset;
    private final double mSin30;
    private final double mSin63;
    private String mStrokeColor;
    private int mStrokeWidth;
    private float mSweepAngle;
    private int radius;
    private int size;

    public CircleDoneSuccessView(Context context) {
        this(context, null);
        init();
    }

    private int dip(int dip) {
        return ((int) getContext().getResources().getDisplayMetrics().density) * dip;
    }

    private void drawCircle(Canvas canvas) {
        initDrawStrokeCirclePaint();
        canvas.drawArc(this.mRectF, 202.0f, this.mSweepAngle, false, this.mPaint);
        initDrawAlphaStrokeCirclePaint();
        canvas.drawArc(this.mRectF, 202.0f, this.mSweepAngle - 360.0f, false, this.mPaint);
    }

    private void drawCrossError(Canvas canvas) {
        if (this.mCrossOffset == 0.0f) {
            return;
        }
        initDrawCrossPaint();
        Path path = new Path();
        float f = this.mCrossOffset;
        float f2 = this.mCrossSize;
        if (f <= f2 / 2.0f) {
            path.moveTo(this.mCrossStartX, this.mCrossStartY);
            float f3 = this.mCrossStartX;
            float f4 = this.mCrossOffset;
            path.lineTo(f3 + f4, this.mCrossStartY + f4);
            canvas.drawPath(path, this.mPaint);
            return;
        }
        if (f <= f2 / 2.0f || f >= f2) {
            path.moveTo(this.mCrossStartX, this.mCrossStartY);
            float f5 = this.mCrossStartX;
            float f6 = this.mCrossSize;
            path.lineTo(f5 + (f6 / 2.0f), this.mCrossStartY + (f6 / 2.0f));
            canvas.drawPath(path, this.mPaint);
            path.moveTo(this.mCrossEndX, this.mCrossStartY);
            path.lineTo(this.mCrossStartX, this.mCrossEndY);
            canvas.drawPath(path, this.mPaint);
            return;
        }
        path.moveTo(this.mCrossStartX, this.mCrossStartY);
        float f7 = this.mCrossStartX;
        float f8 = this.mCrossSize;
        path.lineTo(f7 + (f8 / 2.0f), this.mCrossStartY + (f8 / 2.0f));
        canvas.drawPath(path, this.mPaint);
        path.moveTo(this.mCrossEndX, this.mCrossStartY);
        float f9 = this.mCrossEndX;
        float f10 = this.mCrossOffset;
        float f11 = this.mCrossSize;
        path.lineTo(f9 - (f10 - (f11 / 2.0f)), this.mCrossStartY + (f10 - (f11 / 2.0f)));
        canvas.drawPath(path, this.mPaint);
    }

    private void drawHook(Canvas canvas) {
        if (this.mHookOffset == 0.0f) {
            return;
        }
        initDrawHookPaint();
        this.mPath.reset();
        float f = this.mHookOffset;
        float f2 = (this.size * 2) / 3;
        float f3 = this.mHookStartY;
        float f4 = this.mBaseLeftHookOffset;
        if (f <= (f2 - f3) - f4) {
            this.mPath.moveTo(f4, f3 + f4);
            Path path = this.mPath;
            float f5 = this.mBaseLeftHookOffset;
            float f6 = this.mHookOffset;
            path.lineTo(f5 + f6, f5 + this.mHookStartY + f6);
        } else {
            float f7 = this.mHookSize;
            if (f <= f7) {
                this.mPath.moveTo(f4, f3 + f4);
                Path path2 = this.mPath;
                int i = this.size;
                path2.lineTo(((i * 2) / 3) - this.mHookStartY, (i * 2) / 3);
                Path path3 = this.mPath;
                float f8 = this.mHookOffset;
                float f9 = this.mBaseLeftHookOffset;
                int i2 = this.size;
                path3.lineTo(f8 + f9, ((i2 * 2) / 3) - (f8 - ((((i2 * 2) / 3) - this.mHookStartY) - f9)));
            } else {
                float f10 = f - f7;
                this.mPath.moveTo(f4 + f10, f4 + f3 + f10);
                Path path4 = this.mPath;
                int i3 = this.size;
                path4.lineTo(((i3 * 2) / 3) - this.mHookStartY, (i3 * 2) / 3);
                Path path5 = this.mPath;
                float f11 = this.mHookSize;
                float f12 = this.mBaseLeftHookOffset;
                int i4 = this.size;
                path5.lineTo(f11 + f12 + f10, ((i4 * 2) / 3) - ((f11 - ((((i4 * 2) / 3) - this.mHookStartY) - f12)) + f10));
            }
        }
        canvas.drawPath(this.mPath, this.mPaint);
    }

    private int getAlphaColor(int color, int alpha) {
        if (alpha < 0) {
            alpha = 0;
        }
        if (alpha > 255) {
            alpha = 255;
        }
        return (color & ViewCompat.MEASURED_SIZE_MASK) | (alpha << 24);
    }

    private void init() {
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setColor(Color.parseColor(this.mStrokeColor));
        this.mStrokeWidth = dip(this.mStrokeWidth);
    }

    private void initDrawAlphaStrokeCirclePaint() {
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(Color.parseColor(this.mStrokeColor));
    }

    private void initDrawCrossPaint() {
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setColor(Color.parseColor(this.mStrokeColor));
    }

    private void initDrawHookPaint() {
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setColor(Color.parseColor(this.mStrokeColor));
    }

    private void initDrawInnerCirclePaint() {
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(Color.parseColor(this.mCircleColor));
        this.mPaint.setAlpha(this.mInnerCircleAlpha);
    }

    private void initDrawStrokeCirclePaint() {
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setColor(Color.parseColor(this.mStrokeColor));
    }

    private void reset() {
        int i = this.size;
        int i2 = this.radius;
        double d = i2 * this.mSin30;
        double d2 = this.mSin63;
        float f = (float) ((i / 2) - (d + (i2 - (i2 * d2))));
        this.mHookStartY = f;
        int i3 = this.mStrokeWidth;
        float f2 = ((float) (i2 * (1.0d - d2))) + i3;
        this.mBaseLeftHookOffset = f2;
        this.mBaseRightHookOffset = 0.0f;
        float f3 = f2 + ((((i * 2) / 3) - f) * 0.33f);
        this.mEndLeftHookOffset = f3;
        float f4 = (((i / 3) + f) * 0.38f) + 0.0f;
        this.mEndRightHookOffset = f4;
        this.mHookSize = (i - (f3 + f4)) - 6.0f;
        this.mHookOffset = 0.0f;
        this.mCrossOffset = 0.0f;
        this.mCrossSize = i2 * 1.6f;
        float f5 = i3 + (i2 * 0.6f);
        this.mCrossStartX = f5;
        float f6 = i3 + (i2 * 0.6f);
        this.mCrossStartY = f6;
        this.mCrossEndX = f5 + (i2 * 0.8f);
        this.mCrossEndY = f6 + (i2 * 0.8f);
        this.mReset = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAnimator() {
        clearAnimation();
        ValueAnimator valueAnimator = new ValueAnimator();
        float f = this.mHookSize;
        final float f2 = (this.mEndLeftHookOffset + f) - this.mBaseLeftHookOffset;
        final float f3 = f / f2;
        final float f4 = 360.0f / f3;
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zjwh.android_wh_physicalfitness.view.CircleDoneSuccessView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                float animatedFraction = animation.getAnimatedFraction();
                CircleDoneSuccessView.this.mHookOffset = f2 * animatedFraction;
                if (animatedFraction <= f3) {
                    CircleDoneSuccessView.this.mSweepAngle = (int) ((r0 - animatedFraction) * f4);
                } else {
                    CircleDoneSuccessView.this.mSweepAngle = 0.0f;
                }
                CircleDoneSuccessView.this.mInnerCircleAlpha = (int) (animatedFraction * 255.0f);
                CircleDoneSuccessView.this.invalidate();
            }
        });
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.setDuration(600L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startErrorAnimator() {
        clearAnimation();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zjwh.android_wh_physicalfitness.view.CircleDoneSuccessView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                float animatedFraction = animation.getAnimatedFraction();
                CircleDoneSuccessView circleDoneSuccessView = CircleDoneSuccessView.this;
                circleDoneSuccessView.mCrossOffset = circleDoneSuccessView.mCrossSize * animatedFraction;
                CircleDoneSuccessView.this.mInnerCircleAlpha = (int) (animatedFraction * 255.0f);
                CircleDoneSuccessView.this.invalidate();
            }
        });
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.setDuration(600L).start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mReset) {
            reset();
        }
        drawCircle(canvas);
        if (this.mIsShowCrossError) {
            drawCrossError(canvas);
        } else {
            drawHook(canvas);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        this.size = getWidth();
        int width = getWidth();
        int i = this.mStrokeWidth;
        this.radius = (width - (i * 2)) / 2;
        int i2 = this.size;
        this.mRectF.set(i, i, i2 - i, i2 - i);
        int i3 = this.size;
        int i4 = this.radius;
        double d = i4 * this.mSin30;
        double d2 = this.mSin63;
        float f = (float) ((i3 / 2) - (d + (i4 - (i4 * d2))));
        this.mHookStartY = f;
        int i5 = this.mStrokeWidth;
        float f2 = ((float) (i4 * (1.0d - d2))) + i5;
        this.mBaseLeftHookOffset = f2;
        this.mBaseRightHookOffset = 0.0f;
        float f3 = f2 + ((((i3 * 2) / 3) - f) * 0.33f);
        this.mEndLeftHookOffset = f3;
        float f4 = 0.0f + (((i3 / 3) + f) * 0.38f);
        this.mEndRightHookOffset = f4;
        this.mHookSize = (i3 - (f3 + f4)) - 6.0f;
        this.mCrossSize = i4 * 1.6f;
        float f5 = i5 + (i4 * 0.6f);
        this.mCrossStartX = f5;
        float f6 = i5 + (i4 * 0.6f);
        this.mCrossStartY = f6;
        this.mCrossEndX = f5 + (i4 * 0.8f);
        this.mCrossEndY = f6 + (i4 * 0.8f);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (View.MeasureSpec.getMode(widthMeasureSpec) == Integer.MIN_VALUE && View.MeasureSpec.getMode(heightMeasureSpec) == Integer.MIN_VALUE) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            size = Math.min((dip(40) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, (dip(40) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin);
            size2 = size;
        }
        int min = Math.min((size - getPaddingLeft()) - getPaddingRight(), (size2 - getPaddingBottom()) - getPaddingTop());
        setMeasuredDimension(min, min);
    }

    public void setCircleColor(String circleColor) {
        if (TextUtils.isEmpty(circleColor)) {
            return;
        }
        this.mCircleColor = circleColor;
    }

    public void setStrokeColor(String strokeColor) {
        if (TextUtils.isEmpty(this.mStrokeColor)) {
            return;
        }
        this.mStrokeColor = strokeColor;
    }

    public void setStrokeWidth(int strokeWidthDip) {
        this.mStrokeWidth = dip(strokeWidthDip);
    }

    public void startCrossAnimator() {
        this.mReset = true;
        this.mIsShowCrossError = true;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.CircleDoneSuccessView.4
            @Override // java.lang.Runnable
            public void run() {
                CircleDoneSuccessView.this.startErrorAnimator();
            }
        }, 200L);
    }

    public void startHookAnimator() {
        this.mReset = true;
        this.mIsShowCrossError = false;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.CircleDoneSuccessView.3
            @Override // java.lang.Runnable
            public void run() {
                CircleDoneSuccessView.this.startAnimator();
            }
        }, 200L);
    }

    public CircleDoneSuccessView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPaint = new Paint(1);
        this.mRectF = new RectF();
        this.mPath = new Path();
        this.mStrokeColor = "#FFFFFF";
        this.mCircleColor = "#00000000";
        this.mSin30 = Math.sin(Math.toRadians(30.0d));
        this.mSin63 = Math.sin(Math.toRadians(63.0d));
        this.mHookOffset = 0.0f;
        this.mInnerCircleAlpha = 0;
        this.mCrossOffset = 0.0f;
        this.mStrokeWidth = 2;
        this.mDuration = 600;
        this.defaultSize = 40;
        this.mIsShowCrossError = false;
        init();
    }
}
