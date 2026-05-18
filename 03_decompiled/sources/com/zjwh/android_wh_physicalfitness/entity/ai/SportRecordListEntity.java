package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecordListEntity;", "", "scoreDate", "", "frequency", "", "recordInfoList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/RecordInfo;", "(JILjava/util/List;)V", "getFrequency", "()I", "getRecordInfoList", "()Ljava/util/List;", "getScoreDate", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportRecordListEntity {
    private final int frequency;

    @SerializedName("recordInfos")
    @NotNull
    private final List<RecordInfo> recordInfoList;
    private final long scoreDate;

    public SportRecordListEntity(long j, int i, @NotNull List<RecordInfo> recordInfoList) {
        Intrinsics.checkNotNullParameter(recordInfoList, "recordInfoList");
        this.scoreDate = j;
        this.frequency = i;
        this.recordInfoList = recordInfoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SportRecordListEntity copy$default(SportRecordListEntity sportRecordListEntity, long j, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = sportRecordListEntity.scoreDate;
        }
        if ((i2 & 2) != 0) {
            i = sportRecordListEntity.frequency;
        }
        if ((i2 & 4) != 0) {
            list = sportRecordListEntity.recordInfoList;
        }
        return sportRecordListEntity.copy(j, i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final long getScoreDate() {
        return this.scoreDate;
    }

    /* renamed from: component2, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final List<RecordInfo> component3() {
        return this.recordInfoList;
    }

    @NotNull
    public final SportRecordListEntity copy(long scoreDate, int frequency, @NotNull List<RecordInfo> recordInfoList) {
        Intrinsics.checkNotNullParameter(recordInfoList, "recordInfoList");
        return new SportRecordListEntity(scoreDate, frequency, recordInfoList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRecordListEntity)) {
            return false;
        }
        SportRecordListEntity sportRecordListEntity = (SportRecordListEntity) other;
        return this.scoreDate == sportRecordListEntity.scoreDate && this.frequency == sportRecordListEntity.frequency && Intrinsics.areEqual(this.recordInfoList, sportRecordListEntity.recordInfoList);
    }

    public final int getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final List<RecordInfo> getRecordInfoList() {
        return this.recordInfoList;
    }

    public final long getScoreDate() {
        return this.scoreDate;
    }

    public int hashCode() {
        return (((Long.hashCode(this.scoreDate) * 31) + Integer.hashCode(this.frequency)) * 31) + this.recordInfoList.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportRecordListEntity(scoreDate=" + this.scoreDate + ", frequency=" + this.frequency + ", recordInfoList=" + this.recordInfoList + ")";
    }

    public /* synthetic */ SportRecordListEntity(long j, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, (i2 & 4) != 0 ? new ArrayList() : list);
    }
}
