package com.hjq.shape.builder;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hjq.shape.config.IShapeDrawableStyleable;
import com.hjq.shape.drawable.ShapeDrawable;
import com.hjq.shape.other.ExtendStateListDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class ShapeDrawableBuilder {
    private static final int NO_COLOR = 0;
    private float mBottomLeftRadius;
    private float mBottomRightRadius;
    private int mHeight;
    private int mLineGravity;
    private float mRingInnerRadiusRatio;
    private int mRingInnerRadiusSize;
    private float mRingThicknessRatio;
    private int mRingThicknessSize;
    private int mShadowColor;
    private int mShadowOffsetX;
    private int mShadowOffsetY;
    private int mShadowSize;
    private Integer mSolidCheckedColor;
    private int mSolidColor;
    private Integer mSolidDisabledColor;
    private Integer mSolidFocusedColor;
    private float mSolidGradientCenterX;
    private float mSolidGradientCenterY;
    private int[] mSolidGradientColors;
    private int mSolidGradientOrientation;
    private int mSolidGradientRadius;
    private int mSolidGradientType;
    private Integer mSolidPressedColor;
    private Integer mSolidSelectedColor;
    private Integer mStrokeCheckedColor;
    private int mStrokeColor;
    private int mStrokeDashGap;
    private int mStrokeDashSize;
    private Integer mStrokeDisabledColor;
    private Integer mStrokeFocusedColor;
    private int[] mStrokeGradientColors;
    private int mStrokeGradientOrientation;
    private Integer mStrokePressedColor;
    private Integer mStrokeSelectedColor;
    private int mStrokeSize;
    private float mTopLeftRadius;
    private float mTopRightRadius;
    private int mType;
    private final View mView;
    private int mWidth;

    public ShapeDrawableBuilder(View view, TypedArray typedArray, IShapeDrawableStyleable iShapeDrawableStyleable) {
        this.mView = view;
        this.mType = typedArray.getInt(iShapeDrawableStyleable.getShapeTypeStyleable(), 0);
        this.mWidth = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShapeWidthStyleable(), -1);
        this.mHeight = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShapeHeightStyleable(), -1);
        this.mSolidColor = typedArray.getColor(iShapeDrawableStyleable.getSolidColorStyleable(), 0);
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidPressedColorStyleable())) {
            this.mSolidPressedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidPressedColorStyleable(), 0));
        }
        if (iShapeDrawableStyleable.getSolidCheckedColorStyleable() > 0 && typedArray.hasValue(iShapeDrawableStyleable.getSolidCheckedColorStyleable())) {
            this.mSolidCheckedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidCheckedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidDisabledColorStyleable())) {
            this.mSolidDisabledColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidDisabledColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidFocusedColorStyleable())) {
            this.mSolidFocusedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidFocusedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidSelectedColorStyleable())) {
            this.mSolidSelectedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidSelectedColorStyleable(), 0));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusStyleable(), 0);
        this.mTopLeftRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopLeftStyleable(), dimensionPixelSize);
        this.mTopRightRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopRightStyleable(), dimensionPixelSize);
        this.mBottomLeftRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomLeftStyleable(), dimensionPixelSize);
        this.mBottomRightRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomRightStyleable(), dimensionPixelSize);
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidGradientStartColorStyleable()) && typedArray.hasValue(iShapeDrawableStyleable.getSolidGradientEndColorStyleable())) {
            if (typedArray.hasValue(iShapeDrawableStyleable.getSolidGradientCenterColorStyleable())) {
                this.mSolidGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getSolidGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidGradientCenterColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidGradientEndColorStyleable(), 0)};
            } else {
                this.mSolidGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getSolidGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidGradientEndColorStyleable(), 0)};
            }
        }
        this.mSolidGradientOrientation = (int) typedArray.getFloat(iShapeDrawableStyleable.getSolidGradientOrientationStyleable(), 0.0f);
        this.mSolidGradientType = typedArray.getInt(iShapeDrawableStyleable.getSolidGradientTypeStyleable(), 0);
        this.mSolidGradientCenterX = typedArray.getFloat(iShapeDrawableStyleable.getSolidGradientCenterXStyleable(), 0.5f);
        this.mSolidGradientCenterY = typedArray.getFloat(iShapeDrawableStyleable.getSolidGradientCenterYStyleable(), 0.5f);
        this.mSolidGradientRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getSolidGradientRadiusStyleable(), dimensionPixelSize);
        this.mStrokeColor = typedArray.getColor(iShapeDrawableStyleable.getStrokeColorStyleable(), 0);
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokePressedColorStyleable())) {
            this.mStrokePressedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokePressedColorStyleable(), 0));
        }
        if (iShapeDrawableStyleable.getStrokeCheckedColorStyleable() > 0 && typedArray.hasValue(iShapeDrawableStyleable.getStrokeCheckedColorStyleable())) {
            this.mStrokeCheckedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeCheckedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeDisabledColorStyleable())) {
            this.mStrokeDisabledColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeDisabledColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeFocusedColorStyleable())) {
            this.mStrokeFocusedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeFocusedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeSelectedColorStyleable())) {
            this.mStrokeSelectedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeSelectedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeGradientStartColorStyleable()) && typedArray.hasValue(iShapeDrawableStyleable.getStrokeGradientEndColorStyleable())) {
            if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeGradientCenterColorStyleable())) {
                this.mStrokeGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientCenterColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientEndColorStyleable(), 0)};
            } else {
                this.mStrokeGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientEndColorStyleable(), 0)};
            }
        }
        this.mStrokeGradientOrientation = (int) typedArray.getFloat(iShapeDrawableStyleable.getStrokeGradientOrientationStyleable(), 0.0f);
        this.mStrokeSize = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getStrokeSizeStyleable(), 0);
        this.mStrokeDashSize = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getStrokeDashSizeStyleable(), 0);
        this.mStrokeDashGap = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getStrokeDashGapStyleable(), 0);
        this.mShadowSize = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShadowSizeStyleable(), 0);
        this.mShadowColor = typedArray.getColor(iShapeDrawableStyleable.getShadowColorStyleable(), 268435456);
        this.mShadowOffsetX = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getShadowOffsetXStyleable(), 0);
        this.mShadowOffsetY = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getShadowOffsetYStyleable(), 0);
        this.mRingInnerRadiusSize = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getRingInnerRadiusSizeStyleable(), -1);
        this.mRingInnerRadiusRatio = typedArray.getFloat(iShapeDrawableStyleable.getRingInnerRadiusRatioStyleable(), 3.0f);
        this.mRingThicknessSize = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getRingThicknessSizeStyleable(), -1);
        this.mRingThicknessRatio = typedArray.getFloat(iShapeDrawableStyleable.getRingThicknessRatioStyleable(), 9.0f);
        this.mLineGravity = typedArray.getInt(iShapeDrawableStyleable.getLineGravityStyleable(), 17);
    }

    public Drawable buildBackgroundDrawable() {
        boolean z = true;
        boolean z2 = (this.mSolidPressedColor == null && this.mSolidCheckedColor == null && this.mSolidDisabledColor == null && this.mSolidFocusedColor == null && this.mSolidSelectedColor == null) ? false : true;
        if (this.mStrokePressedColor == null && this.mStrokeCheckedColor == null && this.mStrokeDisabledColor == null && this.mStrokeFocusedColor == null && this.mStrokeSelectedColor == null) {
            z = false;
        }
        if (!isSolidGradientColorsEnable() && !isStrokeGradientColorsEnable() && this.mSolidColor == 0 && !z2 && this.mStrokeColor == 0 && !z) {
            return null;
        }
        Drawable background = this.mView.getBackground();
        ShapeDrawable convertShapeDrawable = background instanceof ExtendStateListDrawable ? convertShapeDrawable(((ExtendStateListDrawable) background).getDefaultDrawable()) : convertShapeDrawable(background);
        refreshShapeDrawable(convertShapeDrawable, null, null);
        if (!z2 && !z) {
            return convertShapeDrawable;
        }
        ExtendStateListDrawable extendStateListDrawable = new ExtendStateListDrawable();
        if (this.mSolidPressedColor != null || this.mStrokePressedColor != null) {
            ShapeDrawable convertShapeDrawable2 = convertShapeDrawable(extendStateListDrawable.getPressedDrawable());
            refreshShapeDrawable(convertShapeDrawable2, this.mSolidPressedColor, this.mStrokePressedColor);
            extendStateListDrawable.setPressedDrawable(convertShapeDrawable2);
        }
        if (this.mSolidCheckedColor != null || this.mStrokeCheckedColor != null) {
            ShapeDrawable convertShapeDrawable3 = convertShapeDrawable(extendStateListDrawable.getCheckDrawable());
            refreshShapeDrawable(convertShapeDrawable3, this.mSolidCheckedColor, this.mStrokeCheckedColor);
            extendStateListDrawable.setCheckDrawable(convertShapeDrawable3);
        }
        if (this.mSolidDisabledColor != null || this.mStrokeDisabledColor != null) {
            ShapeDrawable convertShapeDrawable4 = convertShapeDrawable(extendStateListDrawable.getDisabledDrawable());
            refreshShapeDrawable(convertShapeDrawable4, this.mSolidDisabledColor, this.mStrokeDisabledColor);
            extendStateListDrawable.setDisabledDrawable(convertShapeDrawable4);
        }
        if (this.mSolidFocusedColor != null || this.mStrokeFocusedColor != null) {
            ShapeDrawable convertShapeDrawable5 = convertShapeDrawable(extendStateListDrawable.getFocusedDrawable());
            refreshShapeDrawable(convertShapeDrawable5, this.mSolidFocusedColor, this.mStrokeFocusedColor);
            extendStateListDrawable.setFocusedDrawable(convertShapeDrawable5);
        }
        if (this.mSolidSelectedColor != null || this.mStrokeSelectedColor != null) {
            ShapeDrawable convertShapeDrawable6 = convertShapeDrawable(extendStateListDrawable.getSelectDrawable());
            refreshShapeDrawable(convertShapeDrawable6, this.mSolidSelectedColor, this.mStrokeSelectedColor);
            extendStateListDrawable.setSelectDrawable(convertShapeDrawable6);
        }
        extendStateListDrawable.setDefaultDrawable(convertShapeDrawable);
        return extendStateListDrawable;
    }

    public void clearSolidGradientColors() {
        this.mSolidGradientColors = null;
    }

    public void clearStrokeGradientColors() {
        this.mStrokeGradientColors = null;
    }

    @NonNull
    public ShapeDrawable convertShapeDrawable(Drawable drawable) {
        return drawable instanceof ShapeDrawable ? (ShapeDrawable) drawable : new ShapeDrawable();
    }

    public float getBottomLeftRadius() {
        return this.mBottomLeftRadius;
    }

    public float getBottomRightRadius() {
        return this.mBottomRightRadius;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getLineGravity() {
        return this.mLineGravity;
    }

    public float getRingInnerRadiusRatio() {
        return this.mRingInnerRadiusRatio;
    }

    public int getRingInnerRadiusSize() {
        return this.mRingInnerRadiusSize;
    }

    public float getRingThicknessRatio() {
        return this.mRingThicknessRatio;
    }

    public int getRingThicknessSize() {
        return this.mRingThicknessSize;
    }

    public int getShadowColor() {
        return this.mShadowColor;
    }

    public int getShadowOffsetX() {
        return this.mShadowOffsetX;
    }

    public int getShadowOffsetY() {
        return this.mShadowOffsetY;
    }

    public int getShadowSize() {
        return this.mShadowSize;
    }

    @Nullable
    public Integer getSolidCheckedColor() {
        return this.mSolidCheckedColor;
    }

    public int getSolidColor() {
        return this.mSolidColor;
    }

    @Nullable
    public Integer getSolidDisabledColor() {
        return this.mSolidDisabledColor;
    }

    @Nullable
    public Integer getSolidFocusedColor() {
        return this.mSolidFocusedColor;
    }

    public float getSolidGradientCenterX() {
        return this.mSolidGradientCenterX;
    }

    public float getSolidGradientCenterY() {
        return this.mSolidGradientCenterY;
    }

    @Nullable
    public int[] getSolidGradientColors() {
        return this.mSolidGradientColors;
    }

    public int getSolidGradientOrientation() {
        return this.mSolidGradientOrientation;
    }

    public int getSolidGradientRadius() {
        return this.mSolidGradientRadius;
    }

    public int getSolidGradientType() {
        return this.mSolidGradientType;
    }

    @Nullable
    public Integer getSolidPressedColor() {
        return this.mSolidPressedColor;
    }

    @Nullable
    public Integer getSolidSelectedColor() {
        return this.mSolidSelectedColor;
    }

    @Nullable
    public Integer getStrokeCheckedColor() {
        return this.mStrokeCheckedColor;
    }

    public int getStrokeColor() {
        return this.mStrokeColor;
    }

    public int getStrokeDashGap() {
        return this.mStrokeDashGap;
    }

    public int getStrokeDashSize() {
        return this.mStrokeDashSize;
    }

    @Nullable
    public Integer getStrokeDisabledColor() {
        return this.mStrokeDisabledColor;
    }

    @Nullable
    public Integer getStrokeFocusedColor() {
        return this.mStrokeFocusedColor;
    }

    @Nullable
    public int[] getStrokeGradientColors() {
        return this.mStrokeGradientColors;
    }

    public int getStrokeGradientOrientation() {
        return this.mStrokeGradientOrientation;
    }

    @Nullable
    public Integer getStrokePressedColor() {
        return this.mStrokePressedColor;
    }

    @Nullable
    public Integer getStrokeSelectedColor() {
        return this.mStrokeSelectedColor;
    }

    public int getStrokeSize() {
        return this.mStrokeSize;
    }

    public float getTopLeftRadius() {
        return this.mTopLeftRadius;
    }

    public float getTopRightRadius() {
        return this.mTopRightRadius;
    }

    public int getType() {
        return this.mType;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void intoBackground() {
        Drawable buildBackgroundDrawable = buildBackgroundDrawable();
        if (isStrokeDashLineEnable() || isShadowEnable()) {
            this.mView.setLayerType(1, null);
        }
        this.mView.setBackground(buildBackgroundDrawable);
    }

    public boolean isShadowEnable() {
        return this.mShadowSize > 0;
    }

    public boolean isSolidGradientColorsEnable() {
        int[] iArr = this.mSolidGradientColors;
        return iArr != null && iArr.length > 0;
    }

    public boolean isStrokeDashLineEnable() {
        return this.mStrokeDashGap > 0;
    }

    public boolean isStrokeGradientColorsEnable() {
        int[] iArr = this.mStrokeGradientColors;
        return iArr != null && iArr.length > 0;
    }

    public void refreshShapeDrawable(ShapeDrawable shapeDrawable, @Nullable Integer num, @Nullable Integer num2) {
        shapeDrawable.setType(this.mType).setWidth(this.mWidth).setHeight(this.mHeight).setRadius(this.mTopLeftRadius, this.mTopRightRadius, this.mBottomLeftRadius, this.mBottomRightRadius);
        shapeDrawable.setSolidGradientType(this.mSolidGradientType).setSolidGradientOrientation(this.mSolidGradientOrientation).setSolidGradientRadius(this.mSolidGradientRadius).setSolidGradientCenterX(this.mSolidGradientCenterX).setSolidGradientCenterY(this.mSolidGradientCenterY);
        shapeDrawable.setStrokeGradientOrientation(this.mStrokeGradientOrientation).setStrokeSize(this.mStrokeSize).setStrokeDashSize(this.mStrokeDashSize).setStrokeDashGap(this.mStrokeDashGap);
        shapeDrawable.setShadowSize(this.mShadowSize).setShadowColor(this.mShadowColor).setShadowOffsetX(this.mShadowOffsetX).setShadowOffsetY(this.mShadowOffsetY);
        float f = this.mRingInnerRadiusRatio;
        if (f > 0.0f) {
            shapeDrawable.setRingInnerRadiusRatio(f);
        } else {
            int i = this.mRingInnerRadiusSize;
            if (i > -1) {
                shapeDrawable.setRingInnerRadiusSize(i);
            }
        }
        float f2 = this.mRingThicknessRatio;
        if (f2 > 0.0f) {
            shapeDrawable.setRingThicknessRatio(f2);
        } else {
            int i2 = this.mRingThicknessSize;
            if (i2 > -1) {
                shapeDrawable.setRingThicknessSize(i2);
            }
        }
        shapeDrawable.setLineGravity(this.mLineGravity);
        if (num != null) {
            shapeDrawable.setSolidColor(num.intValue());
        } else if (isSolidGradientColorsEnable()) {
            shapeDrawable.setSolidColor(this.mSolidGradientColors);
        } else {
            shapeDrawable.setSolidColor(this.mSolidColor);
        }
        if (num2 != null) {
            shapeDrawable.setStrokeColor(num2.intValue());
        } else if (isStrokeGradientColorsEnable()) {
            shapeDrawable.setStrokeColor(this.mStrokeGradientColors);
        } else {
            shapeDrawable.setStrokeColor(this.mStrokeColor);
        }
    }

    public ShapeDrawableBuilder setBottomLeftRadius(float f) {
        this.mBottomLeftRadius = f;
        return this;
    }

    public ShapeDrawableBuilder setBottomRightRadius(float f) {
        this.mBottomRightRadius = f;
        return this;
    }

    public ShapeDrawableBuilder setHeight(int i) {
        this.mHeight = i;
        return this;
    }

    public ShapeDrawableBuilder setLineGravity(int i) {
        this.mLineGravity = i;
        return this;
    }

    public ShapeDrawableBuilder setRadius(float f) {
        return setRadius(f, f, f, f);
    }

    public ShapeDrawableBuilder setRingInnerRadiusRatio(float f) {
        this.mRingInnerRadiusRatio = f;
        return this;
    }

    public ShapeDrawableBuilder setRingInnerRadiusSize(int i) {
        this.mRingInnerRadiusSize = i;
        return this;
    }

    public ShapeDrawableBuilder setRingThicknessRatio(float f) {
        this.mRingThicknessRatio = f;
        return this;
    }

    public ShapeDrawableBuilder setRingThicknessSize(int i) {
        this.mRingThicknessSize = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowColor(int i) {
        this.mShadowColor = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowOffsetX(int i) {
        this.mShadowOffsetX = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowOffsetY(int i) {
        this.mShadowOffsetY = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowSize(int i) {
        this.mShadowSize = i;
        return this;
    }

    public ShapeDrawableBuilder setSolidCheckedColor(Integer num) {
        this.mSolidCheckedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidColor(int i) {
        this.mSolidColor = i;
        clearSolidGradientColors();
        return this;
    }

    public ShapeDrawableBuilder setSolidDisabledColor(Integer num) {
        this.mSolidDisabledColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidFocusedColor(Integer num) {
        this.mSolidFocusedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientCenterX(float f) {
        this.mSolidGradientCenterX = f;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientCenterY(float f) {
        this.mSolidGradientCenterY = f;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientColors(int i, int i2) {
        return setSolidGradientColors(new int[]{i, i2});
    }

    public ShapeDrawableBuilder setSolidGradientOrientation(int i) {
        this.mSolidGradientOrientation = i;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientRadius(int i) {
        this.mSolidGradientRadius = i;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientType(int i) {
        this.mSolidGradientType = i;
        return this;
    }

    public ShapeDrawableBuilder setSolidPressedColor(Integer num) {
        this.mSolidPressedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidSelectedColor(Integer num) {
        this.mSolidSelectedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeCheckedColor(Integer num) {
        this.mStrokeCheckedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeColor(int i) {
        this.mStrokeColor = i;
        clearStrokeGradientColors();
        return this;
    }

    public ShapeDrawableBuilder setStrokeDashGap(int i) {
        this.mStrokeDashGap = i;
        return this;
    }

    public ShapeDrawableBuilder setStrokeDashSize(int i) {
        this.mStrokeDashSize = i;
        return this;
    }

    public ShapeDrawableBuilder setStrokeDisabledColor(Integer num) {
        this.mStrokeDisabledColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeFocusedColor(Integer num) {
        this.mStrokeFocusedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int i, int i2) {
        return setStrokeGradientColors(new int[]{i, i2});
    }

    public ShapeDrawableBuilder setStrokeGradientOrientation(int i) {
        this.mStrokeGradientOrientation = i;
        return this;
    }

    public ShapeDrawableBuilder setStrokePressedColor(Integer num) {
        this.mStrokePressedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeSelectedColor(Integer num) {
        this.mStrokeSelectedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeSize(int i) {
        this.mStrokeSize = i;
        return this;
    }

    public ShapeDrawableBuilder setTopLeftRadius(float f) {
        this.mTopLeftRadius = f;
        return this;
    }

    public ShapeDrawableBuilder setTopRightRadius(float f) {
        this.mTopRightRadius = f;
        return this;
    }

    public ShapeDrawableBuilder setType(int i) {
        this.mType = i;
        return this;
    }

    public ShapeDrawableBuilder setWidth(int i) {
        this.mWidth = i;
        return this;
    }

    public ShapeDrawableBuilder setRadius(float f, float f2, float f3, float f4) {
        this.mTopLeftRadius = f;
        this.mTopRightRadius = f2;
        this.mBottomLeftRadius = f3;
        this.mBottomRightRadius = f4;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientColors(int i, int i2, int i3) {
        return setSolidGradientColors(new int[]{i, i2, i3});
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int i, int i2, int i3) {
        return setStrokeGradientColors(new int[]{i, i2, i3});
    }

    public ShapeDrawableBuilder setSolidGradientColors(int[] iArr) {
        this.mSolidGradientColors = iArr;
        return this;
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int[] iArr) {
        this.mStrokeGradientColors = iArr;
        return this;
    }
}
