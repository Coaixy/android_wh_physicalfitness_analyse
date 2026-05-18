package com.amap.api.navi;

import com.amap.api.navi.model.AMapNaviDriveComfort;
import com.amap.api.navi.model.AMapNaviDriveEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface AMapNaviDriveListener extends AMapNaviListener {
    void onUpdateDriveComfort(AMapNaviDriveComfort aMapNaviDriveComfort);

    void onUpdateDriveEvent(AMapNaviDriveEvent aMapNaviDriveEvent);

    void onUpdateNaviSpeedLimitSection(int i);
}
