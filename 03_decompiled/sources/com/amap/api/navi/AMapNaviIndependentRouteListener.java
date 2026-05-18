package com.amap.api.navi;

import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapNaviPathGroup;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface AMapNaviIndependentRouteListener {
    void onIndependentCalculateFail(AMapCalcRouteResult aMapCalcRouteResult);

    void onIndependentCalculateSuccess(AMapNaviPathGroup aMapNaviPathGroup);
}
