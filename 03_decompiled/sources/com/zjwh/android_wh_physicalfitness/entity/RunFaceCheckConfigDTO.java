package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJl\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0006HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "", "enable", "", "type", "", "", "checkValidTime", "checkPointMin", "checkPointMax", "hasFace", "checkRunValidTime", "checkLength", "(ZLjava/util/List;IIILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCheckLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCheckPointMax", "()I", "getCheckPointMin", "getCheckRunValidTime", "getCheckValidTime", "getEnable", "()Z", "getHasFace", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ZLjava/util/List;IIILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "equals", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunFaceCheckConfigDTO {

    @Nullable
    private final Integer checkLength;
    private final int checkPointMax;
    private final int checkPointMin;

    @Nullable
    private final Integer checkRunValidTime;
    private final int checkValidTime;
    private final boolean enable;

    @Nullable
    private final Boolean hasFace;

    @Nullable
    private final List<Integer> type;

    public RunFaceCheckConfigDTO(boolean z, @Nullable List<Integer> list, int i, int i2, int i3, @Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2) {
        this.enable = z;
        this.type = list;
        this.checkValidTime = i;
        this.checkPointMin = i2;
        this.checkPointMax = i3;
        this.hasFace = bool;
        this.checkRunValidTime = num;
        this.checkLength = num2;
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCheckValidTime() {
        return this.checkValidTime;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCheckPointMin() {
        return this.checkPointMin;
    }

    /* renamed from: component5, reason: from getter */
    public final int getCheckPointMax() {
        return this.checkPointMax;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Boolean getHasFace() {
        return this.hasFace;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getCheckRunValidTime() {
        return this.checkRunValidTime;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getCheckLength() {
        return this.checkLength;
    }

    @NotNull
    public final RunFaceCheckConfigDTO copy(boolean enable, @Nullable List<Integer> type, int checkValidTime, int checkPointMin, int checkPointMax, @Nullable Boolean hasFace, @Nullable Integer checkRunValidTime, @Nullable Integer checkLength) {
        return new RunFaceCheckConfigDTO(enable, type, checkValidTime, checkPointMin, checkPointMax, hasFace, checkRunValidTime, checkLength);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunFaceCheckConfigDTO)) {
            return false;
        }
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = (RunFaceCheckConfigDTO) other;
        return this.enable == runFaceCheckConfigDTO.enable && Intrinsics.areEqual(this.type, runFaceCheckConfigDTO.type) && this.checkValidTime == runFaceCheckConfigDTO.checkValidTime && this.checkPointMin == runFaceCheckConfigDTO.checkPointMin && this.checkPointMax == runFaceCheckConfigDTO.checkPointMax && Intrinsics.areEqual(this.hasFace, runFaceCheckConfigDTO.hasFace) && Intrinsics.areEqual(this.checkRunValidTime, runFaceCheckConfigDTO.checkRunValidTime) && Intrinsics.areEqual(this.checkLength, runFaceCheckConfigDTO.checkLength);
    }

    @Nullable
    public final Integer getCheckLength() {
        return this.checkLength;
    }

    public final int getCheckPointMax() {
        return this.checkPointMax;
    }

    public final int getCheckPointMin() {
        return this.checkPointMin;
    }

    @Nullable
    public final Integer getCheckRunValidTime() {
        return this.checkRunValidTime;
    }

    public final int getCheckValidTime() {
        return this.checkValidTime;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Boolean getHasFace() {
        return this.hasFace;
    }

    @Nullable
    public final List<Integer> getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.enable) * 31;
        List<Integer> list = this.type;
        int hashCode2 = (((((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.checkValidTime)) * 31) + Integer.hashCode(this.checkPointMin)) * 31) + Integer.hashCode(this.checkPointMax)) * 31;
        Boolean bool = this.hasFace;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.checkRunValidTime;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.checkLength;
        return hashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RunFaceCheckConfigDTO(enable=" + this.enable + ", type=" + this.type + ", checkValidTime=" + this.checkValidTime + ", checkPointMin=" + this.checkPointMin + ", checkPointMax=" + this.checkPointMax + ", hasFace=" + this.hasFace + ", checkRunValidTime=" + this.checkRunValidTime + ", checkLength=" + this.checkLength + ")";
    }

    public /* synthetic */ RunFaceCheckConfigDTO(boolean z, List list, int i, int i2, int i3, Boolean bool, Integer num, Integer num2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i4 & 2) != 0 ? null : list, i, i2, i3, (i4 & 32) != 0 ? Boolean.FALSE : bool, (i4 & 64) != 0 ? 0 : num, (i4 & 128) != 0 ? 0 : num2);
    }
}
