package com.autonavi.amap.navicore;

import com.autonavi.ae.guide.CalcRouteInfo;
import com.autonavi.ae.route.Route;
import com.autonavi.ae.route.TravelRoute;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface IndependentRouteObserver {
    void onNewDriveRouteSuccess(Route[] routeArr, long j);

    void onNewRouteError(CalcRouteInfo calcRouteInfo);

    void onNewTravelRouteSuccess(TravelRoute[] travelRouteArr, long j);
}
