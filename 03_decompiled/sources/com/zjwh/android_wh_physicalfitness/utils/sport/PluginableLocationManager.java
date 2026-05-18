package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.database.LapsBean;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.AnalysisAware;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FaceCheckAware;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.GeoFenceAware;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.RunContext;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.TipDismissAware;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IRunLocationControl;
import com.zjwh.sw.sport.SportJniUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 _2\u00020\u0001:\u0001_B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J(\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0002J\b\u0010!\u001a\u00020\u0015H\u0002J\b\u0010\"\u001a\u00020\u0011H\u0002J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%H\u0002Jº\u0001\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020.2\u0006\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u00010+2\u0006\u00108\u001a\u00020\f2\b\u00109\u001a\u0004\u0018\u00010+2\b\u0010:\u001a\u0004\u0018\u00010+2\b\u0010;\u001a\u0004\u0018\u00010+2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u0018H\u0016J\b\u0010>\u001a\u00020\u0011H\u0016J \u0010?\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u001bH\u0002J\u0010\u0010C\u001a\u00020\u00112\u0006\u0010D\u001a\u00020EH\u0016J \u0001\u0010F\u001a\u00020%2\u0006\u0010'\u001a\u00020\f2\u0006\u0010G\u001a\u00020\u00182\u0006\u0010H\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020.2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020.2\u0006\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u00182\u0006\u0010I\u001a\u00020\f2\b\u00109\u001a\u0004\u0018\u00010+2\b\u0010:\u001a\u0004\u0018\u00010+2\b\u0010;\u001a\u0004\u0018\u00010+2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u0018H\u0002J\u0010\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u001bH\u0002J\b\u0010L\u001a\u00020\u0011H\u0016J\u0010\u0010M\u001a\u00020\u00112\u0006\u0010N\u001a\u00020OH\u0016J\u0010\u0010P\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\fH\u0016J\u0012\u0010R\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010TH\u0016J\b\u0010U\u001a\u00020\u0011H\u0016J\u0010\u0010V\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010W\u001a\u00020\u0011H\u0016J\u0012\u0010X\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010YH\u0016J\u0010\u0010Z\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0016J\b\u0010[\u001a\u00020\u0011H\u0016J\b\u0010\\\u001a\u00020\u0011H\u0016J\b\u0010]\u001a\u00020\u0011H\u0016J\b\u0010^\u001a\u00020\u0011H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/PluginableLocationManager;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/BaseLocationManager;", "context", "Landroid/content/Context;", "plugins", "", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "(Landroid/content/Context;Ljava/util/List;)V", "isFaceCheckPause", "", "isTipShow", "locationCount", "", "runContext", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "tipCount", "aliveStart", "", "isPause", "isValid", "totalTime", "", "analysisDataSync", "getAvgSpeedBySpeed", "", "speed", "getLastLatLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", "getSpeed", "distance", "curTime", "lastTime", "timerTime", "getTotalTime", "handleForceTip", "handleLapsData", "locationBean", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "handleRunData", a.Q0, "gLat", "gLng", "getTime", "", "locType", "radius", "", "isGPSLocation", "bdAltitude", "bdDirection", "bdGpsStatus", "bdSpeed", "bLat", "bLng", "userIndoorState", "provider", "mockGpsStrategy", "realAddress", "locationId", "coorType", "mockGpsProbability", "disToRealLocation", "handleTime", "handleValidPoint", "lastValidDistance", "lastValidSpeed", "curLatLng", "initLocationControl", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "initPoint", f.C, f.D, "mockGps", "isEquals", "cur", "onDestroy", "registerCallback", "myCallback", "Lcom/zjwh/android_wh_physicalfitness/listener/LocationCallback;", "satelliteChanged", "satelliteNum", "setAnalysisHelper", "helper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationAnalysisHelper;", "setEndLeLapsData", "setFaceCheckPause", "setFinish", "setGeoFenceHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "setPause", "setRecovery", "setTipDismiss", "setValid", "updateSpeedChanged", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPluginableLocationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginableLocationManager.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/PluginableLocationManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,521:1\n1855#2,2:522\n1855#2,2:524\n1855#2,2:526\n800#2,11:528\n1855#2,2:539\n800#2,11:541\n1855#2,2:552\n1855#2,2:554\n1855#2,2:556\n800#2,11:558\n1855#2,2:569\n800#2,11:571\n1855#2,2:582\n800#2,11:584\n1855#2,2:595\n1855#2,2:597\n1855#2,2:599\n1855#2,2:601\n1855#2,2:603\n1855#2,2:605\n*S KotlinDebug\n*F\n+ 1 PluginableLocationManager.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/PluginableLocationManager\n*L\n86#1:522,2\n92#1:524,2\n97#1:526,2\n103#1:528,11\n103#1:539,2\n108#1:541,11\n108#1:552,2\n141#1:554,2\n146#1:556,2\n162#1:558,11\n162#1:569,2\n167#1:571,11\n167#1:582,2\n171#1:584,11\n171#1:595,2\n179#1:597,2\n184#1:599,2\n261#1:601,2\n288#1:603,2\n368#1:605,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PluginableLocationManager extends BaseLocationManager {
    private static final int INVALID_SPEED_LIMIT = 2;
    private boolean isFaceCheckPause;
    private boolean isTipShow;
    private int locationCount;

    @NotNull
    private final List<IRunPlugin> plugins;

    @NotNull
    private final RunContext runContext;
    private int tipCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PluginableLocationManager(@NotNull Context context, @NotNull List<? extends IRunPlugin> plugins) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.plugins = plugins;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.runContext = new RunContext(applicationContext);
    }

    private final double getAvgSpeedBySpeed(double speed) {
        if (speed == 0.0d) {
            return 0.0d;
        }
        return 50 / (speed * 3);
    }

    private final double getSpeed(double distance, long curTime, long lastTime, long timerTime) {
        long j = curTime - lastTime;
        if (j != 0) {
            timerTime = j;
        }
        double ceilToPrecision = (distance <= 0.0d || timerTime <= 0) ? 0.0d : timerTime / (AppExtendKt.ceilToPrecision(distance) * 60);
        if (ceilToPrecision <= 0.0d || ceilToPrecision > 10000.0d) {
            return 0.0d;
        }
        return ceilToPrecision;
    }

    private final long getTotalTime() {
        MyLocation location = SportRecordManager.getInstance().getLocation(null, true);
        if (location != null) {
            return location.getTotalTime();
        }
        return 0L;
    }

    private final void handleForceTip() {
        if (this.runContext.getLastLocationTime() <= 0 || (System.currentTimeMillis() - this.runContext.getLastLocationTime()) - this.runContext.getTimeOffset() <= 30000 || this.runContext.getScreenState() != 2) {
            return;
        }
        int i = this.tipCount + 1;
        this.tipCount = i;
        LocationCallback locationCallback = this.mCallback;
        if ((locationCallback instanceof RunLocationCallback) && i == 3) {
            Intrinsics.checkNotNull(locationCallback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
            ((RunLocationCallback) locationCallback).tipForceLocation();
            this.tipCount = 0;
        }
    }

    private final void handleLapsData(MyLocation locationBean) throws DbException {
        if (this.runContext.getTotalDistance() - this.runContext.getLastLapEndDistance() >= 1000.0d) {
            LapsBean lapsBean = new LapsBean();
            lapsBean.setFlag(Long.valueOf(locationBean.getFlag()));
            lapsBean.setLapIndex(this.runContext.getCurrentLapIndex());
            lapsBean.setDistance(1000.0d);
            lapsBean.setFullLap(true);
            long lastLapEndTotalTime = this.mTotalTime - this.runContext.getLastLapEndTotalTime();
            lapsBean.setDuration(lastLapEndTotalTime);
            lapsBean.setCumulativeDuration(this.mTotalTime);
            int totalSteps = this.runContext.getTotalSteps() - this.runContext.getLastLapEndStep();
            lapsBean.setStep(totalSteps);
            if (lastLapEndTotalTime > 0) {
                double d = lastLapEndTotalTime;
                lapsBean.setAvgCadence((totalSteps * 60.0d) / d);
                lapsBean.setAvgPace(d / 60.0d);
            }
            if (totalSteps > 0) {
                lapsBean.setAvgStride(100000.0d / totalSteps);
            }
            lapsBean.setEndAltAbs(locationBean.getBdA());
            lapsBean.setEndAltRel(locationBean.getBdA() - SportRecordManager.getInstance().getStartAlt());
            lapsBean.setElevationGain(this.runContext.getCurrentLapElevationGain());
            Utils.getDb().saveBindingId(lapsBean);
            RunContext runContext = this.runContext;
            runContext.setLastLapEndDistance(runContext.getLastLapEndDistance() + 1000.0d);
            this.runContext.setLastLapEndTotalTime(this.mTotalTime);
            RunContext runContext2 = this.runContext;
            runContext2.setLastLapEndStep(runContext2.getTotalSteps());
            RunContext runContext3 = this.runContext;
            runContext3.setCurrentLapIndex(runContext3.getCurrentLapIndex() + 1);
            this.runContext.setCurrentLapElevationGain(0.0d);
        }
    }

    private final int handleValidPoint(double lastValidDistance, double lastValidSpeed, SWLatLng curLatLng) {
        RunLocationCallback runLocationCallback;
        Function1<SWLatLng, Integer> pointTypeProvider;
        RunContext runContext = this.runContext;
        double tempStepDistance2 = (lastValidDistance - runContext.getTempStepDistance2()) - runContext.getTempStepDistance();
        double abs = tempStepDistance2 < 0.0d ? Math.abs(tempStepDistance2) : 0.0d;
        int i = 3;
        if (runContext.getIsPaused()) {
            runContext.setStepCompensation(runContext.getStepCompensation() + abs);
            LocationGeoFenceHelper geoFenceHelper = runContext.getGeoFenceHelper();
            if (geoFenceHelper != null) {
                LocationCallback locationCallback = this.mCallback;
                runLocationCallback = locationCallback instanceof RunLocationCallback ? (RunLocationCallback) locationCallback : null;
                if (runLocationCallback != null) {
                    runLocationCallback.changeInArea(geoFenceHelper.isInArea(curLatLng));
                }
            }
        } else {
            if (runContext.getIsRecovery()) {
                SportLogUtils.getInstanceLog().writeLogToSDCard("恢复跑步 是否拉活: " + runContext.getIsAlive());
                if (lastValidSpeed >= 2.0d && (pointTypeProvider = runContext.getPointTypeProvider()) != null) {
                    pointTypeProvider.invoke(curLatLng);
                }
                int i2 = runContext.getIsAlive() ? 9 : 8;
                runContext.setRecovery(false);
                runContext.setNoStartPoint(false);
                runContext.setAlive(false);
                runContext.setStepCompensation(runContext.getStepCompensation() + runContext.getTempStepDistance());
                runContext.setTotalDistance(runContext.getTotalDistance() + 0.0d);
                return i2;
            }
            LocationGeoFenceHelper geoFenceHelper2 = runContext.getGeoFenceHelper();
            if (geoFenceHelper2 != null && !geoFenceHelper2.isInArea(curLatLng)) {
                runContext.setStepCompensation(runContext.getStepCompensation() + abs);
                LocationCallback locationCallback2 = this.mCallback;
                runLocationCallback = locationCallback2 instanceof RunLocationCallback ? (RunLocationCallback) locationCallback2 : null;
                if (runLocationCallback != null) {
                    runLocationCallback.changeInArea(false);
                }
                return 3;
            }
            if (lastValidSpeed < 2.0d) {
                runContext.setStepCompensation(runContext.getStepCompensation() + runContext.getTempStepDistance());
                i = 7;
                tempStepDistance2 = 0.0d;
            } else {
                Function1<SWLatLng, Integer> pointTypeProvider2 = runContext.getPointTypeProvider();
                int intValue = pointTypeProvider2 != null ? pointTypeProvider2.invoke(curLatLng).intValue() : 0;
                runContext.setStepCompensation(runContext.getStepCompensation() + abs);
                if (runContext.getGeoFenceHelper() != null) {
                    LocationCallback locationCallback3 = this.mCallback;
                    runLocationCallback = locationCallback3 instanceof RunLocationCallback ? (RunLocationCallback) locationCallback3 : null;
                    if (runLocationCallback != null) {
                        runLocationCallback.changeInArea(true);
                    }
                }
                i = intValue;
            }
            runContext.setTotalDistance(runContext.getTotalDistance() + (tempStepDistance2 > 0.0d ? tempStepDistance2 : 0.0d));
        }
        return i;
    }

    private final MyLocation initPoint(int count, double lat, double lng, String getTime, int locType, float radius, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double gLat, double gLng, int mockGps, String realAddress, String locationId, String coorType, int mockGpsProbability, double disToRealLocation) {
        MyLocation initPoint = Utils.initPoint(count, lat, lng, getTime, locType, radius, bdAltitude, bdDirection, bdGpsStatus, bdSpeed, gLat, gLng, mockGps, realAddress, this.runContext.getScreenState(), locationId, coorType, mockGpsProbability, disToRealLocation);
        initPoint.setFlag(SportRecordManager.getInstance().getTimestamp());
        initPoint.setTotalTime(this.mTotalTime);
        initPoint.setValidTime(this.mTotalTime);
        initPoint.setQueueNum(this.runContext.getQueueNum());
        Intrinsics.checkNotNull(initPoint);
        return initPoint;
    }

    private final boolean isEquals(SWLatLng cur) {
        if (this.runContext.getLastLatLng() != null) {
            SWLatLng lastLatLng = this.runContext.getLastLatLng();
            Intrinsics.checkNotNull(lastLatLng);
            if (lastLatLng.getGLat() == cur.getGLat()) {
                SWLatLng lastLatLng2 = this.runContext.getLastLatLng();
                Intrinsics.checkNotNull(lastLatLng2);
                if (lastLatLng2.getGLon() == cur.getGLon()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void updateSpeedChanged() {
        long j = this.mTotalTime;
        if (j < 0 || !(this.mCallback instanceof RunLocationCallback)) {
            return;
        }
        double d = 0.0d;
        if (j > 0 && this.runContext.getTotalDistance() > 0.0d) {
            d = (this.runContext.getTotalTime() * 50.0d) / (AppExtendKt.ceilToPrecision(this.runContext.getTotalDistance()) * 3);
        }
        long totalSteps = this.mTotalTime > 0 ? (this.runContext.getTotalSteps() * 60) / this.mTotalTime : 0L;
        LocationCallback locationCallback = this.mCallback;
        Intrinsics.checkNotNull(locationCallback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
        ((RunLocationCallback) locationCallback).speedChanged(d, totalSteps);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void aliveStart(boolean isPause, boolean isValid, long totalTime) {
        this.mIsValid = isValid;
        this.mTotalTime = totalTime;
        this.runContext.setValid(isValid);
        this.runContext.setTotalTime(totalTime);
        this.runContext.setAlive(true);
        setPause(isPause);
        setRecovery();
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void analysisDataSync() {
        List<IRunPlugin> list = this.plugins;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof AnalysisAware) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AnalysisAware) it.next()).onAnalysisDataSync(this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    @Nullable
    public SWLatLng getLastLatLng() {
        return this.runContext.getLastLatLng();
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void handleRunData(int count, double gLat, double gLng, @Nullable String getTime, int locType, float radius, boolean isGPSLocation, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double bLat, double bLng, int userIndoorState, @Nullable String provider, int mockGpsStrategy, @Nullable String realAddress, @Nullable String locationId, @Nullable String coorType, int mockGpsProbability, double disToRealLocation) {
        int i;
        IRunLocationControl iRunLocationControl;
        if (isGPSLocation) {
            SPUtils.applyParam("lastGpsTime", Long.valueOf(System.currentTimeMillis()));
        }
        if (this.isTipShow || this.mIsFinish) {
            return;
        }
        int i2 = this.locationCount;
        if (i2 < 10) {
            this.locationCount = i2 + 1;
        }
        Date string2Date = DateUtil.INSTANCE.string2Date("yyyy-MM-dd HH:mm:ss", getTime);
        long time = string2Date != null ? string2Date.getTime() : System.currentTimeMillis();
        SWLatLng sWLatLng = new SWLatLng(gLat, gLng, bLat, bLng);
        long j = time;
        MyLocation initPoint = initPoint(count, bLat, bLng, getTime, locType, radius, bdAltitude, bdDirection, bdGpsStatus, bdSpeed, gLat, gLng, mockGpsStrategy, realAddress, locationId, coorType, mockGpsProbability, disToRealLocation);
        boolean isValidPoint = SportJniUtils.isValidPoint(bdGpsStatus, bdSpeed, count, radius, isGPSLocation, isEquals(sWLatLng));
        try {
            if (isValidPoint) {
                this.runContext.setUnValidCount(0);
                SWLatLng lastValidLatLng = this.runContext.getLastValidLatLng();
                double distance = (lastValidLatLng == null || (iRunLocationControl = this.mLocationControl) == null) ? 0.0d : iRunLocationControl.getDistance(sWLatLng, lastValidLatLng);
                double speed = getSpeed(distance, j, this.runContext.getLastValidTime(), 1000 * (this.mTotalTime - this.runContext.getLastTotalTime()));
                double avgSpeedBySpeed = speed > 0.0d ? getAvgSpeedBySpeed(speed) : 0.0d;
                i = handleValidPoint(distance, speed, sWLatLng);
                this.runContext.setTempStepDistance(0.0d);
                this.runContext.setTempStepDistance2(0.0d);
                this.runContext.setLastValidLatLng(sWLatLng);
                this.runContext.setLastValidTime(j);
                j = j;
                this.runContext.setLastTotalTime(this.mTotalTime);
                initPoint.setAvgSpeed(Utils.convertDouble(avgSpeedBySpeed));
                initPoint.setSpeed(Utils.convertDouble(speed));
                Iterator<T> it = this.plugins.iterator();
                while (it.hasNext()) {
                    ((IRunPlugin) it.next()).onValidPoint(initPoint, distance, speed, this.runContext);
                }
            } else {
                RunContext runContext = this.runContext;
                runContext.setUnValidCount(runContext.getUnValidCount() + 1);
                i = -1;
            }
            initPoint.setType(i);
            initPoint.setTotalDis(this.runContext.getTotalDistance());
            initPoint.setStepDistance(this.runContext.getStepCompensation());
            initPoint.setValidDis(this.runContext.getTotalDistance());
            Utils.getDb().saveBindingId(initPoint);
            handleLapsData(initPoint);
            this.runContext.setLastLatLng(sWLatLng);
            long j2 = j;
            this.runContext.setLastLocationTime(j2);
            if (this.runContext.getTimeOffset() == 0) {
                this.runContext.setTimeOffset(System.currentTimeMillis() - j2);
            }
            if (this.mCallback instanceof RunLocationCallback) {
                if (!this.runContext.getNoStartPoint() || this.runContext.getIsRecovery()) {
                    updateSpeedChanged();
                    LocationCallback locationCallback = this.mCallback;
                    Intrinsics.checkNotNull(locationCallback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                    ((RunLocationCallback) locationCallback).distanceChanged(this.runContext.getTotalDistance(), false);
                    LocationCallback locationCallback2 = this.mCallback;
                    Intrinsics.checkNotNull(locationCallback2, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                    ((RunLocationCallback) locationCallback2).latLngChanged(initPoint);
                }
                LocationCallback locationCallback3 = this.mCallback;
                Intrinsics.checkNotNull(locationCallback3, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                ((RunLocationCallback) locationCallback3).changeSignal(i != -1 ? 2 : 1);
            }
            Iterator<T> it2 = this.plugins.iterator();
            while (it2.hasNext()) {
                ((IRunPlugin) it2.next()).onLocationUpdate(initPoint, isValidPoint, this.runContext);
            }
        } catch (DbException e) {
            e.printStackTrace();
            SportLogUtils.getInstanceLog().writeLogToSDCard("跑步服务存储点位异常");
        } catch (Exception e2) {
            e2.printStackTrace();
            SportLogUtils.getInstanceLog().writeLogToSDCard("跑步服务处理点位异常");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager
    public void handleTime() {
        handleForceTip();
        if (this.mTotalTime == -1) {
            this.mTotalTime = getTotalTime();
        }
        if (this.runContext.getIsPaused() || this.isFaceCheckPause || this.mIsFinish) {
            Iterator<T> it = this.plugins.iterator();
            while (it.hasNext()) {
                ((IRunPlugin) it.next()).onTimeTick(this.runContext.getTotalTime(), this.runContext);
            }
        } else {
            if (this.mCallback == null) {
                return;
            }
            RunContext runContext = this.runContext;
            long j = this.mTotalTime + 1;
            this.mTotalTime = j;
            runContext.setTotalTime(j);
            Iterator<T> it2 = this.plugins.iterator();
            while (it2.hasNext()) {
                ((IRunPlugin) it2.next()).onTimeTick(this.runContext.getTotalTime(), this.runContext);
            }
            LocationCallback locationCallback = this.mCallback;
            if (locationCallback instanceof RunLocationCallback) {
                Intrinsics.checkNotNull(locationCallback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                ((RunLocationCallback) locationCallback).timeChanged(this.mTotalTime);
            }
            updateSpeedChanged();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void initLocationControl(@NotNull Intent intent) {
        MyLocation myLocation;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getBooleanExtra("extra_service_restart", false)) {
            this.runContext.setNoStartPoint(false);
        } else {
            this.runContext.setRecovery(false);
            this.runContext.setNoStartPoint(true);
            String stringExtra = intent.getStringExtra(Constant.EXTRA_START_POINT);
            if (!TextUtils.isEmpty(stringExtra) && (myLocation = (MyLocation) GsonUtil.getInstance().fromJson(stringExtra, MyLocation.class)) != null) {
                Date string2Date = DateUtil.INSTANCE.string2Date("yyyy-MM-dd HH:mm:ss", myLocation.getGainTime());
                long time = string2Date != null ? string2Date.getTime() : System.currentTimeMillis();
                SWLatLng sWLatLng = new SWLatLng(myLocation.getgLat(), myLocation.getgLng(), myLocation.getLat(), myLocation.getLng());
                this.runContext.setNoStartPoint(false);
                this.runContext.setLastValidLatLng(sWLatLng);
                this.runContext.setLastValidTime(time);
                SPUtils.removeParam(Utils.SP_KEY_RUNNING_ANALYZE);
            }
        }
        super.initLocationControl(intent);
        IRunLocationControl iRunLocationControl = this.mLocationControl;
        if (iRunLocationControl != null) {
            iRunLocationControl.setIsRun(true);
        }
        this.runContext.setDistanceCalculator(new Function2<SWLatLng, SWLatLng, Double>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.PluginableLocationManager$initLocationControl$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final Double invoke(@NotNull SWLatLng a2, @NotNull SWLatLng b) {
                Intrinsics.checkNotNullParameter(a2, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                IRunLocationControl iRunLocationControl2 = PluginableLocationManager.this.mLocationControl;
                return Double.valueOf(iRunLocationControl2 != null ? iRunLocationControl2.getDistance(a2, b) : 0.0d);
            }
        });
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            ((IRunPlugin) it.next()).onInit(this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void onDestroy() {
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            ((IRunPlugin) it.next()).onDestroy();
        }
        super.onDestroy();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void registerCallback(@NotNull LocationCallback myCallback) {
        Intrinsics.checkNotNullParameter(myCallback, "myCallback");
        super.registerCallback(myCallback);
        if (myCallback instanceof RunLocationCallback) {
            this.runContext.setCallback((RunLocationCallback) myCallback);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void satelliteChanged(int satelliteNum) {
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback instanceof RunLocationCallback) {
            Intrinsics.checkNotNull(locationCallback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
            ((RunLocationCallback) locationCallback).satelliteChanged(satelliteNum);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setAnalysisHelper(@Nullable LocationAnalysisHelper helper) {
        List<IRunPlugin> list = this.plugins;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof AnalysisAware) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AnalysisAware) it.next()).onAnalysisHelperSet(helper, this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setEndLeLapsData() {
        try {
            LapsBean lapsBean = new LapsBean();
            MyLocation location = SportRecordManager.getInstance().getLocation(-1, true);
            lapsBean.setFlag(Long.valueOf(SportRecordManager.getInstance().getTimestamp()));
            if (this.runContext.getTotalDistance() - this.runContext.getLastLapEndDistance() >= 1000.0d) {
                lapsBean.setLapIndex(this.runContext.getCurrentLapIndex());
                lapsBean.setDistance(1000.0d);
                lapsBean.setFullLap(true);
                long lastLapEndTotalTime = this.mTotalTime - this.runContext.getLastLapEndTotalTime();
                lapsBean.setDuration(lastLapEndTotalTime);
                lapsBean.setCumulativeDuration(this.mTotalTime);
                int totalSteps = this.runContext.getTotalSteps() - this.runContext.getLastLapEndStep();
                lapsBean.setStep(totalSteps);
                if (lastLapEndTotalTime > 0) {
                    double d = lastLapEndTotalTime;
                    lapsBean.setAvgCadence((totalSteps * 60.0d) / d);
                    lapsBean.setAvgPace(d / 60.0d);
                }
                if (totalSteps > 0) {
                    lapsBean.setAvgStride(100000.0d / totalSteps);
                }
            } else {
                lapsBean.setLapIndex(this.runContext.getCurrentLapIndex());
                lapsBean.setDistance(this.runContext.getTotalDistance() - this.runContext.getLastLapEndDistance());
                lapsBean.setFullLap(false);
                long lastLapEndTotalTime2 = this.mTotalTime - this.runContext.getLastLapEndTotalTime();
                lapsBean.setDuration(lastLapEndTotalTime2);
                lapsBean.setCumulativeDuration(this.mTotalTime);
                int totalSteps2 = this.runContext.getTotalSteps() - this.runContext.getLastLapEndStep();
                lapsBean.setStep(totalSteps2);
                if (lastLapEndTotalTime2 > 0) {
                    double d2 = lastLapEndTotalTime2;
                    lapsBean.setAvgCadence((totalSteps2 * 60.0d) / d2);
                    double totalDistance = this.runContext.getTotalDistance() - this.runContext.getLastLapEndDistance();
                    if (totalDistance > 0.0d) {
                        lapsBean.setAvgPace((d2 * 1000.0d) / (totalDistance * 60.0d));
                    }
                }
                if (totalSteps2 > 0) {
                    lapsBean.setAvgStride(((this.runContext.getTotalDistance() - this.runContext.getLastLapEndDistance()) * 100) / totalSteps2);
                }
            }
            lapsBean.setEndAltAbs(location.getBdA());
            lapsBean.setEndAltRel(location.getBdA() - SportRecordManager.getInstance().getStartAlt());
            lapsBean.setElevationGain(this.runContext.getCurrentLapElevationGain());
            Utils.getDb().saveBindingId(lapsBean);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFaceCheckPause(boolean isFaceCheckPause) {
        this.isFaceCheckPause = isFaceCheckPause;
        this.runContext.setFaceCheckPause(isFaceCheckPause);
        List<IRunPlugin> list = this.plugins;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof FaceCheckAware) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FaceCheckAware) it.next()).onFaceCheckPause(isFaceCheckPause, this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFinish() {
        this.mIsFinish = true;
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            ((IRunPlugin) it.next()).onFinish(this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setGeoFenceHelper(@Nullable LocationGeoFenceHelper helper) {
        this.runContext.setGeoFenceHelper(helper);
        List<IRunPlugin> list = this.plugins;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof GeoFenceAware) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((GeoFenceAware) it.next()).onGeoFenceHelperSet(helper, this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setPause(boolean isPause) {
        this.runContext.setPaused(isPause);
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            ((IRunPlugin) it.next()).onPauseChanged(isPause, this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setRecovery() {
        this.runContext.setRecovery(true);
        try {
            MyLocation location = SportRecordManager.getInstance().getLocation(null, true);
            if (location != null) {
                this.runContext.setLastLatLng(new SWLatLng(location.getgLat(), location.getgLng(), location.getLat(), location.getLng()));
                DateUtil dateUtil = DateUtil.INSTANCE;
                Date string2Date = dateUtil.string2Date("yyyy-MM-dd HH:mm:ss", location.getGainTime());
                this.runContext.setLastLocationTime(string2Date != null ? string2Date.getTime() : System.currentTimeMillis());
                this.runContext.setTotalDistance(location.getTotalDis());
                this.runContext.setStepCompensation(location.getStepDistance());
                this.runContext.setQueueNum(location.getQueueNum());
                MyLocation location2 = SportRecordManager.getInstance().getLocation(-1, true);
                if (location2 != null) {
                    this.runContext.setLastValidLatLng(new SWLatLng(location2.getgLat(), location2.getgLng(), location2.getLat(), location2.getLng()));
                    Date string2Date2 = dateUtil.string2Date("yyyy-MM-dd HH:mm:ss", location2.getGainTime());
                    this.runContext.setLastValidTime(string2Date2 != null ? string2Date2.getTime() : System.currentTimeMillis());
                    this.runContext.setTempStepDistance(location.getTotalDis() - location2.getTotalDis());
                }
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            ((IRunPlugin) it.next()).onRecovery(this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setTipDismiss() {
        this.isTipShow = false;
        List<IRunPlugin> list = this.plugins;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TipDismissAware) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((TipDismissAware) it.next()).onTipDismiss(this.runContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setValid() {
        super.setValid();
        this.runContext.setValid(this.mIsValid);
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            ((IRunPlugin) it.next()).onValid(this.runContext);
        }
    }
}
