package com.yfanads.android.libs.thirdpart.lottie;

import android.graphics.ColorFilter;
import android.graphics.PointF;
import com.yfanads.android.libs.thirdpart.lottie.value.ScaleXY;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface LottieProperty {
    public static final ColorFilter COLOR_FILTER;
    public static final Float TIME_REMAP;
    public static final Float TRANSFORM_END_OPACITY;
    public static final Float TRANSFORM_START_OPACITY;
    public static final Integer COLOR = 1;
    public static final Integer STROKE_COLOR = 2;
    public static final Integer TRANSFORM_OPACITY = 3;
    public static final Integer OPACITY = 4;
    public static final PointF TRANSFORM_ANCHOR_POINT = new PointF();
    public static final PointF TRANSFORM_POSITION = new PointF();
    public static final PointF ELLIPSE_SIZE = new PointF();
    public static final PointF POSITION = new PointF();
    public static final ScaleXY TRANSFORM_SCALE = new ScaleXY();
    public static final Float TRANSFORM_ROTATION = Float.valueOf(1.0f);
    public static final Float STROKE_WIDTH = Float.valueOf(2.0f);
    public static final Float TEXT_TRACKING = Float.valueOf(3.0f);
    public static final Float REPEATER_COPIES = Float.valueOf(4.0f);
    public static final Float REPEATER_OFFSET = Float.valueOf(5.0f);
    public static final Float POLYSTAR_POINTS = Float.valueOf(6.0f);
    public static final Float POLYSTAR_ROTATION = Float.valueOf(7.0f);
    public static final Float POLYSTAR_INNER_RADIUS = Float.valueOf(8.0f);
    public static final Float POLYSTAR_OUTER_RADIUS = Float.valueOf(9.0f);
    public static final Float POLYSTAR_INNER_ROUNDEDNESS = Float.valueOf(10.0f);
    public static final Float POLYSTAR_OUTER_ROUNDEDNESS = Float.valueOf(11.0f);

    static {
        Float valueOf = Float.valueOf(12.0f);
        TRANSFORM_START_OPACITY = valueOf;
        TRANSFORM_END_OPACITY = valueOf;
        TIME_REMAP = Float.valueOf(13.0f);
        COLOR_FILTER = new ColorFilter();
    }
}
