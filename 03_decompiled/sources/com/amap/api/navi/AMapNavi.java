package com.amap.api.navi;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.gl;
import com.amap.api.col.p0003nsl.hq;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.mg;
import com.amap.api.col.p0003nsl.mj;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.col.p0003nsl.mp;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.maps.AMapException;
import com.amap.api.navi.core.network.b;
import com.amap.api.navi.enums.AMapNaviOnlineCarHailingType;
import com.amap.api.navi.enums.NetWorkingProtocol;
import com.amap.api.navi.enums.TravelStrategy;
import com.amap.api.navi.model.AMapCarInfo;
import com.amap.api.navi.model.AMapNaviGuide;
import com.amap.api.navi.model.AMapNaviPath;
import com.amap.api.navi.model.AMapNaviPathGroup;
import com.amap.api.navi.model.AMapTrafficStatus;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.NaviPoi;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNavi {
    private static boolean isConfirmPrivacy = false;
    private static boolean isTravelView = false;
    private static boolean isUseLoc = false;
    private static FullLinkLogCallback mLogCallback = null;
    private static String mNaviLocation = null;
    private static boolean mNaviStarted = false;
    private static volatile AMapNavi singleTon;
    private boolean isServiceAreaEnable = false;
    private gl mINavi;

    private AMapNavi(Context context) {
        this.mINavi = new gl(context);
    }

    public static synchronized void destroy() {
        synchronized (AMapNavi.class) {
            try {
                if (isUseLoc) {
                    return;
                }
                if (singleTon != null) {
                    singleTon.release();
                    singleTon = null;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AMapNavi", "destroy");
            }
        }
    }

    public static String getDeviceId(Context context) {
        return mj.q(context);
    }

    public static FullLinkLogCallback getFullLinkLogCallback() {
        return mLogCallback;
    }

    public static synchronized AMapNavi getInstance(Context context) throws AMapException {
        AMapNavi aMapNavi;
        synchronized (AMapNavi.class) {
            mp a2 = mo.a(context, hx.a());
            if (a2 == null || a2.f2985a != mo.c.SuccessCode) {
                throw new AMapException(a2.b);
            }
            try {
                if (singleTon == null) {
                    singleTon = new AMapNavi(context);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AMapNavi", "getInstance(Context context)");
            }
            aMapNavi = singleTon;
        }
        return aMapNavi;
    }

    public static String getNaviLocation() {
        return mNaviLocation;
    }

    public static String getVersion() {
        return "10.0.700";
    }

    public static boolean isDestroyed() {
        return singleTon == null;
    }

    public static boolean isNaviStarted() {
        return mNaviStarted;
    }

    public static boolean isTtsPlaying() {
        return hq.h;
    }

    public static void occupyLocManager() {
        try {
            isUseLoc = true;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getLocManager");
        }
    }

    private void release() {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.a();
            this.mINavi = null;
        }
    }

    public static void releaseLocManager() {
        try {
            isUseLoc = false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "releaseLocManager");
        }
    }

    public static void setApiKey(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            mg.a(context, str);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setApiKey");
        }
    }

    public static boolean setCustomPosControlEnable(boolean z) {
        try {
            if (singleTon != null) {
                return false;
            }
            hx.b = z;
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "AMapNavi", "setExternalPosControlEnable");
            return false;
        }
    }

    public static void setFullLinkLogCallback(FullLinkLogCallback fullLinkLogCallback) {
        mLogCallback = fullLinkLogCallback;
    }

    public static void setNaviLocation(String str) {
        mNaviLocation = str;
    }

    public static void setNetWorkingProtocol(NetWorkingProtocol netWorkingProtocol) {
        try {
            b.c = netWorkingProtocol;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setNetWorkingProtocol");
        }
    }

    public static void setTtsPlaying(boolean z) {
        hq.i = z;
    }

    public void addAMapNaviListener(AMapNaviListener aMapNaviListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(aMapNaviListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "addAMapNaviListener(AMapNaviListener naviListener)");
        }
    }

    public void addAimlessModeListener(AimlessModeListener aimlessModeListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(aimlessModeListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "addAimlessModeListener");
        }
    }

    public void addParallelRoadListener(ParallelRoadListener parallelRoadListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(parallelRoadListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "addParallelRoadListener");
        }
    }

    public void addTTSPlayListener(TTSPlayListener tTSPlayListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(tTSPlayListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "addTTSPlayListener");
        }
    }

    public boolean calculateDriveRoute(List<NaviLatLng> list, List<NaviLatLng> list2, List<NaviLatLng> list3, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(list, list2, list3, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute(List<NaviLatLng> from, List<NaviLatLng> to,\n                                       List<NaviLatLng> wayPoints, int strategy)");
            return false;
        }
    }

    public boolean calculateEleBikeRoute(NaviLatLng naviLatLng) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.c(naviLatLng);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateEleBikeRoute without start");
            return false;
        }
    }

    public boolean calculateRideRoute(NaviLatLng naviLatLng) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.b(naviLatLng);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute");
            return false;
        }
    }

    public boolean calculateWalkRoute(NaviLatLng naviLatLng) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(naviLatLng);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute");
            return false;
        }
    }

    public void configXMLElementAttrib(int i, String str, Map<String, String> map) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.a(i, str, map);
        }
    }

    public boolean delateCustomXMLElement(int i, String str, String str2) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            return glVar.b(i, str, str2);
        }
        return false;
    }

    public boolean delateCustomXMLElementAttrib(int i, String str, String str2) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            return glVar.a(i, str, str2);
        }
        return false;
    }

    public int getControlMusicVolumeMode() {
        return 0;
    }

    public int getEngineType() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.p();
            }
            return -1;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getEngineType");
            return -1;
        }
    }

    public boolean getIsNaviTravelView() {
        return isTravelView;
    }

    public boolean getIsUseExtraGPSData() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.u();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getIsUseExtraGPSData");
            return false;
        }
    }

    public boolean getIsUseInnerVoice() {
        try {
            if (this.mINavi != null) {
                return gl.v();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getIsUseInnerVoice");
            return false;
        }
    }

    public boolean getListenToVoiceDuringCall() {
        gl glVar = this.mINavi;
        if (glVar != null) {
            return glVar.z();
        }
        return false;
    }

    public List<AMapNaviGuide> getNaviGuideList() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.l();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviGuideList()");
            return null;
        }
    }

    public AMapNaviPath getNaviPath() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.j();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviPath()");
            return null;
        }
    }

    public HashMap<Integer, AMapNaviPath> getNaviPaths() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.k();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviPaths()");
            return null;
        }
    }

    public NaviSetting getNaviSetting() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.m();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviSetting");
            return null;
        }
    }

    public int getNaviType() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.q();
            }
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getNaviType");
            return 0;
        }
    }

    public String getPushDataNaviVersion() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.d();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getRoutegSdkVersion");
            return null;
        }
    }

    public boolean getRestrictareaInfo(AMapNaviPath aMapNaviPath, AMapNaviRestrictAreaInfoListener aMapNaviRestrictAreaInfoListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(aMapNaviPath, aMapNaviRestrictAreaInfoListener);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public String getRouteSdkVersion() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.c();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getRoutegSdkVersion");
            return null;
        }
    }

    public String getRouteVersion() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.b();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getRouteVersion");
            return null;
        }
    }

    public boolean getServiceAreaDetailsEnable() {
        return this.isServiceAreaEnable;
    }

    public List<AMapTrafficStatus> getTrafficStatuses(int i, int i2) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.i();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "getTrafficStatuses(int startPos, int distance) ");
            return null;
        }
    }

    public boolean independentCalculateRoute(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i, int i2, AMapNaviIndependentRouteListener aMapNaviIndependentRouteListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(naviPoi, naviPoi2, list, i, i2, aMapNaviIndependentRouteListener);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "independentCalculateRoute");
            return false;
        }
    }

    public void insertXMLElement(int i, String str, Map<String, String> map) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.b(i, str, map);
        }
    }

    public boolean isGpsReady() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.s();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "isGpsReady");
            return false;
        }
    }

    public void pauseNavi() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.e();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "pauseNavi()");
        }
    }

    public boolean playTTS(String str, boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(str, z);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "playTTS");
            return false;
        }
    }

    public boolean pushDriveRouteWithData(byte[] bArr, NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(bArr, naviPoi, naviPoi2, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "pushDriveRouteWithData");
            return false;
        }
    }

    public boolean pushRouteGuideWithData(JSONObject jSONObject, NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(jSONObject, naviPoi, naviPoi2, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "pushDriveRouteWithData");
            return false;
        }
    }

    public boolean reCalculateRoute(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.c(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "reCalculateRoute(int strategy)");
            return false;
        }
    }

    public boolean readNaviInfo() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.h();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "readNaviInfo() ");
            return false;
        }
    }

    public boolean readTrafficInfo(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.b(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "readTrafficInfo(int frontDistance)");
            return false;
        }
    }

    public void refreshNaviInfo() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.y();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "refreshNaviInfo");
        }
    }

    public void removeAMapNaviListener(AMapNaviListener aMapNaviListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.b(aMapNaviListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "removeAMapNaviListener(AMapNaviListener naviListener)");
        }
    }

    public void removeAimlessModeListener(AimlessModeListener aimlessModeListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.b(aimlessModeListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "removeAimlessModeListener");
        }
    }

    public void removeParallelRoadListener(ParallelRoadListener parallelRoadListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.b(parallelRoadListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "removeParallelRoadListener");
        }
    }

    public void removeTTSPlayListener(TTSPlayListener tTSPlayListener) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.b(tTSPlayListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "removeTTSPlayListener");
        }
    }

    public void resumeNavi() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.g();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "resumeNavi()");
        }
    }

    public void selectMainPathID(long j) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.b(j);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "selectMainPathID");
        }
    }

    public boolean selectRouteId(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.h(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "selectRouteId");
            return false;
        }
    }

    public void setAMapNaviOnlineCarHailingType(AMapNaviOnlineCarHailingType aMapNaviOnlineCarHailingType) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(aMapNaviOnlineCarHailingType);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setAMapNaviOnlineCarHailingType");
        }
    }

    public boolean setBroadcastMode(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.i(i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setBroadcastMode");
            return false;
        }
    }

    public void setCPOrderId(String str) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.f(str);
        }
    }

    public void setCPProduct(String str) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.e(str);
        }
    }

    public void setCameraInfoUpdateEnabled(boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.g(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "AMapNavi", "setCameraInfoUpdateEnabled");
        }
    }

    public void setCarInfo(AMapCarInfo aMapCarInfo) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(aMapCarInfo);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setCarInfo");
        }
    }

    public void setConnectionTimeout(int i) {
        try {
            if (this.mINavi != null) {
                gl.f(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setConnectionTimeout");
        }
    }

    public void setControlMusicVolumeMode(int i) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.k(i);
        }
    }

    public void setCustomPosControlConfig(String str) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "AMapNavi", "setExternalPosControlConfig");
        }
    }

    public void setEmulatorNaviSpeed(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.d(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setEmulatorNaviSpeed(int speed)");
        }
    }

    public void setExtraGPSData(int i, Location location) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(i, location);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setExtraGPSData");
        }
    }

    public void setGpsWeakDetecedInterval(long j) {
    }

    public void setInnerOptRecordEnable(String str) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.g(str);
        }
    }

    public void setIsNaviTravelView(boolean z) {
        isTravelView = z;
    }

    public void setIsOpenTrafficLight(String str) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.h(str);
        }
    }

    public void setIsUseExtraGPSData(boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setIsUseExtraGPSData");
        }
    }

    public void setLabelId(String str) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.c(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setListenToVoiceDuringCall(boolean z) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.h(z);
        }
    }

    public void setMultipleRouteNaviMode(boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.b(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setMultipleRouteNaviMode");
        }
    }

    public void setNaviNetworkProxy(AMapNaviNetWorkProxy aMapNaviNetWorkProxy) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.a(aMapNaviNetWorkProxy);
        }
    }

    public void setOnlineCarHailingXML(String str) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.b(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setSCTXPassangerAdiu(String str) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.d(str);
        }
    }

    public void setServiceAreaDetailsEnable(boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.d(z);
                this.isServiceAreaEnable = z;
            }
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "AMapNavi", "setServiceAreaDetailsEnable");
        }
    }

    public void setShareBizScene(boolean z) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.i(z);
        }
    }

    public void setSoTimeout(int i) {
        try {
            if (this.mINavi != null) {
                gl.g(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setSoTimeout");
        }
    }

    public void setTrafficInfoUpdateEnabled(boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.f(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "AMapNavi", "setTrafficInfoUpdateEnabled");
        }
    }

    public void setTrafficSignalEnable(boolean z) {
    }

    public void setTrafficStatusUpdateEnabled(boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.e(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "AMapNavi", "setTrafficStatusUpdateEnabled");
        }
    }

    public void setTruckMultipleRouteNaviMode(boolean z) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.c(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setTruckMultipleRouteNaviMode");
        }
    }

    public void setUseInnerVoice(boolean z) {
        try {
            setUseInnerVoice(z, false);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setUseInnerVoice");
        }
    }

    public void startAimlessMode(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.e(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startAimlessMode");
        }
    }

    public boolean startGPS() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.n();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startGPS");
            return false;
        }
    }

    public boolean startNavi(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar == null) {
                return false;
            }
            if (i == 1) {
                mNaviStarted = true;
            }
            return glVar.a(i);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startNavi(naviType)");
            return false;
        }
    }

    public boolean startNaviWithPath(int i, AMapNaviPathGroup aMapNaviPathGroup) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(i, aMapNaviPathGroup);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startNaviWithPath");
            return false;
        }
    }

    public void startSpeak() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.x();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startSpeaking");
        }
    }

    public void stopAimlessMode() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.r();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "stopAimlessMode");
        }
    }

    public boolean stopGPS() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.o();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "stopGPS");
            return false;
        }
    }

    public void stopNavi() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                mNaviStarted = false;
                glVar.f();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "stopNavi();");
        }
    }

    public void stopSpeak() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.w();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "stopSpeaking");
        }
    }

    public int strategyConvert(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        try {
            if (this.mINavi != null) {
                return gl.a(z, z2, z3, z4);
            }
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "strategyConvert");
            return 0;
        }
    }

    public void switchParallelRoad() {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.t();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "switchParallelRoad");
        }
    }

    public void configXMLElementAttrib(int i, String str, String str2, String str3) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.a(i, str, str2, str3);
        }
    }

    public void insertXMLElement(int i, String str, String str2, String str3) {
        gl glVar = this.mINavi;
        if (glVar != null) {
            glVar.b(i, str, str2, str3);
        }
    }

    public void setUseInnerVoice(boolean z, boolean z2) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.a(z, z2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "setUseInnerVoice1");
        }
    }

    public boolean calculateDriveRoute(List<NaviLatLng> list, List<NaviLatLng> list2, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(list, list2, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute(java.navi.List<NaviLatLng> to,\n                                       java.navi.List<NaviLatLng> wayPoints, int strategy)");
            return false;
        }
    }

    public boolean calculateEleBikeRoute(NaviLatLng naviLatLng, NaviLatLng naviLatLng2) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.c(naviLatLng, naviLatLng2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateEleBikeRoute");
            return false;
        }
    }

    public boolean calculateRideRoute(NaviLatLng naviLatLng, NaviLatLng naviLatLng2) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.b(naviLatLng, naviLatLng2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute");
            return false;
        }
    }

    public boolean calculateWalkRoute(NaviLatLng naviLatLng, NaviLatLng naviLatLng2) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(naviLatLng, naviLatLng2);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute");
            return false;
        }
    }

    public boolean startGPS(long j, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(j);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startGPS");
            return false;
        }
    }

    public void switchParallelRoad(int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                glVar.j(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "switchParallelRoad");
        }
    }

    public boolean calculateDriveRoute(String str, String str2, List<String> list, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(str, str2, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute_Poi");
            return false;
        }
    }

    public boolean calculateEleBikeRoute(NaviPoi naviPoi, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.c(naviPoi, naviPoi2, travelStrategy);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateEleBikeRoute POI");
            return false;
        }
    }

    public boolean calculateRideRoute(NaviPoi naviPoi, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.b(naviPoi, naviPoi2, travelStrategy);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute POI");
            return false;
        }
    }

    public boolean calculateWalkRoute(NaviPoi naviPoi, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(naviPoi, naviPoi2, travelStrategy);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute POI");
            return false;
        }
    }

    public boolean startGPS(long j) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(j);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "startGPS");
            return false;
        }
    }

    public boolean calculateDriveRoute(String str, List<String> list, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(str, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute_Poi1");
            return false;
        }
    }

    public boolean calculateRideRoute(NaviPoi naviPoi, List<NaviPoi> list, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.b(naviPoi, list, naviPoi2, travelStrategy);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateRideRoute POI");
            return false;
        }
    }

    public boolean calculateWalkRoute(NaviPoi naviPoi, List<NaviPoi> list, NaviPoi naviPoi2, TravelStrategy travelStrategy) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(naviPoi, list, naviPoi2, travelStrategy);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateWalkRoute POI");
            return false;
        }
    }

    public boolean calculateDriveRoute(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        try {
            gl glVar = this.mINavi;
            if (glVar != null) {
                return glVar.a(naviPoi, naviPoi2, list, i);
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapNavi", "calculateDriveRoute_Poi2");
            return false;
        }
    }
}
