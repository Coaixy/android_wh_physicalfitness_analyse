package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.amap.api.navi.AMapNaviNetWorkProxy;
import com.amap.api.navi.model.AMapNaviGuide;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviPathGroup;
import com.amap.api.navi.model.NaviPath;
import com.autonavi.ae.guide.CalcRouteInfo;
import com.autonavi.ae.guide.CoreNaviCongestionInfo;
import com.autonavi.ae.guide.CrossImageInfo;
import com.autonavi.ae.guide.CruiseCongestionInfo;
import com.autonavi.ae.guide.CruiseFacilityInfo;
import com.autonavi.ae.guide.CruiseTimeAndDistInfo;
import com.autonavi.ae.guide.DynamicInfo;
import com.autonavi.ae.guide.ExitDirectionInfo;
import com.autonavi.ae.guide.LaneInfo;
import com.autonavi.ae.guide.ManeuverInfo;
import com.autonavi.ae.guide.NaviCameraInfo;
import com.autonavi.ae.guide.NaviFacility;
import com.autonavi.ae.guide.NaviInfo;
import com.autonavi.ae.guide.NaviInfoEvent;
import com.autonavi.ae.guide.NaviNetworkRequest;
import com.autonavi.ae.guide.NaviTravelDistanceInfo;
import com.autonavi.ae.guide.RouteNotifyData;
import com.autonavi.ae.guide.ServerErrorInfo;
import com.autonavi.ae.guide.SoundInfo;
import com.autonavi.ae.pos.LocInfo;
import com.autonavi.ae.pos.LocParallelRoads;
import com.autonavi.ae.pos.PosSignalDriveComfort;
import com.autonavi.ae.pos.PosSignalDriveEvent;
import com.autonavi.amap.navicore.AMapNaviCoreManager;
import com.autonavi.amap.navicore.AMapNaviCoreObserver;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class go implements AMapNaviCoreObserver {

    /* renamed from: a, reason: collision with root package name */
    private Context f2662a;
    private gs b;
    private ha c;
    private gz d;
    private HandlerThread e;
    private a f;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1:
                        gn.a("networkImp", "action:callback");
                    case 2:
                        try {
                            hb hbVar = (hb) message.obj;
                            gs gsVar = go.this.b;
                            int i = hbVar.f2701a;
                            byte[] bArr = hbVar.b;
                            gsVar.a(i, bArr != null ? 100 : 6, bArr, hbVar.c, hbVar.d);
                            break;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    case 3:
                        go.this.a((LocInfo) message.obj);
                        break;
                    case 4:
                        go.this.a((LocParallelRoads) message.obj);
                        break;
                    case 5:
                        go.this.a((CalcRouteInfo) message.obj);
                        break;
                    case 6:
                        go.this.a((RouteNotifyData) message.obj);
                        break;
                    case 7:
                        go.this.a((SoundInfo) message.obj);
                        break;
                    case 8:
                        go.this.a(((Integer) message.obj).intValue());
                        break;
                    case 9:
                        e eVar = (e) message.obj;
                        go.this.a(eVar.f2667a, eVar.b, eVar.c);
                        break;
                    case 10:
                        go.this.a((CrossImageInfo) message.obj);
                        break;
                    case 11:
                        go.this.b(((Integer) message.obj).intValue());
                        break;
                    case 12:
                        go.this.a((LaneInfo) message.obj);
                        break;
                    case 13:
                        go.this.i();
                        break;
                    case 14:
                        d dVar = (d) message.obj;
                        go.this.a(dVar.f2666a, dVar.b);
                        break;
                    case 15:
                        go.this.j();
                        break;
                    case 16:
                        go.this.a((NaviFacility[]) message.obj);
                        break;
                    case 17:
                        go.this.c(((Integer) message.obj).intValue());
                        break;
                    case 18:
                        go.this.d(((Integer) message.obj).intValue());
                        break;
                    case 19:
                        go.this.a((NaviCameraInfo[]) message.obj);
                        break;
                    case 20:
                        c cVar = (c) message.obj;
                        go.this.a(cVar.f2665a, cVar.b, cVar.c);
                        break;
                    case 21:
                        go.this.a((CoreNaviCongestionInfo) message.obj);
                        break;
                    case 22:
                        go.this.f(((Integer) message.obj).intValue());
                        break;
                    case 23:
                        g gVar = (g) message.obj;
                        go.this.a(gVar.f2669a, gVar.b, gVar.c, gVar.d);
                        break;
                    case 24:
                        go.this.a((CruiseFacilityInfo[]) message.obj);
                        break;
                    case 25:
                        go.this.a((CruiseTimeAndDistInfo) message.obj);
                        break;
                    case 26:
                        go.this.a((CruiseCongestionInfo) message.obj);
                        break;
                    case 27:
                        go.this.b((CruiseFacilityInfo[]) message.obj);
                        break;
                    case 28:
                        h hVar = (h) message.obj;
                        go.this.a(hVar.f2670a, hVar.b);
                        break;
                    case 29:
                        go.this.a((long[]) message.obj);
                        break;
                    case 30:
                        i iVar = (i) message.obj;
                        go.this.b(iVar.f2671a, iVar.b);
                        break;
                    case 31:
                        j jVar = (j) message.obj;
                        go.this.a(jVar.f2672a, jVar.b, jVar.c);
                        break;
                    case 32:
                        go.this.g(((Integer) message.obj).intValue());
                        break;
                    case 33:
                        go.this.a((ServerErrorInfo) message.obj);
                        break;
                    case 34:
                        go.this.a((NaviInfoEvent) message.obj);
                        break;
                    case 35:
                        go.this.b((String) message.obj);
                        break;
                    case 36:
                        go.this.e(((Integer) message.obj).intValue());
                        break;
                    case 37:
                        go.this.a((PosSignalDriveEvent) message.obj);
                        break;
                    case 38:
                        go.this.a((PosSignalDriveComfort) message.obj);
                        break;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public class b extends qd {

        /* renamed from: a, reason: collision with root package name */
        NaviNetworkRequest f2664a;

        public b(NaviNetworkRequest naviNetworkRequest) {
            this.f2664a = naviNetworkRequest;
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            try {
                NaviNetworkRequest naviNetworkRequest = this.f2664a;
                if (1 == naviNetworkRequest.serverType) {
                    naviNetworkRequest.data = hr.a("1.0", naviNetworkRequest.data);
                }
                pb b = hr.b(go.this.f2662a, this.f2664a);
                go.this.a(2, new hb(this.f2664a.reqId, b != null ? b.f3083a : null, hr.a(b), null));
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "gObserver", "GuideTask run(" + this.f2664a.serverType + "," + this.f2664a.reqId + ")");
                go.this.a(2, new hb(this.f2664a.reqId, null, null, null));
            }
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        NaviCameraInfo f2665a;
        NaviCameraInfo b;
        int c;

        public c(NaviCameraInfo naviCameraInfo, NaviCameraInfo naviCameraInfo2, int i) {
            this.f2665a = naviCameraInfo;
            this.b = naviCameraInfo2;
            this.c = i;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        ManeuverInfo f2666a;
        boolean b;

        public d(ManeuverInfo maneuverInfo, boolean z) {
            this.f2666a = maneuverInfo;
            this.b = z;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        NaviInfo[] f2667a;
        ExitDirectionInfo b;
        NaviTravelDistanceInfo c;

        public e(NaviInfo[] naviInfoArr, ExitDirectionInfo exitDirectionInfo, NaviTravelDistanceInfo naviTravelDistanceInfo) {
            this.f2667a = naviInfoArr;
            this.b = exitDirectionInfo;
            this.c = naviTravelDistanceInfo;
        }
    }

    public class f extends qd {

        /* renamed from: a, reason: collision with root package name */
        NaviNetworkRequest f2668a;

        public f(NaviNetworkRequest naviNetworkRequest) {
            this.f2668a = naviNetworkRequest;
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            try {
                NaviNetworkRequest naviNetworkRequest = this.f2668a;
                if (1 == naviNetworkRequest.serverType) {
                    naviNetworkRequest.data = hr.a("1.0", naviNetworkRequest.data);
                }
                pb a2 = hr.a(go.this.f2662a, this.f2668a);
                com.amap.api.navi.core.network.g a3 = 3 == this.f2668a.serverType ? com.amap.api.navi.core.network.f.a(a2) : null;
                byte[] bArr = a2 != null ? a2.f3083a : null;
                go.this.a(1, new hb(this.f2668a.reqId, bArr, hr.a(a2), a3 != null ? a3.a() : null));
                go.this.a(this.f2668a.url, bArr);
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "rObserver", "RouteTask run");
                go.this.a(1, new hb(this.f2668a.reqId, null, null, null));
            }
        }
    }

    public static class g {

        /* renamed from: a, reason: collision with root package name */
        long f2669a;
        long b;
        int c;
        String d;

        public g(long j, long j2, int i, String str) {
            this.f2669a = j;
            this.b = j2;
            this.c = i;
            this.d = str;
        }
    }

    public static class h {

        /* renamed from: a, reason: collision with root package name */
        int f2670a;
        boolean b;

        public h(int i, boolean z) {
            this.f2670a = i;
            this.b = z;
        }
    }

    public static class i {

        /* renamed from: a, reason: collision with root package name */
        int f2671a;
        boolean b;

        public i(int i, boolean z) {
            this.f2671a = i;
            this.b = z;
        }
    }

    public static class j {

        /* renamed from: a, reason: collision with root package name */
        int f2672a;
        int b;
        int c;

        public j(int i, int i2, int i3) {
            this.f2672a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public go(Context context, gs gsVar) {
        this.f2662a = context;
        this.b = gsVar;
        this.c = new ha(context, gsVar);
        this.d = new gz(gsVar);
        HandlerThread handlerThread = new HandlerThread("AMapNaviCoreObserverImpl Thread");
        this.e = handlerThread;
        handlerThread.start();
        this.f = new a(this.e.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.b();
        }
    }

    public final List<AMapNaviGuide> h() {
        return this.c.e();
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final boolean isPlaying() {
        return hq.f ? hq.h : hq.i;
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onDriveInterceptRecalculateResponse(String str) {
        a(35, str);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onHasUpdateTMCLightBar() {
        a(15, (Object) null);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onHideCrossImage(int i2) {
        a(11, Integer.valueOf(i2));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onHideNaviLaneInfo() {
        a(13, (Object) null);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onLocInfoUpdate(LocInfo locInfo) {
        a(3, locInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onNaviStop(int i2, int i3) {
        a(17, Integer.valueOf(i3));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onNewRouteError(CalcRouteInfo calcRouteInfo) {
        a(5, calcRouteInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onNewRouteNotifyData(RouteNotifyData routeNotifyData) {
        a(6, routeNotifyData);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onNotRouteRestServerError(ServerErrorInfo serverErrorInfo) {
        a(33, serverErrorInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onParallelRoadUpdate(LocParallelRoads locParallelRoads) {
        a(4, locParallelRoads);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onPlayRing(int i2) {
        a(8, Integer.valueOf(i2));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onPlayTTS(SoundInfo soundInfo) {
        a(7, soundInfo);
        if (hs.e() || gs.x()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 1);
                jSONObject.put("owner", 200);
                jSONObject.put("is_playing", 0);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            AMapNaviCoreManager.recordTbtOptMsg(System.currentTimeMillis(), 5, 4, jSONObject.toString());
        }
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onRequestDynamicInfo(DynamicInfo dynamicInfo) {
        JSONObject optJSONObject;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dynamic_scene", dynamicInfo.dynamic_scene);
            jSONObject.put("s_poiid", dynamicInfo.s_poiid);
            jSONObject.put("s_typecode", dynamicInfo.s_typecode);
            jSONObject.put("s_adcode", dynamicInfo.s_adcode);
            jSONObject.put("s_longitude", dynamicInfo.s_longitude);
            jSONObject.put("s_latitude", dynamicInfo.s_latitude);
            jSONObject.put("e_poiid", dynamicInfo.e_poiid);
            jSONObject.put("e_typecode", dynamicInfo.e_typecode);
            jSONObject.put("e_adcode", dynamicInfo.e_adcode);
            jSONObject.put("e_longitude", dynamicInfo.e_longitude);
            jSONObject.put("e_latitude", dynamicInfo.s_latitude);
            jSONObject.put("car_type", dynamicInfo.car_type);
            jSONObject.put("navigation_type", dynamicInfo.navigation_type);
            jSONObject.put("user_key", mf.f(this.f2662a));
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[");
            for (String str : dynamicInfo.scenes) {
                stringBuffer.append(str);
                stringBuffer.append(",");
            }
            stringBuffer.append("]");
            jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.w0, stringBuffer.toString());
            jSONObject.put("navigation_scene", dynamicInfo.navigation_scene);
            jSONObject.put("navigation_id", dynamicInfo.navigation_id);
            HashMap hashMap = new HashMap();
            hashMap.put("Accept", "application/json");
            hashMap.put("X-Requested-Withe", "XMLHttpRequest");
            hashMap.put("Content-Type", "application/json");
            HashMap hashMap2 = new HashMap();
            dy.a();
            hashMap2.put(TtmlNode.TAG_DIV, "ANDH10.0.700");
            hashMap2.put("language", "zh_CN");
            hashMap2.put("output", "json");
            hashMap2.put("adiu", mj.a(this.f2662a));
            JSONArray jSONArray = new JSONArray();
            for (long j2 : dynamicInfo.path_ids) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("path_id", j2);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("navi_route_links", jSONArray);
            pb a2 = com.amap.api.navi.core.network.b.a(true, new com.amap.api.navi.core.network.d("https://m5.amap.com/ws/perception/open/platform/", jSONObject.toString().getBytes(), hashMap, hashMap2));
            JSONObject optJSONObject2 = new JSONObject(new String(a2 != null ? a2.f3083a : null)).optJSONObject("data");
            if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("tbt")) == null) {
                return;
            }
            this.b.g(optJSONObject.toString());
        } catch (Throwable th) {
            nv.c(th, "AMapNaviCoreObserverImpl", "onRequestDynamicInfo");
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onRequestSend(NaviNetworkRequest naviNetworkRequest) {
        if (naviNetworkRequest.isRouteRequest) {
            gn.a("networkImp", "action:send");
        }
        String a2 = a(naviNetworkRequest.url);
        if (a2 != null && !a2.isEmpty()) {
            naviNetworkRequest.url = a2;
        }
        String a3 = a(naviNetworkRequest.url, naviNetworkRequest.requestParameters);
        if (a3 != null && !a3.isEmpty()) {
            naviNetworkRequest.requestParameters = a3;
        }
        qc.a().b(naviNetworkRequest.isRouteRequest ? new f(naviNetworkRequest) : new b(naviNetworkRequest));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onReroute(int i2) {
        a(22, Integer.valueOf(i2));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onShowCrossImage(CrossImageInfo crossImageInfo) {
        a(10, crossImageInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onShowNaviCamera(NaviCameraInfo[] naviCameraInfoArr) {
        a(19, naviCameraInfoArr);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onShowNaviIntervalCamera(NaviCameraInfo naviCameraInfo, NaviCameraInfo naviCameraInfo2, int i2) {
        a(20, new c(naviCameraInfo, naviCameraInfo2, i2));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onShowNaviLaneInfo(LaneInfo laneInfo) {
        a(12, laneInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onShowNaviManeuver(ManeuverInfo maneuverInfo, boolean z) {
        a(14, new d(maneuverInfo, z));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onSuggestChangePath(long j2, long j3, int i2, String str) {
        a(23, new g(j2, j3, i2, str));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateBackupRoute(long[] jArr) {
        a(29, jArr);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateCruiseCongestionInfo(CruiseCongestionInfo cruiseCongestionInfo) {
        a(26, cruiseCongestionInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateCruiseFacility(CruiseFacilityInfo[] cruiseFacilityInfoArr) {
        a(24, cruiseFacilityInfoArr);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateCruiseTimeAndDist(CruiseTimeAndDistInfo cruiseTimeAndDistInfo) {
        a(25, cruiseTimeAndDistInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateCurrentRoute(int i2, boolean z) {
        a(28, new h(i2, z));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateDriveComfortData(PosSignalDriveComfort posSignalDriveComfort) {
        double d2 = posSignalDriveComfort.statusComfortIndex;
        a(38, posSignalDriveComfort);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateDriveEventData(PosSignalDriveEvent posSignalDriveEvent) {
        int i2 = posSignalDriveEvent.eventType;
        a(37, posSignalDriveEvent);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateElecCameraInfo(CruiseFacilityInfo[] cruiseFacilityInfoArr) {
        a(27, cruiseFacilityInfoArr);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateGPSSignalStrength(int i2) {
        a(32, Integer.valueOf(i2));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateMutiRouteData(int i2, boolean z) {
        a(30, new i(i2, z));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateNaviInfo(NaviInfo[] naviInfoArr, ExitDirectionInfo exitDirectionInfo, NaviTravelDistanceInfo naviTravelDistanceInfo) {
        a(9, new e(naviInfoArr, exitDirectionInfo, naviTravelDistanceInfo));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateNaviSpeedLimitSection(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.h(i2);
        }
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateNotMutiRouteData(int i2, int i3, int i4) {
        a(31, new j(i2, i3, i4));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateSAPA(NaviFacility[] naviFacilityArr) {
        a(16, naviFacilityArr);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateTMCCongestionInfo(CoreNaviCongestionInfo coreNaviCongestionInfo) {
        a(21, coreNaviCongestionInfo);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateTravelNaviInfo(NaviInfoEvent naviInfoEvent) {
        a(34, naviInfoEvent);
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateTravelViaIndex(int i2, int i3) {
        a(36, Integer.valueOf(i3));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final void onUpdateViaPass(int i2) {
        a(18, Integer.valueOf(i2));
    }

    @Override // com.autonavi.amap.navicore.AMapNaviCoreObserver
    public final byte[] readResourceFile(String str) {
        try {
            return hv.a(this.f2662a, "navi/".concat(String.valueOf(str)));
        } catch (Throwable th) {
            nv.c(th, "AMapNaviCoreObserverImpl", "readResourceFile");
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.d(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.e(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.f(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.b(i2 + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.c(i2);
        }
    }

    public final AMapNaviLocation e() {
        return this.d.d();
    }

    public final NaviPath f() {
        return this.c.d();
    }

    public final Map<Integer, NaviPath> g() {
        return this.c.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(i2);
        }
    }

    public final void c() {
        this.d.e();
        this.c.f();
    }

    public final void d() {
        this.c.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CruiseFacilityInfo[] cruiseFacilityInfoArr) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.b(cruiseFacilityInfoArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, boolean z) {
        ha haVar = this.c;
        if (haVar != null) {
            haVar.b(i2, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(str);
        }
    }

    public final void b() {
        this.d.c();
        this.c.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(int i2, Object obj) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.obtainMessage(i2, obj).sendToTarget();
        }
    }

    public final synchronized void a() {
        try {
            a aVar = this.f;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
                this.f = null;
            }
            HandlerThread handlerThread = this.e;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            ha haVar = this.c;
            if (haVar != null) {
                haVar.g();
            }
            gz gzVar = this.d;
            if (gzVar != null) {
                gzVar.f();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LocInfo locInfo) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(locInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LocParallelRoads locParallelRoads) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(locParallelRoads);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CalcRouteInfo calcRouteInfo) {
        int i2 = calcRouteInfo.mode;
        ha haVar = this.c;
        if (haVar != null) {
            haVar.a(calcRouteInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(RouteNotifyData routeNotifyData) {
        ha haVar;
        String.format(Locale.getDefault(), "onNewRouteNotifyData=======>\nRouteNotifyData info{\ntype-----> %d\nsuccess--> %b\ndistance--> %d\nlat-------> %f\nlon-------> %f\nroadName--> %s\nreason----> %s\nsubTitle--> %s\n}", Integer.valueOf(routeNotifyData.notifyType), Boolean.valueOf(routeNotifyData.success), Integer.valueOf(routeNotifyData.distance), Double.valueOf(routeNotifyData.latitude), Double.valueOf(routeNotifyData.longitude), routeNotifyData.roadName, routeNotifyData.reason, routeNotifyData.subTitle);
        if ((routeNotifyData.success || routeNotifyData.notifyType != 20) && (haVar = this.c) != null) {
            haVar.a(routeNotifyData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SoundInfo soundInfo) {
        String str = soundInfo.text;
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(soundInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.g(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NaviInfo[] naviInfoArr, ExitDirectionInfo exitDirectionInfo, NaviTravelDistanceInfo naviTravelDistanceInfo) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(naviInfoArr, naviTravelDistanceInfo, exitDirectionInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NaviInfoEvent naviInfoEvent) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(naviInfoEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CrossImageInfo crossImageInfo) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(crossImageInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LaneInfo laneInfo) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(laneInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ManeuverInfo maneuverInfo, boolean z) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(maneuverInfo, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NaviFacility[] naviFacilityArr) {
        if (naviFacilityArr != null && naviFacilityArr.length > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NaviFacility num is :" + naviFacilityArr.length);
            stringBuffer.append("\n");
            stringBuffer.append("naviFacilities:\n");
            for (NaviFacility naviFacility : naviFacilityArr) {
                stringBuffer.append("[\n");
                stringBuffer.append("name:");
                stringBuffer.append(naviFacility.name);
                stringBuffer.append("\n");
                stringBuffer.append("type:");
                stringBuffer.append(naviFacility.type);
                stringBuffer.append("\n");
                stringBuffer.append("lat:");
                stringBuffer.append(naviFacility.lat);
                stringBuffer.append("\n");
                stringBuffer.append("lon:");
                stringBuffer.append(naviFacility.lon);
                stringBuffer.append("\n");
                stringBuffer.append("remainDist:");
                stringBuffer.append(naviFacility.remainDist);
                stringBuffer.append("\n");
                stringBuffer.append("]\n");
            }
        }
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(naviFacilityArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NaviCameraInfo[] naviCameraInfoArr) {
        if (naviCameraInfoArr != null && naviCameraInfoArr.length > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("naviCameras info:\n");
            for (NaviCameraInfo naviCameraInfo : naviCameraInfoArr) {
                stringBuffer.append("[\n");
                stringBuffer.append("type:");
                stringBuffer.append(naviCameraInfo.type);
                stringBuffer.append("\n");
                stringBuffer.append("speed:");
                stringBuffer.append(naviCameraInfo.speed);
                stringBuffer.append("\n");
                stringBuffer.append("locPoint:[");
                stringBuffer.append(naviCameraInfo.lat);
                stringBuffer.append(",");
                stringBuffer.append(naviCameraInfo.lon);
                stringBuffer.append("]\n");
                stringBuffer.append("distance:");
                stringBuffer.append(naviCameraInfo.distance);
                stringBuffer.append("\n");
                stringBuffer.append("roadClass:");
                stringBuffer.append(naviCameraInfo.roadClass);
                stringBuffer.append("\n");
                stringBuffer.append("intervalLength:");
                stringBuffer.append(naviCameraInfo.intervalLength);
                stringBuffer.append("\n");
                stringBuffer.append("intervalRemainDistance:");
                stringBuffer.append(naviCameraInfo.intervalRemainDistance);
                stringBuffer.append("\n");
                stringBuffer.append("intervalAverageSpeed:");
                stringBuffer.append(naviCameraInfo.intervalAverageSpeed);
                stringBuffer.append("\n");
                stringBuffer.append("intervalReasonableSpeedInRemainDist:");
                stringBuffer.append(naviCameraInfo.intervalReasonableSpeedInRemainDist);
                stringBuffer.append("\n");
                stringBuffer.append("]\n");
            }
        }
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(naviCameraInfoArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NaviCameraInfo naviCameraInfo, NaviCameraInfo naviCameraInfo2, int i2) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(naviCameraInfo, naviCameraInfo2, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CoreNaviCongestionInfo coreNaviCongestionInfo) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(coreNaviCongestionInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2, long j3, int i2, String str) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(j2, j3, i2, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CruiseFacilityInfo[] cruiseFacilityInfoArr) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(cruiseFacilityInfoArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CruiseTimeAndDistInfo cruiseTimeAndDistInfo) {
        int i2 = cruiseTimeAndDistInfo.driveTime;
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(cruiseTimeAndDistInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CruiseCongestionInfo cruiseCongestionInfo) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(cruiseCongestionInfo);
        }
    }

    private String a(String str) {
        AMapNaviNetWorkProxy v = this.b.v();
        if (!this.b.w() || v == null) {
            return null;
        }
        try {
            URL url = new URL(str);
            String hostByPath = v.getHostByPath(url.getPath());
            if (hostByPath == null || hostByPath.isEmpty()) {
                return null;
            }
            if (hostByPath.endsWith("/")) {
                hostByPath = hostByPath.substring(0, hostByPath.length() - 1);
            }
            return hostByPath + url.getPath();
        } catch (Exception unused) {
            return null;
        }
    }

    private String a(String str, String str2) {
        AMapNaviNetWorkProxy v = this.b.v();
        if (!this.b.w() || v == null) {
            return null;
        }
        try {
            Map<String, String> extRequestParamByPath = v.getExtRequestParamByPath(new URL(str).getPath());
            if (extRequestParamByPath == null || extRequestParamByPath.isEmpty()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str2);
            for (Map.Entry<String, String> entry : extRequestParamByPath.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, byte[] bArr) {
        JSONObject optJSONObject;
        String optString;
        if (bArr == null) {
            return;
        }
        try {
            AMapNaviNetWorkProxy v = this.b.v();
            if (!this.b.w() || v == null || !str.contains("/driving") || (optJSONObject = new JSONObject(new String(bArr)).optJSONObject("data")) == null || (optString = optJSONObject.optString("routeExt")) == null) {
                return;
            }
            v.onResponseExtParam(new URL(str).getPath(), optString);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, boolean z) {
        ha haVar = this.c;
        if (haVar != null) {
            haVar.a(i2, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long[] jArr) {
        ha haVar = this.c;
        if (haVar != null) {
            haVar.a(jArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, int i4) {
        ha haVar = this.c;
        if (haVar != null) {
            haVar.a(i2, i3, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ServerErrorInfo serverErrorInfo) {
        if (this.d != null) {
            gz.a(serverErrorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(PosSignalDriveEvent posSignalDriveEvent) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(posSignalDriveEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(PosSignalDriveComfort posSignalDriveComfort) {
        gz gzVar = this.d;
        if (gzVar != null) {
            gzVar.a(posSignalDriveComfort);
        }
    }

    public final void a(AMapNaviPathGroup aMapNaviPathGroup) {
        this.c.a(aMapNaviPathGroup);
    }
}
