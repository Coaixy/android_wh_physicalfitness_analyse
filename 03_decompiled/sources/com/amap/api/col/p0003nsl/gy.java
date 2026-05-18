package com.amap.api.col.p0003nsl;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.col.p0003nsl.fk;
import com.amap.api.col.p0003nsl.fo;
import com.amap.api.navi.AMapNaviDriveListener;
import com.amap.api.navi.AMapNaviListener;
import com.amap.api.navi.AMapNaviTravelListener;
import com.amap.api.navi.AimlessModeListener;
import com.amap.api.navi.MyNaviListener;
import com.amap.api.navi.ParallelRoadListener;
import com.amap.api.navi.enums.AMapNaviParallelRoadStatus;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapLaneInfo;
import com.amap.api.navi.model.AMapModelCross;
import com.amap.api.navi.model.AMapNaviCameraInfo;
import com.amap.api.navi.model.AMapNaviCross;
import com.amap.api.navi.model.AMapNaviDriveComfort;
import com.amap.api.navi.model.AMapNaviDriveEvent;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviRouteNotifyData;
import com.amap.api.navi.model.AMapNaviTrafficFacilityInfo;
import com.amap.api.navi.model.AMapServiceAreaInfo;
import com.amap.api.navi.model.AimLessModeCongestionInfo;
import com.amap.api.navi.model.AimLessModeStat;
import com.amap.api.navi.model.InnerNaviInfo;
import com.amap.api.navi.model.NaviCongestionInfo;
import com.amap.api.navi.model.NaviInfo;
import com.amap.api.navi.model.NaviPath;
import com.autonavi.ae.pos.LocParallelRoads;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gy extends Handler {
    private static volatile gy b;

    /* renamed from: a, reason: collision with root package name */
    int f2691a;
    private final List<AMapNaviListener> c;
    private final List<ParallelRoadListener> d;
    private final List<AimlessModeListener> e;
    private final List<Object> f;
    private final List<gp> g;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public Object f2692a;
        public Object b;
        public Object c;
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public fo.a f2693a;
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public fo.a f2694a;
    }

    private gy() {
        super(Looper.getMainLooper());
        this.f2691a = hc.STRONG.a();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    public static synchronized gy a() {
        gy gyVar;
        synchronized (gy.class) {
            try {
                if (b == null) {
                    b = new gy();
                }
                gyVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gyVar;
    }

    public final void b(AMapNaviListener aMapNaviListener) {
        this.c.remove(aMapNaviListener);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            Object obj = message.obj;
            switch (message.what) {
                case 1:
                    NaviInfo naviInfo = (NaviInfo) obj;
                    Iterator<AMapNaviListener> it = this.c.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().onNaviInfoUpdate(naviInfo);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    return;
                case 2:
                    AMapNaviCross aMapNaviCross = (AMapNaviCross) obj;
                    Iterator<AMapNaviListener> it2 = this.c.iterator();
                    while (it2.hasNext()) {
                        try {
                            it2.next().showCross(aMapNaviCross);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    return;
                case 3:
                    Iterator<AMapNaviListener> it3 = this.c.iterator();
                    while (it3.hasNext()) {
                        try {
                            it3.next().hideCross();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    return;
                case 4:
                    a aVar = (a) obj;
                    byte[] bArr = (byte[]) aVar.f2692a;
                    byte[] bArr2 = (byte[]) aVar.b;
                    AMapLaneInfo[] aMapLaneInfoArr = (AMapLaneInfo[]) aVar.c;
                    Iterator<AMapNaviListener> it4 = this.c.iterator();
                    while (it4.hasNext()) {
                        try {
                            it4.next().showLaneInfo(aMapLaneInfoArr, bArr, bArr2);
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                    return;
                case 5:
                    Iterator<AMapNaviListener> it5 = this.c.iterator();
                    while (it5.hasNext()) {
                        try {
                            it5.next().hideLaneInfo();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                    return;
                case 6:
                    LocParallelRoads locParallelRoads = (LocParallelRoads) obj;
                    AMapNaviParallelRoadStatus aMapNaviParallelRoadStatus = new AMapNaviParallelRoadStatus();
                    aMapNaviParallelRoadStatus.setStatus(0);
                    aMapNaviParallelRoadStatus.setmParallelRoadStatusFlag(locParallelRoads.nFlag);
                    aMapNaviParallelRoadStatus.setmElevatedRoadStatusFlag(locParallelRoads.hwFlag);
                    int i = locParallelRoads.nFlag;
                    Iterator<AMapNaviListener> it6 = this.c.iterator();
                    while (it6.hasNext()) {
                        try {
                            it6.next().notifyParallelRoad(i);
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    Iterator<ParallelRoadListener> it7 = this.d.iterator();
                    while (it7.hasNext()) {
                        try {
                            it7.next().notifyParallelRoad(aMapNaviParallelRoadStatus);
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    return;
                case 7:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 21:
                case 33:
                case 45:
                case 46:
                case 48:
                case 49:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 62:
                default:
                    return;
                case 8:
                    AMapServiceAreaInfo[] aMapServiceAreaInfoArr = (AMapServiceAreaInfo[]) obj;
                    Iterator<AMapNaviListener> it8 = this.c.iterator();
                    while (it8.hasNext()) {
                        try {
                            it8.next().onServiceAreaUpdate(aMapServiceAreaInfoArr);
                        } catch (Throwable th8) {
                            th8.printStackTrace();
                        }
                    }
                    return;
                case 9:
                    int intValue = ((Integer) obj).intValue();
                    if (intValue == 2) {
                        Iterator<AMapNaviListener> it9 = this.c.iterator();
                        while (it9.hasNext()) {
                            try {
                                it9.next().onEndEmulatorNavi();
                            } catch (Throwable th9) {
                                th9.printStackTrace();
                            }
                        }
                        return;
                    }
                    if (intValue == 1) {
                        Iterator<AMapNaviListener> it10 = this.c.iterator();
                        while (it10.hasNext()) {
                            try {
                                it10.next().onArriveDestination();
                            } catch (Throwable th10) {
                                th10.printStackTrace();
                            }
                        }
                        return;
                    }
                    return;
                case 10:
                    int intValue2 = ((Integer) obj).intValue();
                    Iterator<AMapNaviListener> it11 = this.c.iterator();
                    while (it11.hasNext()) {
                        try {
                            it11.next().onArrivedWayPoint(intValue2);
                        } catch (Throwable th11) {
                            th11.printStackTrace();
                        }
                    }
                    return;
                case 11:
                    AMapNaviCameraInfo[] aMapNaviCameraInfoArr = (AMapNaviCameraInfo[]) obj;
                    Iterator<AMapNaviListener> it12 = this.c.iterator();
                    while (it12.hasNext()) {
                        try {
                            it12.next().updateCameraInfo(aMapNaviCameraInfoArr);
                        } catch (Throwable th12) {
                            th12.printStackTrace();
                        }
                    }
                    return;
                case 17:
                    String str = (String) obj;
                    int i2 = message.arg1;
                    for (AMapNaviListener aMapNaviListener : this.c) {
                        try {
                            if (!hq.f || hq.g) {
                                aMapNaviListener.onGetNavigationText(str);
                                aMapNaviListener.onGetNavigationText(i2, str);
                            } else if (aMapNaviListener instanceof ho) {
                                aMapNaviListener.onGetNavigationText(i2, str);
                            }
                        } catch (Throwable th13) {
                            th13.printStackTrace();
                        }
                    }
                    return;
                case 18:
                    AMapNaviTrafficFacilityInfo[] aMapNaviTrafficFacilityInfoArr = obj != null ? (AMapNaviTrafficFacilityInfo[]) obj : null;
                    for (AMapNaviListener aMapNaviListener2 : this.c) {
                        try {
                            aMapNaviListener2.OnUpdateTrafficFacility(aMapNaviTrafficFacilityInfoArr);
                            if (aMapNaviTrafficFacilityInfoArr != null && aMapNaviTrafficFacilityInfoArr.length > 0) {
                                aMapNaviListener2.OnUpdateTrafficFacility(aMapNaviTrafficFacilityInfoArr[0]);
                            }
                        } catch (Throwable th14) {
                            th14.printStackTrace();
                        }
                    }
                    Iterator<AimlessModeListener> it13 = this.e.iterator();
                    while (it13.hasNext()) {
                        try {
                            it13.next().onUpdateTrafficFacility(aMapNaviTrafficFacilityInfoArr);
                        } catch (Throwable th15) {
                            th15.printStackTrace();
                        }
                    }
                    return;
                case 19:
                    AimLessModeStat aimLessModeStat = (AimLessModeStat) obj;
                    Iterator<AMapNaviListener> it14 = this.c.iterator();
                    while (it14.hasNext()) {
                        try {
                            it14.next().updateAimlessModeStatistics(aimLessModeStat);
                        } catch (Throwable th16) {
                            th16.printStackTrace();
                        }
                    }
                    Iterator<AimlessModeListener> it15 = this.e.iterator();
                    while (it15.hasNext()) {
                        try {
                            it15.next().updateAimlessModeStatistics(aimLessModeStat);
                        } catch (Throwable th17) {
                            th17.printStackTrace();
                        }
                    }
                    return;
                case 20:
                    AimLessModeCongestionInfo aimLessModeCongestionInfo = obj != null ? (AimLessModeCongestionInfo) obj : null;
                    Iterator<AMapNaviListener> it16 = this.c.iterator();
                    while (it16.hasNext()) {
                        try {
                            it16.next().updateAimlessModeCongestionInfo(aimLessModeCongestionInfo);
                        } catch (Throwable th18) {
                            th18.printStackTrace();
                        }
                    }
                    Iterator<AimlessModeListener> it17 = this.e.iterator();
                    while (it17.hasNext()) {
                        try {
                            it17.next().updateAimlessModeCongestionInfo(aimLessModeCongestionInfo);
                        } catch (Throwable th19) {
                            th19.printStackTrace();
                        }
                    }
                    return;
                case 22:
                    AMapNaviLocation aMapNaviLocation = (AMapNaviLocation) obj;
                    Iterator<AMapNaviListener> it18 = this.c.iterator();
                    while (it18.hasNext()) {
                        try {
                            it18.next().onLocationChange(aMapNaviLocation);
                        } catch (Throwable th20) {
                            th20.printStackTrace();
                        }
                    }
                    return;
                case 23:
                    int intValue3 = ((Integer) obj).intValue();
                    Iterator<AMapNaviListener> it19 = this.c.iterator();
                    while (it19.hasNext()) {
                        try {
                            it19.next().onPlayRing(intValue3);
                        } catch (Throwable th21) {
                            th21.printStackTrace();
                        }
                    }
                    return;
                case 24:
                    AMapModelCross aMapModelCross = (AMapModelCross) obj;
                    Iterator<AMapNaviListener> it20 = this.c.iterator();
                    while (it20.hasNext()) {
                        try {
                            it20.next().showModeCross(aMapModelCross);
                        } catch (Throwable th22) {
                            th22.printStackTrace();
                        }
                    }
                    return;
                case 25:
                    Iterator<AMapNaviListener> it21 = this.c.iterator();
                    while (it21.hasNext()) {
                        try {
                            it21.next().hideModeCross();
                        } catch (Throwable th23) {
                            th23.printStackTrace();
                        }
                    }
                    return;
                case 26:
                    int intValue4 = ((Integer) obj).intValue();
                    Iterator<AMapNaviListener> it22 = this.c.iterator();
                    while (it22.hasNext()) {
                        try {
                            it22.next().onStartNavi(intValue4);
                        } catch (Throwable th24) {
                            th24.printStackTrace();
                        }
                    }
                    return;
                case 27:
                    InnerNaviInfo innerNaviInfo = (InnerNaviInfo) obj;
                    for (AMapNaviListener aMapNaviListener3 : this.c) {
                        try {
                            if (aMapNaviListener3 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener3).onInnerNaviInfoUpdate(innerNaviInfo);
                            }
                        } catch (Throwable th25) {
                            th25.printStackTrace();
                        }
                    }
                    return;
                case 28:
                    int[] iArr = (int[]) obj;
                    Iterator<AMapNaviListener> it23 = this.c.iterator();
                    while (it23.hasNext()) {
                        try {
                            it23.next().onCalculateRouteSuccess(iArr);
                        } catch (Throwable th26) {
                            th26.printStackTrace();
                        }
                    }
                    return;
                case 29:
                    int intValue5 = ((Integer) obj).intValue();
                    Iterator<AMapNaviListener> it24 = this.c.iterator();
                    while (it24.hasNext()) {
                        try {
                            it24.next().onCalculateRouteFailure(intValue5);
                        } catch (Throwable th27) {
                            th27.printStackTrace();
                        }
                    }
                    return;
                case 30:
                    Iterator<AMapNaviListener> it25 = this.c.iterator();
                    while (it25.hasNext()) {
                        try {
                            it25.next().onReCalculateRouteForYaw();
                        } catch (Throwable th28) {
                            th28.printStackTrace();
                        }
                    }
                    return;
                case 31:
                    Iterator<AMapNaviListener> it26 = this.c.iterator();
                    while (it26.hasNext()) {
                        try {
                            it26.next().onReCalculateRouteForTrafficJam();
                        } catch (Throwable th29) {
                            th29.printStackTrace();
                        }
                    }
                    return;
                case 32:
                    Iterator<AMapNaviListener> it27 = this.c.iterator();
                    while (it27.hasNext()) {
                        try {
                            it27.next().onInitNaviSuccess();
                        } catch (Throwable th30) {
                            th30.printStackTrace();
                        }
                    }
                    return;
                case 34:
                    Iterator<AMapNaviListener> it28 = this.c.iterator();
                    while (it28.hasNext()) {
                        try {
                            it28.next().onInitNaviFailure();
                        } catch (Throwable th31) {
                            th31.printStackTrace();
                        }
                    }
                    return;
                case 35:
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    Iterator<AMapNaviListener> it29 = this.c.iterator();
                    while (it29.hasNext()) {
                        try {
                            it29.next().onGpsOpenStatus(booleanValue);
                        } catch (Throwable th32) {
                            th32.printStackTrace();
                        }
                    }
                    return;
                case 36:
                    this.f2691a = ((Integer) obj).intValue();
                    for (AMapNaviListener aMapNaviListener4 : this.c) {
                        try {
                            if (aMapNaviListener4 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener4).onUpdateGpsSignalStrength(this.f2691a);
                            }
                            aMapNaviListener4.onGpsSignalWeak(this.f2691a != hc.STRONG.a());
                        } catch (Throwable th33) {
                            th33.printStackTrace();
                        }
                    }
                    return;
                case 37:
                    a aVar2 = (a) obj;
                    AMapNaviCameraInfo aMapNaviCameraInfo = (AMapNaviCameraInfo) aVar2.f2692a;
                    AMapNaviCameraInfo aMapNaviCameraInfo2 = (AMapNaviCameraInfo) aVar2.b;
                    int parseInt = Integer.parseInt(aVar2.c.toString());
                    Iterator<AMapNaviListener> it30 = this.c.iterator();
                    while (it30.hasNext()) {
                        try {
                            it30.next().updateIntervalCameraInfo(aMapNaviCameraInfo, aMapNaviCameraInfo2, parseInt);
                        } catch (Throwable th34) {
                            th34.printStackTrace();
                        }
                    }
                    return;
                case 38:
                    for (AMapNaviListener aMapNaviListener5 : this.c) {
                        try {
                            if (aMapNaviListener5 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener5).onStopNavi();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    return;
                case 39:
                    Iterator<AMapNaviListener> it31 = this.c.iterator();
                    while (it31.hasNext()) {
                        try {
                            it31.next().showLaneInfo((AMapLaneInfo) obj);
                        } catch (Throwable th35) {
                            th35.printStackTrace();
                        }
                    }
                    return;
                case 40:
                    AMapCalcRouteResult aMapCalcRouteResult = (AMapCalcRouteResult) obj;
                    Iterator<AMapNaviListener> it32 = this.c.iterator();
                    while (it32.hasNext()) {
                        try {
                            it32.next().onCalculateRouteSuccess(aMapCalcRouteResult);
                        } catch (Throwable th36) {
                            th36.printStackTrace();
                        }
                    }
                    return;
                case 41:
                    AMapCalcRouteResult aMapCalcRouteResult2 = (AMapCalcRouteResult) obj;
                    Iterator<AMapNaviListener> it33 = this.c.iterator();
                    while (it33.hasNext()) {
                        try {
                            it33.next().onCalculateRouteFailure(aMapCalcRouteResult2);
                        } catch (Throwable th37) {
                            th37.printStackTrace();
                        }
                    }
                    return;
                case 42:
                    NaviCongestionInfo naviCongestionInfo = (NaviCongestionInfo) obj;
                    for (AMapNaviListener aMapNaviListener6 : this.c) {
                        try {
                            if (aMapNaviListener6 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener6).onUpdateTmcStatus(naviCongestionInfo);
                            }
                        } catch (Throwable th38) {
                            th38.printStackTrace();
                        }
                    }
                    return;
                case 43:
                    int intValue6 = ((Integer) obj).intValue();
                    for (AMapNaviListener aMapNaviListener7 : this.c) {
                        try {
                            if (aMapNaviListener7 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener7).onSelectRouteId(intValue6);
                            }
                        } catch (Throwable th39) {
                            th39.printStackTrace();
                        }
                    }
                    return;
                case 44:
                    AMapNaviRouteNotifyData aMapNaviRouteNotifyData = (AMapNaviRouteNotifyData) obj;
                    Iterator<AMapNaviListener> it34 = this.c.iterator();
                    while (it34.hasNext()) {
                        try {
                            it34.next().onNaviRouteNotify(aMapNaviRouteNotifyData);
                        } catch (Throwable th40) {
                            th40.printStackTrace();
                        }
                    }
                    return;
                case 47:
                    NaviPath[] naviPathArr = obj != null ? (NaviPath[]) obj : null;
                    for (AMapNaviListener aMapNaviListener8 : this.c) {
                        try {
                            if (aMapNaviListener8 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener8).updateBackupPath(naviPathArr);
                            }
                        } catch (Throwable th41) {
                            th41.printStackTrace();
                        }
                    }
                    return;
                case 50:
                    Bundle bundle = (Bundle) obj;
                    long j = bundle.getLong("newPathID", 0L);
                    long j2 = bundle.getLong("oldPathID", 0L);
                    int i3 = bundle.getInt("saveTime", 0);
                    String string = bundle.getString("roadName", "");
                    for (AMapNaviListener aMapNaviListener9 : this.c) {
                        try {
                            if (aMapNaviListener9 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener9).onSuggestChangePath(j, j2, i3, string);
                            }
                        } catch (Throwable th42) {
                            th42.printStackTrace();
                        }
                    }
                    return;
                case 51:
                    fk.a aVar3 = (fk.a) obj;
                    if (aVar3 != null) {
                        aVar3.a(message.arg1 == 1000 ? message.getData().getParcelableArrayList("result") : null, message.arg1);
                        return;
                    }
                    return;
                case 52:
                    int i4 = message.arg1;
                    if (i4 == 600) {
                        return;
                    } else {
                        if (i4 == 602) {
                            return;
                        }
                        return;
                    }
                case 60:
                    InnerNaviInfo[] innerNaviInfoArr = (InnerNaviInfo[]) obj;
                    for (AMapNaviListener aMapNaviListener10 : this.c) {
                        try {
                            if (aMapNaviListener10 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener10).onInnerNaviInfoUpdate(innerNaviInfoArr);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    return;
                case 61:
                    for (AMapNaviListener aMapNaviListener11 : this.c) {
                        try {
                            if (aMapNaviListener11 instanceof MyNaviListener) {
                                ((MyNaviListener) aMapNaviListener11).onUpdateNaviPath();
                            }
                        } catch (Throwable th43) {
                            th43.printStackTrace();
                        }
                    }
                    return;
                case 63:
                    Iterator<AMapNaviListener> it35 = this.c.iterator();
                    while (it35.hasNext()) {
                        try {
                            it35.next().onTrafficStatusUpdate();
                        } catch (Throwable th44) {
                            th44.printStackTrace();
                        }
                    }
                    return;
                case 64:
                    AMapNaviTrafficFacilityInfo[] aMapNaviTrafficFacilityInfoArr2 = obj != null ? (AMapNaviTrafficFacilityInfo[]) obj : null;
                    Iterator<AimlessModeListener> it36 = this.e.iterator();
                    while (it36.hasNext()) {
                        try {
                            it36.next().onUpdateAimlessModeElecCameraInfo(aMapNaviTrafficFacilityInfoArr2);
                        } catch (Throwable th45) {
                            th45.printStackTrace();
                        }
                    }
                    return;
                case 65:
                    Iterator<Object> it37 = this.f.iterator();
                    while (it37.hasNext()) {
                        it37.next();
                    }
                    return;
                case 66:
                    int intValue7 = ((Integer) obj).intValue();
                    for (AMapNaviListener aMapNaviListener12 : this.c) {
                        try {
                            if (aMapNaviListener12 instanceof AMapNaviTravelListener) {
                                ((AMapNaviTravelListener) aMapNaviListener12).onArrivedTravelWayPoint(intValue7);
                            }
                        } catch (Throwable th46) {
                            th46.printStackTrace();
                        }
                    }
                    return;
                case 67:
                    for (AMapNaviListener aMapNaviListener13 : this.c) {
                        try {
                            if (aMapNaviListener13 instanceof AMapNaviDriveListener) {
                                ((AMapNaviDriveListener) aMapNaviListener13).onUpdateDriveEvent((AMapNaviDriveEvent) obj);
                            }
                        } catch (Throwable th47) {
                            th47.printStackTrace();
                        }
                    }
                    return;
                case 68:
                    for (AMapNaviListener aMapNaviListener14 : this.c) {
                        try {
                            if (aMapNaviListener14 instanceof AMapNaviDriveListener) {
                                ((AMapNaviDriveListener) aMapNaviListener14).onUpdateDriveComfort((AMapNaviDriveComfort) obj);
                            }
                        } catch (Throwable th48) {
                            th48.printStackTrace();
                        }
                    }
                    return;
                case 69:
                    for (AMapNaviListener aMapNaviListener15 : this.c) {
                        try {
                            if (aMapNaviListener15 instanceof AMapNaviDriveListener) {
                                ((AMapNaviDriveListener) aMapNaviListener15).onUpdateNaviSpeedLimitSection(((Integer) obj).intValue());
                            }
                        } catch (Throwable th49) {
                            th49.printStackTrace();
                        }
                    }
                    return;
            }
        } catch (Throwable th50) {
            th50.printStackTrace();
            nv.c(th50, "MessageDispatcher", "handleMessage()");
        }
        th50.printStackTrace();
        nv.c(th50, "MessageDispatcher", "handleMessage()");
    }

    public final void b(ParallelRoadListener parallelRoadListener) {
        this.d.remove(parallelRoadListener);
    }

    public final void b(AimlessModeListener aimlessModeListener) {
        this.e.remove(aimlessModeListener);
    }

    public final void a(AMapNaviListener aMapNaviListener) {
        if (this.c.contains(aMapNaviListener) || aMapNaviListener == null) {
            return;
        }
        this.c.add(aMapNaviListener);
    }

    public final void b(gp gpVar) {
        this.g.remove(gpVar);
    }

    public final void b() {
        try {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            removeCallbacksAndMessages(null);
            b = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void a(ParallelRoadListener parallelRoadListener) {
        if (this.d.contains(parallelRoadListener) || parallelRoadListener == null) {
            return;
        }
        this.d.add(parallelRoadListener);
    }

    public final void a(AimlessModeListener aimlessModeListener) {
        if (this.e.contains(aimlessModeListener) || aimlessModeListener == null) {
            return;
        }
        this.e.add(aimlessModeListener);
    }

    public final void a(gp gpVar) {
        if (this.g.contains(gpVar)) {
            return;
        }
        this.g.add(gpVar);
    }
}
