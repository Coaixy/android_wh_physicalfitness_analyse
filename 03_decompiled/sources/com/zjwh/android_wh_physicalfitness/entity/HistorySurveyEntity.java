package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J<\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/HistorySurveyEntity;", "", "id", "", "name", "", "rewardName", "startTime", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "()Ljava/lang/String;", "getRewardName", "getStartTime", "()J", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;J)Lcom/zjwh/android_wh_physicalfitness/entity/HistorySurveyEntity;", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HistorySurveyEntity {

    @Nullable
    private final Long id;

    @Nullable
    private final String name;

    @Nullable
    private final String rewardName;
    private final long startTime;

    public HistorySurveyEntity() {
        this(null, null, null, 0L, 15, null);
    }

    public static /* synthetic */ HistorySurveyEntity copy$default(HistorySurveyEntity historySurveyEntity, Long l, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            l = historySurveyEntity.id;
        }
        if ((i & 2) != 0) {
            str = historySurveyEntity.name;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = historySurveyEntity.rewardName;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            j = historySurveyEntity.startTime;
        }
        return historySurveyEntity.copy(l, str3, str4, j);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getRewardName() {
        return this.rewardName;
    }

    /* renamed from: component4, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final HistorySurveyEntity copy(@Nullable Long id, @Nullable String name, @Nullable String rewardName, long startTime) {
        return new HistorySurveyEntity(id, name, rewardName, startTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistorySurveyEntity)) {
            return false;
        }
        HistorySurveyEntity historySurveyEntity = (HistorySurveyEntity) other;
        return Intrinsics.areEqual(this.id, historySurveyEntity.id) && Intrinsics.areEqual(this.name, historySurveyEntity.name) && Intrinsics.areEqual(this.rewardName, historySurveyEntity.rewardName) && this.startTime == historySurveyEntity.startTime;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getRewardName() {
        return this.rewardName;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        Long l = this.id;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rewardName;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.startTime);
    }

    @NotNull
    public String toString() {
        return "HistorySurveyEntity(id=" + this.id + ", name=" + this.name + ", rewardName=" + this.rewardName + ", startTime=" + this.startTime + ")";
    }

    public HistorySurveyEntity(@Nullable Long l, @Nullable String str, @Nullable String str2, long j) {
        this.id = l;
        this.name = str;
        this.rewardName = str2;
        this.startTime = j;
    }

    public /* synthetic */ HistorySurveyEntity(Long l, String str, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) == 0 ? str2 : null, (i & 8) != 0 ? 0L : j);
    }
}
