package com.zjwh.sw.map.interfaces;

import android.content.Context;
import com.zjwh.sw.map.entity.SWLatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IRunLocationControl {
    void disableBackgroundLocation();

    void enableBackgroundLocation();

    double getDistance(SWLatLng sWLatLng, SWLatLng sWLatLng2);

    void onDestroy();

    void setIsRun(boolean z);

    void startLocation(Context context);
}
