package com.zjwh.android_wh_physicalfitness.mvi.sport;

import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IRunMap extends IRunInfo {
    void animateMapStatus(double lat, double lon);

    void drawGeoFence();

    void drawLocus(LineBean lastLine, LineBean curLine);

    void setMyLocation(double lat, double lon, float direction);

    void setStartPoint(SWLatLng latLng);
}
