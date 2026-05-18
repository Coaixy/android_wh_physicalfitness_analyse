package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.navi.core.network.b;
import com.amap.api.navi.core.network.f;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapNaviCameraInfo;
import com.amap.api.navi.model.AMapNaviForbiddenInfo;
import com.amap.api.navi.model.AMapNaviGuide;
import com.amap.api.navi.model.AMapNaviLimitInfo;
import com.amap.api.navi.model.AMapNaviLink;
import com.amap.api.navi.model.AMapNaviPathGroup;
import com.amap.api.navi.model.AMapNaviRouteNotifyData;
import com.amap.api.navi.model.AMapNaviStep;
import com.amap.api.navi.model.AMapTrafficStatus;
import com.amap.api.navi.model.IndependInfo;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.NaviPath;
import com.autonavi.ae.guide.CalcRouteInfo;
import com.autonavi.ae.guide.NaviRouteDifferentInfo;
import com.autonavi.ae.guide.RouteNotifyData;
import com.autonavi.ae.guide.ServerErrorInfo;
import com.autonavi.ae.route.ForbiddenLineInfo;
import com.autonavi.ae.route.ForbiddenWideHighWeightInfo;
import com.autonavi.ae.route.LabelInfo;
import com.autonavi.ae.route.LineIconPoint;
import com.autonavi.ae.route.POIInfo;
import com.autonavi.ae.route.Route;
import com.autonavi.ae.route.RouteCamera;
import com.autonavi.ae.route.RouteGuideGroup;
import com.autonavi.ae.route.RouteLink;
import com.autonavi.ae.route.RouteSegment;
import com.autonavi.ae.route.TravelRoute;
import com.autonavi.ae.route.TravelRouteLink;
import com.autonavi.ae.route.TravelRouteSegment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ha {

    /* renamed from: a, reason: collision with root package name */
    private Context f2700a;
    private gs c;
    private int[] d;
    private NaviPath[] e;
    private NaviPath f;
    private Map<Integer, NaviPath> g = new HashMap();
    private gy b = gy.a();

    public ha(Context context, gs gsVar) {
        this.f2700a = context;
        this.c = gsVar;
    }

    private synchronized void b(int i) {
        try {
            int u = this.c.u();
            if (u <= 0) {
                return;
            }
            this.g.clear();
            this.d = new int[u];
            for (int i2 = 0; i2 < u; i2++) {
                NaviPath naviPath = new NaviPath();
                a(this.c.k(i2), naviPath);
                int i3 = i2 + 12;
                this.d[i2] = i3;
                this.g.put(Integer.valueOf(i3), naviPath);
            }
            d(i);
        } catch (Throwable th) {
            nv.c(th, "SinkRouteObserver", "initNaviPath");
            th.printStackTrace();
        }
    }

    private static int c(int i) {
        switch (i) {
            case 1:
            default:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 15;
            case 16:
                return 16;
            case 17:
                return 17;
        }
    }

    private static List<AMapNaviForbiddenInfo> d(Route route) {
        ArrayList arrayList = null;
        try {
            ForbiddenLineInfo[] forbiddenLineInfo = route.getForbiddenLineInfo();
            if (forbiddenLineInfo == null || forbiddenLineInfo.length <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (ForbiddenLineInfo forbiddenLineInfo2 : forbiddenLineInfo) {
                    arrayList2.add(new AMapNaviForbiddenInfo(forbiddenLineInfo2));
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                th.printStackTrace();
                nv.c(th, "rObserver", "getForbiddenInfo");
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static List<IndependInfo> e(Route route) {
        ArrayList arrayList = new ArrayList();
        NaviRouteDifferentInfo[] routeDiffInfo = route.getRouteDiffInfo();
        if (routeDiffInfo == null || routeDiffInfo.length == 0) {
            return null;
        }
        for (NaviRouteDifferentInfo naviRouteDifferentInfo : routeDiffInfo) {
            IndependInfo a2 = a(arrayList, naviRouteDifferentInfo.otherPathId);
            if (a2 != null) {
                a2.getStartLinkIndex().add(Integer.valueOf((int) naviRouteDifferentInfo.startLinkIndex));
                a2.getStartStepIndex().add(Integer.valueOf((int) naviRouteDifferentInfo.startSegmentIndex));
                a2.getEndLinkIndex().add(Integer.valueOf((int) naviRouteDifferentInfo.endLinkIndex));
                a2.getEndStepIndex().add(Integer.valueOf((int) naviRouteDifferentInfo.endSegmentIndex));
            } else {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                arrayList2.add(Integer.valueOf((int) naviRouteDifferentInfo.startLinkIndex));
                arrayList3.add(Integer.valueOf((int) naviRouteDifferentInfo.startSegmentIndex));
                arrayList4.add(Integer.valueOf((int) naviRouteDifferentInfo.endLinkIndex));
                arrayList5.add(Integer.valueOf((int) naviRouteDifferentInfo.endSegmentIndex));
                IndependInfo independInfo = new IndependInfo();
                independInfo.setPathid(naviRouteDifferentInfo.otherPathId);
                independInfo.setStartLinkIndex(arrayList2);
                independInfo.setStartStepIndex(arrayList3);
                independInfo.setEndLinkIndex(arrayList4);
                independInfo.setEndStepIndex(arrayList5);
                arrayList.add(independInfo);
            }
        }
        return arrayList;
    }

    public final void a(int i, int i2, int i3) {
        try {
            gs gsVar = this.c;
            if (gsVar != null) {
                gsVar.b(System.currentTimeMillis());
            }
            if (1 == i) {
                a(i3);
            } else {
                b(i3);
            }
            AMapCalcRouteResult aMapCalcRouteResult = new AMapCalcRouteResult();
            aMapCalcRouteResult.setCalcRouteType(hx.d(i2));
            aMapCalcRouteResult.setRouteid(this.d);
            gy gyVar = this.b;
            if (gyVar != null) {
                gyVar.obtainMessage(28, this.d).sendToTarget();
                this.b.obtainMessage(40, aMapCalcRouteResult).sendToTarget();
            }
            String str = "0";
            if (i == 3) {
                str = "1";
            } else if (i == 2) {
                str = "2";
            } else if (i == 4) {
                str = "3";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_calculation", "1");
            jSONObject.put("amap_navi_type", str);
            jSONObject.put("amap_navi_calculation_type", String.valueOf(i2));
            pj pjVar = new pj(this.f2700a, "navi", "10.0.700", "O006");
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.f2700a);
        } catch (Throwable th) {
            nv.c(th, "rObserver", "onNewRoute");
            th.printStackTrace();
        }
    }

    public final void f() {
        this.e = null;
    }

    public final synchronized void g() {
        try {
            b.a();
            this.g.clear();
            this.f = null;
        } catch (Throwable th) {
            nv.c(th, "SinkRouteObserver", "destroy");
        }
    }

    private static List<AMapNaviLimitInfo> c(Route route) {
        ArrayList arrayList = null;
        try {
            ForbiddenWideHighWeightInfo[] forbiddenWideHighWeightInfo = route.getForbiddenWideHighWeightInfo();
            if (forbiddenWideHighWeightInfo == null || forbiddenWideHighWeightInfo.length <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (ForbiddenWideHighWeightInfo forbiddenWideHighWeightInfo2 : forbiddenWideHighWeightInfo) {
                    arrayList2.add(new AMapNaviLimitInfo(forbiddenWideHighWeightInfo2));
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                th.printStackTrace();
                nv.c(th, "rObserver", "getRouteLimitInfo");
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final NaviPath d() {
        return this.f;
    }

    private void d(int i) {
        if (this.g.size() <= i || i < 0) {
            return;
        }
        this.f = this.g.get(Integer.valueOf(i + 12));
    }

    public final Map<Integer, NaviPath> c() {
        return this.g;
    }

    private static List<AMapNaviCameraInfo> b(Route route) {
        ArrayList arrayList = new ArrayList();
        try {
            RouteCamera[] cameras = route.getCameras();
            if (cameras != null) {
                for (RouteCamera routeCamera : cameras) {
                    arrayList.add(new AMapNaviCameraInfo(routeCamera));
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "rObserver", "getCameraInfos");
        }
        return arrayList;
    }

    public final void b(int i, boolean z) {
        try {
            a(i);
            if (z) {
                pj pjVar = new pj(this.f2700a, "navi", "10.0.700", "O006");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("amap_navi_calculation", "1");
                jSONObject.put("amap_navi_type", "0");
                jSONObject.put("amap_navi_calculation_type", "14");
                pjVar.a(jSONObject.toString());
                pk.a(pjVar, this.f2700a);
            }
        } catch (Throwable th) {
            nv.c(th, "SinkRouteObserver", "updateBackupPathData");
            th.printStackTrace();
        }
    }

    public final void a(CalcRouteInfo calcRouteInfo) {
        int i;
        String str;
        int i2;
        String str2;
        try {
            ServerErrorInfo serverErrorInfo = calcRouteInfo.errorInfo;
            if (serverErrorInfo.isRestServerError) {
                i = f.a(Integer.parseInt(serverErrorInfo.infoCode));
            } else {
                i = calcRouteInfo.state;
                if (i == 13) {
                    i = 19;
                } else if (i == 19) {
                    i = 20;
                }
            }
            AMapCalcRouteResult aMapCalcRouteResult = new AMapCalcRouteResult();
            aMapCalcRouteResult.setCalcRouteType(hx.d(calcRouteInfo.type));
            aMapCalcRouteResult.setErrorCode(i);
            aMapCalcRouteResult.setErrorDescription(calcRouteInfo.stateText);
            StringBuilder sb = new StringBuilder("原始算路类型为：");
            sb.append(calcRouteInfo.type);
            sb.append(" 原始引擎错误码为：");
            sb.append(calcRouteInfo.errorCode);
            sb.append(" 开平错误码为：");
            sb.append(calcRouteInfo.state);
            if (calcRouteInfo.errorInfo.isRestServerError) {
                str = " rest服务错误码: " + calcRouteInfo.errorInfo.infoCode;
            } else {
                str = "";
            }
            sb.append(str);
            aMapCalcRouteResult.setErrorDetail(sb.toString());
            f.a(calcRouteInfo.errorInfo, i);
            gy gyVar = this.b;
            if (gyVar != null) {
                gyVar.obtainMessage(41, aMapCalcRouteResult).sendToTarget();
                this.b.obtainMessage(29, Integer.valueOf(i)).sendToTarget();
            }
            if (calcRouteInfo.errorInfo.isRestServerError) {
                i2 = 2;
            } else {
                if (19 != i && 2 != i) {
                    i2 = 3;
                }
                i2 = 1;
            }
            int i3 = calcRouteInfo.mode;
            if (i3 == 2) {
                str2 = "2";
            } else if (i3 == 3) {
                str2 = "1";
            } else {
                str2 = i3 == 4 ? "3" : "0";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_calculation", "0");
            jSONObject.put("amap_navi_calculation_fail_type", String.valueOf(i2));
            jSONObject.put("amap_navi_calculation_fail_code", String.valueOf(i));
            jSONObject.put("amap_navi_type", str2);
            jSONObject.put("amap_navi_calculation_type", String.valueOf(calcRouteInfo.type));
            pj pjVar = new pj(this.f2700a, "navi", "10.0.700", "O006");
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.f2700a);
        } catch (Throwable th) {
            nv.c(th, "rObserver", "onNewRouteError");
        }
    }

    public final List<AMapNaviGuide> e() {
        try {
            NaviPath naviPath = this.f;
            if (naviPath != null) {
                return naviPath.getGuideList();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "SinkRoute", "getNaviGuideList");
            return null;
        }
    }

    public final void b() {
        gy gyVar;
        try {
            if (this.c.d() == 2 || (gyVar = this.b) == null) {
                return;
            }
            gyVar.obtainMessage(47, this.e).sendToTarget();
        } catch (Throwable th) {
            nv.c(th, "rObserver", "updateBackupPath");
        }
    }

    public final void a(RouteNotifyData routeNotifyData) {
        try {
            AMapNaviRouteNotifyData aMapNaviRouteNotifyData = new AMapNaviRouteNotifyData();
            aMapNaviRouteNotifyData.setNotifyType(routeNotifyData.notifyType);
            aMapNaviRouteNotifyData.setDistance(routeNotifyData.distance);
            aMapNaviRouteNotifyData.setLatitude(routeNotifyData.latitude);
            aMapNaviRouteNotifyData.setLongitude(routeNotifyData.longitude);
            aMapNaviRouteNotifyData.setSubTitle(routeNotifyData.subTitle);
            aMapNaviRouteNotifyData.setSuccess(routeNotifyData.success);
            aMapNaviRouteNotifyData.setRoadName(routeNotifyData.roadName);
            aMapNaviRouteNotifyData.setReason(routeNotifyData.reason);
            gy gyVar = this.b;
            if (gyVar != null) {
                gyVar.obtainMessage(44, aMapNaviRouteNotifyData).sendToTarget();
            }
        } catch (Throwable th) {
            nv.c(th, "rObserver", "callBackRouteNotify");
        }
    }

    private synchronized void a(int i) {
        try {
            int u = this.c.u();
            if (u <= 0) {
                return;
            }
            this.g.clear();
            this.d = new int[u];
            for (int i2 = 0; i2 < u; i2++) {
                NaviPath naviPath = new NaviPath();
                Route j = this.c.j(i2);
                a(j, naviPath, i2);
                naviPath.setLabelId(j.getSctxLabelId());
                int i3 = i2 + 12;
                this.d[i2] = i3;
                this.g.put(Integer.valueOf(i3), naviPath);
            }
            d(i);
        } catch (Throwable th) {
            nv.c(th, "SinkRouteObserver", "initNaviPath");
            th.printStackTrace();
        }
    }

    public static void a(Route route, NaviPath naviPath, int i) {
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        Route route2 = route;
        NaviPath naviPath2 = naviPath;
        if (route2 == null) {
            return;
        }
        try {
            naviPath2.setCarToFootPoint(a(route));
            naviPath2.setStartPoint(route.getStartPoi());
            naviPath2.setEndPoint(route.getEndPoi());
            if (route.getWayPoi() != null) {
                naviPath2.setWayPoint(Arrays.asList(route.getWayPoi()));
            }
            naviPath2.setIndependentInfo(e(route));
            naviPath2.setPathId(route.getPathId());
            naviPath2.setAllLength(route.getRouteLength());
            naviPath2.setAllTime(route.getRouteTime());
            naviPath2.setStepsCount(route.getSegmentCount());
            naviPath2.setTollCost(route.getTollCost());
            naviPath2.setStrategy(gt.b());
            naviPath2.setLabels(a(route2, i));
            naviPath2.setRestrictionInfo(route.getRestrictionInfo());
            naviPath2.setTrafficIncident(route.getRouteIncident());
            naviPath2.setCameras(b(route));
            naviPath2.setCityAdcodeList(route.getCityAdCodeList());
            naviPath2.setLimitInfos(c(route));
            naviPath2.setForbiddenInfos(d(route));
            naviPath2.setMainRoadInfo(route.getMainRoadName());
            naviPath2.setRouteType(1);
            RouteGuideGroup[] guideGroups = route.getGuideGroups();
            if (guideGroups != null) {
                ArrayList arrayList3 = new ArrayList();
                for (RouteGuideGroup routeGuideGroup : guideGroups) {
                    arrayList3.add(new AMapNaviGuide(routeGuideGroup));
                }
                naviPath2.setGuideList(arrayList3);
            }
            naviPath2.setGuideGroups(guideGroups);
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            int segmentCount = route.getSegmentCount();
            double d = Double.MAX_VALUE;
            double d2 = Double.MIN_VALUE;
            double d3 = Double.MIN_VALUE;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = -1;
            int i8 = 0;
            int i9 = -1;
            int i10 = -1;
            int i11 = 0;
            double d4 = Double.MAX_VALUE;
            while (i6 < segmentCount) {
                RouteSegment segment = route2.getSegment(i6);
                AMapNaviStep aMapNaviStep = new AMapNaviStep();
                aMapNaviStep.setTollCost(segment.getSegTollCost());
                aMapNaviStep.setChargeLength(segment.getSegChargeLength());
                aMapNaviStep.setTime(segment.getSegTime());
                aMapNaviStep.setTrafficLightCount(segment.getTrafficLightNum());
                int i12 = segmentCount;
                aMapNaviStep.setIsArriveWayPoint(segment.getAssistAction() == 35);
                aMapNaviStep.setIconType(segment.getManeuverIconID());
                double[] segCoor = segment.getSegCoor();
                ArrayList arrayList8 = new ArrayList();
                double d5 = d;
                aMapNaviStep.setStartIndex(i7 + 1);
                if (segCoor != null) {
                    int i13 = 0;
                    while (i13 < segCoor.length - 1) {
                        arrayList8.add(new NaviLatLng(segCoor[i13 + 1], segCoor[i13]));
                        i7++;
                        i13 += 2;
                        arrayList4 = arrayList4;
                        d4 = d4;
                        i5 = i5;
                    }
                }
                int i14 = i5;
                ArrayList arrayList9 = arrayList4;
                int i15 = i7;
                aMapNaviStep.setEndIndex(i15);
                aMapNaviStep.setCoords(arrayList8);
                arrayList6.addAll(arrayList8);
                aMapNaviStep.setLength(segment.getSegLength());
                ArrayList arrayList10 = new ArrayList();
                int i16 = i4;
                int i17 = i9;
                int i18 = i10;
                double d6 = d4;
                int i19 = i14;
                int i20 = 0;
                while (i20 < segment.getLinkCount()) {
                    RouteLink link = segment.getLink(i20);
                    if (link.getTrafficStatus() != i17 && i17 != -1) {
                        AMapTrafficStatus aMapTrafficStatus = new AMapTrafficStatus();
                        aMapTrafficStatus.setLength(i16);
                        aMapTrafficStatus.setLinkIndex(i19);
                        aMapTrafficStatus.setStatus(i17);
                        aMapTrafficStatus.setTrafficFineStatus(i18);
                        arrayList7.add(aMapTrafficStatus);
                        i19 = i8;
                        i16 = 0;
                    }
                    i8++;
                    int length = i16 + link.getLength();
                    int trafficStatus = link.getTrafficStatus();
                    if (hs.d()) {
                        i18 = link.getFineStatus();
                    }
                    hh hhVar = new hh();
                    hhVar.setTrafficStatus(link.getTrafficStatus());
                    hhVar.setTrafficFineStatus(i18);
                    hhVar.setTime(link.getTime());
                    hhVar.setLinkType(link.getLinkType());
                    hhVar.setRoadClass(link.getLinkRoadClass());
                    hhVar.setRoadName(link.getLinkRoadName());
                    hhVar.setOwnership(link.getLinkOwnership());
                    hhVar.setRoadType(c(link.getLinkFormWay()));
                    hhVar.setTrafficLights(link.haveTrafficLights());
                    hhVar.setLength(link.getLength());
                    int i21 = i19;
                    hhVar.a(link.getLinkId());
                    double[] linkCoor = link.getLinkCoor();
                    if (!link.haveTrafficLights() || linkCoor.length <= 1) {
                        i2 = i21;
                        arrayList = arrayList6;
                        arrayList2 = arrayList7;
                        i3 = i18;
                    } else {
                        i3 = i18;
                        i2 = i21;
                        arrayList = arrayList6;
                        arrayList2 = arrayList7;
                        arrayList5.add(new NaviLatLng(linkCoor[linkCoor.length - 1], linkCoor[linkCoor.length - 2]));
                    }
                    ArrayList arrayList11 = new ArrayList();
                    int i22 = 0;
                    while (i22 < linkCoor.length - 1) {
                        double d7 = linkCoor[i22 + 1];
                        int i23 = i15;
                        double d8 = linkCoor[i22];
                        double[] dArr = linkCoor;
                        arrayList11.add(new NaviLatLng(d7, d8));
                        if (d2 < d7) {
                            d2 = d7;
                        }
                        if (d3 < d8) {
                            d3 = d8;
                        }
                        if (d5 > d7) {
                            d5 = d7;
                        }
                        if (d6 > d8) {
                            d6 = d8;
                        }
                        i22 += 2;
                        i15 = i23;
                        linkCoor = dArr;
                    }
                    hhVar.setCoords(arrayList11);
                    arrayList10.add(hhVar);
                    i20++;
                    i15 = i15;
                    i18 = i3;
                    i16 = length;
                    i17 = trafficStatus;
                    i19 = i2;
                    arrayList6 = arrayList;
                    arrayList7 = arrayList2;
                }
                ArrayList arrayList12 = arrayList6;
                ArrayList arrayList13 = arrayList7;
                int i24 = i15;
                aMapNaviStep.setLinks(arrayList10);
                arrayList9.add(aMapNaviStep);
                try {
                    if (segment.getAssistAction() == 35) {
                        int i25 = i11;
                        i11 = i25 + 1;
                        naviPath2 = naviPath;
                        try {
                            naviPath2.setWayPointIndex(i25, i24);
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            i6++;
                            i4 = i16;
                            i7 = i24;
                            i5 = i19;
                            segmentCount = i12;
                            d4 = d6;
                            arrayList6 = arrayList12;
                            arrayList7 = arrayList13;
                            arrayList4 = arrayList9;
                            i9 = i17;
                            i10 = i18;
                            d = d5;
                            route2 = route;
                        }
                    } else {
                        naviPath2 = naviPath;
                    }
                } catch (Exception e2) {
                    e = e2;
                    naviPath2 = naviPath;
                }
                i6++;
                i4 = i16;
                i7 = i24;
                i5 = i19;
                segmentCount = i12;
                d4 = d6;
                arrayList6 = arrayList12;
                arrayList7 = arrayList13;
                arrayList4 = arrayList9;
                i9 = i17;
                i10 = i18;
                d = d5;
                route2 = route;
            }
            ArrayList arrayList14 = arrayList7;
            double d9 = d;
            double d10 = d4;
            AMapTrafficStatus aMapTrafficStatus2 = new AMapTrafficStatus();
            aMapTrafficStatus2.setLength(i4);
            aMapTrafficStatus2.setLinkIndex(i5);
            aMapTrafficStatus2.setStatus(i9);
            aMapTrafficStatus2.setTrafficFineStatus(i10);
            arrayList14.add(aMapTrafficStatus2);
            naviPath2.setTrafficStatus(arrayList14);
            double d11 = d2;
            double d12 = d3;
            naviPath2.setMaxCoordForPath(new NaviLatLng(d11, d12));
            naviPath2.setMinCoordForPath(new NaviLatLng(d9, d10));
            naviPath2.setCenter(hx.a(d9, d10, d11, d12));
            naviPath2.setLightList(arrayList5);
            naviPath2.setListStep(arrayList4);
            naviPath2.setList(arrayList6);
            double[] routeBound = route.getRouteBound();
            if (routeBound.length >= 4) {
                naviPath2.setBounds(LatLngBounds.builder().include(new LatLng(routeBound[1], routeBound[0])).include(new LatLng(routeBound[3], routeBound[2])).build());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "rObserver", "initNaviPath1");
        }
    }

    public static void a(TravelRoute travelRoute, NaviPath naviPath) {
        double d;
        double[] dArr;
        AMapNaviLink aMapNaviLink;
        TravelRoute travelRoute2 = travelRoute;
        if (travelRoute2 == null) {
            return;
        }
        try {
            POIInfo startInfo = travelRoute.getStartInfo();
            naviPath.setStartPoint(new NaviLatLng(startInfo.latitude, startInfo.longitude));
            POIInfo endInfo = travelRoute.getEndInfo();
            naviPath.setEndPoint(new NaviLatLng(endInfo.latitude, endInfo.longitude));
            NaviLatLng[] wayPoi = travelRoute.getWayPoi();
            if (wayPoi != null) {
                naviPath.setWayPoint(Arrays.asList(wayPoi));
            }
            naviPath.setPathId(travelRoute.getPathID());
            naviPath.setAllLength(travelRoute.getLength());
            naviPath.setAllTime(travelRoute.getTravelTime());
            naviPath.setStepsCount(travelRoute.getSegmentCount());
            naviPath.setLabels(travelRoute.getPathText());
            naviPath.setRouteType(travelRoute.getRouteType());
            naviPath.setTrafficIncident(travelRoute.getRouteIncident());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int segmentCount = travelRoute.getSegmentCount();
            double d2 = Double.MAX_VALUE;
            double d3 = Double.MIN_VALUE;
            double d4 = Double.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            double d5 = Double.MAX_VALUE;
            while (i2 < segmentCount) {
                int i3 = segmentCount;
                TravelRouteSegment segment = travelRoute2.getSegment(i2);
                AMapNaviStep aMapNaviStep = new AMapNaviStep();
                double d6 = d2;
                aMapNaviStep.setTime(segment.getTravelTime());
                aMapNaviStep.setIconType(segment.getManeuverIconID());
                aMapNaviStep.setLength(segment.getLength());
                aMapNaviStep.setStartIndex(i);
                double[] points = segment.getPoints();
                ArrayList arrayList4 = new ArrayList();
                int i4 = i;
                int i5 = 1;
                double d7 = d5;
                if (points != null) {
                    int i6 = 0;
                    while (true) {
                        int i7 = i6;
                        if (i7 >= points.length - i5) {
                            break;
                        }
                        arrayList4.add(new NaviLatLng(points[i7 + 1], points[i7]));
                        i4++;
                        i6 = i7 + 2;
                        d3 = d3;
                        d4 = d4;
                        i5 = 1;
                    }
                }
                double d8 = d3;
                double d9 = d4;
                int i8 = i4;
                aMapNaviStep.setEndIndex(i8 - 1);
                aMapNaviStep.setCoords(arrayList4);
                arrayList3.addAll(arrayList4);
                ArrayList arrayList5 = new ArrayList();
                double d10 = d7;
                int i9 = 0;
                while (i9 < segment.getLinkCount()) {
                    TravelRouteLink link = segment.getLink(i9);
                    AMapNaviLink aMapNaviLink2 = new AMapNaviLink();
                    aMapNaviLink2.setTime(link.getTravelTime());
                    aMapNaviLink2.setRoadClass(link.getRoadClass());
                    aMapNaviLink2.setRoadName(link.getRoadName());
                    aMapNaviLink2.setOwnership(link.getOwnership());
                    aMapNaviLink2.setRoadType(link.getRoadType());
                    aMapNaviLink2.setTrafficLights(link.hasTrafficLight());
                    aMapNaviLink2.setLength(link.getLength());
                    double[] points2 = link.getPoints();
                    if (!link.hasTrafficLight() || points2.length <= 1) {
                        d = d10;
                        dArr = points2;
                        aMapNaviLink = aMapNaviLink2;
                    } else {
                        dArr = points2;
                        aMapNaviLink = aMapNaviLink2;
                        d = d10;
                        arrayList2.add(new NaviLatLng(dArr[points2.length - 1], dArr[dArr.length - 2]));
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int i10 = 0;
                    while (i10 < dArr.length - 1) {
                        double d11 = dArr[i10 + 1];
                        int i11 = i8;
                        double d12 = dArr[i10];
                        TravelRouteSegment travelRouteSegment = segment;
                        arrayList6.add(new NaviLatLng(d11, d12));
                        if (d9 < d11) {
                            d9 = d11;
                        }
                        if (d8 < d12) {
                            d8 = d12;
                        }
                        if (d6 > d11) {
                            d6 = d11;
                        }
                        if (d > d12) {
                            d = d12;
                        }
                        i10 += 2;
                        i8 = i11;
                        segment = travelRouteSegment;
                    }
                    TravelRouteSegment travelRouteSegment2 = segment;
                    AMapNaviLink aMapNaviLink3 = aMapNaviLink;
                    aMapNaviLink3.setCoords(arrayList6);
                    arrayList5.add(aMapNaviLink3);
                    i9++;
                    d10 = d;
                    i8 = i8;
                    segment = travelRouteSegment2;
                }
                aMapNaviStep.setLinks(arrayList5);
                aMapNaviStep.setTrafficLightCount(aMapNaviStep.getTrafficLightNumber());
                arrayList.add(aMapNaviStep);
                i2++;
                travelRoute2 = travelRoute;
                segmentCount = i3;
                d2 = d6;
                d5 = d10;
                d3 = d8;
                d4 = d9;
                i = i8;
            }
            double d13 = d2;
            double d14 = d5;
            double d15 = d3;
            double d16 = d4;
            naviPath.setLightList(arrayList2);
            naviPath.setListStep(arrayList);
            naviPath.setList(arrayList3);
            naviPath.setMaxCoordForPath(new NaviLatLng(d16, d15));
            naviPath.setMinCoordForPath(new NaviLatLng(d13, d14));
            naviPath.setCenter(hx.a(d13, d14, d16, d15));
            naviPath.setBounds(new LatLngBounds(new LatLng(d13, d14), new LatLng(d16, d15)));
            RouteGuideGroup[] guideGroups = travelRoute.getGuideGroups();
            if (guideGroups != null) {
                ArrayList arrayList7 = new ArrayList();
                for (RouteGuideGroup routeGuideGroup : guideGroups) {
                    arrayList7.add(new AMapNaviGuide(routeGuideGroup));
                }
                naviPath.setGuideList(arrayList7);
            }
            naviPath.setGuideGroups(travelRoute.getGuideGroups());
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "rObserver", "initNaviPath1");
        }
    }

    private static String a(Route route, int i) {
        try {
            LabelInfo[] label = route.getLabel();
            if (label != null && label.length > 0) {
                return label[0].content;
            }
            if (i == 0) {
                return "推荐";
            }
            return "常规";
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "rObserver", "getLabels");
            return "";
        }
    }

    private static NaviLatLng a(Route route) {
        LineIconPoint[] lineIconPoints = route.getLineIconPoints();
        if (lineIconPoints == null || lineIconPoints.length <= 0) {
            return null;
        }
        for (LineIconPoint lineIconPoint : lineIconPoints) {
            if (lineIconPoint != null && lineIconPoint.type == 0) {
                return new NaviLatLng(lineIconPoint.lat, lineIconPoint.lon);
            }
        }
        return null;
    }

    private static IndependInfo a(List<IndependInfo> list, long j) {
        for (IndependInfo independInfo : list) {
            if (independInfo != null && independInfo.getPathid() == j) {
                return independInfo;
            }
        }
        return null;
    }

    public final synchronized void a() {
        try {
            int u = this.c.u();
            if (u <= 0) {
                return;
            }
            if (this.g.size() != u) {
                return;
            }
            for (int i = 0; i < u; i++) {
                a(this.c.j(i), this.g.get(Integer.valueOf(i + 12)), i);
            }
        } catch (Throwable th) {
            nv.c(th, "SinkRouteObserver", "refreshPaths");
            th.printStackTrace();
        }
    }

    public final void a(int i, boolean z) {
        try {
            d(i);
            gy gyVar = this.b;
            if (gyVar != null) {
                gyVar.obtainMessage(43, Integer.valueOf(i)).sendToTarget();
                if (z) {
                    this.b.obtainMessage(61).sendToTarget();
                }
            }
        } catch (Throwable th) {
            nv.c(th, "SinkRouteObserver", "onSelectRouteId");
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0046 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {all -> 0x003a, blocks: (B:15:0x0002, B:17:0x0005, B:20:0x0014, B:22:0x0017, B:23:0x0021, B:25:0x0027, B:28:0x0037, B:30:0x003c, B:3:0x0040, B:5:0x0046), top: B:14:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long[] r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L3f
            int r0 = r9.length     // Catch: java.lang.Throwable -> L3a
            if (r0 <= 0) goto L3f
            int r0 = r9.length     // Catch: java.lang.Throwable -> L3a
            com.amap.api.navi.model.NaviPath[] r0 = new com.amap.api.navi.model.NaviPath[r0]     // Catch: java.lang.Throwable -> L3a
            java.util.Map<java.lang.Integer, com.amap.api.navi.model.NaviPath> r1 = r8.g     // Catch: java.lang.Throwable -> L3a
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L3a
            int r2 = r9.length     // Catch: java.lang.Throwable -> L3a
            int r2 = r2 + 1
            if (r1 != r2) goto L40
            r1 = 0
        L14:
            int r2 = r9.length     // Catch: java.lang.Throwable -> L3a
            if (r1 >= r2) goto L40
            java.util.Map<java.lang.Integer, com.amap.api.navi.model.NaviPath> r2 = r8.g     // Catch: java.lang.Throwable -> L3a
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L3a
        L21:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L3a
            com.amap.api.navi.model.NaviPath r3 = (com.amap.api.navi.model.NaviPath) r3     // Catch: java.lang.Throwable -> L3a
            r4 = r9[r1]     // Catch: java.lang.Throwable -> L3a
            long r6 = r3.getPathId()     // Catch: java.lang.Throwable -> L3a
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L21
            r0[r1] = r3     // Catch: java.lang.Throwable -> L3a
            goto L3c
        L3a:
            r9 = move-exception
            goto L50
        L3c:
            int r1 = r1 + 1
            goto L14
        L3f:
            r0 = 0
        L40:
            r8.e = r0     // Catch: java.lang.Throwable -> L3a
            com.amap.api.col.3nsl.gy r9 = r8.b     // Catch: java.lang.Throwable -> L3a
            if (r9 == 0) goto L4f
            r1 = 47
            android.os.Message r9 = r9.obtainMessage(r1, r0)     // Catch: java.lang.Throwable -> L3a
            r9.sendToTarget()     // Catch: java.lang.Throwable -> L3a
        L4f:
            return
        L50:
            java.lang.String r0 = "rObserver"
            java.lang.String r1 = "updateBackupPath"
            com.amap.api.col.p0003nsl.nv.c(r9, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ha.a(long[]):void");
    }

    public final void a(AMapNaviPathGroup aMapNaviPathGroup) {
        NaviPath[] naviPaths = aMapNaviPathGroup.getNaviPaths();
        this.g.clear();
        this.d = new int[aMapNaviPathGroup.getPathCount()];
        for (int i = 0; i < aMapNaviPathGroup.getPathCount(); i++) {
            int i2 = i + 12;
            this.d[i] = i2;
            this.g.put(Integer.valueOf(i2), naviPaths[i]);
        }
        this.f = this.g.get(Integer.valueOf(aMapNaviPathGroup.getMainPathIndex() + 12));
    }
}
