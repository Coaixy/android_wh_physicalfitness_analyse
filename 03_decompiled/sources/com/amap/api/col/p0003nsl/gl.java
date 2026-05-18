package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import com.amap.api.location.AMapLocation;
import com.amap.api.navi.AMapNaviIndependentRouteListener;
import com.amap.api.navi.AMapNaviListener;
import com.amap.api.navi.AMapNaviNetWorkProxy;
import com.amap.api.navi.AMapNaviRestrictAreaInfoListener;
import com.amap.api.navi.AimlessModeListener;
import com.amap.api.navi.NaviSetting;
import com.amap.api.navi.ParallelRoadListener;
import com.amap.api.navi.TTSPlayListener;
import com.amap.api.navi.core.network.b;
import com.amap.api.navi.enums.AMapNaviOnlineCarHailingType;
import com.amap.api.navi.enums.TravelStrategy;
import com.amap.api.navi.model.AMapCarInfo;
import com.amap.api.navi.model.AMapNaviGuide;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviPath;
import com.amap.api.navi.model.AMapNaviPathGroup;
import com.amap.api.navi.model.AMapTrafficStatus;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.NaviPoi;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.ae.guide.SoundInfo;
import com.autonavi.amap.mapcore.MsgProcessor;
import com.autonavi.amap.navicore.AMapNaviCoreManager;
import com.autonavi.config.AMapBuildConfig;
import com.kwad.components.offline.api.IOfflineCompo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gl implements gv {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2658a = false;
    private boolean b = false;
    private boolean c = false;
    private boolean d = false;
    private Context e;
    private NaviSetting f;
    private gu g;
    private ho h;
    private gs i;

    public gl(Context context) {
        try {
            context.getApplicationContext();
            Context applicationContext = context.getApplicationContext();
            this.e = applicationContext;
            ib.a(applicationContext);
            a(this.e);
            AMapNaviCoreManager.setCustomCloudControlEnable(hx.b);
            gn.a(this.e);
            ml.a().a(this.e);
            hs.a(this.e);
            ht.a(this.e);
            this.i = new gs(this.e);
            gu guVar = new gu(this.e);
            this.g = guVar;
            guVar.a(this);
            this.g.a();
            this.g.e();
            this.i.a(this.g);
            boolean b = fz.b(context, "request_grid_cross_able", true);
            boolean b2 = fz.b(context, "route_dis_limit_ride_able", true);
            boolean b3 = fz.b(context, "route_dis_limit_walk_able", true);
            boolean b4 = fz.b(context, "route_dis_limit_truck_able", true);
            int b5 = fz.b(context, "route_dis_limit_ride_max", 1200);
            int b6 = fz.b(context, "route_dis_limit_walk_max", 100);
            int b7 = fz.b(context, "route_dis_limit_truck_max", 5000);
            this.i.g(b);
            this.i.a(1, b2, b5);
            this.i.a(2, b3, b6);
            this.i.a(5, b4, b7);
            this.i.h(fz.b(context, "pos_custom_config_able", true));
            this.i.a(fz.b(context, "pos_yaw_opt_able", false), fz.b(context, "pos_routingtiles_download_able", false), fz.b(context, "car_network_locate_able", true), fz.b(context, "pos_network_opt_able", false), fz.b(context, "pos_snr_download_able", false), fz.b(context, "pos_beltway_download_able", false), fz.b(context, "pos_simple_log_able", false), fz.b(context, "pos_detail_log_write_able", false), fz.b(context, "pos_detail_log_upload_able", false));
            this.f = new NaviSetting(this.e, this.i);
            ho a2 = ho.a(context);
            this.h = a2;
            a2.a();
            gr.f2675a = this;
            hs.c(context);
            hs.b(context);
            hs.d(context);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "init");
        }
    }

    private void A() {
        try {
            boolean a2 = a((LocationManager) this.e.getSystemService("location"));
            int i = Settings.Secure.getInt(this.e.getContentResolver(), "location_mode", 0);
            if (i != 0) {
                if (i == 2) {
                }
                gy.a().obtainMessage(35, Boolean.valueOf(a2)).sendToTarget();
            }
            a2 = false;
            gy.a().obtainMessage(35, Boolean.valueOf(a2)).sendToTarget();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "onGpsCheck");
        }
    }

    public static boolean v() {
        return hq.f;
    }

    public final void a() {
        try {
            gu guVar = this.g;
            if (guVar != null) {
                guVar.b();
                this.g.f();
                this.g.c();
                this.g = null;
            }
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.b();
                this.i = null;
            }
            ho hoVar = this.h;
            if (hoVar != null) {
                hoVar.d();
            }
            gt.a((AMapNaviLocation) null);
            this.f.destroy();
            hq.h = false;
            hq.i = false;
            hq.f = false;
            hq.g = false;
            gn.a();
            gr.a(this.e).a();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "destroy");
        }
    }

    public final String b() {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.r();
        }
        return null;
    }

    public final String c() {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.s();
        }
        return null;
    }

    public final String d() {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.t();
        }
        return null;
    }

    public final void e() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.f();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "pauseNavi");
        }
    }

    public final void f() {
        try {
            gn.a("AMapNavi", "action:stopNavi");
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.g();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "stopNavi");
        }
    }

    public final void g() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.h();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "resumeNavi");
        }
    }

    public final boolean h() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.i();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "readNaviInfo");
            return false;
        }
    }

    public final List<AMapTrafficStatus> i() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.j();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getTrafficStatuses");
            return null;
        }
    }

    public final AMapNaviPath j() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.k();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviPath");
            return null;
        }
    }

    public final HashMap<Integer, AMapNaviPath> k() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.l();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviPaths");
            return null;
        }
    }

    public final List<AMapNaviGuide> l() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.m();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviGuideList");
            return null;
        }
    }

    public final NaviSetting m() {
        return this.f;
    }

    public final boolean n() {
        try {
            gu guVar = this.g;
            if (guVar == null) {
                return true;
            }
            guVar.a();
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startGPS");
            return false;
        }
    }

    public final boolean o() {
        try {
            gu guVar = this.g;
            if (guVar == null) {
                return true;
            }
            guVar.b();
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "stopGPS");
            return false;
        }
    }

    public final int p() {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.c();
        }
        return -1;
    }

    public final int q() {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.d();
        }
        return -1;
    }

    public final void r() {
        gs gsVar;
        try {
            if (this.f2658a && (gsVar = this.i) != null) {
                gsVar.n();
                this.f2658a = false;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "stopAimlessMode");
        }
    }

    public final boolean s() {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.p();
        }
        return false;
    }

    public final void t() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.i(1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "switchParallelRoad");
        }
    }

    public final boolean u() {
        return this.d;
    }

    public final void w() {
        try {
            ho hoVar = this.h;
            if (hoVar != null) {
                hoVar.c();
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNavi", "stopSpeak");
        }
    }

    public final void x() {
        try {
            ho hoVar = this.h;
            if (hoVar != null) {
                hoVar.b();
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNavi", "startSpeak");
        }
    }

    public final void y() {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.q();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean z() {
        ho hoVar = this.h;
        if (hoVar != null) {
            return hoVar.e();
        }
        return false;
    }

    public final boolean b(int i) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.b(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "readTrafficInfo");
            return false;
        }
    }

    public final boolean c(int i) {
        try {
            gn.a("AMapNavi", "action:recalculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.c(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "reCalculateRoute");
            return false;
        }
    }

    public final void d(int i) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.d(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setEmulatorNaviSpeed");
        }
    }

    public static void g(int i) {
        if (i < 3000) {
            i = 3000;
        }
        try {
            b.f3251a = i;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "setSoTimeout");
        }
    }

    public final void e(int i) {
        gs gsVar;
        if (i <= 0 || i > 3) {
            return;
        }
        try {
            if (this.f2658a || (gsVar = this.i) == null) {
                return;
            }
            gsVar.g(i);
            n();
            this.f2658a = true;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "startAimlessMode");
        }
    }

    public final boolean h(int i) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.e(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "selectRouteId");
            return false;
        }
    }

    public final boolean i(int i) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.f(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setBroadcastMode");
            return false;
        }
    }

    public final void j(int i) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.i(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "switchParallelRoad");
        }
    }

    public final void k(int i) {
        ho hoVar = this.h;
        if (hoVar != null) {
            hoVar.a(i);
        }
    }

    public static void f(int i) {
        if (i < 3000) {
            i = 3000;
        }
        try {
            b.b = i;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "setConnectionTimeout");
        }
    }

    public final void b(AMapNaviListener aMapNaviListener) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.b(aMapNaviListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "removeAMapNaviListener");
        }
    }

    public final void d(boolean z) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.i(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean c(NaviLatLng naviLatLng) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviLatLng, 4);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateEleBikeRoute without start");
            return false;
        }
    }

    public final void g(boolean z) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.c(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void f(boolean z) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.b(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void h(boolean z) {
        ho hoVar = this.h;
        if (hoVar != null) {
            hoVar.a(z);
        }
    }

    public final void i(boolean z) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.j(z);
        }
    }

    public final void d(String str) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.d(str);
        }
    }

    public final boolean b(NaviLatLng naviLatLng) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviLatLng, 2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute");
            return false;
        }
    }

    public final void g(String str) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.h(str);
        }
    }

    public final void h(String str) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.i(str);
        }
    }

    public final void e(boolean z) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void f(String str) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.f(str);
        }
    }

    public final boolean c(NaviLatLng naviLatLng, NaviLatLng naviLatLng2) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviLatLng, naviLatLng2, 4);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateEleBikeRoute");
            return false;
        }
    }

    public final void e(String str) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.e(str);
        }
    }

    public final boolean b(NaviLatLng naviLatLng, NaviLatLng naviLatLng2) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviLatLng, naviLatLng2, 2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute");
            return false;
        }
    }

    public final boolean c(NaviPoi naviPoi, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviPoi, naviPoi2, travelStrategy.getValue(), 4);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateEleBikeRoute POI");
            return false;
        }
    }

    private static void a(Context context) {
        try {
            if (!AMapBuildConfig.isSoLoaded) {
                System.loadLibrary(AMapBuildConfig.SO_FILENAME);
                AMapBuildConfig.isSoLoaded = true;
            }
            if (nx.a(hx.a()).a(context)) {
                MsgProcessor.nativeInitInfo(context, nx.a(hx.a()).b(context), "navi", "10.0.700", "10.0.700", hx.f2739a);
            }
        } catch (Throwable th) {
            nv.c(th, "AeUtil", "loadLib");
        }
    }

    public final boolean b(NaviPoi naviPoi, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviPoi, naviPoi2, travelStrategy.getValue(), 2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute POI");
            return false;
        }
    }

    public final void c(boolean z) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.f(z);
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNaviCore", "setTruckMultipleRouteNaviMode");
        }
    }

    public final boolean b(NaviPoi naviPoi, List<NaviPoi> list, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviPoi, list, naviPoi2, travelStrategy.getValue(), 2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute POI");
            return false;
        }
    }

    public final void c(String str) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.b(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean a(byte[] bArr, NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.a(bArr, naviPoi, naviPoi2, list, i);
        }
        return false;
    }

    public final boolean a(JSONObject jSONObject, NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.a(jSONObject, naviPoi, naviPoi2, list, i);
        }
        return false;
    }

    public final boolean a(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i, int i2, AMapNaviIndependentRouteListener aMapNaviIndependentRouteListener) {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.a(naviPoi, naviPoi2, list, i, i2, aMapNaviIndependentRouteListener);
        }
        return false;
    }

    public final void b(boolean z) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.e(z);
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNaviCore", "setMultipleRouteNaviMode");
        }
    }

    public final boolean a(AMapNaviPath aMapNaviPath, AMapNaviRestrictAreaInfoListener aMapNaviRestrictAreaInfoListener) {
        gs gsVar = this.i;
        if (gsVar == null || aMapNaviPath == null) {
            return false;
        }
        return gsVar.a(aMapNaviPath, aMapNaviRestrictAreaInfoListener);
    }

    public final void b(long j) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.c(j);
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNaviCore", "selectMainPathID");
        }
    }

    public static int a(boolean z, boolean z2, boolean z3, boolean z4) {
        try {
            return ic.a(z, z2, z3, z4);
        } catch (Throwable th) {
            nv.c(th, "AMapNavi", "strategyConvert");
            return 0;
        }
    }

    public final boolean a(String str, boolean z) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "playTTS");
        }
        if (!fz.b(this.e, "tts_custom_able", true)) {
            return false;
        }
        boolean b = fz.b(this.e, "tts_custom_forcible", true);
        SoundInfo soundInfo = new SoundInfo();
        soundInfo.text = str;
        soundInfo.type = IOfflineCompo.Priority.HIGHEST;
        soundInfo.priority = (z && b) ? 1 : -2;
        soundInfo.uId = 0;
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.a(soundInfo);
            return true;
        }
        return false;
    }

    public final void b(ParallelRoadListener parallelRoadListener) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.b(parallelRoadListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "removeParallelRoadListener");
        }
    }

    public final void b(AimlessModeListener aimlessModeListener) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.b(aimlessModeListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "removeAimlessModeListener");
        }
    }

    public final void b(TTSPlayListener tTSPlayListener) {
        try {
            ho hoVar = this.h;
            if (hoVar != null) {
                hoVar.b(tTSPlayListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "removeTTSPlayListener");
        }
    }

    public final boolean a(int i) {
        boolean z = false;
        try {
            if (-1 != q()) {
                return false;
            }
            if (1 == i && !this.d) {
                A();
                n();
            }
            StringBuilder sb = new StringBuilder("action:startNavi,type:");
            sb.append(i - 1);
            gn.a("AMapNavi", sb.toString());
            z = this.i.a(i);
            pj pjVar = new pj(this.e, "navi", "10.0.700", "O004");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("param_long_second", String.valueOf(p()));
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.e);
            return z;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "startNavi");
            return z;
        }
    }

    public final void b(String str) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b(int i, String str, Map<String, String> map) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.b(i, str, map);
        }
    }

    public final void b(int i, String str, String str2, String str3) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.b(i, str, str2, str3);
        }
    }

    public final boolean b(int i, String str, String str2) {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.b(i, str, str2);
        }
        return false;
    }

    public final boolean a(int i, AMapNaviPathGroup aMapNaviPathGroup) {
        boolean z = false;
        try {
            if (-1 != q()) {
                return false;
            }
            if (1 == i && !this.d) {
                A();
                n();
            }
            StringBuilder sb = new StringBuilder("action:startNaviWithPath,type:");
            sb.append(i - 1);
            gn.a("AMapNavi", sb.toString());
            z = this.i.a(i, aMapNaviPathGroup);
            pj pjVar = new pj(this.e, "navi", "10.0.700", "O004");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("param_long_second", String.valueOf(p()));
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.e);
            return z;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "startNaviWithPath");
            return z;
        }
    }

    public final boolean a(List<NaviLatLng> list, List<NaviLatLng> list2, List<NaviLatLng> list3, int i) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(list, list2, list3, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute");
            return false;
        }
    }

    public final boolean a(List<NaviLatLng> list, List<NaviLatLng> list2, int i) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(list, list2, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute1");
            return false;
        }
    }

    public final boolean a(String str, String str2, List<String> list, int i) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(str, str2, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "calculateDriveRoute2");
            return false;
        }
    }

    public final boolean a(String str, List<String> list, int i) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(str, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "calculateDriveRoute3");
            return false;
        }
    }

    public final boolean a(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviPoi, naviPoi2, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute4");
            return false;
        }
    }

    public final void a(AMapCarInfo aMapCarInfo) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(aMapCarInfo);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setCarInfo");
        }
    }

    public final void a(AMapNaviListener aMapNaviListener) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(aMapNaviListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "addAMapNaviListener");
        }
    }

    public final boolean a(long j) {
        try {
            gu guVar = this.g;
            if (guVar == null) {
                return true;
            }
            guVar.a(j);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startGPS");
            return false;
        }
    }

    public final boolean a(NaviLatLng naviLatLng) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviLatLng, 3);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute");
            return false;
        }
    }

    public final boolean a(NaviLatLng naviLatLng, NaviLatLng naviLatLng2) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviLatLng, naviLatLng2, 3);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute");
            return false;
        }
    }

    public final boolean a(NaviPoi naviPoi, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviPoi, naviPoi2, travelStrategy.getValue(), 3);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute POI");
            return false;
        }
    }

    public final boolean a(NaviPoi naviPoi, List<NaviPoi> list, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gn.a("AMapNavi", "action:calculate");
            gs gsVar = this.i;
            if (gsVar != null) {
                return gsVar.a(naviPoi, list, naviPoi2, travelStrategy.getValue(), 3);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute POI");
            return false;
        }
    }

    public final void a(boolean z) {
        try {
            gn.a("AMapNavi", "enableExternalLocation:" + (z ? 1 : 0));
            this.d = z;
            if (z) {
                o();
            } else {
                n();
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNavi", "setIsUseExtraGPSData");
        }
    }

    public final void a(int i, Location location) {
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (GeocodeSearch.GPS.equals(location.getProvider())) {
                aMapLocation.setLocationType(1);
            } else {
                aMapLocation.setLocationType(7);
            }
            Bundle extras = location.getExtras();
            aMapLocation.setLocationDetail(extras != null ? extras.getString("locationDetail") : null);
            if (this.d) {
                a(i, aMapLocation);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setExtraGPSData");
        }
    }

    @Override // com.amap.api.col.p0003nsl.gv
    public final void a(AMapLocation aMapLocation) {
        try {
            if (this.d) {
                return;
            }
            a(2, aMapLocation);
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.d(true);
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNavi", "onLocationChanged");
        }
    }

    @Override // com.amap.api.col.p0003nsl.gv
    public final void a(long j, String str) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(j, str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "onNmeaReceived");
        }
    }

    private void a(int i, AMapLocation aMapLocation) {
        try {
            aMapLocation.toString();
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(i, aMapLocation);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setLocation");
        }
    }

    private boolean a(LocationManager locationManager) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.b) {
            return this.c;
        }
        List<String> allProviders = locationManager.getAllProviders();
        this.c = allProviders != null && allProviders.contains(GeocodeSearch.GPS);
        this.b = true;
        return this.c;
    }

    public final void a(boolean z, boolean z2) {
        try {
            gn.a("AMapNavi", "isUseInternalTTS:" + (z ? 1 : 0));
            hq.f = z;
            hq.g = z2;
            ho hoVar = this.h;
            if (hoVar != null) {
                if (z) {
                    a(hoVar);
                } else {
                    b(hoVar);
                }
            }
        } catch (Throwable th) {
            nv.c(th, "AMapNavi", "setUseInnerVoice");
        }
    }

    public final void a(AMapNaviOnlineCarHailingType aMapNaviOnlineCarHailingType) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(aMapNaviOnlineCarHailingType);
            }
            pj pjVar = new pj(this.e, "navi", "10.0.700", "O007");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_share", String.valueOf(aMapNaviOnlineCarHailingType.getValue()));
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.e);
        } catch (Throwable th) {
            nv.c(th, "AMapNavi", "setAMapNaviOnlineCarHailingType");
        }
    }

    public final void a(String str) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.c(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(ParallelRoadListener parallelRoadListener) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(parallelRoadListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "addParallelRoadListener");
        }
    }

    public final void a(AimlessModeListener aimlessModeListener) {
        try {
            gs gsVar = this.i;
            if (gsVar != null) {
                gsVar.a(aimlessModeListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "addAimlessModeListener");
        }
    }

    public final void a(TTSPlayListener tTSPlayListener) {
        try {
            ho hoVar = this.h;
            if (hoVar != null) {
                hoVar.a(tTSPlayListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNaviCore", "addTTSPlayListener");
        }
    }

    public final void a(int i, String str, Map<String, String> map) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.a(i, str, map);
        }
    }

    public final void a(int i, String str, String str2, String str3) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.a(i, str, str2, str3);
        }
    }

    public final boolean a(int i, String str, String str2) {
        gs gsVar = this.i;
        if (gsVar != null) {
            return gsVar.a(i, str, str2);
        }
        return false;
    }

    public final void a(AMapNaviNetWorkProxy aMapNaviNetWorkProxy) {
        gs gsVar = this.i;
        if (gsVar != null) {
            gsVar.a(aMapNaviNetWorkProxy);
        }
    }
}
