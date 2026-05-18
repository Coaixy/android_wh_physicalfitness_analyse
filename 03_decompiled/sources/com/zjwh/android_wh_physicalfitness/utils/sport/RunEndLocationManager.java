package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import com.zjwh.sw.map.entity.SWLatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunEndLocationManager extends RunLocationManager {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public RunEndLocationManager(Context context) {
        super(context);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public boolean isAroundEnd(double targetLat, double targetLng) {
        return this.mLocationControl.getDistance(this.mLastLatLng, new SWLatLng(targetLat, targetLng, -1.0d, -1.0d)) <= 25.0d;
    }
}
