package com.zjwh.android_wh_physicalfitness.entity.ad;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014Jj\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u0010¨\u0006)"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/AdUserMatchDTO;", "", "coldHotType", "", "crowdId", "", "isShow", "matchSlotType", "startInterval", "startUnit", "strategyId", "matchSourceType", "(ILjava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;)V", "getColdHotType", "()I", "getCrowdId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMatchSlotType", "getMatchSourceType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartInterval", "getStartUnit", "getStrategyId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/entity/ad/AdUserMatchDTO;", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AdUserMatchDTO {
    private final int coldHotType;

    @Nullable
    private final Long crowdId;

    @Nullable
    private final Long isShow;
    private final int matchSlotType;

    @Nullable
    private final Integer matchSourceType;

    @Nullable
    private final Long startInterval;

    @Nullable
    private final Integer startUnit;

    @Nullable
    private final Long strategyId;

    public AdUserMatchDTO(int i, @Nullable Long l, @Nullable Long l2, int i2, @Nullable Long l3, @Nullable Integer num, @Nullable Long l4, @Nullable Integer num2) {
        this.coldHotType = i;
        this.crowdId = l;
        this.isShow = l2;
        this.matchSlotType = i2;
        this.startInterval = l3;
        this.startUnit = num;
        this.strategyId = l4;
        this.matchSourceType = num2;
    }

    /* renamed from: component1, reason: from getter */
    public final int getColdHotType() {
        return this.coldHotType;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Long getCrowdId() {
        return this.crowdId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Long getIsShow() {
        return this.isShow;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMatchSlotType() {
        return this.matchSlotType;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Long getStartInterval() {
        return this.startInterval;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getStartUnit() {
        return this.startUnit;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Long getStrategyId() {
        return this.strategyId;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getMatchSourceType() {
        return this.matchSourceType;
    }

    @NotNull
    public final AdUserMatchDTO copy(int coldHotType, @Nullable Long crowdId, @Nullable Long isShow, int matchSlotType, @Nullable Long startInterval, @Nullable Integer startUnit, @Nullable Long strategyId, @Nullable Integer matchSourceType) {
        return new AdUserMatchDTO(coldHotType, crowdId, isShow, matchSlotType, startInterval, startUnit, strategyId, matchSourceType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUserMatchDTO)) {
            return false;
        }
        AdUserMatchDTO adUserMatchDTO = (AdUserMatchDTO) other;
        return this.coldHotType == adUserMatchDTO.coldHotType && Intrinsics.areEqual(this.crowdId, adUserMatchDTO.crowdId) && Intrinsics.areEqual(this.isShow, adUserMatchDTO.isShow) && this.matchSlotType == adUserMatchDTO.matchSlotType && Intrinsics.areEqual(this.startInterval, adUserMatchDTO.startInterval) && Intrinsics.areEqual(this.startUnit, adUserMatchDTO.startUnit) && Intrinsics.areEqual(this.strategyId, adUserMatchDTO.strategyId) && Intrinsics.areEqual(this.matchSourceType, adUserMatchDTO.matchSourceType);
    }

    public final int getColdHotType() {
        return this.coldHotType;
    }

    @Nullable
    public final Long getCrowdId() {
        return this.crowdId;
    }

    public final int getMatchSlotType() {
        return this.matchSlotType;
    }

    @Nullable
    public final Integer getMatchSourceType() {
        return this.matchSourceType;
    }

    @Nullable
    public final Long getStartInterval() {
        return this.startInterval;
    }

    @Nullable
    public final Integer getStartUnit() {
        return this.startUnit;
    }

    @Nullable
    public final Long getStrategyId() {
        return this.strategyId;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.coldHotType) * 31;
        Long l = this.crowdId;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.isShow;
        int hashCode3 = (((hashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31) + Integer.hashCode(this.matchSlotType)) * 31;
        Long l3 = this.startInterval;
        int hashCode4 = (hashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.startUnit;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Long l4 = this.strategyId;
        int hashCode6 = (hashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Integer num2 = this.matchSourceType;
        return hashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    @Nullable
    public final Long isShow() {
        return this.isShow;
    }

    @NotNull
    public String toString() {
        return "AdUserMatchDTO(coldHotType=" + this.coldHotType + ", crowdId=" + this.crowdId + ", isShow=" + this.isShow + ", matchSlotType=" + this.matchSlotType + ", startInterval=" + this.startInterval + ", startUnit=" + this.startUnit + ", strategyId=" + this.strategyId + ", matchSourceType=" + this.matchSourceType + ")";
    }

    public /* synthetic */ AdUserMatchDTO(int i, Long l, Long l2, int i2, Long l3, Integer num, Long l4, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? null : l, (i3 & 4) != 0 ? null : l2, i2, (i3 & 16) != 0 ? 0L : l3, (i3 & 32) != 0 ? 1 : num, (i3 & 64) != 0 ? null : l4, (i3 & 128) != 0 ? null : num2);
    }
}
