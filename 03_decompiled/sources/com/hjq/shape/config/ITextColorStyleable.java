package com.hjq.shape.config;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface ITextColorStyleable {
    int getTextCenterColorStyleable();

    default int getTextCheckedColorStyleable() {
        return 0;
    }

    int getTextColorStyleable();

    int getTextDisabledColorStyleable();

    int getTextEndColorStyleable();

    int getTextFocusedColorStyleable();

    int getTextGradientOrientationStyleable();

    int getTextPressedColorStyleable();

    int getTextSelectedColorStyleable();

    int getTextStartColorStyleable();

    int getTextStrokeColorStyleable();

    int getTextStrokeSizeStyleable();
}
