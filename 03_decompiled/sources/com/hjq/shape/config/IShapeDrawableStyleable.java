package com.hjq.shape.config;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface IShapeDrawableStyleable {
    int getLineGravityStyleable();

    int getRadiusInBottomLeftStyleable();

    int getRadiusInBottomRightStyleable();

    int getRadiusInTopLeftStyleable();

    int getRadiusInTopRightStyleable();

    int getRadiusStyleable();

    int getRingInnerRadiusRatioStyleable();

    int getRingInnerRadiusSizeStyleable();

    int getRingThicknessRatioStyleable();

    int getRingThicknessSizeStyleable();

    int getShadowColorStyleable();

    int getShadowOffsetXStyleable();

    int getShadowOffsetYStyleable();

    int getShadowSizeStyleable();

    int getShapeHeightStyleable();

    int getShapeTypeStyleable();

    int getShapeWidthStyleable();

    default int getSolidCheckedColorStyleable() {
        return 0;
    }

    int getSolidColorStyleable();

    int getSolidDisabledColorStyleable();

    int getSolidFocusedColorStyleable();

    int getSolidGradientCenterColorStyleable();

    int getSolidGradientCenterXStyleable();

    int getSolidGradientCenterYStyleable();

    int getSolidGradientEndColorStyleable();

    int getSolidGradientOrientationStyleable();

    int getSolidGradientRadiusStyleable();

    int getSolidGradientStartColorStyleable();

    int getSolidGradientTypeStyleable();

    int getSolidPressedColorStyleable();

    int getSolidSelectedColorStyleable();

    default int getStrokeCheckedColorStyleable() {
        return 0;
    }

    int getStrokeColorStyleable();

    int getStrokeDashGapStyleable();

    int getStrokeDashSizeStyleable();

    int getStrokeDisabledColorStyleable();

    int getStrokeFocusedColorStyleable();

    int getStrokeGradientCenterColorStyleable();

    int getStrokeGradientEndColorStyleable();

    int getStrokeGradientOrientationStyleable();

    int getStrokeGradientStartColorStyleable();

    int getStrokePressedColorStyleable();

    int getStrokeSelectedColorStyleable();

    int getStrokeSizeStyleable();
}
