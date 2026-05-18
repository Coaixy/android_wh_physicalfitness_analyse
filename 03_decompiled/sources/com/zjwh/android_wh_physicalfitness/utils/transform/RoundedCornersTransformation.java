package com.zjwh.android_wh_physicalfitness.utils.transform;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RoundedCornersTransformation implements Transformation<Bitmap> {
    private static final String ID = "com.zjwh.android_wh_physicalfitness.utils.transform.RoundedCornersTransformation";
    private BitmapPool mBitmapPool;
    private CornerType mCornerType;
    private int mDiameter;
    private int mMargin;
    private int mRadius;

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.transform.RoundedCornersTransformation$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType;

        static {
            int[] iArr = new int[CornerType.values().length];
            $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType = iArr;
            try {
                iArr[CornerType.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.OTHER_TOP_LEFT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.OTHER_TOP_RIGHT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.OTHER_BOTTOM_LEFT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[CornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public enum CornerType {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    public RoundedCornersTransformation(Context context, int radius, int margin) {
        this(context, radius, margin, CornerType.ALL);
    }

    private void drawBottomLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        RectF rectF = new RectF(this.mMargin, bottom - this.mDiameter, r1 + r3, bottom);
        int i = this.mRadius;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.mMargin;
        canvas.drawRect(new RectF(i2, i2, i2 + this.mDiameter, bottom - this.mRadius), paint);
        canvas.drawRect(new RectF(this.mRadius + r1, this.mMargin, right, bottom), paint);
    }

    private void drawBottomRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mDiameter;
        RectF rectF = new RectF(right - i, bottom - i, right, bottom);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.mMargin;
        canvas.drawRect(new RectF(i3, i3, right - this.mRadius, bottom), paint);
        int i4 = this.mRadius;
        canvas.drawRect(new RectF(right - i4, this.mMargin, right, bottom - i4), paint);
    }

    private void drawBottomRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        RectF rectF = new RectF(this.mMargin, bottom - this.mDiameter, right, bottom);
        int i = this.mRadius;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.mMargin;
        canvas.drawRect(new RectF(i2, i2, right, bottom - this.mRadius), paint);
    }

    private void drawDiagonalFromTopLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mMargin;
        int i2 = this.mDiameter;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.mRadius;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.mDiameter;
        RectF rectF2 = new RectF(right - i4, bottom - i4, right, bottom);
        int i5 = this.mRadius;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        canvas.drawRect(new RectF(this.mMargin, r1 + this.mRadius, right - this.mDiameter, bottom), paint);
        canvas.drawRect(new RectF(this.mDiameter + r1, this.mMargin, right, bottom - this.mRadius), paint);
    }

    private void drawDiagonalFromTopRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mDiameter;
        RectF rectF = new RectF(right - i, this.mMargin, right, r3 + i);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.mMargin, bottom - this.mDiameter, r1 + r3, bottom);
        int i3 = this.mRadius;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.mMargin;
        int i5 = this.mRadius;
        canvas.drawRect(new RectF(i4, i4, right - i5, bottom - i5), paint);
        int i6 = this.mMargin;
        int i7 = this.mRadius;
        canvas.drawRect(new RectF(i6 + i7, i6 + i7, right, bottom), paint);
    }

    private void drawLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mMargin;
        RectF rectF = new RectF(i, i, i + this.mDiameter, bottom);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        canvas.drawRect(new RectF(this.mRadius + r1, this.mMargin, right, bottom), paint);
    }

    private void drawOtherBottomLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mMargin;
        RectF rectF = new RectF(i, i, right, i + this.mDiameter);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(right - this.mDiameter, this.mMargin, right, bottom);
        int i3 = this.mRadius;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        canvas.drawRect(new RectF(this.mMargin, r1 + r3, right - this.mRadius, bottom), paint);
    }

    private void drawOtherBottomRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mMargin;
        RectF rectF = new RectF(i, i, right, i + this.mDiameter);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.mMargin;
        RectF rectF2 = new RectF(i3, i3, i3 + this.mDiameter, bottom);
        int i4 = this.mRadius;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.mMargin;
        int i6 = this.mRadius;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, right, bottom), paint);
    }

    private void drawOtherTopLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        RectF rectF = new RectF(this.mMargin, bottom - this.mDiameter, right, bottom);
        int i = this.mRadius;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(right - this.mDiameter, this.mMargin, right, bottom);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.mMargin;
        int i4 = this.mRadius;
        canvas.drawRect(new RectF(i3, i3, right - i4, bottom - i4), paint);
    }

    private void drawOtherTopRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mMargin;
        RectF rectF = new RectF(i, i, i + this.mDiameter, bottom);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.mMargin, bottom - this.mDiameter, right, bottom);
        int i3 = this.mRadius;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        canvas.drawRect(new RectF(r1 + r2, this.mMargin, right, bottom - this.mRadius), paint);
    }

    private void drawRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        RectF rectF = new RectF(right - this.mDiameter, this.mMargin, right, bottom);
        int i = this.mRadius;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.mMargin;
        canvas.drawRect(new RectF(i2, i2, right - this.mRadius, bottom), paint);
    }

    private void drawRoundRect(Canvas canvas, Paint paint, float width, float height) {
        int i = this.mMargin;
        float f = width - i;
        float f2 = height - i;
        switch (AnonymousClass1.$SwitchMap$com$zjwh$android_wh_physicalfitness$utils$transform$RoundedCornersTransformation$CornerType[this.mCornerType.ordinal()]) {
            case 1:
                drawTopLeftRoundRect(canvas, paint, f, f2);
                break;
            case 2:
                drawTopRightRoundRect(canvas, paint, f, f2);
                break;
            case 3:
                drawBottomLeftRoundRect(canvas, paint, f, f2);
                break;
            case 4:
                drawBottomRightRoundRect(canvas, paint, f, f2);
                break;
            case 5:
                drawTopRoundRect(canvas, paint, f, f2);
                break;
            case 6:
                drawBottomRoundRect(canvas, paint, f, f2);
                break;
            case 7:
                drawLeftRoundRect(canvas, paint, f, f2);
                break;
            case 8:
                drawRightRoundRect(canvas, paint, f, f2);
                break;
            case 9:
                drawOtherTopLeftRoundRect(canvas, paint, f, f2);
                break;
            case 10:
                drawOtherTopRightRoundRect(canvas, paint, f, f2);
                break;
            case 11:
                drawOtherBottomLeftRoundRect(canvas, paint, f, f2);
                break;
            case 12:
                drawOtherBottomRightRoundRect(canvas, paint, f, f2);
                break;
            case 13:
                drawDiagonalFromTopLeftRoundRect(canvas, paint, f, f2);
                break;
            case 14:
                drawDiagonalFromTopRightRoundRect(canvas, paint, f, f2);
                break;
            default:
                int i2 = this.mMargin;
                RectF rectF = new RectF(i2, i2, f, f2);
                int i3 = this.mRadius;
                canvas.drawRoundRect(rectF, i3, i3, paint);
                break;
        }
    }

    private void drawTopLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mMargin;
        int i2 = this.mDiameter;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.mRadius;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.mMargin;
        int i5 = this.mRadius;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, bottom), paint);
        canvas.drawRect(new RectF(this.mRadius + r1, this.mMargin, right, bottom), paint);
    }

    private void drawTopRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mDiameter;
        RectF rectF = new RectF(right - i, this.mMargin, right, r3 + i);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.mMargin;
        canvas.drawRect(new RectF(i3, i3, right - this.mRadius, bottom), paint);
        canvas.drawRect(new RectF(right - this.mRadius, this.mMargin + r1, right, bottom), paint);
    }

    private void drawTopRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.mMargin;
        RectF rectF = new RectF(i, i, right, i + this.mDiameter);
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        canvas.drawRect(new RectF(this.mMargin, r1 + this.mRadius, right, bottom), paint);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object o) {
        if (!(o instanceof RoundedCornersTransformation)) {
            return false;
        }
        RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) o;
        return this.mBitmapPool.equals(roundedCornersTransformation.mBitmapPool) && this.mRadius == roundedCornersTransformation.mRadius && this.mMargin == roundedCornersTransformation.mMargin && this.mCornerType == roundedCornersTransformation.mCornerType && this.mDiameter == roundedCornersTransformation.mDiameter;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.hashCode(922866900, Util.hashCode(this.mBitmapPool, Util.hashCode(this.mRadius, Util.hashCode(this.mMargin, Util.hashCode(this.mCornerType.ordinal(), Util.hashCode(this.mDiameter))))));
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<Bitmap> transform(@NonNull Context context, @NonNull Resource<Bitmap> resource, int outWidth, int outHeight) {
        Bitmap bitmap = resource.get();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = this.mBitmapPool.get(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        drawRoundRect(canvas, paint, width, height);
        return BitmapResource.obtain(bitmap2, this.mBitmapPool);
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        try {
            messageDigest.update(ID.getBytes("UTF-8"));
            messageDigest.update(ByteBuffer.allocate(4).putInt(this.mRadius).array());
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public RoundedCornersTransformation(BitmapPool pool, int radius, int margin) {
        this(pool, radius, margin, CornerType.ALL);
    }

    public RoundedCornersTransformation(Context context, int radius, int margin, CornerType cornerType) {
        this(Glide.get(context).getBitmapPool(), radius, margin, cornerType);
    }

    public RoundedCornersTransformation(BitmapPool pool, int radius, int margin, CornerType cornerType) {
        this.mBitmapPool = pool;
        this.mRadius = radius;
        this.mDiameter = radius * 2;
        this.mMargin = margin;
        this.mCornerType = cornerType;
    }
}
