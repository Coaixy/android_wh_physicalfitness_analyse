package com.zjwh.android_wh_physicalfitness.advertise;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/AdPvTrackIds;", "", "strategyId", "", "crowdId", "matchSourceType", "", "(JJI)V", "getCrowdId", "()J", "getMatchSourceType", "()I", "getStrategyId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AdPvTrackIds {
    private final long crowdId;
    private final int matchSourceType;
    private final long strategyId;

    public AdPvTrackIds() {
        this(0L, 0L, 0, 7, null);
    }

    public static /* synthetic */ AdPvTrackIds copy$default(AdPvTrackIds adPvTrackIds, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = adPvTrackIds.strategyId;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = adPvTrackIds.crowdId;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = adPvTrackIds.matchSourceType;
        }
        return adPvTrackIds.copy(j3, j4, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getStrategyId() {
        return this.strategyId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getCrowdId() {
        return this.crowdId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMatchSourceType() {
        return this.matchSourceType;
    }

    @NotNull
    public final AdPvTrackIds copy(long strategyId, long crowdId, int matchSourceType) {
        return new AdPvTrackIds(strategyId, crowdId, matchSourceType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdPvTrackIds)) {
            return false;
        }
        AdPvTrackIds adPvTrackIds = (AdPvTrackIds) other;
        return this.strategyId == adPvTrackIds.strategyId && this.crowdId == adPvTrackIds.crowdId && this.matchSourceType == adPvTrackIds.matchSourceType;
    }

    public final long getCrowdId() {
        return this.crowdId;
    }

    public final int getMatchSourceType() {
        return this.matchSourceType;
    }

    public final long getStrategyId() {
        return this.strategyId;
    }

    public int hashCode() {
        return (((Long.hashCode(this.strategyId) * 31) + Long.hashCode(this.crowdId)) * 31) + Integer.hashCode(this.matchSourceType);
    }

    @NotNull
    public String toString() {
        return "AdPvTrackIds(strategyId=" + this.strategyId + ", crowdId=" + this.crowdId + ", matchSourceType=" + this.matchSourceType + ")";
    }

    public AdPvTrackIds(long j, long j2, int i) {
        this.strategyId = j;
        this.crowdId = j2;
        this.matchSourceType = i;
    }

    public /* synthetic */ AdPvTrackIds(long j, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) == 0 ? j2 : 0L, (i2 & 4) != 0 ? 0 : i);
    }
}
