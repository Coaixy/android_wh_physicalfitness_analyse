package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/GeoFenceBean2;", "", "geoFences", "", "Lcom/zjwh/android_wh_physicalfitness/entity/GeoFence;", "updateTime", "", "(Ljava/util/List;J)V", "getGeoFences", "()Ljava/util/List;", "getUpdateTime", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class GeoFenceBean2 {

    @NotNull
    public static final String SP_GEO_FENCE = "sp_geo_fence2";

    @NotNull
    private final List<GeoFence> geoFences;
    private final long updateTime;

    public GeoFenceBean2(@NotNull List<GeoFence> geoFences, long j) {
        Intrinsics.checkNotNullParameter(geoFences, "geoFences");
        this.geoFences = geoFences;
        this.updateTime = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeoFenceBean2 copy$default(GeoFenceBean2 geoFenceBean2, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            list = geoFenceBean2.geoFences;
        }
        if ((i & 2) != 0) {
            j = geoFenceBean2.updateTime;
        }
        return geoFenceBean2.copy(list, j);
    }

    @NotNull
    public final List<GeoFence> component1() {
        return this.geoFences;
    }

    /* renamed from: component2, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    @NotNull
    public final GeoFenceBean2 copy(@NotNull List<GeoFence> geoFences, long updateTime) {
        Intrinsics.checkNotNullParameter(geoFences, "geoFences");
        return new GeoFenceBean2(geoFences, updateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoFenceBean2)) {
            return false;
        }
        GeoFenceBean2 geoFenceBean2 = (GeoFenceBean2) other;
        return Intrinsics.areEqual(this.geoFences, geoFenceBean2.geoFences) && this.updateTime == geoFenceBean2.updateTime;
    }

    @NotNull
    public final List<GeoFence> getGeoFences() {
        return this.geoFences;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        return (this.geoFences.hashCode() * 31) + Long.hashCode(this.updateTime);
    }

    @NotNull
    public String toString() {
        return "GeoFenceBean2(geoFences=" + this.geoFences + ", updateTime=" + this.updateTime + ")";
    }
}
