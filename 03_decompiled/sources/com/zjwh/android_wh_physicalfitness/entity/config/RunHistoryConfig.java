package com.zjwh.android_wh_physicalfitness.entity.config;

import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "", "campusConfigModel", "Lcom/zjwh/android_wh_physicalfitness/entity/config/CampusConfigModel;", "enabled", "", br.f.h, "", "startTime", "(Lcom/zjwh/android_wh_physicalfitness/entity/config/CampusConfigModel;IJJ)V", "getCampusConfigModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/config/CampusConfigModel;", "getEnabled", "()I", "getEndTime", "()J", "getStartTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunHistoryConfig {

    @NotNull
    private final CampusConfigModel campusConfigModel;
    private final int enabled;
    private final long endTime;
    private final long startTime;

    public RunHistoryConfig(@NotNull CampusConfigModel campusConfigModel, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(campusConfigModel, "campusConfigModel");
        this.campusConfigModel = campusConfigModel;
        this.enabled = i;
        this.endTime = j;
        this.startTime = j2;
    }

    public static /* synthetic */ RunHistoryConfig copy$default(RunHistoryConfig runHistoryConfig, CampusConfigModel campusConfigModel, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            campusConfigModel = runHistoryConfig.campusConfigModel;
        }
        if ((i2 & 2) != 0) {
            i = runHistoryConfig.enabled;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j = runHistoryConfig.endTime;
        }
        long j3 = j;
        if ((i2 & 8) != 0) {
            j2 = runHistoryConfig.startTime;
        }
        return runHistoryConfig.copy(campusConfigModel, i3, j3, j2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CampusConfigModel getCampusConfigModel() {
        return this.campusConfigModel;
    }

    /* renamed from: component2, reason: from getter */
    public final int getEnabled() {
        return this.enabled;
    }

    /* renamed from: component3, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: component4, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final RunHistoryConfig copy(@NotNull CampusConfigModel campusConfigModel, int enabled, long endTime, long startTime) {
        Intrinsics.checkNotNullParameter(campusConfigModel, "campusConfigModel");
        return new RunHistoryConfig(campusConfigModel, enabled, endTime, startTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunHistoryConfig)) {
            return false;
        }
        RunHistoryConfig runHistoryConfig = (RunHistoryConfig) other;
        return Intrinsics.areEqual(this.campusConfigModel, runHistoryConfig.campusConfigModel) && this.enabled == runHistoryConfig.enabled && this.endTime == runHistoryConfig.endTime && this.startTime == runHistoryConfig.startTime;
    }

    @NotNull
    public final CampusConfigModel getCampusConfigModel() {
        return this.campusConfigModel;
    }

    public final int getEnabled() {
        return this.enabled;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((this.campusConfigModel.hashCode() * 31) + Integer.hashCode(this.enabled)) * 31) + Long.hashCode(this.endTime)) * 31) + Long.hashCode(this.startTime);
    }

    @NotNull
    public String toString() {
        return "RunHistoryConfig(campusConfigModel=" + this.campusConfigModel + ", enabled=" + this.enabled + ", endTime=" + this.endTime + ", startTime=" + this.startTime + ")";
    }
}
