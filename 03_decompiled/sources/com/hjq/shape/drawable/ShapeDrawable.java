package com.hjq.shape.drawable;

import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ShapeDrawable extends Drawable {
    private int mAlpha;
    private ColorFilter mColorFilter;
    private boolean mDither;
    private Paint mLayerPaint;
    private boolean mMutated;
    private Rect mPadding;
    private final Path mPath;
    private boolean mPathDirty;
    private final RectF mRect;
    private boolean mRectDirty;
    private Path mRingPath;
    private Paint mShadowPaint;
    private final Path mShadowPath;
    private final RectF mShadowRect;
    private ShapeState mShapeState;
    private final Paint mSolidPaint;
    private final Paint mStrokePaint;

    public ShapeDrawable() {
        this(new ShapeState());
    }

    private Path buildRing(ShapeState shapeState) {
        Path path = this.mRingPath;
        if (path != null && (!shapeState.useLevelForShape || !this.mPathDirty)) {
            return path;
        }
        this.mPathDirty = false;
        float level = shapeState.useLevelForShape ? (getLevel() * 360.0f) / 10000.0f : 360.0f;
        RectF rectF = new RectF(this.mRect);
        float width = rectF.width() / 2.0f;
        float height = rectF.height() / 2.0f;
        int i = shapeState.ringThicknessSize;
        float width2 = i != -1 ? i : rectF.width() / shapeState.ringThicknessRatio;
        int i2 = shapeState.ringInnerRadiusSize;
        float width3 = i2 != -1 ? i2 : rectF.width() / shapeState.ringInnerRadiusRatio;
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(width - width3, height - width3);
        RectF rectF3 = new RectF(rectF2);
        float f = -width2;
        rectF3.inset(f, f);
        Path path2 = this.mRingPath;
        if (path2 == null) {
            this.mRingPath = new Path();
        } else {
            path2.reset();
        }
        Path path3 = this.mRingPath;
        if (level >= 360.0f || level <= -360.0f) {
            path3.addOval(rectF3, Path.Direction.CW);
            path3.addOval(rectF2, Path.Direction.CCW);
        } else {
            path3.setFillType(Path.FillType.EVEN_ODD);
            float f2 = width + width3;
            path3.moveTo(f2, height);
            path3.lineTo(f2 + width2, height);
            path3.arcTo(rectF3, 0.0f, level, false);
            path3.arcTo(rectF2, level, -level, false);
            path3.close();
        }
        return path3;
    }

    private boolean ensureValidRect() {
        if (!this.mRectDirty) {
            return !this.mRect.isEmpty();
        }
        this.mRectDirty = false;
        Rect bounds = getBounds();
        float strokeWidth = this.mStrokePaint.getStrokeWidth() * 0.5f;
        ShapeState shapeState = this.mShapeState;
        int i = shapeState.shadowSize;
        float f = bounds.left + strokeWidth + i;
        float f2 = bounds.top + strokeWidth + i;
        float f3 = (bounds.right - strokeWidth) - i;
        float f4 = (bounds.bottom - strokeWidth) - i;
        this.mRect.set(f, f2, f3, f4);
        ShapeState shapeState2 = this.mShapeState;
        int i2 = shapeState2.shadowOffsetX;
        if (i2 > 0) {
            f += i2;
        } else {
            f3 += i2;
        }
        int i3 = shapeState2.shadowOffsetY;
        if (i3 > 0) {
            f2 += i3;
        } else {
            f4 += i3;
        }
        this.mShadowRect.set(f, f2, f3, f4);
        float[] fArr = null;
        if (shapeState.solidColors == null) {
            this.mSolidPaint.setShader(null);
        }
        if (shapeState.strokeColors == null) {
            this.mStrokePaint.setShader(null);
        }
        int[] iArr = shapeState.solidColors;
        if (iArr != null) {
            RectF rectF = this.mRect;
            int i4 = shapeState.solidGradientType;
            if (i4 == 0) {
                float[] computeLinearGradientCoordinate = ShapeDrawableUtils.computeLinearGradientCoordinate(this.mRect, shapeState.useLevel ? getLevel() / 10000.0f : 1.0f, shapeState.solidGradientOrientation);
                this.mSolidPaint.setShader(new LinearGradient(computeLinearGradientCoordinate[0], computeLinearGradientCoordinate[1], computeLinearGradientCoordinate[2], computeLinearGradientCoordinate[3], shapeState.solidColors, shapeState.positions, Shader.TileMode.CLAMP));
            } else if (i4 == 1) {
                float f5 = rectF.left;
                float f6 = f5 + ((rectF.right - f5) * shapeState.solidCenterX);
                float f7 = rectF.top;
                this.mSolidPaint.setShader(new RadialGradient(f6, f7 + ((rectF.bottom - f7) * shapeState.solidCenterY), (shapeState.useLevel ? getLevel() / 10000.0f : 1.0f) * shapeState.gradientRadius, shapeState.solidColors, (float[]) null, Shader.TileMode.CLAMP));
            } else if (i4 == 2) {
                float f8 = rectF.left;
                float f9 = f8 + ((rectF.right - f8) * shapeState.solidCenterX);
                float f10 = rectF.top;
                float f11 = f10 + ((rectF.bottom - f10) * shapeState.solidCenterY);
                if (shapeState.useLevel) {
                    int[] iArr2 = shapeState.tempSolidColors;
                    int length = iArr.length;
                    if (iArr2 == null || iArr2.length != length + 1) {
                        iArr2 = new int[length + 1];
                        shapeState.tempSolidColors = iArr2;
                    }
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                    int i5 = length - 1;
                    iArr2[length] = shapeState.solidColors[i5];
                    float[] fArr2 = shapeState.tempSolidPositions;
                    float f12 = 1.0f / i5;
                    if (fArr2 == null || fArr2.length != length + 1) {
                        fArr2 = new float[length + 1];
                        shapeState.tempSolidPositions = fArr2;
                    }
                    float level = getLevel() / 10000.0f;
                    for (int i6 = 0; i6 < length; i6++) {
                        fArr2[i6] = i6 * f12 * level;
                    }
                    fArr2[length] = 1.0f;
                    int[] iArr3 = iArr2;
                    fArr = fArr2;
                    iArr = iArr3;
                }
                this.mSolidPaint.setShader(new SweepGradient(f9, f11, iArr, fArr));
            }
            if (!shapeState.hasSolidColor) {
                this.mSolidPaint.setColor(-16777216);
            }
        }
        if (shapeState.strokeColors != null) {
            float[] computeLinearGradientCoordinate2 = ShapeDrawableUtils.computeLinearGradientCoordinate(this.mRect, shapeState.useLevel ? getLevel() / 10000.0f : 1.0f, shapeState.strokeGradientOrientation);
            this.mStrokePaint.setShader(new LinearGradient(computeLinearGradientCoordinate2[0], computeLinearGradientCoordinate2[1], computeLinearGradientCoordinate2[2], computeLinearGradientCoordinate2[3], shapeState.strokeColors, shapeState.positions, Shader.TileMode.CLAMP));
            if (!shapeState.hasStrokeColor) {
                this.mStrokePaint.setColor(-16777216);
            }
        }
        return !this.mRect.isEmpty();
    }

    private void initializeWithState(ShapeState shapeState) {
        if (shapeState.hasSolidColor) {
            this.mSolidPaint.setColor(shapeState.solidColor);
        } else if (shapeState.solidColors == null) {
            this.mSolidPaint.setColor(0);
        } else {
            this.mSolidPaint.setColor(-16777216);
        }
        this.mPadding = shapeState.padding;
        if (shapeState.strokeSize >= 0) {
            if (shapeState.hasStrokeColor) {
                setStrokeColor(shapeState.strokeColor);
            } else {
                setStrokeColor(shapeState.strokeColors);
            }
            setStrokeSize(shapeState.strokeSize);
            setStrokeDashSize(shapeState.strokeDashSize);
            setStrokeDashGap(shapeState.strokeDashGap);
        }
    }

    private int modulateAlpha(int i) {
        int i2 = this.mAlpha;
        return (i * (i2 + (i2 >> 7))) >> 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01eb  */
    @Override // android.graphics.drawable.Drawable
    @android.annotation.SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(@androidx.annotation.NonNull android.graphics.Canvas r21) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hjq.shape.drawable.ShapeDrawable.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.mShapeState.changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        this.mShapeState.changingConfigurations = getChangingConfigurations();
        return this.mShapeState;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mShapeState.height;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mShapeState.width;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mShapeState.opaque ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.mPadding;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public ShapeState getShapeState() {
        return this.mShapeState;
    }

    public void intoBackground(View view) {
        ShapeState shapeState = this.mShapeState;
        if (shapeState.strokeDashGap > 0.0f || shapeState.shadowSize > 0) {
            view.setLayerType(1, null);
        }
        view.setBackground(this);
        setLayoutDirection(view.getLayoutDirection());
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.mMutated && super.mutate() == this) {
            ShapeState shapeState = new ShapeState(this.mShapeState);
            this.mShapeState = shapeState;
            initializeWithState(shapeState);
            this.mMutated = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mRingPath = null;
        this.mPathDirty = true;
        this.mRectDirty = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.mShapeState.shapeType == 2;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        super.onLevelChange(i);
        this.mRectDirty = true;
        this.mPathDirty = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.mAlpha) {
            this.mAlpha = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.mColorFilter) {
            this.mColorFilter = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        if (z != this.mDither) {
            this.mDither = z;
            invalidateSelf();
        }
    }

    public ShapeDrawable setHeight(int i) {
        this.mShapeState.height = i;
        this.mPathDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setLineGravity(int i) {
        this.mShapeState.lineGravity = i;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setPadding(int i, int i2, int i3, int i4) {
        return setPadding(new Rect(i, i2, i3, i4));
    }

    public ShapeDrawable setRadius(float f) {
        this.mShapeState.setCornerRadius(f);
        this.mPathDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingInnerRadiusRatio(float f) {
        ShapeState shapeState = this.mShapeState;
        shapeState.ringInnerRadiusRatio = f;
        shapeState.ringInnerRadiusSize = -1;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingInnerRadiusSize(int i) {
        ShapeState shapeState = this.mShapeState;
        shapeState.ringInnerRadiusSize = i;
        shapeState.ringInnerRadiusRatio = 0.0f;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingThicknessRatio(float f) {
        ShapeState shapeState = this.mShapeState;
        shapeState.ringThicknessRatio = f;
        shapeState.ringThicknessSize = -1;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingThicknessSize(int i) {
        ShapeState shapeState = this.mShapeState;
        shapeState.ringThicknessSize = i;
        shapeState.ringThicknessRatio = 0.0f;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowColor(@ColorInt int i) {
        this.mShapeState.shadowColor = i;
        this.mPathDirty = true;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowOffsetX(int i) {
        this.mShapeState.shadowOffsetX = i;
        this.mPathDirty = true;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowOffsetY(int i) {
        this.mShapeState.shadowOffsetY = i;
        this.mPathDirty = true;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowSize(int i) {
        this.mShapeState.shadowSize = i;
        this.mPathDirty = true;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidColor(@ColorInt int i, @ColorInt int i2) {
        return setSolidColor(i, i2);
    }

    public ShapeDrawable setSolidGradientCenterX(float f) {
        this.mShapeState.solidCenterX = f;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientCenterY(float f) {
        this.mShapeState.solidCenterY = f;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientOrientation(int i) {
        this.mShapeState.solidGradientOrientation = i;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientRadius(float f) {
        this.mShapeState.gradientRadius = f;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientType(int i) {
        this.mShapeState.setSolidGradientType(i);
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeColor(@ColorInt int i, @ColorInt int i2) {
        return setStrokeColor(i, i2);
    }

    public ShapeDrawable setStrokeDashGap(float f) {
        ShapeState shapeState = this.mShapeState;
        shapeState.strokeDashGap = f;
        this.mStrokePaint.setPathEffect(shapeState.strokeDashSize > 0.0f ? new DashPathEffect(new float[]{this.mShapeState.strokeDashSize, f}, 0.0f) : null);
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeDashSize(float f) {
        this.mShapeState.strokeDashSize = f;
        this.mStrokePaint.setPathEffect(f > 0.0f ? new DashPathEffect(new float[]{f, this.mShapeState.strokeDashGap}, 0.0f) : null);
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeGradientOrientation(int i) {
        this.mShapeState.strokeGradientOrientation = i;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeSize(int i) {
        this.mShapeState.setStrokeSize(i);
        this.mStrokePaint.setStrokeWidth(i);
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setType(int i) {
        this.mRingPath = null;
        this.mShapeState.setType(i);
        this.mPathDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setUseLevel(boolean z) {
        this.mShapeState.useLevel = z;
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setWidth(int i) {
        this.mShapeState.width = i;
        this.mPathDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable(ShapeState shapeState) {
        this.mSolidPaint = new Paint(1);
        Paint paint = new Paint(1);
        this.mStrokePaint = paint;
        this.mAlpha = 255;
        this.mPath = new Path();
        this.mRect = new RectF();
        this.mShadowRect = new RectF();
        this.mShadowPath = new Path();
        this.mPathDirty = true;
        this.mShapeState = shapeState;
        initializeWithState(shapeState);
        this.mRectDirty = true;
        this.mMutated = false;
        paint.setStyle(Paint.Style.STROKE);
    }

    public ShapeDrawable setPadding(Rect rect) {
        this.mPadding = rect;
        this.mPathDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidColor(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        return setSolidColor(i, i2, i3);
    }

    public ShapeDrawable setStrokeColor(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        return setStrokeColor(i, i2, i3);
    }

    public ShapeDrawable setSolidColor(@ColorInt int... iArr) {
        this.mShapeState.setSolidColor(iArr);
        if (iArr == null) {
            this.mSolidPaint.setColor(0);
        } else if (iArr.length == 1) {
            this.mSolidPaint.setColor(iArr[0]);
            this.mSolidPaint.clearShadowLayer();
        }
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeColor(@ColorInt int... iArr) {
        this.mShapeState.setStrokeColor(iArr);
        if (iArr == null) {
            this.mStrokePaint.setColor(0);
        } else if (iArr.length == 1) {
            this.mStrokePaint.setColor(iArr[0]);
            this.mStrokePaint.clearShadowLayer();
        }
        this.mRectDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRadius(float f, float f2, float f3, float f4) {
        if (f == f2 && f == f3 && f == f4) {
            return setRadius(f);
        }
        this.mShapeState.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
        this.mPathDirty = true;
        invalidateSelf();
        return this;
    }
}
