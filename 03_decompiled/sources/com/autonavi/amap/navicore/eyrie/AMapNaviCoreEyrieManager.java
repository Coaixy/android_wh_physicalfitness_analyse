package com.autonavi.amap.navicore.eyrie;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviCoreEyrieManager {
    public AMapNaviCoreEyrieManager(String str) {
        nativeInit(str);
    }

    private native synchronized void nativeInit(String str);

    public native boolean bindEyrieGlobalObserver(AMapEyrieDestoryObserver aMapEyrieDestoryObserver);

    public native String getResourceIdImageJson();

    public native synchronized void nativeDestroy();

    public native boolean unbindEyrieGlobalObserver();
}
