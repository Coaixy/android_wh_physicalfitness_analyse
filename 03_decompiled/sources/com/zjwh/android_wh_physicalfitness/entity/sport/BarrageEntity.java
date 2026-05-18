package com.zjwh.android_wh_physicalfitness.entity.sport;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageEntity;", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageDataEntity;", "totalCount", "", "(Ljava/util/List;I)V", "getList", "()Ljava/util/List;", "getTotalCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BarrageEntity {

    @Nullable
    private final List<BarrageDataEntity> list;
    private final int totalCount;

    public BarrageEntity(@Nullable List<BarrageDataEntity> list, int i) {
        this.list = list;
        this.totalCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BarrageEntity copy$default(BarrageEntity barrageEntity, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = barrageEntity.list;
        }
        if ((i2 & 2) != 0) {
            i = barrageEntity.totalCount;
        }
        return barrageEntity.copy(list, i);
    }

    @Nullable
    public final List<BarrageDataEntity> component1() {
        return this.list;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final BarrageEntity copy(@Nullable List<BarrageDataEntity> list, int totalCount) {
        return new BarrageEntity(list, totalCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BarrageEntity)) {
            return false;
        }
        BarrageEntity barrageEntity = (BarrageEntity) other;
        return Intrinsics.areEqual(this.list, barrageEntity.list) && this.totalCount == barrageEntity.totalCount;
    }

    @Nullable
    public final List<BarrageDataEntity> getList() {
        return this.list;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        List<BarrageDataEntity> list = this.list;
        return ((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.totalCount);
    }

    @NotNull
    public String toString() {
        return "BarrageEntity(list=" + this.list + ", totalCount=" + this.totalCount + ")";
    }
}
