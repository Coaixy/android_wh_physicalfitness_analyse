package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import com.amap.api.col.p0003nsl.qa;
import com.amap.api.maps.AMap;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.Polyline;
import com.amap.api.navi.AMapNavi;
import com.amap.api.navi.MyNaviListener;
import com.amap.api.navi.R;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapLaneInfo;
import com.amap.api.navi.model.AMapModelCross;
import com.amap.api.navi.model.AMapNaviCameraInfo;
import com.amap.api.navi.model.AMapNaviCross;
import com.amap.api.navi.model.AMapNaviLink;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviPath;
import com.amap.api.navi.model.AMapNaviRouteNotifyData;
import com.amap.api.navi.model.AMapNaviStep;
import com.amap.api.navi.model.AMapNaviTrafficFacilityInfo;
import com.amap.api.navi.model.AMapNotAvoidInfo;
import com.amap.api.navi.model.AMapServiceAreaInfo;
import com.amap.api.navi.model.AMapTrafficStatus;
import com.amap.api.navi.model.AimLessModeCongestionInfo;
import com.amap.api.navi.model.AimLessModeStat;
import com.amap.api.navi.model.BubbleInfo;
import com.amap.api.navi.model.InnerNaviInfo;
import com.amap.api.navi.model.NaviCongestionInfo;
import com.amap.api.navi.model.NaviInfo;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.NaviPath;
import com.amap.api.navi.view.AmapCameraOverlay;
import com.amap.api.navi.view.BaseRouteOverLay;
import com.amap.api.navi.view.MultiRouteBubble;
import com.amap.api.navi.view.RouteOverLay;
import com.amap.api.navi.view.TrafficProgressBar;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapProjection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ih implements gp, MyNaviListener {
    private qb B;

    /* renamed from: a, reason: collision with root package name */
    private BaseRouteOverLay f2760a;
    private ig c;
    private AmapCameraOverlay d;
    private AMapNavi e;
    private AMap f;
    private Context g;
    private ii h;
    private AMapNaviPath i;
    private NaviPath[] j;
    private InnerNaviInfo k;
    private AMapNaviLocation l;
    private LatLng m;
    private BitmapDescriptor n;
    private BitmapDescriptor o;
    private BitmapDescriptor p;
    private BitmapDescriptor q;
    private BitmapDescriptor r;
    private BitmapDescriptor s;
    private Rect t;
    private AMapNotAvoidInfo v;
    private List<BaseRouteOverLay> b = new ArrayList();
    private float u = 0.0f;
    private float w = 17.0f;
    private float x = 0.0f;
    private int y = 0;
    private int z = -1;
    private int A = 1;
    private HashMap<Long, InnerNaviInfo> C = new HashMap<>();
    private boolean D = true;
    private boolean E = true;
    private boolean F = true;
    private boolean G = true;
    private boolean H = true;
    private boolean I = true;
    private boolean J = true;
    private boolean K = true;
    private boolean L = true;
    private boolean M = false;

    public ih(Context context, ii iiVar) {
        this.g = context.getApplicationContext();
        this.h = iiVar;
        this.f = iiVar.getMap();
        this.c = new ig(iiVar);
        this.d = new AmapCameraOverlay(context);
        try {
            AMapNavi aMapNavi = AMapNavi.getInstance(this.g);
            this.e = aMapNavi;
            aMapNavi.addAMapNaviListener(this);
            gy.a().a((gp) this);
        } catch (Exception e) {
            e.printStackTrace();
        }
        int a2 = hx.a(this.g, 65);
        this.t = new Rect(a2, a2, a2, a2);
        Resources b = ib.b(this.g);
        this.n = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.amap_navi_lbs_custtexture_green_unselected));
        this.o = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.amap_navi_lbs_custtexture_no_unselected));
        this.p = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.amap_navi_lbs_custtexture_slow_unselected));
        this.q = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.amap_navi_lbs_custtexture_bad_unselected));
        this.r = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.amap_navi_lbs_custtexture_serious_unselected));
        this.s = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.amap_navi_lbs_custtexture_dott_gray_unselected));
    }

    public static /* synthetic */ int g(ih ihVar) {
        int i = ihVar.y;
        ihVar.y = i + 1;
        return i;
    }

    private void h(boolean z) {
        if (this.F != z) {
            this.F = z;
            j(this.E && z);
        }
    }

    private void i() {
        BaseRouteOverLay baseRouteOverLay = this.f2760a;
        if (baseRouteOverLay != null) {
            baseRouteOverLay.onArriveDestination();
        }
    }

    private void j() {
        try {
            if (this.B == null) {
                qb a2 = qb.a(new qa.a().a("caroverlay-schedule-pool").a().c());
                this.B = a2;
                a2.a(new qd() { // from class: com.amap.api.col.3nsl.ih.1
                    @Override // com.amap.api.col.p0003nsl.qd
                    public final void runTask() {
                        try {
                            if (ih.this.y < 10) {
                                ih.this.w += ih.this.x;
                                ih.this.h.a(ih.this.w);
                                if (ih.this.c.c()) {
                                    ih.this.f.moveCamera(CameraUpdateFactory.zoomTo(ih.this.w));
                                }
                                ih.g(ih.this);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void k() {
        try {
            if (this.e.getNaviPath() == null) {
                return;
            }
            a();
            b(false);
            this.z = -1;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "refreshRoute");
        }
    }

    private void l() {
        try {
            AMapNaviPath naviPath = this.e.getNaviPath();
            if (naviPath == null) {
                return;
            }
            LatLng a2 = (naviPath.getStartPoint() == null || naviPath.getEndPoint() == null) ? null : hx.a(naviPath.getStartPoint(), true);
            if (a2 != null) {
                float a3 = hx.a(a2, hx.a(naviPath.getCoordList().get(1), true));
                this.m = a2;
                this.u = a3;
                this.c.a(a2, a3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "drawCarOverlay");
        }
    }

    private void m() {
        try {
            ig igVar = this.c;
            if (igVar != null) {
                igVar.a(this.h.getViewOptions().getLeaderLineColor());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateLeaderLineColor");
        }
    }

    private void n() {
        ig igVar;
        try {
            Bitmap carBitmap = this.h.getViewOptions().getCarBitmap();
            if (carBitmap == null || (igVar = this.c) == null) {
                return;
            }
            igVar.a(carBitmap);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateCarBitmap");
        }
    }

    private void o() {
        ig igVar;
        try {
            Bitmap fourCornersBitmap = this.h.getViewOptions().getFourCornersBitmap();
            if (fourCornersBitmap == null || (igVar = this.c) == null) {
                return;
            }
            igVar.b(fourCornersBitmap);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateFourCornersBitmap");
        }
    }

    private void p() {
        try {
            AmapCameraOverlay amapCameraOverlay = this.d;
            if (amapCameraOverlay != null) {
                amapCameraOverlay.setAllCameraVisible(this.E && this.D && this.h.getViewOptions().getRouteOverlayOptions().isShowCameOnRoute());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateCameraBubbleVisibility");
        }
    }

    private void q() {
        AmapCameraOverlay amapCameraOverlay;
        try {
            Bitmap monitorMarker = this.h.getViewOptions().getMonitorMarker();
            if (monitorMarker == null || (amapCameraOverlay = this.d) == null) {
                return;
            }
            amapCameraOverlay.setCameraBitmap(monitorMarker);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setMonitorBitmap");
        }
    }

    private void r() {
        try {
            BaseRouteOverLay baseRouteOverLay = this.f2760a;
            if (baseRouteOverLay != null) {
                baseRouteOverLay.setNaviArrowVisible(this.D && this.h.getViewOptions().isNaviArrowVisible());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateNaviArrowVisibility");
        }
    }

    private void s() {
        try {
            int mapShowMode = this.h.getMapShowMode();
            BaseRouteOverLay baseRouteOverLay = this.f2760a;
            if (baseRouteOverLay != null) {
                baseRouteOverLay.setLightsVisible(this.D && this.J && mapShowMode != 2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateTrafficLightVisibility");
        }
    }

    private void t() {
        try {
            BaseRouteOverLay baseRouteOverLay = this.f2760a;
            if (baseRouteOverLay != null) {
                baseRouteOverLay.setRouteOverlayOptions(this.h.getViewOptions().getRouteOverlayOptions());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateRouteOverlayOptions");
        }
    }

    private void u() {
        try {
            BaseRouteOverLay baseRouteOverLay = this.f2760a;
            if (baseRouteOverLay != null) {
                baseRouteOverLay.setPassRouteVisible(this.h.getViewOptions().isAfterRouteAutoGray());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updatePassRouteVisibility");
        }
    }

    private void v() {
        BaseRouteOverLay baseRouteOverLay;
        try {
            Bitmap startMarker = this.h.getViewOptions().getStartMarker();
            if (startMarker == null || (baseRouteOverLay = this.f2760a) == null) {
                return;
            }
            baseRouteOverLay.setStartPointBitmap(startMarker);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateStartBitmap");
        }
    }

    private void w() {
        BaseRouteOverLay baseRouteOverLay;
        try {
            Bitmap endMarker = this.h.getViewOptions().getEndMarker();
            if (endMarker == null || (baseRouteOverLay = this.f2760a) == null) {
                return;
            }
            baseRouteOverLay.setEndPointBitmap(endMarker);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateEndBitmap");
        }
    }

    private void x() {
        BaseRouteOverLay baseRouteOverLay;
        try {
            Bitmap wayMarker = this.h.getViewOptions().getWayMarker();
            if (wayMarker == null || (baseRouteOverLay = this.f2760a) == null) {
                return;
            }
            baseRouteOverLay.setWayPointBitmap(wayMarker);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "updateWayBitmap");
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void OnUpdateTrafficFacility(AMapNaviTrafficFacilityInfo aMapNaviTrafficFacilityInfo) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void hideCross() {
        this.h.d();
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void hideLaneInfo() {
        try {
            ii iiVar = this.h;
            if (iiVar != null) {
                iiVar.hideLaneInfo();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "hideLaneInfo");
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void hideModeCross() {
        this.h.e();
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void notifyParallelRoad(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onArriveDestination() {
        i();
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onArrivedWayPoint(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteFailure(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteSuccess(int[] iArr) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onEndEmulatorNavi() {
        i();
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onGetNavigationText(int i, String str) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onGpsOpenStatus(boolean z) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onGpsSignalWeak(boolean z) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onInitNaviFailure() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onInitNaviSuccess() {
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onInnerNaviInfoUpdate(InnerNaviInfo[] innerNaviInfoArr) {
        this.C.clear();
        for (InnerNaviInfo innerNaviInfo : innerNaviInfoArr) {
            this.C.put(Long.valueOf(innerNaviInfo.getPathId()), innerNaviInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[Catch: Exception -> 0x002a, TRY_LEAVE, TryCatch #0 {Exception -> 0x002a, blocks: (B:5:0x0003, B:7:0x0018, B:9:0x0024, B:12:0x002c, B:13:0x0039, B:15:0x0046, B:19:0x0033), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // com.amap.api.navi.AMapNaviListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLocationChange(com.amap.api.navi.model.AMapNaviLocation r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            r3.l = r4     // Catch: java.lang.Exception -> L2a
            com.amap.api.navi.model.NaviLatLng r0 = r4.getCoord()     // Catch: java.lang.Exception -> L2a
            r1 = 1
            com.amap.api.maps.model.LatLng r0 = com.amap.api.col.p0003nsl.hx.a(r0, r1)     // Catch: java.lang.Exception -> L2a
            r3.m = r0     // Catch: java.lang.Exception -> L2a
            com.amap.api.navi.AMapNavi r0 = r3.e     // Catch: java.lang.Exception -> L2a
            int r0 = r0.getEngineType()     // Catch: java.lang.Exception -> L2a
            if (r0 == 0) goto L33
            com.amap.api.col.3nsl.ii r0 = r3.h     // Catch: java.lang.Exception -> L2a
            com.amap.api.navi.AMapNaviViewOptions r0 = r0.getViewOptions()     // Catch: java.lang.Exception -> L2a
            boolean r0 = r0.isSensorEnable()     // Catch: java.lang.Exception -> L2a
            if (r0 == 0) goto L2c
            int r0 = r3.A     // Catch: java.lang.Exception -> L2a
            r1 = 2
            if (r1 != r0) goto L33
            goto L2c
        L2a:
            r4 = move-exception
            goto L4a
        L2c:
            float r0 = r4.getRoadBearing()     // Catch: java.lang.Exception -> L2a
            r3.u = r0     // Catch: java.lang.Exception -> L2a
            goto L39
        L33:
            float r0 = r4.getBearing()     // Catch: java.lang.Exception -> L2a
            r3.u = r0     // Catch: java.lang.Exception -> L2a
        L39:
            com.amap.api.col.3nsl.ig r0 = r3.c     // Catch: java.lang.Exception -> L2a
            com.amap.api.maps.model.LatLng r1 = r3.m     // Catch: java.lang.Exception -> L2a
            float r2 = r3.u     // Catch: java.lang.Exception -> L2a
            r0.a(r1, r2)     // Catch: java.lang.Exception -> L2a
            com.amap.api.navi.view.BaseRouteOverLay r0 = r3.f2760a     // Catch: java.lang.Exception -> L2a
            if (r0 == 0) goto L49
            r0.updatePolyline(r4)     // Catch: java.lang.Exception -> L2a
        L49:
            return
        L4a:
            r4.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ih.onLocationChange(com.amap.api.navi.model.AMapNaviLocation):void");
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onNaviInfoUpdate(NaviInfo naviInfo) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onNaviRouteNotify(AMapNaviRouteNotifyData aMapNaviRouteNotifyData) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onPlayRing(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onReCalculateRouteForTrafficJam() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onReCalculateRouteForYaw() {
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onSelectRouteId(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onServiceAreaUpdate(AMapServiceAreaInfo[] aMapServiceAreaInfoArr) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onStartNavi(int i) {
        try {
            this.A = i;
            if (this.e.getEngineType() != 0 && 1 == i && this.h.getViewOptions().isSensorEnable()) {
                this.c.b(true);
            } else {
                this.c.b(false);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "onStartNavi()");
        }
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onStopNavi() {
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onSuggestChangePath(long j, long j2, int i, String str) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onTrafficStatusUpdate() {
        List<AMapTrafficStatus> trafficStatuses;
        try {
            AMapNaviPath naviPath = this.e.getNaviPath();
            if (naviPath != null && (trafficStatuses = naviPath.getTrafficStatuses()) != null && !trafficStatuses.isEmpty()) {
                a();
                BaseRouteOverLay baseRouteOverLay = this.f2760a;
                if (baseRouteOverLay != null) {
                    baseRouteOverLay.setAMapNaviPath(naviPath);
                    this.f2760a.addToMap();
                    this.f2760a.updatePolyline(this.l);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "onTrafficStatusUpdate");
        }
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onUpdateGpsSignalStrength(int i) {
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onUpdateNaviPath() {
        k();
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onUpdateTmcStatus(NaviCongestionInfo naviCongestionInfo) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void showCross(AMapNaviCross aMapNaviCross) {
        this.h.a(aMapNaviCross);
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void showLaneInfo(AMapLaneInfo[] aMapLaneInfoArr, byte[] bArr, byte[] bArr2) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void showModeCross(AMapModelCross aMapModelCross) {
        this.h.a(aMapModelCross);
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void updateAimlessModeCongestionInfo(AimLessModeCongestionInfo aimLessModeCongestionInfo) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void updateAimlessModeStatistics(AimLessModeStat aimLessModeStat) {
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022b A[SYNTHETIC] */
    @Override // com.amap.api.navi.MyNaviListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateBackupPath(com.amap.api.navi.model.NaviPath[] r20) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ih.updateBackupPath(com.amap.api.navi.model.NaviPath[]):void");
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void updateCameraInfo(AMapNaviCameraInfo[] aMapNaviCameraInfoArr) {
        try {
            this.d.draw(this.f, aMapNaviCameraInfoArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void updateIntervalCameraInfo(AMapNaviCameraInfo aMapNaviCameraInfo, AMapNaviCameraInfo aMapNaviCameraInfo2, int i) {
    }

    private void g(boolean z) {
        if (this.E != z) {
            this.E = z;
            i(z);
            j(this.E && this.F);
            p();
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void OnUpdateTrafficFacility(AMapNaviTrafficFacilityInfo[] aMapNaviTrafficFacilityInfoArr) {
    }

    public final void b(boolean z) {
        AMapNaviPath naviPath = this.e.getNaviPath();
        if (naviPath == null || naviPath == this.i) {
            return;
        }
        this.i = naviPath;
        BaseRouteOverLay baseRouteOverLay = this.f2760a;
        if (baseRouteOverLay != null) {
            baseRouteOverLay.destroy();
        }
        this.f2760a = new RouteOverLay(this.f, naviPath, this.g);
        a(this.G, this.H, this.I, this.K, this.L);
        f(this.M);
        s();
        u();
        v();
        w();
        x();
        t();
        r();
        i(this.E);
        if (this.h.getViewOptions().isAutoDisplayOverview()) {
            this.h.updateMapShowMode(2);
        }
        this.c.a(hx.a(naviPath.getEndPoint(), true));
        if (this.e.getEngineType() != 0 || z) {
            l();
        }
    }

    public final void c() {
        try {
            ig igVar = this.c;
            if (igVar != null) {
                igVar.a();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "openNorthUpMode");
        }
    }

    public final void d() {
        try {
            ig igVar = this.c;
            if (igVar != null) {
                igVar.b();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "openCarUpMode");
        }
    }

    public final void e() {
        try {
            this.e.removeAMapNaviListener(this);
            gy.a().b((gp) this);
            BaseRouteOverLay baseRouteOverLay = this.f2760a;
            if (baseRouteOverLay != null) {
                baseRouteOverLay.destroy();
            }
            Iterator<BaseRouteOverLay> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
            ig igVar = this.c;
            if (igVar != null) {
                igVar.d();
            }
            AmapCameraOverlay amapCameraOverlay = this.d;
            if (amapCameraOverlay != null) {
                amapCameraOverlay.destroy();
            }
            qb qbVar = this.B;
            if (qbVar != null) {
                qbVar.e();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "destroy");
        }
    }

    public final void f() {
        try {
            ig igVar = this.c;
            if (igVar != null) {
                igVar.e();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setCarPixelPosition");
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteFailure(AMapCalcRouteResult aMapCalcRouteResult) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteSuccess(AMapCalcRouteResult aMapCalcRouteResult) {
        try {
            this.k = null;
            this.z = -1;
            AmapCameraOverlay amapCameraOverlay = this.d;
            if (amapCameraOverlay != null) {
                amapCameraOverlay.removeAllCamera();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "onCalculateRouteSuccess()");
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void onGetNavigationText(String str) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public final void showLaneInfo(AMapLaneInfo aMapLaneInfo) {
        try {
            ii iiVar = this.h;
            if (iiVar != null) {
                iiVar.showLaneInfo(aMapLaneInfo);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setMonitorBitmap");
        }
    }

    private void i(boolean z) {
        try {
            BaseRouteOverLay baseRouteOverLay = this.f2760a;
            if (baseRouteOverLay != null) {
                baseRouteOverLay.setRouteOverlayVisible(z);
                if (z) {
                    this.f2760a.addToMap();
                    this.f2760a.updatePolyline(this.l);
                } else {
                    this.f2760a.removeFromMap();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setMainRouteVisible");
        }
    }

    public final void a() {
        AMapNaviPath naviPath;
        if (this.e.getEngineType() == 0 && (naviPath = this.e.getNaviPath()) != null) {
            List<AMapTrafficStatus> trafficStatuses = naviPath.getTrafficStatuses();
            InnerNaviInfo innerNaviInfo = this.k;
            int travelRealPathLength = innerNaviInfo != null ? innerNaviInfo.getTravelRealPathLength() : naviPath.getAllLength();
            InnerNaviInfo innerNaviInfo2 = this.k;
            int pathRetainDistance = innerNaviInfo2 != null ? innerNaviInfo2.getPathRetainDistance() : naviPath.getAllLength();
            if (this.h.isArrivedEnd()) {
                pathRetainDistance = 0;
            }
            TrafficProgressBar trafficProgressBar = this.h.f2762a;
            if (trafficProgressBar != null) {
                trafficProgressBar.update(travelRealPathLength, pathRetainDistance, trafficStatuses);
            }
            TrafficProgressBar trafficProgressBar2 = this.h.b;
            if (trafficProgressBar2 != null) {
                trafficProgressBar2.update(travelRealPathLength, pathRetainDistance, trafficStatuses);
            }
        }
    }

    public final void h() {
        g(this.h.getViewOptions().isAutoDrawRoute());
        h(this.h.getViewOptions().isDrawBackUpOverlay());
        m();
        p();
        t();
        r();
        u();
        v();
        w();
        x();
        q();
        n();
        o();
    }

    @Override // com.amap.api.navi.MyNaviListener
    public final void onInnerNaviInfoUpdate(InnerNaviInfo innerNaviInfo) {
        AMapNavi aMapNavi;
        float c;
        try {
            this.k = innerNaviInfo;
            if (innerNaviInfo != null && (aMapNavi = this.e) != null && this.h != null) {
                if (aMapNavi.getEngineType() == 0) {
                    a();
                } else if (this.h.getNaviMode() == 0 && this.e.getNaviType() == 1) {
                    this.c.a(a(this.e.getNaviPath().getSteps().get(innerNaviInfo.getCurStep()).getLinks().get(innerNaviInfo.getCurLink()).getCoords()));
                }
                if (this.E) {
                    a(innerNaviInfo);
                }
                if (this.h.getViewOptions().isAutoChangeZoom()) {
                    AMapNaviLocation aMapNaviLocation = this.l;
                    if (aMapNaviLocation != null) {
                        c = a(aMapNaviLocation.getCoord(), innerNaviInfo.getCurStep(), innerNaviInfo.getCurLink());
                    } else {
                        c = this.h.c();
                    }
                    b(c);
                    j();
                }
                AMapNotAvoidInfo notAvoidInfo = innerNaviInfo.getNotAvoidInfo();
                if (notAvoidInfo != null && (notAvoidInfo.forbidType != 0 || notAvoidInfo.type != 0)) {
                    this.v = notAvoidInfo;
                    return;
                }
                BaseRouteOverLay baseRouteOverLay = this.f2760a;
                if (baseRouteOverLay != null) {
                    baseRouteOverLay.handlePassLimitAndForbidden(this.v);
                }
                this.v = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "onInnerNaviInfoUpdate()");
        }
    }

    private void j(boolean z) {
        try {
            for (BaseRouteOverLay baseRouteOverLay : this.b) {
                baseRouteOverLay.setRouteOverlayVisible(z);
                if (z) {
                    baseRouteOverLay.addToMap();
                } else {
                    baseRouteOverLay.removeFromMap();
                }
            }
            if (z) {
                g();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setBackUpRouteVisible");
        }
    }

    public final void c(boolean z) {
        try {
            ig igVar = this.c;
            if (igVar != null) {
                igVar.a(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setCarOverlayLocked");
        }
    }

    public final void d(boolean z) {
        try {
            ig igVar = this.c;
            if (igVar != null) {
                igVar.c(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setCarOverlayVisible");
        }
    }

    public final void f(boolean z) {
        try {
            this.M = z;
            BaseRouteOverLay baseRouteOverLay = this.f2760a;
            if (baseRouteOverLay != null) {
                baseRouteOverLay.setArrowOnRoute(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "showArrowOnRoute");
        }
    }

    public final synchronized void g() {
        try {
            if (this.E && this.F) {
                boolean z = this.h.getMapShowMode() == 2;
                for (BaseRouteOverLay baseRouteOverLay : this.b) {
                    BubbleInfo bubbleInfo = baseRouteOverLay.getBubbleInfo(this.h.getWidth(), this.h.getHeight());
                    if (bubbleInfo != null) {
                        a(bubbleInfo, baseRouteOverLay.getAMapNaviPath(), z);
                        MultiRouteBubble multiRouteBubble = new MultiRouteBubble(this.g);
                        if (z) {
                            multiRouteBubble.setPreviewStateInfo(bubbleInfo.getBubblePositionScreen(), !bubbleInfo.isFast(), bubbleInfo.getTimeInfo(), bubbleInfo.isToll(), bubbleInfo.getDetailInfo(), bubbleInfo.getTrafficInfo());
                        } else {
                            multiRouteBubble.setNaviStateInfo(bubbleInfo.getBubblePositionScreen(), !bubbleInfo.isFast(), bubbleInfo.getTimeInfo(), bubbleInfo.getDetailInfo());
                        }
                        BitmapDescriptor fromView = BitmapDescriptorFactory.fromView(multiRouteBubble);
                        LatLng bubblePosition = bubbleInfo.getBubblePosition();
                        float[] fArr = multiRouteBubble.anchor;
                        baseRouteOverLay.drawBubbleMarker(bubblePosition, fArr[0], fArr[1], fromView);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(boolean z) {
        TrafficProgressBar trafficProgressBar = this.h.f2762a;
        if (trafficProgressBar != null) {
            trafficProgressBar.updateTmcBarTxtColor(z);
        }
        TrafficProgressBar trafficProgressBar2 = this.h.b;
        if (trafficProgressBar2 != null) {
            trafficProgressBar2.updateTmcBarTxtColor(z);
        }
    }

    public final void e(boolean z) {
        try {
            this.J = z;
            s();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "BaseNaviUIController", "setTrafficLightsVisible");
        }
    }

    public final void a(Rect rect) {
        if (rect != null) {
            this.t = rect;
        }
    }

    private static float a(List<NaviLatLng> list) {
        if (list == null || list.size() < 2) {
            return 0.0f;
        }
        NaviLatLng naviLatLng = list.get(0);
        NaviLatLng naviLatLng2 = list.get(list.size() - 1);
        IPoint iPoint = new IPoint();
        IPoint iPoint2 = new IPoint();
        if (naviLatLng != null) {
            MapProjection.lonlat2Geo(naviLatLng.getLongitude(), naviLatLng.getLatitude(), iPoint2);
        }
        if (naviLatLng2 != null) {
            MapProjection.lonlat2Geo(naviLatLng2.getLongitude(), naviLatLng2.getLatitude(), iPoint);
        }
        double d = ((Point) iPoint).x;
        double d2 = ((Point) iPoint2).x - d;
        double d3 = ((Point) iPoint2).y - ((Point) iPoint).y;
        double d4 = 180.0d;
        double acos = 180.0d / (3.141592653589793d / Math.acos(d2 / Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d))));
        if (d3 < 0.0d) {
            d4 = -acos;
        } else if (d3 != 0.0d || d2 >= 0.0d) {
            d4 = acos;
        }
        if (d4 < 0.0d) {
            d4 = 360.0d - Math.abs(d4);
        }
        return (float) (d4 - 90.0d);
    }

    public final void b() {
        BaseRouteOverLay baseRouteOverLay = this.f2760a;
        if (baseRouteOverLay != null) {
            Rect rect = this.t;
            baseRouteOverLay.zoomToSpan(rect.left, rect.right, rect.top, rect.bottom, this.e.getNaviPath());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x000c, code lost:
    
        if (r3 > 18.0f) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(float r3) {
        /*
            r2 = this;
            r0 = 1096810496(0x41600000, float:14.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L8
        L6:
            r3 = r0
            goto Lf
        L8:
            r0 = 1099956224(0x41900000, float:18.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Lf
            goto L6
        Lf:
            float r0 = r2.w     // Catch: java.lang.Throwable -> L20
            float r3 = r3 - r0
            r0 = 1101004800(0x41a00000, float:20.0)
            float r3 = r3 / r0
            r2.x = r3     // Catch: java.lang.Throwable -> L20
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L22
            r3 = 0
            r2.y = r3     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r3 = move-exception
            goto L23
        L22:
            return
        L23:
            r3.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ih.b(float):void");
    }

    private void a(NaviInfo naviInfo) {
        if (naviInfo != null) {
            try {
                if (this.z == naviInfo.getCurStep()) {
                    return;
                }
                this.z = naviInfo.getCurStep();
                BaseRouteOverLay baseRouteOverLay = this.f2760a;
                if (baseRouteOverLay != null) {
                    baseRouteOverLay.drawArrow(baseRouteOverLay.getArrowPoints(naviInfo.getCurStep()));
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "BaseNaviUIController", "drawArrow(NaviInfo naviInfo)");
            }
        }
    }

    private float a(NaviLatLng naviLatLng, int i, int i2) {
        int i3;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (i2 < 0) {
            return this.w;
        }
        List<AMapNaviStep> steps = this.e.getNaviPath().getSteps();
        if (i >= 0 && i < steps.size()) {
            List<AMapNaviLink> links = steps.get(i).getLinks();
            if (i2 < links.size()) {
                AMapNaviLink aMapNaviLink = links.get(i2);
                if (aMapNaviLink.getRoadType() == 6 || aMapNaviLink.getRoadType() == 3 || aMapNaviLink.getRoadType() == 8) {
                    return 17.0f;
                }
            }
            List<NaviLatLng> coords = links.get(links.size() - 1).getCoords();
            NaviLatLng naviLatLng2 = coords.get(coords.size() - 1);
            if (this.h.getNaviMode() == 0) {
                int a2 = hx.a(this.g, 40);
                if (!this.h.isOrientationLandscape() && this.h.f()) {
                    i3 = ((int) (this.h.getHeight() * 0.4d)) + hx.a(this.g, 50);
                } else {
                    i3 = this.t.top;
                }
                return this.f.getProjection().calZoomByTargetPos(new LatLng(naviLatLng2.getLatitude(), naviLatLng2.getLongitude()), a2 + i3);
            }
            LatLngBounds.Builder builder = LatLngBounds.builder();
            builder.include(hx.a(naviLatLng, true));
            builder.include(hx.a(naviLatLng2, true));
            builder.include(new LatLng(naviLatLng.getLatitude() - (naviLatLng2.getLatitude() - naviLatLng.getLatitude()), naviLatLng.getLongitude() - (naviLatLng2.getLongitude() - naviLatLng.getLongitude())));
            LatLngBounds build = builder.build();
            Pair<Float, LatLng> calculateZoomToSpanLevel = this.f.calculateZoomToSpanLevel(35, 35, 35, 35, build.southwest, build.northeast);
            if (calculateZoomToSpanLevel != null) {
                return ((Float) calculateZoomToSpanLevel.first).floatValue();
            }
        }
        return this.w;
    }

    private void a(BubbleInfo bubbleInfo, AMapNaviPath aMapNaviPath, boolean z) {
        try {
            AMapNaviPath naviPath = this.e.getNaviPath();
            int allTime = aMapNaviPath.getAllTime();
            int allTime2 = naviPath.getAllTime();
            int allLength = aMapNaviPath.getAllLength();
            int allLength2 = naviPath.getAllLength();
            InnerNaviInfo innerNaviInfo = this.C.get(Long.valueOf(aMapNaviPath.getPathid()));
            if (innerNaviInfo != null) {
                allTime = innerNaviInfo.getPathRetainTime();
                allLength = innerNaviInfo.getPathRetainDistance();
            }
            InnerNaviInfo innerNaviInfo2 = this.k;
            if (innerNaviInfo2 != null) {
                allTime2 = innerNaviInfo2.getPathRetainTime();
                allLength2 = this.k.getPathRetainDistance();
            }
            StringBuilder sb = new StringBuilder();
            if (allTime < allTime2) {
                bubbleInfo.setFast(true);
                sb.append("快");
                sb.append(hx.c(allTime2 - allTime));
            } else if (allTime > allTime2) {
                bubbleInfo.setFast(false);
                sb.append("慢");
                sb.append(hx.c(allTime - allTime2));
            } else {
                bubbleInfo.setFast(true);
                sb.append("用时接近");
            }
            bubbleInfo.setTimeInfo(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            if (z) {
                if (allLength < allLength2) {
                    sb2.append("少");
                    sb2.append(hx.a(allLength2 - allLength));
                } else if (allLength > allLength2) {
                    sb2.append("多");
                    sb2.append(hx.a(allLength - allLength2));
                } else {
                    sb2.append("距离接近");
                }
            } else if (!TextUtils.isEmpty(aMapNaviPath.getMainRoadInfo())) {
                sb2.append("途经");
                sb2.append(aMapNaviPath.getMainRoadInfo());
            }
            bubbleInfo.setDetailInfo(sb2.toString());
            if (z) {
                StringBuilder sb3 = new StringBuilder();
                int size = aMapNaviPath.getLightList().size();
                int size2 = naviPath.getLightList().size();
                if (size < size2) {
                    sb3.append("少");
                    sb3.append(size2 - size);
                    sb3.append("个");
                } else if (size > size2) {
                    sb3.append("多");
                    sb3.append(size - size2);
                    sb3.append("个");
                } else {
                    sb3.append("相同");
                }
                bubbleInfo.setTrafficInfo(sb3.toString());
                if (aMapNaviPath.getTollCost() > 0) {
                    bubbleInfo.setToll(true);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.G = z;
        this.H = z2;
        this.I = z3;
        this.K = z4;
        this.L = z5;
        BaseRouteOverLay baseRouteOverLay = this.f2760a;
        if (baseRouteOverLay != null) {
            baseRouteOverLay.showStartMarker(z);
            this.f2760a.showEndMarker(z);
            this.f2760a.showViaMarker(z);
            this.f2760a.showRouteStart(z4);
            this.f2760a.showRouteEnd(z5);
            this.f2760a.showFootFerryMarker(z2);
            this.f2760a.showForbiddenMarker(z3);
        }
    }

    public final void a(Marker marker) {
        if (marker == null) {
            return;
        }
        for (BaseRouteOverLay baseRouteOverLay : this.b) {
            if (baseRouteOverLay != null && marker.equals(baseRouteOverLay.getBubbleMarker())) {
                long longValue = ((Long) marker.getObject()).longValue();
                gn.a("AMapNaviView", "action:switchMainPath,pathId:".concat(String.valueOf(longValue)));
                this.e.selectMainPathID(longValue);
                return;
            }
        }
    }

    public final void a(Polyline polyline) {
        if (polyline == null) {
            return;
        }
        for (BaseRouteOverLay baseRouteOverLay : this.b) {
            if (baseRouteOverLay != null && baseRouteOverLay.getPolylineIdList().contains(polyline.getId())) {
                long pathid = baseRouteOverLay.getAMapNaviPath().getPathid();
                gn.a("AMapNaviView", "action:switchMainPath,pathId:".concat(String.valueOf(pathid)));
                this.e.selectMainPathID(pathid);
                return;
            }
        }
    }

    public final void a(float f) {
        try {
            this.D = f > 13.8f;
            p();
            s();
            r();
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "BaseNaviUIController", "zoomChanged");
        }
    }
}
