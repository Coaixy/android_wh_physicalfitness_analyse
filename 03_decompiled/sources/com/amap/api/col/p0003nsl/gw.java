package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.navi.AMapNaviIndependentRouteListener;
import com.amap.api.navi.core.network.f;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapNaviPathGroup;
import com.amap.api.navi.model.NaviPath;
import com.autonavi.ae.guide.CalcRouteInfo;
import com.autonavi.ae.guide.ServerErrorInfo;
import com.autonavi.ae.route.Route;
import com.autonavi.ae.route.TravelRoute;
import com.autonavi.amap.navicore.IndependentRouteObserver;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gw implements IndependentRouteObserver {

    /* renamed from: a, reason: collision with root package name */
    private Context f2684a;
    private AMapNaviIndependentRouteListener b;

    public gw(Context context, AMapNaviIndependentRouteListener aMapNaviIndependentRouteListener) {
        this.f2684a = context;
        this.b = aMapNaviIndependentRouteListener;
    }

    @Override // com.autonavi.amap.navicore.IndependentRouteObserver
    public final void onNewDriveRouteSuccess(Route[] routeArr, final long j) {
        if (routeArr == null || routeArr.length == 0) {
            return;
        }
        final NaviPath[] naviPathArr = new NaviPath[routeArr.length];
        for (int i = 0; i < routeArr.length; i++) {
            NaviPath naviPath = new NaviPath();
            naviPathArr[i] = naviPath;
            ha.a(routeArr[i], naviPath, i);
        }
        gy.a().post(new Runnable() { // from class: com.amap.api.col.3nsl.gw.1
            @Override // java.lang.Runnable
            public final void run() {
                if (gw.this.b != null) {
                    gw.this.b.onIndependentCalculateSuccess(new AMapNaviPathGroup(naviPathArr, j));
                }
            }
        });
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_calculation", "1");
            jSONObject.put("amap_navi_type", "0");
            jSONObject.put("amap_navi_calculation_type", "1");
            pj pjVar = new pj(this.f2684a, "navi", "10.0.700", "O006");
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.f2684a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.navicore.IndependentRouteObserver
    public final void onNewRouteError(CalcRouteInfo calcRouteInfo) {
        int i;
        String str;
        int i2;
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
        final AMapCalcRouteResult aMapCalcRouteResult = new AMapCalcRouteResult();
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
        gy.a().post(new Runnable() { // from class: com.amap.api.col.3nsl.gw.3
            @Override // java.lang.Runnable
            public final void run() {
                if (gw.this.b != null) {
                    gw.this.b.onIndependentCalculateFail(aMapCalcRouteResult);
                }
            }
        });
        try {
            if (calcRouteInfo.errorInfo.isRestServerError) {
                i2 = 2;
            } else {
                if (19 != i && 2 != i) {
                    i2 = 3;
                }
                i2 = 1;
            }
            int i3 = calcRouteInfo.mode;
            String str2 = i3 == 2 ? "2" : i3 == 3 ? "1" : i3 == 4 ? "3" : "0";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_calculation", "0");
            jSONObject.put("amap_navi_type", str2);
            jSONObject.put("amap_navi_calculation_fail_type", String.valueOf(i2));
            jSONObject.put("amap_navi_calculation_fail_code", String.valueOf(i));
            jSONObject.put("amap_navi_calculation_type", String.valueOf(calcRouteInfo.type));
            pj pjVar = new pj(this.f2684a, "navi", "10.0.700", "O006");
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.f2684a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.navicore.IndependentRouteObserver
    public final void onNewTravelRouteSuccess(TravelRoute[] travelRouteArr, final long j) {
        if (travelRouteArr == null || travelRouteArr.length == 0) {
            return;
        }
        final NaviPath[] naviPathArr = new NaviPath[travelRouteArr.length];
        int i = 0;
        for (int i2 = 0; i2 < travelRouteArr.length; i2++) {
            NaviPath naviPath = new NaviPath();
            naviPathArr[i2] = naviPath;
            ha.a(travelRouteArr[i2], naviPath);
        }
        gy.a().post(new Runnable() { // from class: com.amap.api.col.3nsl.gw.2
            @Override // java.lang.Runnable
            public final void run() {
                if (gw.this.b != null) {
                    gw.this.b.onIndependentCalculateSuccess(new AMapNaviPathGroup(naviPathArr, j));
                }
            }
        });
        try {
            if (travelRouteArr[0].getRouteType() == 3) {
                i = 1;
            } else if (travelRouteArr[0].getRouteType() == 2) {
                i = 2;
            } else if (travelRouteArr[0].getRouteType() == 4) {
                i = 3;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_calculation", "1");
            jSONObject.put("amap_navi_type", String.valueOf(i));
            jSONObject.put("amap_navi_calculation_type", "1");
            pj pjVar = new pj(this.f2684a, "navi", "10.0.700", "O006");
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.f2684a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
