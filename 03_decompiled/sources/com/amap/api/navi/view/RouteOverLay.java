package com.amap.api.navi.view;

import android.content.Context;
import android.graphics.BitmapFactory;
import com.amap.api.col.p0003nsl.hw;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.NavigateArrow;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.amap.api.navi.AMapNavi;
import com.amap.api.navi.R;
import com.amap.api.navi.model.AMapNaviLink;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviPath;
import com.amap.api.navi.model.AMapNaviStep;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.RouteOverlayOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class RouteOverLay extends BaseRouteOverLay {
    public RouteOverLay(AMap aMap, AMapNaviPath aMapNaviPath, Context context) {
        try {
            init(context, aMap, aMapNaviPath);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void clearCustomPolyline() {
        for (Polyline polyline : this.mCustomPolyLines) {
            if (polyline != null) {
                polyline.remove();
            }
        }
        this.mCustomPolyLines.clear();
    }

    private void clearTrafficLine() {
        Iterator<Marker> it = this.ferryMarkers.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        this.ferryMarkers.clear();
        PolylineOptions polylineOptions = this.mTrafficColorfulPolylineOptions;
        if (polylineOptions != null) {
            polylineOptions.setPoints(new ArrayList());
            this.mTrafficColorfulPolylineOptions.setCustomTextureIndex(new ArrayList());
            this.mTrafficColorfulPolylineOptions.visible(false);
        }
        Polyline polyline = this.mTrafficColorfulPolyline;
        if (polyline != null) {
            polyline.setVisible(false);
        }
    }

    private void drawFairWayPositionIcon(AMapNaviStep aMapNaviStep) {
        Marker addMarker = this.mAMap.addMarker(new MarkerOptions().position(hx.a(aMapNaviStep.getCoords().get(0), true)).anchor(0.5f, 0.5f).icon(BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_bubble_car_ferry))));
        addMarker.setVisible(this.showFootFerryMarker);
        this.ferryMarkers.add(addMarker);
    }

    private void drawMarker() {
        handleLimitAndForbiddenInfos();
        drawLights();
        drawPoi();
        drawArrow(this.arrowPoints);
    }

    private hw<LatLng> getPassedPoint(NaviLatLng naviLatLng, int i, int i2, int i3) {
        List<AMapNaviStep> steps = this.mAMapNaviPath.getSteps();
        hw<LatLng> hwVar = new hw<>();
        int i4 = 0;
        while (i4 < i) {
            List<AMapNaviLink> links = steps.get(i4).getLinks();
            for (int i5 = 0; i5 < links.size(); i5++) {
                List<NaviLatLng> coords = links.get(i5).getCoords();
                int i6 = 0;
                while (i6 < coords.size()) {
                    NaviLatLng naviLatLng2 = coords.get(i6);
                    hwVar.add(new LatLng(naviLatLng2.getLatitude(), naviLatLng2.getLongitude()));
                    i6++;
                    i4 = i4;
                }
            }
            i4++;
        }
        List<AMapNaviLink> links2 = steps.get(i).getLinks();
        for (int i7 = 0; i7 < i2 && i7 < links2.size(); i7++) {
            List<NaviLatLng> coords2 = links2.get(i7).getCoords();
            int size = coords2.size();
            for (int i8 = 0; i8 < size; i8++) {
                NaviLatLng naviLatLng3 = coords2.get(i8);
                hwVar.add(new LatLng(naviLatLng3.getLatitude(), naviLatLng3.getLongitude()));
            }
        }
        List<NaviLatLng> coords3 = links2.get(i2).getCoords();
        for (int i9 = 0; i9 < i3 + 1; i9++) {
            NaviLatLng naviLatLng4 = coords3.get(i9);
            hwVar.add(new LatLng(naviLatLng4.getLatitude(), naviLatLng4.getLongitude()));
        }
        hwVar.add(new LatLng(naviLatLng.getLatitude(), naviLatLng.getLongitude()));
        return hwVar;
    }

    private boolean isLocationValid(AMapNaviLocation aMapNaviLocation) {
        int curStepIndex;
        AMapNaviLink aMapNaviLink;
        Context context = this.mContext;
        if (context != null && this.mAMapNaviPath != null && aMapNaviLocation != null) {
            try {
                int naviType = AMapNavi.getInstance(context).getNaviType();
                if ((naviType == 1 || naviType == 2) && aMapNaviLocation.isMatchNaviPath() && (curStepIndex = aMapNaviLocation.getCurStepIndex()) >= 0 && curStepIndex < this.mAMapNaviPath.getStepsCount()) {
                    AMapNaviStep aMapNaviStep = this.mAMapNaviPath.getSteps().get(curStepIndex);
                    int curLinkIndex = aMapNaviLocation.getCurLinkIndex();
                    if (aMapNaviStep == null || curLinkIndex < 0 || curLinkIndex >= aMapNaviStep.getLinks().size() || (aMapNaviLink = aMapNaviStep.getLinks().get(curLinkIndex)) == null) {
                        return false;
                    }
                    if (AMapNavi.getInstance(this.mContext).getEngineType() == 0 || naviType != 1) {
                        return true;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (NaviLatLng naviLatLng : aMapNaviLink.getCoords()) {
                        arrayList.add(new LatLng(naviLatLng.getLatitude(), naviLatLng.getLongitude()));
                    }
                    Object obj = SpatialRelationUtil.calShortestDistancePoint(arrayList, new LatLng(aMapNaviLocation.getCoord().getLatitude(), aMapNaviLocation.getCoord().getLongitude())).second;
                    return hx.a(new NaviLatLng(((LatLng) obj).latitude, ((LatLng) obj).longitude), aMapNaviLocation.getCoord()) <= 0.5f;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private void updateColorfulPolylineOptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.unknownTraffic);
        arrayList.add(this.smoothTraffic);
        arrayList.add(this.slowTraffic);
        arrayList.add(this.jamTraffic);
        arrayList.add(this.veryJamTraffic);
        arrayList.add(this.fairWayRes);
        this.mTrafficColorfulPolylineOptions.setCustomTextureList(arrayList);
        this.mTrafficColorfulPolylineOptions.width(this.mWidth);
        this.mTrafficColorfulPolylineOptions.showPolylineRangeEnabled(true);
        this.mTrafficColorfulPolylineOptions.setEraseTexture(true, this.passRoute);
        this.mTrafficColorfulPolylineOptions.setFootPrintTexture(this.showArrowOnRoute ? this.arrowOnRoute : null);
        this.mTrafficColorfulPolyline.setOptions(this.mTrafficColorfulPolylineOptions);
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void addToMap() {
        try {
            if (this.isAllOverlayVisible) {
                removeFromMap();
                drawMarker();
                drawColorfulPolyline((!this.isTrafficLine || this.mAMapNaviPath.getTrafficStatuses() == null || this.mAMapNaviPath.getTrafficStatuses().isEmpty()) ? false : true);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "RouteOverLay", "addToMap()");
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void destroy() {
        try {
            removeFromMap();
            Polyline polyline = this.mTrafficColorfulPolyline;
            if (polyline != null) {
                polyline.remove();
                this.mTrafficColorfulPolyline = null;
            }
            this.mAMapNaviPath = null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "RouteOverLay", "destroy()");
        }
    }

    public void drawColorfulPolyline(boolean z) {
        List<AMapNaviLink> list;
        int i;
        int i2;
        try {
            hw hwVar = new hw();
            hw hwVar2 = new hw();
            NaviLatLng carToFootPoint = this.mAMapNaviPath.getCarToFootPoint();
            List<AMapNaviStep> steps = this.mAMapNaviPath.getSteps();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            int i5 = -1;
            while (i4 < steps.size()) {
                AMapNaviStep aMapNaviStep = steps.get(i4);
                List<AMapNaviLink> links = aMapNaviStep.getLinks();
                if (links.get(i3).getLinkType() == 1) {
                    if (hwVar.size() > 1) {
                        drawTrafficPolyline(hwVar, i5, z);
                    }
                    drawFairWayPositionIcon(aMapNaviStep);
                    drawFairWayLine(links);
                    hwVar.clear();
                    i5 = -1;
                } else {
                    float a2 = carToFootPoint != null ? hx.a(this.mAMapNaviPath.getStartPoint(), carToFootPoint) : -1.0f;
                    int i6 = 0;
                    while (i6 < links.size()) {
                        AMapNaviLink aMapNaviLink = links.get(i6);
                        int roadClass = aMapNaviLink.getRoadClass();
                        int i7 = i6;
                        String roadName = aMapNaviLink.getRoadName();
                        if (z2) {
                            list = links;
                        } else {
                            list = links;
                            if (("内部道路".equals(roadName) || "无名道路".equals(roadName)) && roadClass == 10) {
                                arrayList.add(aMapNaviLink);
                                i2 = i5;
                                i = i7;
                                i6 = i + 1;
                                i5 = i2;
                                links = list;
                            }
                        }
                        if (!z2 && arrayList.size() > 0) {
                            drawFairWayLine(arrayList);
                            arrayList.clear();
                        }
                        i2 = aMapNaviLink.getTrafficStatus();
                        if (hwVar.size() > 0 && i5 != -1 && (i5 != i2 || z3)) {
                            drawTrafficPolyline(hwVar, i5, z);
                        }
                        for (int i8 = 0; i8 < aMapNaviLink.getCoords().size(); i8++) {
                            LatLng a3 = hx.a(aMapNaviLink.getCoords().get(i8), false);
                            if (!z3 && a2 != -1.0f && Math.abs(a3.latitude - carToFootPoint.getLatitude()) < 5.0E-6d && Math.abs(a3.longitude - carToFootPoint.getLongitude()) < 5.0E-6d) {
                                if (hwVar.size() > 0) {
                                    drawTrafficPolyline(hwVar, i2, z);
                                }
                                z3 = true;
                            }
                            if (z3) {
                                if (hwVar2.isEmpty() || !hwVar2.get(hwVar2.size() - 1).equals(a3)) {
                                    hwVar2.add(a3);
                                }
                            } else if (hwVar.isEmpty() || !hwVar.get(hwVar.size() - 1).equals(a3)) {
                                hwVar.add(a3);
                            }
                        }
                        if (i4 == steps.size() - 1) {
                            i = i7;
                            if (i == list.size() - 1) {
                                if (hwVar.size() > 0) {
                                    drawTrafficPolyline(hwVar, i2, z);
                                }
                                if (hwVar2.size() > 0) {
                                    drawTrafficPolyline(hwVar2, 5, z);
                                }
                            }
                        } else {
                            i = i7;
                        }
                        z2 = true;
                        i6 = i + 1;
                        i5 = i2;
                        links = list;
                    }
                }
                i4++;
                i3 = 0;
            }
            this.mTrafficColorfulPolylineOptions.setPolylineShowRange(0.0f, r0.getPoints().size() - 1);
            this.mTrafficColorfulPolylineOptions.visible(true);
            this.mTrafficColorfulPolyline.setOptions(this.mTrafficColorfulPolylineOptions);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void drawFairWayLine(List<AMapNaviLink> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<AMapNaviLink> it = list.iterator();
        while (it.hasNext()) {
            for (NaviLatLng naviLatLng : it.next().getCoords()) {
                LatLng latLng = new LatLng(naviLatLng.getLatitude(), naviLatLng.getLongitude(), false);
                if (arrayList.isEmpty() || !((LatLng) arrayList.get(arrayList.size() - 1)).equals(latLng)) {
                    arrayList.add(latLng);
                }
            }
        }
        hw hwVar = new hw();
        hwVar.addAll(this.mTrafficColorfulPolylineOptions.getPoints());
        ArrayList arrayList2 = new ArrayList(this.mTrafficColorfulPolylineOptions.getCustomTextureIndex());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (hwVar.add((LatLng) it2.next())) {
                arrayList2.add(5);
            }
        }
        this.mTrafficColorfulPolylineOptions.setPoints(hwVar);
        this.mTrafficColorfulPolylineOptions.setCustomTextureIndex(arrayList2);
    }

    public void drawTrafficPolyline(List<LatLng> list, int i, boolean z) {
        boolean z2 = i >= 0 && i < this.mTrafficColorfulPolylineOptions.getCustomTextureList().size();
        hw hwVar = new hw(this.mTrafficColorfulPolylineOptions.getPoints());
        ArrayList arrayList = new ArrayList(this.mTrafficColorfulPolylineOptions.getCustomTextureIndex());
        Iterator<LatLng> it = list.iterator();
        while (it.hasNext()) {
            if (hwVar.add(it.next())) {
                if (z2 && z) {
                    arrayList.add(Integer.valueOf(i));
                } else {
                    arrayList.add(0);
                }
            }
        }
        this.mTrafficColorfulPolylineOptions.setPoints(hwVar);
        this.mTrafficColorfulPolylineOptions.setCustomTextureIndex(arrayList);
        list.clear();
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public List<String> getPolylineIdList() {
        ArrayList arrayList = new ArrayList();
        Polyline polyline = this.mTrafficColorfulPolyline;
        if (polyline != null) {
            arrayList.add(polyline.getId());
        }
        return arrayList;
    }

    public void handleLimitAndForbiddenInfos() {
        try {
            NaviLimitOverlay naviLimitOverlay = this.naviLimitOverlay;
            if (naviLimitOverlay != null) {
                naviLimitOverlay.removeAllMarker();
                if (this.mAMapNaviPath.getLimitInfos() != null) {
                    this.naviLimitOverlay.drawLimitInfo(this.mAMapNaviPath.getLimitInfos());
                }
                if (this.mAMapNaviPath.getForbiddenInfos() != null) {
                    this.naviLimitOverlay.drawForbiddenInfo(this.mAMapNaviPath.getForbiddenInfos());
                }
                if (this.mAMapNaviPath.getTrafficIncidentInfo() != null) {
                    this.naviLimitOverlay.drawIncidentInfo(this.mAMapNaviPath.getTrafficIncidentInfo());
                }
                this.naviLimitOverlay.setVisible(this.showForbiddenMarker);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void init(Context context, AMap aMap, AMapNaviPath aMapNaviPath) {
        super.init(context, aMap, aMapNaviPath);
        try {
            PolylineOptions lineCapType = new PolylineOptions().transparency(1.0f).lineJoinType(PolylineOptions.LineJoinType.LineJoinRound).lineCapType(PolylineOptions.LineCapType.LineCapRound);
            this.mTrafficColorfulPolylineOptions = lineCapType;
            this.mTrafficColorfulPolyline = this.mAMap.addPolyline(lineCapType);
            updateColorfulPolylineOptions();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "RouteOverLay", "init(AMap amap, AMapNaviPath aMapNaviPath)");
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void onArriveDestination() {
        Polyline polyline;
        super.onArriveDestination();
        if (!this.showPassRoute || (polyline = this.mTrafficColorfulPolyline) == null) {
            return;
        }
        polyline.setPolylineShowRange(0.0f, 0.0f);
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void removeFromMap() {
        try {
            clearMarkers();
            clearCustomPolyline();
            clearTrafficLine();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "RouteOverLay", "removeFromMap()");
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void setArrowOnRoute(boolean z) {
        this.showArrowOnRoute = z;
        PolylineOptions polylineOptions = this.mTrafficColorfulPolylineOptions;
        if (polylineOptions != null) {
            polylineOptions.setFootPrintTexture(z ? this.arrowOnRoute : null);
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void setPassRouteVisible(boolean z) {
        this.showPassRoute = z;
        if (z) {
            updatePolyline(this.mCurrentLocation);
            return;
        }
        Polyline polyline = this.mTrafficColorfulPolyline;
        if (polyline != null) {
            polyline.setPolylineShowRange(0.0f, polyline.getPoints().size() - 1);
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void setRouteOverlayOptions(RouteOverlayOptions routeOverlayOptions) {
        if (routeOverlayOptions == null) {
            return;
        }
        try {
            this.mRouteOverlayOptions = routeOverlayOptions;
            if (routeOverlayOptions.getArrowOnTrafficRoute() != null) {
                this.arrowOnRoute = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getArrowOnTrafficRoute());
            }
            if (routeOverlayOptions.getUnknownTraffic() != null) {
                this.unknownTraffic = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getUnknownTraffic());
            }
            if (routeOverlayOptions.getSmoothTraffic() != null) {
                this.smoothTraffic = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getSmoothTraffic());
            }
            if (routeOverlayOptions.getSlowTraffic() != null) {
                this.slowTraffic = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getSlowTraffic());
            }
            if (routeOverlayOptions.getJamTraffic() != null) {
                this.jamTraffic = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getJamTraffic());
            }
            if (routeOverlayOptions.getVeryJamTraffic() != null) {
                this.veryJamTraffic = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getVeryJamTraffic());
            }
            if (routeOverlayOptions.getPassRoute() != null) {
                this.passRoute = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getPassRoute());
            }
            if (routeOverlayOptions.getFairWayRes() != null) {
                this.fairWayRes = BitmapDescriptorFactory.fromBitmap(routeOverlayOptions.getFairWayRes());
            }
            if (routeOverlayOptions.getLineWidth() > 0.0f) {
                this.mWidth = routeOverlayOptions.getLineWidth();
            }
            this.turnArrowIs3D = routeOverlayOptions.isTurnArrowIs3D();
            this.arrowColor = routeOverlayOptions.getArrowColor();
            this.arrowSideColor = routeOverlayOptions.getArrowSideColor();
            updateColorfulPolylineOptions();
            NavigateArrow navigateArrow = this.mTurnArrow;
            if (navigateArrow != null) {
                navigateArrow.setTopColor(this.arrowColor);
                this.mTurnArrow.setSideColor(this.arrowSideColor);
                this.mTurnArrow.setWidth(this.mWidth * 0.7f);
                this.mTurnArrow.set3DModel(this.turnArrowIs3D);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x000b, code lost:
    
        if (r3 > 1.0f) goto L4;
     */
    @Override // com.amap.api.navi.view.BaseRouteOverLay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTransparency(float r3) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
        L5:
            r3 = r0
            goto Le
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            goto L5
        Le:
            com.amap.api.maps.model.Polyline r0 = r2.mTrafficColorfulPolyline     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L18
            r0.setTransparency(r3)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r3 = move-exception
            goto L20
        L18:
            com.amap.api.maps.model.PolylineOptions r0 = r2.mTrafficColorfulPolylineOptions     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L1f
            r0.transparency(r3)     // Catch: java.lang.Throwable -> L16
        L1f:
            return
        L20:
            r3.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.navi.view.RouteOverLay.setTransparency(float):void");
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void setZindex(int i) {
        try {
            PolylineOptions polylineOptions = this.mTrafficColorfulPolylineOptions;
            if (polylineOptions != null) {
                polylineOptions.zIndex(i);
            }
            Polyline polyline = this.mTrafficColorfulPolyline;
            if (polyline != null) {
                polyline.setZIndex(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void updatePolyline(AMapNaviLocation aMapNaviLocation) {
        try {
            this.mCurrentLocation = aMapNaviLocation;
            if (this.isAllOverlayVisible && isLocationValid(aMapNaviLocation) && this.showPassRoute) {
                int curStepIndex = aMapNaviLocation.getCurStepIndex();
                int curLinkIndex = aMapNaviLocation.getCurLinkIndex();
                int curPointIndex = aMapNaviLocation.getCurPointIndex();
                NaviLatLng coord = aMapNaviLocation.getCoord();
                NaviLatLng coord2 = aMapNaviLocation.getCoord();
                List<AMapNaviStep> steps = this.mAMapNaviPath.getSteps();
                NaviLatLng naviLatLng = null;
                NaviLatLng naviLatLng2 = null;
                loop0: for (int i = curStepIndex; i < steps.size(); i++) {
                    List<AMapNaviLink> links = steps.get(i).getLinks();
                    for (int i2 = 0; i2 < links.size(); i2++) {
                        List<NaviLatLng> coords = links.get(i2).getCoords();
                        for (int i3 = 0; i3 < coords.size(); i3++) {
                            if (naviLatLng != null) {
                                naviLatLng2 = coords.get(i3);
                                if (naviLatLng.getLatitude() != naviLatLng2.getLatitude() || naviLatLng.getLongitude() != naviLatLng2.getLongitude()) {
                                    break loop0;
                                }
                            }
                            if (i == curStepIndex && i2 == curLinkIndex && i3 == curPointIndex) {
                                naviLatLng = coords.get(i3);
                            }
                        }
                    }
                }
                this.mTrafficColorfulPolyline.setPolylineShowRange((getPassedPoint(coord, curStepIndex, curLinkIndex, curPointIndex).size() - 2) + (hx.a(naviLatLng, coord2) / hx.a(naviLatLng, naviLatLng2)), this.mTrafficColorfulPolyline.getPoints().size() - 1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void addToMap(int[] iArr, int[] iArr2) {
        if (iArr != null) {
            try {
                if (iArr.length != 0 && this.isAllOverlayVisible) {
                    removeFromMap();
                    drawMarker();
                    drawCustomPolyline(iArr, iArr2, null);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.navi.view.BaseRouteOverLay
    public void addToMap(BitmapDescriptor[] bitmapDescriptorArr, int[] iArr) {
        if (bitmapDescriptorArr != null) {
            try {
                if (bitmapDescriptorArr.length != 0 && this.isAllOverlayVisible) {
                    removeFromMap();
                    drawMarker();
                    drawCustomPolyline(null, iArr, bitmapDescriptorArr);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
