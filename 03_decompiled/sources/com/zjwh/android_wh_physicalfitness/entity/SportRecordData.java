package com.zjwh.android_wh_physicalfitness.entity;

import com.huawei.openalliance.ad.constant.br;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0080\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\tHÖ\u0001R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001d¨\u00063"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/SportRecordData;", "", "id", "", "startTime", "", br.f.h, "exerciseDuration", "venueName", "", "status", "reason", "refuseReason", "appealStatus", "images", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageInfo;", "(IJJJLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getAppealStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEndTime", "()J", "getExerciseDuration", "getId", "()I", "getImages", "()Ljava/util/List;", "getReason", "()Ljava/lang/String;", "getRefuseReason", "getStartTime", "getStatus", "getVenueName", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IJJJLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/zjwh/android_wh_physicalfitness/entity/SportRecordData;", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportRecordData {

    @Nullable
    private final Integer appealStatus;
    private final long endTime;
    private final long exerciseDuration;
    private final int id;

    @Nullable
    private final List<ImageInfo> images;

    @Nullable
    private final String reason;

    @Nullable
    private final String refuseReason;
    private final long startTime;
    private final int status;

    @NotNull
    private final String venueName;

    public SportRecordData(int i, long j, long j2, long j3, @NotNull String venueName, int i2, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<ImageInfo> list) {
        Intrinsics.checkNotNullParameter(venueName, "venueName");
        this.id = i;
        this.startTime = j;
        this.endTime = j2;
        this.exerciseDuration = j3;
        this.venueName = venueName;
        this.status = i2;
        this.reason = str;
        this.refuseReason = str2;
        this.appealStatus = num;
        this.images = list;
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    public final List<ImageInfo> component10() {
        return this.images;
    }

    /* renamed from: component2, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: component3, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: component4, reason: from getter */
    public final long getExerciseDuration() {
        return this.exerciseDuration;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getVenueName() {
        return this.venueName;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getRefuseReason() {
        return this.refuseReason;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getAppealStatus() {
        return this.appealStatus;
    }

    @NotNull
    public final SportRecordData copy(int id, long startTime, long endTime, long exerciseDuration, @NotNull String venueName, int status, @Nullable String reason, @Nullable String refuseReason, @Nullable Integer appealStatus, @Nullable List<ImageInfo> images) {
        Intrinsics.checkNotNullParameter(venueName, "venueName");
        return new SportRecordData(id, startTime, endTime, exerciseDuration, venueName, status, reason, refuseReason, appealStatus, images);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRecordData)) {
            return false;
        }
        SportRecordData sportRecordData = (SportRecordData) other;
        return this.id == sportRecordData.id && this.startTime == sportRecordData.startTime && this.endTime == sportRecordData.endTime && this.exerciseDuration == sportRecordData.exerciseDuration && Intrinsics.areEqual(this.venueName, sportRecordData.venueName) && this.status == sportRecordData.status && Intrinsics.areEqual(this.reason, sportRecordData.reason) && Intrinsics.areEqual(this.refuseReason, sportRecordData.refuseReason) && Intrinsics.areEqual(this.appealStatus, sportRecordData.appealStatus) && Intrinsics.areEqual(this.images, sportRecordData.images);
    }

    @Nullable
    public final Integer getAppealStatus() {
        return this.appealStatus;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getExerciseDuration() {
        return this.exerciseDuration;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final List<ImageInfo> getImages() {
        return this.images;
    }

    @Nullable
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    public final String getRefuseReason() {
        return this.refuseReason;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getVenueName() {
        return this.venueName;
    }

    public int hashCode() {
        int hashCode = ((((((((((Integer.hashCode(this.id) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Long.hashCode(this.exerciseDuration)) * 31) + this.venueName.hashCode()) * 31) + Integer.hashCode(this.status)) * 31;
        String str = this.reason;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.refuseReason;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.appealStatus;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        List<ImageInfo> list = this.images;
        return hashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SportRecordData(id=" + this.id + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", exerciseDuration=" + this.exerciseDuration + ", venueName=" + this.venueName + ", status=" + this.status + ", reason=" + this.reason + ", refuseReason=" + this.refuseReason + ", appealStatus=" + this.appealStatus + ", images=" + this.images + ")";
    }

    public /* synthetic */ SportRecordData(int i, long j, long j2, long j3, String str, int i2, String str2, String str3, Integer num, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, j3, str, i2, str2, str3, (i3 & 256) != 0 ? null : num, list);
    }
}
