package com.zjwh.android_wh_physicalfitness.view;

import android.graphics.Color;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CircleBuilder {
    public static final int STROKE_COLOR = Color.argb(100, 255, 145, 0);
    public static final int FILL_COLOR = Color.argb(10, 0, 0, 180);

    public static Circle addCircle(LatLng latlng, double radius, AMap aMap) {
        CircleOptions circleOptions = new CircleOptions();
        circleOptions.strokeWidth(1.0f);
        circleOptions.fillColor(FILL_COLOR);
        circleOptions.strokeColor(STROKE_COLOR);
        circleOptions.center(latlng);
        circleOptions.radius(radius);
        return aMap.addCircle(circleOptions);
    }

    public static int getFillColor(int alpha) {
        return Color.argb(alpha, 211, 13, 1);
    }

    public static int getStrokeColor(int alpha) {
        return Color.argb(alpha, 131, 51, 1);
    }
}
