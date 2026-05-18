package com.zjwh.android_wh_physicalfitness.listener;

import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H&J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\bH&J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\bH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\bH&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\bH&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0005H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%H&¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;", "Lcom/zjwh/android_wh_physicalfitness/listener/LocationWithTimeCallback;", "changeInArea", "", "inArea", "", "changeSignal", "level", "", "distanceChanged", "distance", "", "isForce", "latLngChanged", "location", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "passFivePoint", "fivePointId", "isComplete", "passCount", "satelliteChanged", "satelliteNum", "showSpaceTip", "isOpenSpace", "showRebootTip", "speedChanged", "speed", "avgStep", "", "stepChanged", "step", "tipForceLocation", "tipPauseTime", "pauseTime", "showDialog", "zoomTo", "zoom", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface RunLocationCallback extends LocationWithTimeCallback {
    void changeInArea(boolean inArea);

    void changeSignal(int level);

    void distanceChanged(double distance, boolean isForce);

    void latLngChanged(@Nullable MyLocation location);

    void passFivePoint(int fivePointId);

    void passFivePoint(int fivePointId, boolean isComplete, int passCount);

    void satelliteChanged(int satelliteNum);

    void showSpaceTip(boolean isOpenSpace, boolean showRebootTip);

    void speedChanged(double speed, long avgStep);

    void stepChanged(int step);

    void tipForceLocation();

    void tipPauseTime(long pauseTime, boolean showDialog);

    void zoomTo(float zoom);
}
