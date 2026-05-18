package com.zjwh.android_wh_physicalfitness.entity;

import com.alibaba.idst.nui.FileUtil;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\u0006\u0010 \u001a\u00020\tJ\u0006\u0010!\u001a\u00020\tJ\u0006\u0010\"\u001a\u00020#J\t\u0010$\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/Clock;", "", "date", "", "month", "distanceCurrentDay", "timeStamp", "", "isCurrentDayInSection", "", "(IIIJZ)V", "getDate", "()I", "getDistanceCurrentDay", "isComplete", "setComplete", "(I)V", "()Z", "setCurrentDayInSection", "(Z)V", "getMonth", "getTimeStamp", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "isFuture", "isToday", "monthDay", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Clock {
    private final int date;
    private final int distanceCurrentDay;
    private int isComplete = -1;
    private boolean isCurrentDayInSection;
    private final int month;
    private final long timeStamp;

    public Clock(int i, int i2, int i3, long j, boolean z) {
        this.date = i;
        this.month = i2;
        this.distanceCurrentDay = i3;
        this.timeStamp = j;
        this.isCurrentDayInSection = z;
    }

    public static /* synthetic */ Clock copy$default(Clock clock, int i, int i2, int i3, long j, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = clock.date;
        }
        if ((i4 & 2) != 0) {
            i2 = clock.month;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = clock.distanceCurrentDay;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            j = clock.timeStamp;
        }
        long j2 = j;
        if ((i4 & 16) != 0) {
            z = clock.isCurrentDayInSection;
        }
        return clock.copy(i, i5, i6, j2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDistanceCurrentDay() {
        return this.distanceCurrentDay;
    }

    /* renamed from: component4, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsCurrentDayInSection() {
        return this.isCurrentDayInSection;
    }

    @NotNull
    public final Clock copy(int date, int month, int distanceCurrentDay, long timeStamp, boolean isCurrentDayInSection) {
        return new Clock(date, month, distanceCurrentDay, timeStamp, isCurrentDayInSection);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Clock)) {
            return false;
        }
        Clock clock = (Clock) other;
        return this.date == clock.date && this.month == clock.month && this.distanceCurrentDay == clock.distanceCurrentDay && this.timeStamp == clock.timeStamp && this.isCurrentDayInSection == clock.isCurrentDayInSection;
    }

    public final int getDate() {
        return this.date;
    }

    public final int getDistanceCurrentDay() {
        return this.distanceCurrentDay;
    }

    public final int getMonth() {
        return this.month;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.date) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.distanceCurrentDay)) * 31) + Long.hashCode(this.timeStamp)) * 31) + Boolean.hashCode(this.isCurrentDayInSection);
    }

    /* renamed from: isComplete, reason: from getter */
    public final int getIsComplete() {
        return this.isComplete;
    }

    public final boolean isCurrentDayInSection() {
        return this.isCurrentDayInSection;
    }

    public final boolean isFuture() {
        return this.distanceCurrentDay < 0;
    }

    public final boolean isToday() {
        return this.distanceCurrentDay == 0;
    }

    @NotNull
    public final String monthDay() {
        return AppExtendKt.go((Pair<? extends Object, ? extends Object>) TuplesKt.to("0" + this.month, Integer.valueOf(this.month)), this.month < 10) + FileUtil.FILE_EXTENSION_SEPARATOR + AppExtendKt.go((Pair<? extends Object, ? extends Object>) TuplesKt.to("0" + this.date, Integer.valueOf(this.date)), this.date < 10);
    }

    public final void setComplete(int i) {
        this.isComplete = i;
    }

    public final void setCurrentDayInSection(boolean z) {
        this.isCurrentDayInSection = z;
    }

    @NotNull
    public String toString() {
        return "Clock(date=" + this.date + ", month=" + this.month + ", distanceCurrentDay=" + this.distanceCurrentDay + ", timeStamp=" + this.timeStamp + ", isCurrentDayInSection=" + this.isCurrentDayInSection + ")";
    }
}
