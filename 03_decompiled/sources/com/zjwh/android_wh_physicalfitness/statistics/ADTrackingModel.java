package com.zjwh.android_wh_physicalfitness.statistics;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0003HÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001a\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0016\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010\u001e¨\u00066"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "", "type", "", "adPosition", "", "hasAd", "createdTime", "", "startType", "adId", "barrierState", "unid", "platformType", "strategyId", "crowdId", "matchSourceType", "(ILjava/lang/String;IJILjava/lang/String;Ljava/lang/String;IIJJI)V", "getAdId", "()Ljava/lang/String;", "getAdPosition", "getBarrierState", "getCreatedTime", "()J", "getCrowdId", "getHasAd", "()I", "getMatchSourceType", "getPlatformType", "setPlatformType", "(I)V", "getStartType", "getStrategyId", "getType", "getUnid", "setUnid", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class ADTrackingModel {

    @SerializedName("adId")
    @NotNull
    private final String adId;

    @SerializedName("adPosition")
    @NotNull
    private final String adPosition;

    @SerializedName("barrierState")
    @NotNull
    private final String barrierState;

    @SerializedName("createdTime")
    private final long createdTime;

    @SerializedName("crowdId")
    private final long crowdId;

    @SerializedName("hasAd")
    private final int hasAd;

    @SerializedName("matchSourceType")
    private final int matchSourceType;

    @SerializedName("platformType")
    private int platformType;

    @SerializedName("startType")
    private final int startType;

    @SerializedName("strategyId")
    private final long strategyId;

    @SerializedName("type")
    private final int type;

    @SerializedName("unid")
    private int unid;

    public ADTrackingModel(int i, @NotNull String adPosition, int i2, long j, int i3, @NotNull String adId, @NotNull String barrierState, int i4, int i5, long j2, long j3, int i6) {
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(barrierState, "barrierState");
        this.type = i;
        this.adPosition = adPosition;
        this.hasAd = i2;
        this.createdTime = j;
        this.startType = i3;
        this.adId = adId;
        this.barrierState = barrierState;
        this.unid = i4;
        this.platformType = i5;
        this.strategyId = j2;
        this.crowdId = j3;
        this.matchSourceType = i6;
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component10, reason: from getter */
    public final long getStrategyId() {
        return this.strategyId;
    }

    /* renamed from: component11, reason: from getter */
    public final long getCrowdId() {
        return this.crowdId;
    }

    /* renamed from: component12, reason: from getter */
    public final int getMatchSourceType() {
        return this.matchSourceType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAdPosition() {
        return this.adPosition;
    }

    /* renamed from: component3, reason: from getter */
    public final int getHasAd() {
        return this.hasAd;
    }

    /* renamed from: component4, reason: from getter */
    public final long getCreatedTime() {
        return this.createdTime;
    }

    /* renamed from: component5, reason: from getter */
    public final int getStartType() {
        return this.startType;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getBarrierState() {
        return this.barrierState;
    }

    /* renamed from: component8, reason: from getter */
    public final int getUnid() {
        return this.unid;
    }

    /* renamed from: component9, reason: from getter */
    public final int getPlatformType() {
        return this.platformType;
    }

    @NotNull
    public final ADTrackingModel copy(int type, @NotNull String adPosition, int hasAd, long createdTime, int startType, @NotNull String adId, @NotNull String barrierState, int unid, int platformType, long strategyId, long crowdId, int matchSourceType) {
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(barrierState, "barrierState");
        return new ADTrackingModel(type, adPosition, hasAd, createdTime, startType, adId, barrierState, unid, platformType, strategyId, crowdId, matchSourceType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ADTrackingModel)) {
            return false;
        }
        ADTrackingModel aDTrackingModel = (ADTrackingModel) other;
        return this.type == aDTrackingModel.type && Intrinsics.areEqual(this.adPosition, aDTrackingModel.adPosition) && this.hasAd == aDTrackingModel.hasAd && this.createdTime == aDTrackingModel.createdTime && this.startType == aDTrackingModel.startType && Intrinsics.areEqual(this.adId, aDTrackingModel.adId) && Intrinsics.areEqual(this.barrierState, aDTrackingModel.barrierState) && this.unid == aDTrackingModel.unid && this.platformType == aDTrackingModel.platformType && this.strategyId == aDTrackingModel.strategyId && this.crowdId == aDTrackingModel.crowdId && this.matchSourceType == aDTrackingModel.matchSourceType;
    }

    @NotNull
    public final String getAdId() {
        return this.adId;
    }

    @NotNull
    public final String getAdPosition() {
        return this.adPosition;
    }

    @NotNull
    public final String getBarrierState() {
        return this.barrierState;
    }

    public final long getCreatedTime() {
        return this.createdTime;
    }

    public final long getCrowdId() {
        return this.crowdId;
    }

    public final int getHasAd() {
        return this.hasAd;
    }

    public final int getMatchSourceType() {
        return this.matchSourceType;
    }

    public final int getPlatformType() {
        return this.platformType;
    }

    public final int getStartType() {
        return this.startType;
    }

    public final long getStrategyId() {
        return this.strategyId;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUnid() {
        return this.unid;
    }

    public int hashCode() {
        return (((((((((((((((((((((Integer.hashCode(this.type) * 31) + this.adPosition.hashCode()) * 31) + Integer.hashCode(this.hasAd)) * 31) + Long.hashCode(this.createdTime)) * 31) + Integer.hashCode(this.startType)) * 31) + this.adId.hashCode()) * 31) + this.barrierState.hashCode()) * 31) + Integer.hashCode(this.unid)) * 31) + Integer.hashCode(this.platformType)) * 31) + Long.hashCode(this.strategyId)) * 31) + Long.hashCode(this.crowdId)) * 31) + Integer.hashCode(this.matchSourceType);
    }

    public final void setPlatformType(int i) {
        this.platformType = i;
    }

    public final void setUnid(int i) {
        this.unid = i;
    }

    @NotNull
    public String toString() {
        return "ADTrackingModel(type=" + this.type + ", adPosition=" + this.adPosition + ", hasAd=" + this.hasAd + ", createdTime=" + this.createdTime + ", startType=" + this.startType + ", adId=" + this.adId + ", barrierState=" + this.barrierState + ", unid=" + this.unid + ", platformType=" + this.platformType + ", strategyId=" + this.strategyId + ", crowdId=" + this.crowdId + ", matchSourceType=" + this.matchSourceType + ")";
    }

    public /* synthetic */ ADTrackingModel(int i, String str, int i2, long j, int i3, String str2, String str3, int i4, int i5, long j2, long j3, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, j, i3, str2, str3, (i7 & 128) != 0 ? 0 : i4, (i7 & 256) != 0 ? 0 : i5, (i7 & 512) != 0 ? 0L : j2, (i7 & 1024) != 0 ? 0L : j3, (i7 & 2048) != 0 ? 0 : i6);
    }
}
