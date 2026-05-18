package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.sw.map.entity.SWLatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\b\u0086\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t¢\u0006\u0002\u0010\u001bJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u00107\u001a\u00020\u000eHÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010<\u001a\u00020\tHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\t\u0010@\u001a\u00020\tHÆ\u0003J\t\u0010A\u001a\u00020\tHÆ\u0003J\t\u0010B\u001a\u00020\tHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u000eHÆ\u0003JÓ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\tHÆ\u0001J\u0013\u0010F\u001a\u00020\u000e2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\tHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010(R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010(R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!¨\u0006J"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunUiState;", "", "distance", "", CrashHianalyticsData.TIME, MyRunningGoalStore.TYPE_PACE, "avgStep", "", "paceState", "", "stepState", "gpsLevel", "pauseRemaining", "isRunning", "", "isPaused", "isFinished", "startPoint", "Lcom/zjwh/sw/map/entity/SWLatLng;", "myLocation", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/LocationData;", "inArea", "goalProgressPercent", "goalAvgPaceStr", "goalFastestPaceStr", "goalRemainingStr", "consumptionKcal", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIILjava/lang/String;ZZZLcom/zjwh/sw/map/entity/SWLatLng;Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/LocationData;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getAvgStep", "()J", "getConsumptionKcal", "()I", "getDistance", "()Ljava/lang/String;", "getGoalAvgPaceStr", "getGoalFastestPaceStr", "getGoalProgressPercent", "getGoalRemainingStr", "getGpsLevel", "getInArea", "()Z", "getMyLocation", "()Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/LocationData;", "getPace", "getPaceState", "getPauseRemaining", "getStartPoint", "()Lcom/zjwh/sw/map/entity/SWLatLng;", "getStepState", "getTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class RunUiState {
    private final long avgStep;
    private final int consumptionKcal;

    @NotNull
    private final String distance;

    @Nullable
    private final String goalAvgPaceStr;

    @Nullable
    private final String goalFastestPaceStr;
    private final int goalProgressPercent;

    @Nullable
    private final String goalRemainingStr;
    private final int gpsLevel;
    private final boolean inArea;
    private final boolean isFinished;
    private final boolean isPaused;
    private final boolean isRunning;

    @Nullable
    private final LocationData myLocation;

    @NotNull
    private final String pace;
    private final int paceState;

    @Nullable
    private final String pauseRemaining;

    @Nullable
    private final SWLatLng startPoint;
    private final int stepState;

    @NotNull
    private final String time;

    public RunUiState() {
        this(null, null, null, 0L, 0, 0, 0, null, false, false, false, null, null, false, 0, null, null, null, 0, 524287, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDistance() {
        return this.distance;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsFinished() {
        return this.isFinished;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final SWLatLng getStartPoint() {
        return this.startPoint;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final LocationData getMyLocation() {
        return this.myLocation;
    }

    /* renamed from: component14, reason: from getter */
    public final boolean getInArea() {
        return this.inArea;
    }

    /* renamed from: component15, reason: from getter */
    public final int getGoalProgressPercent() {
        return this.goalProgressPercent;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getGoalAvgPaceStr() {
        return this.goalAvgPaceStr;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getGoalFastestPaceStr() {
        return this.goalFastestPaceStr;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getGoalRemainingStr() {
        return this.goalRemainingStr;
    }

    /* renamed from: component19, reason: from getter */
    public final int getConsumptionKcal() {
        return this.consumptionKcal;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPace() {
        return this.pace;
    }

    /* renamed from: component4, reason: from getter */
    public final long getAvgStep() {
        return this.avgStep;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPaceState() {
        return this.paceState;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStepState() {
        return this.stepState;
    }

    /* renamed from: component7, reason: from getter */
    public final int getGpsLevel() {
        return this.gpsLevel;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getPauseRemaining() {
        return this.pauseRemaining;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }

    @NotNull
    public final RunUiState copy(@NotNull String distance, @NotNull String time, @NotNull String pace, long avgStep, int paceState, int stepState, int gpsLevel, @Nullable String pauseRemaining, boolean isRunning, boolean isPaused, boolean isFinished, @Nullable SWLatLng startPoint, @Nullable LocationData myLocation, boolean inArea, int goalProgressPercent, @Nullable String goalAvgPaceStr, @Nullable String goalFastestPaceStr, @Nullable String goalRemainingStr, int consumptionKcal) {
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(pace, "pace");
        return new RunUiState(distance, time, pace, avgStep, paceState, stepState, gpsLevel, pauseRemaining, isRunning, isPaused, isFinished, startPoint, myLocation, inArea, goalProgressPercent, goalAvgPaceStr, goalFastestPaceStr, goalRemainingStr, consumptionKcal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunUiState)) {
            return false;
        }
        RunUiState runUiState = (RunUiState) other;
        return Intrinsics.areEqual(this.distance, runUiState.distance) && Intrinsics.areEqual(this.time, runUiState.time) && Intrinsics.areEqual(this.pace, runUiState.pace) && this.avgStep == runUiState.avgStep && this.paceState == runUiState.paceState && this.stepState == runUiState.stepState && this.gpsLevel == runUiState.gpsLevel && Intrinsics.areEqual(this.pauseRemaining, runUiState.pauseRemaining) && this.isRunning == runUiState.isRunning && this.isPaused == runUiState.isPaused && this.isFinished == runUiState.isFinished && Intrinsics.areEqual(this.startPoint, runUiState.startPoint) && Intrinsics.areEqual(this.myLocation, runUiState.myLocation) && this.inArea == runUiState.inArea && this.goalProgressPercent == runUiState.goalProgressPercent && Intrinsics.areEqual(this.goalAvgPaceStr, runUiState.goalAvgPaceStr) && Intrinsics.areEqual(this.goalFastestPaceStr, runUiState.goalFastestPaceStr) && Intrinsics.areEqual(this.goalRemainingStr, runUiState.goalRemainingStr) && this.consumptionKcal == runUiState.consumptionKcal;
    }

    public final long getAvgStep() {
        return this.avgStep;
    }

    public final int getConsumptionKcal() {
        return this.consumptionKcal;
    }

    @NotNull
    public final String getDistance() {
        return this.distance;
    }

    @Nullable
    public final String getGoalAvgPaceStr() {
        return this.goalAvgPaceStr;
    }

    @Nullable
    public final String getGoalFastestPaceStr() {
        return this.goalFastestPaceStr;
    }

    public final int getGoalProgressPercent() {
        return this.goalProgressPercent;
    }

    @Nullable
    public final String getGoalRemainingStr() {
        return this.goalRemainingStr;
    }

    public final int getGpsLevel() {
        return this.gpsLevel;
    }

    public final boolean getInArea() {
        return this.inArea;
    }

    @Nullable
    public final LocationData getMyLocation() {
        return this.myLocation;
    }

    @NotNull
    public final String getPace() {
        return this.pace;
    }

    public final int getPaceState() {
        return this.paceState;
    }

    @Nullable
    public final String getPauseRemaining() {
        return this.pauseRemaining;
    }

    @Nullable
    public final SWLatLng getStartPoint() {
        return this.startPoint;
    }

    public final int getStepState() {
        return this.stepState;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.distance.hashCode() * 31) + this.time.hashCode()) * 31) + this.pace.hashCode()) * 31) + Long.hashCode(this.avgStep)) * 31) + Integer.hashCode(this.paceState)) * 31) + Integer.hashCode(this.stepState)) * 31) + Integer.hashCode(this.gpsLevel)) * 31;
        String str = this.pauseRemaining;
        int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isRunning)) * 31) + Boolean.hashCode(this.isPaused)) * 31) + Boolean.hashCode(this.isFinished)) * 31;
        SWLatLng sWLatLng = this.startPoint;
        int hashCode3 = (hashCode2 + (sWLatLng == null ? 0 : sWLatLng.hashCode())) * 31;
        LocationData locationData = this.myLocation;
        int hashCode4 = (((((hashCode3 + (locationData == null ? 0 : locationData.hashCode())) * 31) + Boolean.hashCode(this.inArea)) * 31) + Integer.hashCode(this.goalProgressPercent)) * 31;
        String str2 = this.goalAvgPaceStr;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.goalFastestPaceStr;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.goalRemainingStr;
        return ((hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.consumptionKcal);
    }

    public final boolean isFinished() {
        return this.isFinished;
    }

    public final boolean isPaused() {
        return this.isPaused;
    }

    public final boolean isRunning() {
        return this.isRunning;
    }

    @NotNull
    public String toString() {
        return "RunUiState(distance=" + this.distance + ", time=" + this.time + ", pace=" + this.pace + ", avgStep=" + this.avgStep + ", paceState=" + this.paceState + ", stepState=" + this.stepState + ", gpsLevel=" + this.gpsLevel + ", pauseRemaining=" + this.pauseRemaining + ", isRunning=" + this.isRunning + ", isPaused=" + this.isPaused + ", isFinished=" + this.isFinished + ", startPoint=" + this.startPoint + ", myLocation=" + this.myLocation + ", inArea=" + this.inArea + ", goalProgressPercent=" + this.goalProgressPercent + ", goalAvgPaceStr=" + this.goalAvgPaceStr + ", goalFastestPaceStr=" + this.goalFastestPaceStr + ", goalRemainingStr=" + this.goalRemainingStr + ", consumptionKcal=" + this.consumptionKcal + ")";
    }

    public RunUiState(@NotNull String distance, @NotNull String time, @NotNull String pace, long j, int i, int i2, int i3, @Nullable String str, boolean z, boolean z2, boolean z3, @Nullable SWLatLng sWLatLng, @Nullable LocationData locationData, boolean z4, int i4, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i5) {
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(pace, "pace");
        this.distance = distance;
        this.time = time;
        this.pace = pace;
        this.avgStep = j;
        this.paceState = i;
        this.stepState = i2;
        this.gpsLevel = i3;
        this.pauseRemaining = str;
        this.isRunning = z;
        this.isPaused = z2;
        this.isFinished = z3;
        this.startPoint = sWLatLng;
        this.myLocation = locationData;
        this.inArea = z4;
        this.goalProgressPercent = i4;
        this.goalAvgPaceStr = str2;
        this.goalFastestPaceStr = str3;
        this.goalRemainingStr = str4;
        this.consumptionKcal = i5;
    }

    public /* synthetic */ RunUiState(String str, String str2, String str3, long j, int i, int i2, int i3, String str4, boolean z, boolean z2, boolean z3, SWLatLng sWLatLng, LocationData locationData, boolean z4, int i4, String str5, String str6, String str7, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "0.00" : str, (i6 & 2) != 0 ? "00:00" : str2, (i6 & 4) != 0 ? "0'00\"" : str3, (i6 & 8) != 0 ? 0L : j, (i6 & 16) != 0 ? 0 : i, (i6 & 32) != 0 ? 0 : i2, (i6 & 64) != 0 ? 2 : i3, (i6 & 128) != 0 ? null : str4, (i6 & 256) != 0 ? false : z, (i6 & 512) != 0 ? false : z2, (i6 & 1024) != 0 ? false : z3, (i6 & 2048) != 0 ? null : sWLatLng, (i6 & 4096) != 0 ? null : locationData, (i6 & 8192) != 0 ? true : z4, (i6 & 16384) != 0 ? 0 : i4, (i6 & 32768) != 0 ? null : str5, (i6 & 65536) != 0 ? null : str6, (i6 & 131072) != 0 ? null : str7, (i6 & 262144) != 0 ? 0 : i5);
    }
}
