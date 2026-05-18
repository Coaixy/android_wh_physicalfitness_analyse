package com.zjwh.android_wh_physicalfitness.model;

import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006)"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarConfigModel;", "", "id", "", "uid", "unid", "startTime", "", br.f.h, "enable", "type", "", "runCalendarConfigDetailDTO", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarConfigDetailDTO;", "(IIIJJILjava/lang/String;Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarConfigDetailDTO;)V", "getEnable", "()I", "getEndTime", "()J", "getId", "getRunCalendarConfigDetailDTO", "()Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarConfigDetailDTO;", "getStartTime", "getType", "()Ljava/lang/String;", "getUid", "getUnid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class RunCalendarConfigModel {
    private final int enable;
    private final long endTime;
    private final int id;

    @NotNull
    private final RunCalendarConfigDetailDTO runCalendarConfigDetailDTO;
    private final long startTime;

    @NotNull
    private final String type;
    private final int uid;
    private final int unid;

    public RunCalendarConfigModel() {
        this(0, 0, 0, 0L, 0L, 0, null, null, 255, null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    /* renamed from: component3, reason: from getter */
    public final int getUnid() {
        return this.unid;
    }

    /* renamed from: component4, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: component5, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: component6, reason: from getter */
    public final int getEnable() {
        return this.enable;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final RunCalendarConfigDetailDTO getRunCalendarConfigDetailDTO() {
        return this.runCalendarConfigDetailDTO;
    }

    @NotNull
    public final RunCalendarConfigModel copy(int id, int uid, int unid, long startTime, long endTime, int enable, @NotNull String type, @NotNull RunCalendarConfigDetailDTO runCalendarConfigDetailDTO) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(runCalendarConfigDetailDTO, "runCalendarConfigDetailDTO");
        return new RunCalendarConfigModel(id, uid, unid, startTime, endTime, enable, type, runCalendarConfigDetailDTO);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunCalendarConfigModel)) {
            return false;
        }
        RunCalendarConfigModel runCalendarConfigModel = (RunCalendarConfigModel) other;
        return this.id == runCalendarConfigModel.id && this.uid == runCalendarConfigModel.uid && this.unid == runCalendarConfigModel.unid && this.startTime == runCalendarConfigModel.startTime && this.endTime == runCalendarConfigModel.endTime && this.enable == runCalendarConfigModel.enable && Intrinsics.areEqual(this.type, runCalendarConfigModel.type) && Intrinsics.areEqual(this.runCalendarConfigDetailDTO, runCalendarConfigModel.runCalendarConfigDetailDTO);
    }

    public final int getEnable() {
        return this.enable;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final RunCalendarConfigDetailDTO getRunCalendarConfigDetailDTO() {
        return this.runCalendarConfigDetailDTO;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int getUid() {
        return this.uid;
    }

    public final int getUnid() {
        return this.unid;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.uid)) * 31) + Integer.hashCode(this.unid)) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.enable)) * 31) + this.type.hashCode()) * 31) + this.runCalendarConfigDetailDTO.hashCode();
    }

    @NotNull
    public String toString() {
        return "RunCalendarConfigModel(id=" + this.id + ", uid=" + this.uid + ", unid=" + this.unid + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", enable=" + this.enable + ", type=" + this.type + ", runCalendarConfigDetailDTO=" + this.runCalendarConfigDetailDTO + ")";
    }

    public RunCalendarConfigModel(int i, int i2, int i3, long j, long j2, int i4, @NotNull String type, @NotNull RunCalendarConfigDetailDTO runCalendarConfigDetailDTO) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(runCalendarConfigDetailDTO, "runCalendarConfigDetailDTO");
        this.id = i;
        this.uid = i2;
        this.unid = i3;
        this.startTime = j;
        this.endTime = j2;
        this.enable = i4;
        this.type = type;
        this.runCalendarConfigDetailDTO = runCalendarConfigDetailDTO;
    }

    public /* synthetic */ RunCalendarConfigModel(int i, int i2, int i3, long j, long j2, int i4, String str, RunCalendarConfigDetailDTO runCalendarConfigDetailDTO, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0L : j, (i5 & 16) == 0 ? j2 : 0L, (i5 & 32) == 0 ? i4 : 0, (i5 & 64) != 0 ? "" : str, (i5 & 128) != 0 ? new RunCalendarConfigDetailDTO(null, 0, 0, 0, 0, 31, null) : runCalendarConfigDetailDTO);
    }
}
