package com.zjwh.android_wh_physicalfitness.listener;

import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper;
import com.zjwh.sw.map.entity.SWLatLng;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0015\u001a\u00020\u0003H&J(\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!H&J\b\u0010\"\u001a\u00020\u0003H\u0016J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0005H&J\b\u0010%\u001a\u00020\u0003H&J\u0012\u0010&\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010'H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\b\u0010,\u001a\u00020\u0003H&J\b\u0010-\u001a\u00020\u0003H&¨\u0006."}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/ILocationManager;", "", "aliveStart", "", "isPause", "", "isValid", "totalTime", "", "analysisDataSync", "disableBackgroundLocation", "enableBackgroundLocation", "getLastLatLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", "initLocationControl", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "isAroundEnd", "targetLat", "", "targetLng", "onDestroy", "recordConsumptionSegment", "sessionTimestamp", "segmentStartSec", "deltaKcal", "", "totalKcal", "registerCallback", "myCallback", "Lcom/zjwh/android_wh_physicalfitness/listener/LocationCallback;", "setAnalysisHelper", "helper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationAnalysisHelper;", "setEndLeLapsData", "setFaceCheckPause", "isFaceCheckPause", "setFinish", "setGeoFenceHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "setPause", "setRecovery", "setTipDismiss", "setValid", "startLocation", "unRegisterCallback", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface ILocationManager {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void recordConsumptionSegment(@NotNull ILocationManager iLocationManager, long j, long j2, int i, int i2) {
        }

        public static void setEndLeLapsData(@NotNull ILocationManager iLocationManager) {
        }
    }

    void aliveStart(boolean isPause, boolean isValid, long totalTime);

    void analysisDataSync();

    void disableBackgroundLocation();

    void enableBackgroundLocation();

    @Nullable
    SWLatLng getLastLatLng();

    void initLocationControl(@NotNull Intent intent);

    boolean isAroundEnd(double targetLat, double targetLng);

    boolean isValid();

    void onDestroy();

    void recordConsumptionSegment(long sessionTimestamp, long segmentStartSec, int deltaKcal, int totalKcal);

    void registerCallback(@NotNull LocationCallback myCallback);

    void setAnalysisHelper(@Nullable LocationAnalysisHelper helper);

    void setEndLeLapsData();

    void setFaceCheckPause(boolean isFaceCheckPause);

    void setFinish();

    void setGeoFenceHelper(@Nullable LocationGeoFenceHelper helper);

    void setPause(boolean isPause);

    void setRecovery();

    void setTipDismiss();

    void setValid();

    void startLocation();

    void unRegisterCallback();
}
