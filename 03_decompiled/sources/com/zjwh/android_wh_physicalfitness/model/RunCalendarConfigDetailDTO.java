package com.zjwh.android_wh_physicalfitness.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarConfigDetailDTO;", "", "weekDay", "", "dayGoal", "", "weekTimes", "height", "weight", "(Ljava/lang/String;IIII)V", "getDayGoal", "()I", "getHeight", "getWeekDay", "()Ljava/lang/String;", "getWeekTimes", "getWeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class RunCalendarConfigDetailDTO {
    private final int dayGoal;
    private final int height;

    @Nullable
    private final String weekDay;
    private final int weekTimes;
    private final int weight;

    public RunCalendarConfigDetailDTO() {
        this(null, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ RunCalendarConfigDetailDTO copy$default(RunCalendarConfigDetailDTO runCalendarConfigDetailDTO, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = runCalendarConfigDetailDTO.weekDay;
        }
        if ((i5 & 2) != 0) {
            i = runCalendarConfigDetailDTO.dayGoal;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = runCalendarConfigDetailDTO.weekTimes;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = runCalendarConfigDetailDTO.height;
        }
        int i8 = i3;
        if ((i5 & 16) != 0) {
            i4 = runCalendarConfigDetailDTO.weight;
        }
        return runCalendarConfigDetailDTO.copy(str, i6, i7, i8, i4);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getWeekDay() {
        return this.weekDay;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDayGoal() {
        return this.dayGoal;
    }

    /* renamed from: component3, reason: from getter */
    public final int getWeekTimes() {
        return this.weekTimes;
    }

    /* renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: component5, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    @NotNull
    public final RunCalendarConfigDetailDTO copy(@Nullable String weekDay, int dayGoal, int weekTimes, int height, int weight) {
        return new RunCalendarConfigDetailDTO(weekDay, dayGoal, weekTimes, height, weight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunCalendarConfigDetailDTO)) {
            return false;
        }
        RunCalendarConfigDetailDTO runCalendarConfigDetailDTO = (RunCalendarConfigDetailDTO) other;
        return Intrinsics.areEqual(this.weekDay, runCalendarConfigDetailDTO.weekDay) && this.dayGoal == runCalendarConfigDetailDTO.dayGoal && this.weekTimes == runCalendarConfigDetailDTO.weekTimes && this.height == runCalendarConfigDetailDTO.height && this.weight == runCalendarConfigDetailDTO.weight;
    }

    public final int getDayGoal() {
        return this.dayGoal;
    }

    public final int getHeight() {
        return this.height;
    }

    @Nullable
    public final String getWeekDay() {
        return this.weekDay;
    }

    public final int getWeekTimes() {
        return this.weekTimes;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        String str = this.weekDay;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.dayGoal)) * 31) + Integer.hashCode(this.weekTimes)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.weight);
    }

    @NotNull
    public String toString() {
        return "RunCalendarConfigDetailDTO(weekDay=" + this.weekDay + ", dayGoal=" + this.dayGoal + ", weekTimes=" + this.weekTimes + ", height=" + this.height + ", weight=" + this.weight + ")";
    }

    public RunCalendarConfigDetailDTO(@Nullable String str, int i, int i2, int i3, int i4) {
        this.weekDay = str;
        this.dayGoal = i;
        this.weekTimes = i2;
        this.height = i3;
        this.weight = i4;
    }

    public /* synthetic */ RunCalendarConfigDetailDTO(String str, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) == 0 ? i4 : 0);
    }
}
