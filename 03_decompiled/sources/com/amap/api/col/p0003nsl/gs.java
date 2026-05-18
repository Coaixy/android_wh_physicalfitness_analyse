package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.navi.AMapNaviIndependentRouteListener;
import com.amap.api.navi.AMapNaviListener;
import com.amap.api.navi.AMapNaviNetWorkProxy;
import com.amap.api.navi.AMapNaviRestrictAreaInfoListener;
import com.amap.api.navi.AimlessModeListener;
import com.amap.api.navi.ParallelRoadListener;
import com.amap.api.navi.core.network.NetworkStateReceiver;
import com.amap.api.navi.enums.AMapNaviOnlineCarHailingType;
import com.amap.api.navi.enums.TravelStrategy;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapCarInfo;
import com.amap.api.navi.model.AMapNaviGuide;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviPath;
import com.amap.api.navi.model.AMapNaviPathGroup;
import com.amap.api.navi.model.AMapTrafficStatus;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.NaviPath;
import com.amap.api.navi.model.NaviPoi;
import com.amap.api.navi.model.search.LatLonPoint;
import com.amap.api.navi.model.search.PoiItem;
import com.autonavi.ae.guide.SoundInfo;
import com.autonavi.ae.pos.LocationInfo;
import com.autonavi.ae.route.CorePoiInfo;
import com.autonavi.ae.route.InitConfig;
import com.autonavi.ae.route.Route;
import com.autonavi.ae.route.TravelRoute;
import com.autonavi.amap.navicore.AMapNaviCoreManager;
import com.autonavi.base.ae.gmap.GLMapEngine;
import com.autonavi.base.amap.mapcore.AeUtil;
import com.igexin.sdk.PushConsts;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gs implements hl {
    private static boolean y = false;

    /* renamed from: a, reason: collision with root package name */
    private Context f2676a;
    private gu d;
    private AMapNaviCoreManager g;
    private go h;
    private gy r;
    private NetworkStateReceiver s;
    private hn t;
    private boolean v;
    private AMapNaviNetWorkProxy x;
    private int b = 0;
    private int c = -1;
    private boolean e = false;
    private int f = 60;
    private long i = 0;
    private AMapCarInfo j = null;
    private NaviPoi k = null;
    private NaviPoi l = null;
    private List<NaviPoi> m = null;
    private int n = 0;
    private byte[] o = null;
    private JSONObject p = null;
    private Map<String, PoiItem> q = new HashMap();
    private int u = 0;
    private boolean w = false;
    private String z = "MR1hUQlRLUQ==";
    private String A = "IVExUUlVF";

    public gs(Context context) {
        boolean z;
        this.v = false;
        try {
            this.f2676a = context.getApplicationContext();
            this.r = gy.a();
            String p = mj.p(this.f2676a);
            p = TextUtils.isEmpty(p) ? "00000000" : p;
            GLMapEngine.InitParam initResource = AeUtil.initResource(this.f2676a);
            InitConfig initConfig = new InitConfig();
            initConfig.rootPath = initResource.mRootPath;
            initConfig.configFilePath = "/sdcard/amap/GNaviConfig.xml";
            initConfig.configFileContent = initResource.mConfigContent;
            initConfig.dataFilePath = initResource.mOfflineDataPath;
            initConfig.p3dCrossPath = initResource.mP3dCrossPath;
            initConfig.deviceID = p;
            initConfig.userCode = "An_AMapLBS_ADR";
            initConfig.password = ms.c("YbWFwbGJzMjAxNg==");
            initConfig.userBatch = "0";
            initConfig.naviPath = hx.a(this.f2676a, "navipath");
            initConfig.cachePath = hx.a(this.f2676a, "cache");
            initConfig.resPath = hx.a(this.f2676a, "res");
            initConfig.appKey = mf.f(this.f2676a);
            initConfig.sdkVersion = "10.0.700";
            initConfig.motorUserCode = "An_AMapLBS_Moto_ADR";
            initConfig.motorPassword = "An_AMapLBS_Moto_ADR";
            initConfig.model = Build.MODEL;
            initConfig.systemVersion = Build.VERSION.RELEASE;
            initConfig.brand = Build.BRAND;
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir().getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("horusAssets");
            sb.append(str);
            initConfig.horusAssetsPath = sb.toString();
            this.g = new AMapNaviCoreManager();
            go goVar = new go(this.f2676a, this);
            this.h = goVar;
            try {
                z = this.g.init(initConfig, goVar);
            } catch (UnsatisfiedLinkError e) {
                e.toString();
                z = false;
            }
            this.g.setEmulatorNaviSpeed(this.f);
            AMapNaviCoreManager.setTheAppInForeground(true);
            this.r.sendEmptyMessageDelayed(z ? 32 : 34, 150L);
            AeUtil.initResource(this.f2676a);
            this.s = new NetworkStateReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE);
            this.f2676a.registerReceiver(this.s, intentFilter);
            hn a2 = hn.a(this.f2676a);
            this.t = a2;
            a2.a(this);
            this.t.b();
            this.v = fz.b(this.f2676a, "car_network_locate_cache", false);
            pj pjVar = new pj(this.f2676a, "navi", "10.0.700", "O005");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_load", z ? "1" : "0");
            jSONObject.put("amap_navi_type", "0");
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.f2676a);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "constructor");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(int i) {
        if (1 == i) {
            return 0;
        }
        if (3 == i) {
            return 1;
        }
        if (2 == i) {
            return 2;
        }
        return 4 == i ? 3 : -1;
    }

    public static boolean x() {
        return y;
    }

    public final boolean i() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.playNaviManual();
        }
        return false;
    }

    public final List<AMapTrafficStatus> j() {
        try {
            if (k() != null) {
                return k().getTrafficStatuses();
            }
            return null;
        } catch (Throwable th) {
            nv.c(th, "A8C", "getTrafficStatuses");
            th.printStackTrace();
            return null;
        }
    }

    public final AMapNaviPath k() {
        try {
            if (this.h.f() != null) {
                return this.h.f().amapNaviPath;
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "getCurrentChosenNaviPath");
            return null;
        }
    }

    public final void n() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setCruiseDetectedMode(0);
        }
        gy gyVar = this.r;
        if (gyVar != null) {
            gyVar.obtainMessage(38).sendToTarget();
        }
        this.c = -1;
    }

    public final void o() {
        go goVar;
        try {
            if (System.currentTimeMillis() - this.i >= 10000 && (goVar = this.h) != null) {
                goVar.d();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "updateTrafficStatus");
        }
    }

    public final boolean p() {
        return this.e;
    }

    public final void q() {
        go goVar = this.h;
        if (goVar != null) {
            goVar.b();
        }
    }

    public final String r() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.getRouteVersion();
        }
        return null;
    }

    public final String s() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.getRouteSdkVersion();
        }
        return null;
    }

    public final String t() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.getPushDataNaviVersion();
        }
        return null;
    }

    public final int u() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.getPathCount();
        }
        return 0;
    }

    public final AMapNaviNetWorkProxy v() {
        return this.x;
    }

    public final boolean w() {
        return this.w;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public final void e() {
        this.c = -1;
    }

    public final void f() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.pauseNavi();
        }
    }

    public final boolean g() {
        try {
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            r0 = aMapNaviCoreManager != null ? aMapNaviCoreManager.stopNavi() : false;
            if (r0) {
                this.c = -1;
                gy gyVar = this.r;
                if (gyVar != null) {
                    gyVar.obtainMessage(38).sendToTarget();
                }
            }
        } catch (Throwable th) {
            nv.c(th, "A8C", "stopNavi");
        }
        return r0;
    }

    public final void h() {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.resumeNavi();
        }
    }

    public final HashMap<Integer, AMapNaviPath> l() {
        HashMap<Integer, AMapNaviPath> hashMap = new HashMap<>(3);
        try {
            for (Map.Entry<Integer, NaviPath> entry : this.h.g().entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue().amapNaviPath);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "getMultipleNaviPathsCalculated");
        }
        return hashMap;
    }

    public final List<AMapNaviGuide> m() {
        try {
            go goVar = this.h;
            if (goVar != null) {
                return goVar.h();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "getNaviGuideList");
            return null;
        }
    }

    public final void b() {
        try {
            this.t.a();
            this.f2676a.unregisterReceiver(this.s);
            AMapNaviCoreManager.setTheAppInForeground(false);
            hf.b();
            go goVar = this.h;
            if (goVar != null) {
                goVar.a();
            }
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            if (aMapNaviCoreManager != null) {
                aMapNaviCoreManager.stopNavi();
                this.g.destroy();
            }
            Map<String, PoiItem> map = this.q;
            if (map != null) {
                map.clear();
            }
            gy gyVar = this.r;
            if (gyVar != null) {
                gyVar.b();
                this.r = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean c(int i) {
        AMapNaviCoreManager aMapNaviCoreManager;
        boolean reCalculateTravelRoute;
        int i2;
        boolean z = false;
        try {
            aMapNaviCoreManager = this.g;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "reCalculateRoute");
        }
        if (aMapNaviCoreManager == null) {
            return false;
        }
        if (this.b == 0) {
            if (gt.b() == i) {
                i2 = 12;
            } else {
                gt.a(i);
                i2 = 3;
            }
            reCalculateTravelRoute = this.g.reCalculateDriveRoute(gt.b(), i2);
        } else {
            reCalculateTravelRoute = aMapNaviCoreManager.reCalculateTravelRoute();
        }
        z = reCalculateTravelRoute;
        if (!z) {
            a(new AMapCalcRouteResult(19));
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0008, code lost:
    
        if (r2 > 120) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(int r2) {
        /*
            r1 = this;
            r0 = 9
            if (r2 >= r0) goto L6
        L4:
            r2 = r0
            goto Lb
        L6:
            r0 = 120(0x78, float:1.68E-43)
            if (r2 <= r0) goto Lb
            goto L4
        Lb:
            r1.f = r2
            com.autonavi.amap.navicore.AMapNaviCoreManager r0 = r1.g
            if (r0 == 0) goto L14
            r0.setEmulatorNaviSpeed(r2)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.gs.d(int):void");
    }

    public final boolean e(int i) {
        int i2 = i - 12;
        if (i2 < 0 || i2 > 2) {
            return false;
        }
        try {
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            if (aMapNaviCoreManager != null) {
                return aMapNaviCoreManager.selectedRouteBeforeNavi(i2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "selectRoute");
            return false;
        }
    }

    public final void i(int i) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.switchParallelRoad(i);
        }
    }

    public final boolean f(int i) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.setBroadcastMode(i);
        }
        return false;
    }

    public final void h(int i) {
        if (this.u != i) {
            this.u = i;
            gu guVar = this.d;
            if (guVar != null) {
                if (i == 1) {
                    guVar.a(this.v);
                } else {
                    guVar.a(true);
                }
            }
        }
    }

    private static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.toUpperCase(Locale.ENGLISH);
    }

    public final void i(boolean z) {
        if (this.g != null) {
            AMapNaviCoreManager.setServiceAreaDetailsEnable(z);
        }
    }

    public final TravelRoute k(int i) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.getTravelRoute(i);
        }
        return null;
    }

    public final void d(boolean z) {
        this.e = z;
    }

    public final void f(boolean z) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setTruckMultiPathsNaviMode(z);
        }
    }

    public final void d(String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            try {
                aMapNaviCoreManager.setSCTXPassangerAdiu(str);
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AMapNaviCore", "setSCTXPassangerAdiu");
            }
        }
    }

    public final void e(boolean z) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setMultiPathsNaviMode(z);
        }
    }

    public final void i(String str) {
        if (str.equals(ms.c(this.A))) {
            this.g.setTrafficSignalEnable(true);
        }
    }

    public final Route j(int i) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            return aMapNaviCoreManager.getRoute(i);
        }
        return null;
    }

    public final void f(String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            try {
                aMapNaviCoreManager.setCPOrderId(str);
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AMapNaviCore", "setCPOrderId");
            }
        }
    }

    public final void g(int i) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setCruiseDetectedMode(i);
        }
        gy gyVar = this.r;
        if (gyVar != null) {
            gyVar.obtainMessage(26, 3).sendToTarget();
        }
        this.c = 3;
    }

    public final void e(String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            try {
                aMapNaviCoreManager.setCPProduct(str);
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AMapNaviCore", "setCPProduct");
            }
        }
    }

    public final void h(boolean z) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setExternalCloudControlEnable(z);
        }
    }

    public final void j(boolean z) {
        if (this.g != null) {
            try {
                synchronized (this) {
                    this.w = z;
                }
                this.g.setShareBizScene(z);
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AMapNaviCore", "setShareBizScene");
            }
        }
    }

    public final void h(String str) {
        if (str.equals(ms.c(this.z))) {
            y = true;
            this.g.setInnerOptRecordEnable(true);
        }
    }

    public final Context a() {
        return this.f2676a;
    }

    public final void c(boolean z) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setTTSCameraIsOpen(z);
        }
    }

    public final void a(AMapNaviListener aMapNaviListener) {
        this.r.a(aMapNaviListener);
    }

    public final void g(boolean z) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setRequestGridCross(z);
        }
    }

    public final void a(ParallelRoadListener parallelRoadListener) {
        this.r.a(parallelRoadListener);
    }

    public final void c(long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.changeNaviPathToMainPath(j);
        }
    }

    public final void a(AimlessModeListener aimlessModeListener) {
        this.r.a(aimlessModeListener);
    }

    public final void g(String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            try {
                aMapNaviCoreManager.setExtraInfoDataForTBT(str);
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AMapNaviCore", "setExtraInfoDataForTBT");
            }
        }
    }

    public final boolean a(int i) {
        try {
            go goVar = this.h;
            if (goVar != null) {
                goVar.c();
            }
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            r0 = aMapNaviCoreManager != null ? aMapNaviCoreManager.startNavi(i - 1) : false;
            if (r0) {
                this.c = i;
                gy gyVar = this.r;
                if (gyVar != null) {
                    gyVar.obtainMessage(26, Integer.valueOf(i)).sendToTarget();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "startNavi");
        }
        return r0;
    }

    public final void c(String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setExternalCloudControlConfig(str);
        }
    }

    public final void b(AMapNaviListener aMapNaviListener) {
        this.r.b(aMapNaviListener);
    }

    public final void b(ParallelRoadListener parallelRoadListener) {
        this.r.b(parallelRoadListener);
    }

    public final void b(AimlessModeListener aimlessModeListener) {
        this.r.b(aimlessModeListener);
    }

    public final boolean b(int i) {
        AMapNaviCoreManager aMapNaviCoreManager;
        if (this.b == 0 && (aMapNaviCoreManager = this.g) != null) {
            return aMapNaviCoreManager.playTRManual(i);
        }
        return false;
    }

    public final void b(boolean z) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setTTSTrafficRadioIsOpen(z);
        }
    }

    public final boolean a(int i, AMapNaviPathGroup aMapNaviPathGroup) {
        try {
            int routeType = aMapNaviPathGroup.getMainPath().getRouteType();
            if (1 == routeType) {
                this.b = 0;
            } else if (2 == routeType) {
                this.b = 2;
            } else if (3 == routeType) {
                this.b = 1;
            } else if (4 == routeType) {
                this.b = 3;
            }
            go goVar = this.h;
            if (goVar != null) {
                goVar.c();
            }
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            r0 = aMapNaviCoreManager != null ? aMapNaviCoreManager.startNaviWithPath(i - 1, aMapNaviPathGroup.getNativePtr()) : false;
            if (r0) {
                this.h.a(aMapNaviPathGroup);
                this.c = i;
                gy gyVar = this.r;
                if (gyVar != null) {
                    gyVar.obtainMessage(26, Integer.valueOf(i)).sendToTarget();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "startNaviWithPath");
        }
        return r0;
    }

    public final void b(long j) {
        this.i = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PoiItem b(NaviPoi naviPoi) {
        PoiItem poiItem = null;
        if (naviPoi == null) {
            return null;
        }
        try {
            PoiItem poiItem2 = !TextUtils.isEmpty(naviPoi.getPoiId()) ? this.q.get(j(naviPoi.getPoiId())) : null;
            if (poiItem2 != null) {
                return poiItem2;
            }
            try {
                return naviPoi.getCoordinate() != null ? new PoiItem(null, new LatLonPoint(naviPoi.getCoordinate().latitude, naviPoi.getCoordinate().longitude), naviPoi.getName(), naviPoi.getName()) : poiItem2;
            } catch (Throwable th) {
                th = th;
                poiItem = poiItem2;
                th.printStackTrace();
                nv.c(th, "A8C", "getEndPoiItem");
                return poiItem;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private AMapCalcRouteResult b(List<String> list) {
        AMapCalcRouteResult aMapCalcRouteResult;
        fn fnVar = new fn();
        fnVar.a(list);
        int i = 19;
        try {
            Map<String, PoiItem> a2 = new fo(this.f2676a).a(fnVar);
            if (a2 != null) {
                for (Map.Entry<String, PoiItem> entry : a2.entrySet()) {
                    String j = j(entry.getKey());
                    if (!TextUtils.isEmpty(j)) {
                        this.q.put(j, entry.getValue());
                    }
                }
            }
            return null;
        } catch (fi e) {
            int b = e.b();
            if (b != 1002) {
                if (b != 1806 && b != 1102 && b != 1103) {
                    switch (b) {
                        case 1008:
                            i = 22;
                            break;
                        case 1009:
                            i = 24;
                            break;
                        case 1010:
                            i = 17;
                            break;
                        default:
                            switch (b) {
                            }
                    }
                }
                i = 2;
            } else {
                i = 13;
            }
            aMapCalcRouteResult = new AMapCalcRouteResult(i);
            aMapCalcRouteResult.setErrorDescription(ga.a(i) + "[POI搜索]");
            aMapCalcRouteResult.setErrorDetail(e.getMessage());
            e.printStackTrace();
            return aMapCalcRouteResult;
        } catch (Throwable th) {
            aMapCalcRouteResult = new AMapCalcRouteResult(19);
            aMapCalcRouteResult.setErrorDescription("未知错误[POI搜索]");
            aMapCalcRouteResult.setErrorDetail(th.getMessage());
            nv.c(th, "A8C", "batchSearchPOI");
            th.printStackTrace();
            return aMapCalcRouteResult;
        }
    }

    public final void a(AMapCarInfo aMapCarInfo) {
        if (aMapCarInfo == null) {
            return;
        }
        this.j = aMapCarInfo;
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setVehicleInfo(aMapCarInfo);
            this.g.setETARestriction(aMapCarInfo.isRestriction());
        }
    }

    public final void a(long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setEscortInfo(j);
        }
    }

    public final void a(int i, AMapLocation aMapLocation) {
        int i2;
        float f;
        float f2;
        String[] split;
        try {
            String str = "unknown";
            if (this.g != null) {
                LocationInfo locationInfo = new LocationInfo();
                locationInfo.lat = aMapLocation.getLatitude();
                locationInfo.lon = aMapLocation.getLongitude();
                locationInfo.accuracy = aMapLocation.getAccuracy();
                locationInfo.alt = (float) aMapLocation.getAltitude();
                String locationDetail = aMapLocation.getLocationDetail();
                int i3 = 0;
                if (locationDetail != null && (split = locationDetail.split("#")) != null && split.length > 0) {
                    str = split[0];
                }
                int i4 = 2;
                locationInfo.isEncrypted = i == 2;
                if (aMapLocation.getLocationType() == 1) {
                    f = aMapLocation.getSpeed();
                    f2 = aMapLocation.getBearing();
                    i4 = 0;
                } else {
                    if ("-5".equals(str.trim())) {
                        i2 = -5;
                    } else if (aMapLocation.getLocationType() == 5) {
                        f = -1.0f;
                        f2 = -1.0f;
                        i3 = 1;
                    } else {
                        i2 = aMapLocation.getLocationType() == 6 ? 3 : -999;
                    }
                    f = -1.0f;
                    f2 = -1.0f;
                    i4 = i2;
                    i3 = 1;
                }
                locationInfo.course = f2;
                locationInfo.speed = f;
                locationInfo.sourType = i3;
                locationInfo.subSourType = i4;
                this.g.setGpsInfo(locationInfo);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "sgi");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CorePoiInfo b(PoiItem poiItem, float f) {
        if (poiItem == null) {
            return null;
        }
        CorePoiInfo corePoiInfo = new CorePoiInfo();
        try {
            corePoiInfo.mid = poiItem.getPoiId();
            if (poiItem.getLatLonPoint() != null) {
                corePoiInfo.locPoint = new NaviLatLng(poiItem.getLatLonPoint().getLatitude(), poiItem.getLatLonPoint().getLongitude());
            }
            if (poiItem.getEnter() != null) {
                corePoiInfo.enterLocPoint = new NaviLatLng(poiItem.getEnter().getLatitude(), poiItem.getEnter().getLongitude());
            }
            corePoiInfo.typeCode = poiItem.getTypeCode();
            corePoiInfo.parentID = poiItem.getParentid();
            corePoiInfo.name = poiItem.getTitle();
            if (f != 0.1111f) {
                corePoiInfo.startAngle = f;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return corePoiInfo;
    }

    private static CorePoiInfo b(NaviLatLng naviLatLng, float f) {
        if (naviLatLng == null) {
            return null;
        }
        CorePoiInfo corePoiInfo = new CorePoiInfo();
        try {
            corePoiInfo.locPoint = new NaviLatLng(naviLatLng.getLatitude(), naviLatLng.getLongitude());
            if (f != 0.1111f) {
                corePoiInfo.startAngle = f;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return corePoiInfo;
    }

    public final void b(String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setLabelId(str);
        }
    }

    public final void b(int i, String str, Map<String, String> map) {
        if (this.g == null || map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                b(i, str, entry.getKey(), entry.getValue());
            }
        }
    }

    public final void a(boolean z) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setTMCEnable(z);
        }
    }

    public final void b(int i, String str, String str2, String str3) {
        if (this.g == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str3 == null) {
            str3 = "";
        }
        try {
            this.g.insertXMLElement(i, str, str2, str3);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "insertXMLElement");
        }
    }

    public final boolean a(byte[] bArr, NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        try {
            a(naviPoi, naviPoi2, list, i, bArr, false);
            return true;
        } catch (Throwable th) {
            nv.c(th, "A8C", "pushDriveRouteWithData");
            return true;
        }
    }

    public final boolean a(JSONObject jSONObject, NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        try {
            a(naviPoi, naviPoi2, list, i, jSONObject);
            return true;
        } catch (Throwable th) {
            nv.c(th, "A8C", "pushDriveRouteWithData");
            return true;
        }
    }

    private void a(final NaviPoi naviPoi, final NaviPoi naviPoi2, final List<NaviPoi> list, final int i, final JSONObject jSONObject) {
        if (-1 != this.c && this.b != 0) {
            a(new AMapCalcRouteResult(29));
            return;
        }
        this.k = naviPoi;
        this.l = naviPoi2;
        this.m = list;
        this.n = i;
        this.p = jSONObject;
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.gs.1
            final /* synthetic */ boolean d = false;

            /* JADX WARN: Removed duplicated region for block: B:37:0x0113 A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #2 {all -> 0x0029, blocks: (B:3:0x0004, B:6:0x001c, B:7:0x002c, B:10:0x0032, B:12:0x003c, B:14:0x007b, B:16:0x008d, B:18:0x0097, B:20:0x00a1, B:22:0x00ab, B:26:0x00b7, B:42:0x00bf, B:44:0x00c7, B:47:0x00d7, B:30:0x00f7, B:35:0x0100, B:37:0x0113, B:40:0x0109, B:51:0x00f1, B:59:0x005f, B:62:0x0065, B:63:0x0071), top: B:2:0x0004 }] */
            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
            @Override // com.amap.api.col.p0003nsl.qd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void runTask() {
                /*
                    Method dump skipped, instructions count: 309
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.gs.AnonymousClass1.runTask():void");
            }
        });
    }

    public final boolean b(int i, String str, String str2) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager == null) {
            return false;
        }
        try {
            return aMapNaviCoreManager.delateCustomXMLElement(i, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "delateCustomXMLElement");
            return false;
        }
    }

    public final boolean a(List<NaviLatLng> list, List<NaviLatLng> list2, int i) {
        boolean z = false;
        try {
            if (-1 != this.c && this.b != 0) {
                a(new AMapCalcRouteResult(29));
                return false;
            }
            if (list != null && !list.isEmpty()) {
                gt.a(i);
                CorePoiInfo b = b(list.subList(list.size() - 1, list.size()).get(0), 0.1111f);
                ArrayList arrayList = new ArrayList();
                if (list2 != null) {
                    if (list2.size() > 16) {
                        list2 = list2.subList(0, 16);
                    }
                    Iterator<NaviLatLng> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(b(it.next(), 0.1111f));
                    }
                }
                AMapNaviCoreManager aMapNaviCoreManager = this.g;
                boolean calculateDriveRoute = aMapNaviCoreManager != null ? aMapNaviCoreManager.calculateDriveRoute(null, b, arrayList, i) : false;
                if (!calculateDriveRoute) {
                    return calculateDriveRoute;
                }
                try {
                    this.b = 0;
                    return calculateDriveRoute;
                } catch (Throwable th) {
                    z = calculateDriveRoute;
                    th = th;
                    th.printStackTrace();
                    nv.c(th, "A8C", "calculateDriveRoute with multi start and end points");
                    return z;
                }
            }
            a(new AMapCalcRouteResult(6));
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000a, B:11:0x001a, B:15:0x0024, B:18:0x002c, B:20:0x0039, B:22:0x0071, B:23:0x0077, B:25:0x00a6, B:27:0x00ae, B:28:0x00b2, B:29:0x00b6, B:31:0x00bc, B:33:0x00ca, B:35:0x00ce, B:48:0x00dd, B:50:0x00e7), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000a, B:11:0x001a, B:15:0x0024, B:18:0x002c, B:20:0x0039, B:22:0x0071, B:23:0x0077, B:25:0x00a6, B:27:0x00ae, B:28:0x00b2, B:29:0x00b6, B:31:0x00bc, B:33:0x00ca, B:35:0x00ce, B:48:0x00dd, B:50:0x00e7), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.util.List<com.amap.api.navi.model.NaviLatLng> r10, java.util.List<com.amap.api.navi.model.NaviLatLng> r11, java.util.List<com.amap.api.navi.model.NaviLatLng> r12, int r13) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.gs.a(java.util.List, java.util.List, java.util.List, int):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a(NaviLatLng naviLatLng, float f) {
        if (f != 0.1111f) {
            return f;
        }
        try {
            AMapNaviLocation e = this.h.e();
            if (!hx.a(naviLatLng)) {
                NaviLatLng a2 = gt.a(this.f2676a);
                f = this.d.a(a2.getLatitude(), a2.getLongitude());
                if (f == 0.1111f && e != null && hx.a(e.getCoord(), a2) < 100.0f) {
                    f = e.getBearing();
                }
            } else {
                f = this.d.a(naviLatLng.getLatitude(), naviLatLng.getLongitude());
                if (f == 0.1111f && e != null && hx.a(e.getCoord(), naviLatLng) < 100.0f) {
                    f = e.getBearing();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f;
    }

    public final boolean a(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        boolean z;
        if (naviPoi != null) {
            try {
            } catch (Throwable th) {
                nv.c(th, "A8C", "calculateDriveRoute by NaviPoi");
            }
            if (naviPoi.getCoordinate() != null || !TextUtils.isEmpty(naviPoi.getPoiId())) {
                z = false;
                a(naviPoi, naviPoi2, list, i, (byte[]) null, z);
                return true;
            }
        }
        z = true;
        a(naviPoi, naviPoi2, list, i, (byte[]) null, z);
        return true;
    }

    public final boolean a(String str, String str2, List<String> list, int i) {
        try {
            NaviPoi naviPoi = new NaviPoi(null, null, str);
            NaviPoi naviPoi2 = new NaviPoi(null, null, str2);
            ArrayList arrayList = new ArrayList();
            if (list != null && list.size() > 0) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new NaviPoi(null, null, it.next()));
                }
            }
            a(naviPoi, naviPoi2, (List<NaviPoi>) arrayList, i, (byte[]) null, false);
            return true;
        } catch (Throwable th) {
            nv.c(th, "A8C", "calculateDriveRoute by poiId");
            return true;
        }
    }

    public final boolean a(String str, List<String> list, int i) {
        try {
            NaviPoi naviPoi = new NaviPoi(null, null, str);
            ArrayList arrayList = new ArrayList();
            if (list != null && list.size() > 0) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new NaviPoi(null, null, it.next()));
                }
            }
            a((NaviPoi) null, naviPoi, (List<NaviPoi>) arrayList, i, (byte[]) null, true);
            return true;
        } catch (Throwable th) {
            nv.c(th, "A8C", "calculateDriveRoute by poiId without start point");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PoiItem a(NaviPoi naviPoi) {
        PoiItem poiItem = null;
        if (naviPoi == null) {
            return null;
        }
        try {
            PoiItem poiItem2 = !TextUtils.isEmpty(naviPoi.getPoiId()) ? this.q.get(j(naviPoi.getPoiId())) : null;
            if (poiItem2 != null) {
                return poiItem2;
            }
            try {
                return naviPoi.getCoordinate() != null ? new PoiItem(null, new LatLonPoint(naviPoi.getCoordinate().latitude, naviPoi.getCoordinate().longitude), naviPoi.getName(), naviPoi.getName()) : poiItem2;
            } catch (Throwable th) {
                th = th;
                poiItem = poiItem2;
                th.printStackTrace();
                nv.c(th, "A8C", "getStartPoiItem");
                return poiItem;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<PoiItem> a(List<NaviPoi> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        try {
            if (list.isEmpty()) {
                return arrayList;
            }
            for (NaviPoi naviPoi : list) {
                if (naviPoi != null) {
                    PoiItem poiItem = !TextUtils.isEmpty(naviPoi.getPoiId()) ? this.q.get(j(naviPoi.getPoiId())) : null;
                    if (poiItem == null && naviPoi.getCoordinate() != null) {
                        poiItem = new PoiItem(naviPoi.getPoiId(), new LatLonPoint(naviPoi.getCoordinate().latitude, naviPoi.getCoordinate().longitude), naviPoi.getName(), naviPoi.getName());
                    }
                    if (poiItem != null) {
                        arrayList.add(poiItem);
                    }
                }
            }
            return arrayList.size() > 16 ? arrayList.subList(0, 16) : arrayList;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "getWayPoiItem");
            return arrayList;
        }
    }

    private void a(final NaviPoi naviPoi, final NaviPoi naviPoi2, final List<NaviPoi> list, final int i, final byte[] bArr, final boolean z) {
        if (-1 != this.c && this.b != 0) {
            a(new AMapCalcRouteResult(29));
            return;
        }
        this.k = naviPoi;
        this.l = naviPoi2;
        this.m = list;
        this.n = i;
        this.o = bArr;
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.gs.2
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                float f;
                try {
                    AMapCalcRouteResult a2 = gs.this.a(naviPoi, naviPoi2, (List<NaviPoi>) list);
                    PoiItem b = gs.this.b(naviPoi2);
                    if (b == null) {
                        if (a2 == null) {
                            a2 = new AMapCalcRouteResult(6);
                            a2.setErrorDescription("终点错误");
                        }
                        gs.this.a(a2);
                        return;
                    }
                    PoiItem a3 = gs.this.a(naviPoi);
                    if (a3 != null) {
                        f = gs.this.a(new NaviLatLng(a3.getLatLonPoint().getLatitude(), a3.getLatLonPoint().getLongitude()), naviPoi.getDirection());
                    } else {
                        if (!z) {
                            if (a2 == null) {
                                a2 = new AMapCalcRouteResult(3);
                                a2.setErrorDescription("起点错误");
                            }
                            gs.this.a(a2);
                            return;
                        }
                        f = 0.1111f;
                    }
                    float f2 = f;
                    List a4 = gs.this.a((List<NaviPoi>) list);
                    if (gs.this.k == naviPoi && gs.this.m == list && gs.this.l == naviPoi2 && gs.this.n == i) {
                        byte[] bArr2 = gs.this.o;
                        byte[] bArr3 = bArr;
                        if (bArr2 != bArr3) {
                            return;
                        }
                        if (bArr3 == null ? gs.this.a(a3, b, (List<PoiItem>) a4, i, f2) : gs.this.a(a3, b, (List<PoiItem>) a4, i, f2, bArr3)) {
                            gs.this.b = 0;
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "A8C", "searchPoiIdInfoAndCalculateDriveRoute");
                    AMapCalcRouteResult aMapCalcRouteResult = new AMapCalcRouteResult(19);
                    aMapCalcRouteResult.setErrorDescription("引擎返回失败");
                    gs.this.a(aMapCalcRouteResult);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(PoiItem poiItem, PoiItem poiItem2, List<PoiItem> list, int i, float f) {
        try {
            gt.a(i);
            CorePoiInfo b = b(poiItem, f);
            CorePoiInfo b2 = b(poiItem2, 0.1111f);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<PoiItem> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(b(it.next(), 0.1111f));
                }
            }
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            if (aMapNaviCoreManager != null) {
                return aMapNaviCoreManager.calculateDriveRoute(b, b2, arrayList, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "calculateDriveRoute internal");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(PoiItem poiItem, PoiItem poiItem2, List<PoiItem> list, int i, float f, byte[] bArr) {
        try {
            gt.a(i);
            CorePoiInfo b = b(poiItem, f);
            CorePoiInfo b2 = b(poiItem2, f);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<PoiItem> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(b(it.next(), 0.1111f));
                }
            }
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            if (aMapNaviCoreManager != null) {
                return aMapNaviCoreManager.pushDriveRoute(bArr, b, b2, arrayList, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "cdrp");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(PoiItem poiItem, PoiItem poiItem2, List<PoiItem> list, int i, float f, byte[] bArr, byte[] bArr2) {
        try {
            gt.a(i);
            CorePoiInfo b = b(poiItem, f);
            CorePoiInfo b2 = b(poiItem2, f);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<PoiItem> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(b(it.next(), 0.1111f));
                }
            }
            AMapNaviCoreManager aMapNaviCoreManager = this.g;
            if (aMapNaviCoreManager != null) {
                return aMapNaviCoreManager.pushRouteGuide(bArr, bArr2, b, b2, arrayList, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "A8C", "cdrp");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AMapCalcRouteResult aMapCalcRouteResult) {
        try {
            gy gyVar = this.r;
            if (gyVar != null) {
                gyVar.obtainMessage(29, Integer.valueOf(aMapCalcRouteResult.getErrorCode())).sendToTarget();
                this.r.obtainMessage(41, aMapCalcRouteResult).sendToTarget();
            }
        } catch (Throwable th) {
            nv.c(th, "A8C", "callbackErrorCode");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AMapCalcRouteResult a(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list) {
        ArrayList arrayList = new ArrayList();
        if (naviPoi != null && !TextUtils.isEmpty(naviPoi.getPoiId()) && this.q.get(j(naviPoi.getPoiId())) == null) {
            arrayList.add(naviPoi.getPoiId());
        }
        if (naviPoi2 != null && !TextUtils.isEmpty(naviPoi2.getPoiId()) && this.q.get(j(naviPoi2.getPoiId())) == null) {
            arrayList.add(naviPoi2.getPoiId());
        }
        if (list != null && list.size() > 0) {
            for (NaviPoi naviPoi3 : list) {
                if (naviPoi3 != null && !TextUtils.isEmpty(naviPoi3.getPoiId()) && this.q.get(j(naviPoi3.getPoiId())) == null) {
                    arrayList.add(naviPoi3.getPoiId());
                }
            }
        }
        if (arrayList.size() > 0) {
            return b(arrayList);
        }
        return null;
    }

    public final void a(gu guVar) {
        this.d = guVar;
    }

    public final void a(AMapNaviOnlineCarHailingType aMapNaviOnlineCarHailingType) {
        boolean b = fz.b(this.f2676a, "online_car_hailing_able", true);
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            if (!b) {
                aMapNaviOnlineCarHailingType = AMapNaviOnlineCarHailingType.NONE;
            }
            aMapNaviCoreManager.setOnlineCarHailingType(aMapNaviOnlineCarHailingType.getValue());
        }
    }

    public final void a(SoundInfo soundInfo) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.playCustomTTS(soundInfo);
        }
    }

    public final void a(int i, int i2, byte[] bArr, String str, byte[] bArr2) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.networkCallback(i, i2, bArr, str, bArr2);
        }
    }

    public final boolean a(NaviLatLng naviLatLng, int i) {
        return a((NaviLatLng) null, naviLatLng, i, false);
    }

    public final boolean a(NaviLatLng naviLatLng, NaviLatLng naviLatLng2, int i) {
        return a(naviLatLng, naviLatLng2, i, true);
    }

    private boolean a(NaviLatLng naviLatLng, NaviLatLng naviLatLng2, int i, boolean z) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (-1 != this.c && m(i) != this.b) {
            a(new AMapCalcRouteResult(29));
            return false;
        }
        if (z && naviLatLng == null) {
            a(new AMapCalcRouteResult(3));
            return false;
        }
        if (naviLatLng2 == null) {
            a(new AMapCalcRouteResult(6));
            return false;
        }
        CorePoiInfo b = b(naviLatLng, a(naviLatLng, 0.1111f));
        CorePoiInfo b2 = b(naviLatLng2, 0.1111f);
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        r0 = aMapNaviCoreManager != null ? aMapNaviCoreManager.calculateTravelRoute(i, b, b2, TravelStrategy.SINGLE.getValue()) : false;
        if (r0) {
            this.b = m(i);
        }
        return r0;
    }

    public final boolean a(NaviPoi naviPoi, NaviPoi naviPoi2, int i, int i2) {
        return a(naviPoi, (List<NaviPoi>) null, naviPoi2, i, i2);
    }

    public final boolean a(final NaviPoi naviPoi, final List<NaviPoi> list, final NaviPoi naviPoi2, final int i, final int i2) {
        if (-1 != this.c && m(i2) != this.b) {
            a(new AMapCalcRouteResult(29));
            return false;
        }
        this.k = naviPoi;
        this.l = naviPoi2;
        this.m = list;
        this.n = i;
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.gs.3
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                float f;
                ArrayList arrayList;
                try {
                    AMapCalcRouteResult a2 = gs.this.a(naviPoi, naviPoi2, (List<NaviPoi>) list);
                    PoiItem b = gs.this.b(naviPoi2);
                    if (b == null) {
                        if (a2 == null) {
                            a2 = new AMapCalcRouteResult(6);
                            a2.setErrorDescription("终点不在支持范围内");
                        }
                        gs.this.a(a2);
                        return;
                    }
                    PoiItem a3 = gs.this.a(naviPoi);
                    if (a3 != null) {
                        f = gs.this.a(new NaviLatLng(a3.getLatLonPoint().getLatitude(), a3.getLatLonPoint().getLongitude()), naviPoi.getDirection());
                    } else {
                        NaviPoi naviPoi3 = naviPoi;
                        if (naviPoi3 != null && !TextUtils.isEmpty(naviPoi3.getPoiId())) {
                            if (a2 == null) {
                                a2 = new AMapCalcRouteResult(3);
                                a2.setErrorDescription("起点不在支持范围内");
                            }
                            gs.this.a(a2);
                        }
                        f = 0.1111f;
                    }
                    if (gs.this.k == naviPoi && gs.this.l == naviPoi2 && gs.this.n == i && gs.this.m == list) {
                        CorePoiInfo b2 = gs.b(a3, f);
                        CorePoiInfo b3 = gs.b(b, 0.1111f);
                        List a4 = gs.this.a((List<NaviPoi>) list);
                        int size = a4 == null ? 0 : a4.size();
                        if (size > 0) {
                            ArrayList arrayList2 = new ArrayList();
                            for (int i3 = 0; i3 < size && i3 < 16; i3++) {
                                arrayList2.add(gs.b((PoiItem) a4.get(i3), 0.1111f));
                            }
                            arrayList = arrayList2;
                        } else {
                            arrayList = null;
                        }
                        if (gs.this.g.calculateTravelRoute(i2, b2, arrayList, b3, i)) {
                            gs.this.b = gs.m(i2);
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "A8C", "calculateTravelRoute POI");
                    AMapCalcRouteResult aMapCalcRouteResult = new AMapCalcRouteResult(19);
                    aMapCalcRouteResult.setErrorDescription("引擎返回失败");
                    gs.this.a(aMapCalcRouteResult);
                }
            }
        });
        return true;
    }

    public final void a(String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setOnlineCarHailingXML(str);
        }
    }

    public final void a(int i, boolean z, int i2) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setCalRouteRestriction(i, z, i2);
        }
    }

    public final boolean a(final AMapNaviPath aMapNaviPath, final AMapNaviRestrictAreaInfoListener aMapNaviRestrictAreaInfoListener) {
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.gs.4
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                try {
                    gs.this.g.getRestrictareaInfo(aMapNaviPath, new gq(gs.this.f2676a, aMapNaviRestrictAreaInfoListener));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
        return true;
    }

    public final boolean a(final NaviPoi naviPoi, final NaviPoi naviPoi2, final List<NaviPoi> list, final int i, final int i2, final AMapNaviIndependentRouteListener aMapNaviIndependentRouteListener) {
        final boolean z = naviPoi == null || (naviPoi.getCoordinate() == null && TextUtils.isEmpty(naviPoi.getPoiId()));
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.gs.5
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                float f;
                try {
                    AMapCalcRouteResult a2 = gs.this.a(naviPoi, naviPoi2, (List<NaviPoi>) list);
                    PoiItem b = gs.this.b(naviPoi2);
                    if (b == null) {
                        if (a2 == null) {
                            a2 = new AMapCalcRouteResult(6);
                            a2.setErrorDescription("终点错误");
                        }
                        gs.this.a(a2);
                        return;
                    }
                    PoiItem a3 = gs.this.a(naviPoi);
                    if (a3 != null) {
                        f = gs.this.a(new NaviLatLng(a3.getLatLonPoint().getLatitude(), a3.getLatLonPoint().getLongitude()), naviPoi.getDirection());
                    } else {
                        if (!z) {
                            if (a2 == null) {
                                a2 = new AMapCalcRouteResult(3);
                                a2.setErrorDescription("起点错误");
                            }
                            gs.this.a(a2);
                            return;
                        }
                        f = 0.1111f;
                    }
                    List a4 = gs.this.a((List<NaviPoi>) list);
                    gt.a(i);
                    CorePoiInfo b2 = gs.b(a3, f);
                    CorePoiInfo b3 = gs.b(b, 0.1111f);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = a4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(gs.b((PoiItem) it.next(), 0.1111f));
                    }
                    gs.this.g.independentCalculateRoute(b2, b3, arrayList, i, i2, new gw(gs.this.f2676a, aMapNaviIndependentRouteListener));
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "A8C", "independentCalculateRoute");
                    AMapCalcRouteResult aMapCalcRouteResult = new AMapCalcRouteResult(19);
                    aMapCalcRouteResult.setErrorDescription("引擎返回失败");
                    gs.this.a(aMapCalcRouteResult);
                }
            }
        });
        return true;
    }

    public final void a(long j, String str) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setLocNmeaInfo(j, str);
        }
    }

    @Override // com.amap.api.col.p0003nsl.hl
    public final void a(float f, float f2, float f3, long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setMagnetic(4, 40, f, f2, f3, j);
        }
    }

    @Override // com.amap.api.col.p0003nsl.hl
    public final void a(int i, float f, float f2, float f3, long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setOrientation(4, i, f, f2, f3, j);
        }
    }

    @Override // com.amap.api.col.p0003nsl.hl
    public final void a(float f, float f2, float f3, float f4, float f5, float f6, long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setAcce3D(4, f, f2, f3, f4, f5, f6, 40, j);
        }
    }

    @Override // com.amap.api.col.p0003nsl.hl
    public final void a(float f, int i, long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setLight(f, i, j);
        }
    }

    @Override // com.amap.api.col.p0003nsl.hl
    public final void a(float f, float f2, float f3, float f4, float f5, float f6, float f7, long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setGyro(4, f, f2, f3, f4, f5, f6, f7, 40, j);
        }
    }

    @Override // com.amap.api.col.p0003nsl.hl
    public final void a(double d, long j) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setCompass(d, j);
        }
    }

    public final void a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager != null) {
            aMapNaviCoreManager.setInnerCloudControlConfig(z, z2, z3, z4, z5, z6, z7, z8, z9);
        }
    }

    public final void a(int i, String str, Map<String, String> map) {
        if (this.g == null || map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                a(i, str, entry.getKey(), entry.getValue());
            }
        }
    }

    public final void a(int i, String str, String str2, String str3) {
        if (this.g == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            this.g.configXMLElementAttrib(i, str, str2, str3);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "configXMLElementAttrib");
        }
    }

    public final boolean a(int i, String str, String str2) {
        AMapNaviCoreManager aMapNaviCoreManager = this.g;
        if (aMapNaviCoreManager == null) {
            return false;
        }
        try {
            return aMapNaviCoreManager.delateCustomXMLElementAttrib(i, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "delateCustomXMLElementAttrib");
            return false;
        }
    }

    public final void a(AMapNaviNetWorkProxy aMapNaviNetWorkProxy) {
        if (aMapNaviNetWorkProxy != null) {
            this.x = aMapNaviNetWorkProxy;
        }
    }
}
