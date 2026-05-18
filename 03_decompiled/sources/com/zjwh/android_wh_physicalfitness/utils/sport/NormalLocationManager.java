package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import android.content.Intent;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IRunLocationControl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016Jº\u0001\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00162\b\u0010%\u001a\u0004\u0018\u00010\u00162\b\u0010&\u001a\u0004\u0018\u00010\u00162\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020\u0006H\u0016J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0011H\u0016J\u0012\u0010/\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u0010\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\bH\u0016J\b\u00104\u001a\u00020\u0006H\u0016J\u0012\u00105\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u000106H\u0016J\u0010\u00107\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u00108\u001a\u00020\u0006H\u0016J\b\u00109\u001a\u00020\u0006H\u0016¨\u0006:"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/NormalLocationManager;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/BaseLocationManager;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "aliveStart", "", "isPause", "", "isValid", "totalTime", "", "analysisDataSync", "getLastLatLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", "handleRunData", a.Q0, "", "gLat", "", "gLng", "getTime", "", "locType", "radius", "", "isGPSLocation", "bdAltitude", "bdDirection", "bdGpsStatus", "bdSpeed", "bLat", "bLng", "userIndoorState", "provider", "mockGpsStrategy", "realAddress", "locationId", "coorType", "mockGpsProbability", "disToRealLocation", "handleTime", "initLocationControl", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "satelliteChanged", "satelliteNum", "setAnalysisHelper", "helper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationAnalysisHelper;", "setFaceCheckPause", "isFaceCheckPause", "setFinish", "setGeoFenceHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "setPause", "setRecovery", "setTipDismiss", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class NormalLocationManager extends BaseLocationManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalLocationManager(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void aliveStart(boolean isPause, boolean isValid, long totalTime) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void analysisDataSync() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    @Nullable
    public SWLatLng getLastLatLng() {
        return null;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void handleRunData(int count, double gLat, double gLng, @Nullable String getTime, int locType, float radius, boolean isGPSLocation, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double bLat, double bLng, int userIndoorState, @Nullable String provider, int mockGpsStrategy, @Nullable String realAddress, @Nullable String locationId, @Nullable String coorType, int mockGpsProbability, double disToRealLocation) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager
    public void handleTime() {
        LocationCallback locationCallback = this.mCallback;
        if ((locationCallback instanceof LocationWithTimeCallback) && this.mIsValid) {
            Intrinsics.checkNotNull(locationCallback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback");
            long j = this.mTotalTime + 1;
            this.mTotalTime = j;
            ((LocationWithTimeCallback) locationCallback).timeChanged(j);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void initLocationControl(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.initLocationControl(intent);
        IRunLocationControl iRunLocationControl = this.mLocationControl;
        if (iRunLocationControl != null) {
            iRunLocationControl.setIsRun(false);
        }
        startLocation();
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void satelliteChanged(int satelliteNum) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setAnalysisHelper(@Nullable LocationAnalysisHelper helper) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFaceCheckPause(boolean isFaceCheckPause) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFinish() {
        this.mIsFinish = true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setGeoFenceHelper(@Nullable LocationGeoFenceHelper helper) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setPause(boolean isPause) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setRecovery() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setTipDismiss() {
    }
}
