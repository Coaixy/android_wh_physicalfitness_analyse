package com.zjwh.android_wh_physicalfitness.service;

import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/SpeedData;", "", MyRunningGoalStore.TYPE_PACE, "", "avgStep", "", "(DJ)V", "getAvgStep", "()J", "getPace", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class SpeedData {
    private final long avgStep;
    private final double pace;

    public SpeedData(double d, long j) {
        this.pace = d;
        this.avgStep = j;
    }

    public static /* synthetic */ SpeedData copy$default(SpeedData speedData, double d, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            d = speedData.pace;
        }
        if ((i & 2) != 0) {
            j = speedData.avgStep;
        }
        return speedData.copy(d, j);
    }

    /* renamed from: component1, reason: from getter */
    public final double getPace() {
        return this.pace;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAvgStep() {
        return this.avgStep;
    }

    @NotNull
    public final SpeedData copy(double pace, long avgStep) {
        return new SpeedData(pace, avgStep);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedData)) {
            return false;
        }
        SpeedData speedData = (SpeedData) other;
        return Double.compare(this.pace, speedData.pace) == 0 && this.avgStep == speedData.avgStep;
    }

    public final long getAvgStep() {
        return this.avgStep;
    }

    public final double getPace() {
        return this.pace;
    }

    public int hashCode() {
        return (Double.hashCode(this.pace) * 31) + Long.hashCode(this.avgStep);
    }

    @NotNull
    public String toString() {
        return "SpeedData(pace=" + this.pace + ", avgStep=" + this.avgStep + ")";
    }
}
