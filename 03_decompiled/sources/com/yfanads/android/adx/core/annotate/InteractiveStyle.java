package com.yfanads.android.adx.core.annotate;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Keep
@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public @interface InteractiveStyle {
    public static final int CLICK = 4;
    public static final int CLICK_BUTTON = 5;
    public static final int NONE = 0;
    public static final int SHAKE = 1;
    public static final int SLIDE = 3;
    public static final int SLIDE_CLICK = 6;
    public static final int TWIST = 2;
}
