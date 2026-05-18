package com.zjwh.android_wh_physicalfitness.entity.sport;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageEntityData;", "", "pageList", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageEntity;", "remainingSendingTimes", "", "(Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageEntity;I)V", "getPageList", "()Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageEntity;", "getRemainingSendingTimes", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BarrageEntityData {

    @NotNull
    private final BarrageEntity pageList;
    private final int remainingSendingTimes;

    public BarrageEntityData(@NotNull BarrageEntity pageList, int i) {
        Intrinsics.checkNotNullParameter(pageList, "pageList");
        this.pageList = pageList;
        this.remainingSendingTimes = i;
    }

    public static /* synthetic */ BarrageEntityData copy$default(BarrageEntityData barrageEntityData, BarrageEntity barrageEntity, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            barrageEntity = barrageEntityData.pageList;
        }
        if ((i2 & 2) != 0) {
            i = barrageEntityData.remainingSendingTimes;
        }
        return barrageEntityData.copy(barrageEntity, i);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final BarrageEntity getPageList() {
        return this.pageList;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRemainingSendingTimes() {
        return this.remainingSendingTimes;
    }

    @NotNull
    public final BarrageEntityData copy(@NotNull BarrageEntity pageList, int remainingSendingTimes) {
        Intrinsics.checkNotNullParameter(pageList, "pageList");
        return new BarrageEntityData(pageList, remainingSendingTimes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BarrageEntityData)) {
            return false;
        }
        BarrageEntityData barrageEntityData = (BarrageEntityData) other;
        return Intrinsics.areEqual(this.pageList, barrageEntityData.pageList) && this.remainingSendingTimes == barrageEntityData.remainingSendingTimes;
    }

    @NotNull
    public final BarrageEntity getPageList() {
        return this.pageList;
    }

    public final int getRemainingSendingTimes() {
        return this.remainingSendingTimes;
    }

    public int hashCode() {
        return (this.pageList.hashCode() * 31) + Integer.hashCode(this.remainingSendingTimes);
    }

    @NotNull
    public String toString() {
        return "BarrageEntityData(pageList=" + this.pageList + ", remainingSendingTimes=" + this.remainingSendingTimes + ")";
    }
}
