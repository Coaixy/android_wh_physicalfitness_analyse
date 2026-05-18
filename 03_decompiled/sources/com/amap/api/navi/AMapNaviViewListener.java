package com.amap.api.navi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface AMapNaviViewListener {
    void onLockMap(boolean z);

    void onMapTypeChanged(int i);

    boolean onNaviBackClick();

    void onNaviCancel();

    void onNaviMapMode(int i);

    void onNaviSetting();

    void onNaviTurnClick();

    void onNaviViewLoaded();

    void onNaviViewShowMode(int i);

    void onNextRoadClick();

    void onScanViewButtonClick();
}
