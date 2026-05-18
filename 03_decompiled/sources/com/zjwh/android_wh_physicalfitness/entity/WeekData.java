package com.zjwh.android_wh_physicalfitness.entity;

import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarModel;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J[\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0010R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012¨\u0006/"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/WeekData;", "", "weekIndex", "", "weekLabel", "", b.s, "Ljava/util/Date;", b.t, "runCalendarData", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", "dailyDistance", "weeklyFrequency", "runningTime", "(ILjava/lang/String;Ljava/util/Date;Ljava/util/Date;Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDailyDistance", "()Ljava/lang/String;", "setDailyDistance", "(Ljava/lang/String;)V", "getEndDate", "()Ljava/util/Date;", "getRunCalendarData", "()Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", "setRunCalendarData", "(Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;)V", "getRunningTime", "setRunningTime", "getStartDate", "getWeekIndex", "()I", "getWeekLabel", "getWeeklyFrequency", "setWeeklyFrequency", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class WeekData {

    @NotNull
    private String dailyDistance;

    @NotNull
    private final Date endDate;

    @Nullable
    private RunCalendarModel runCalendarData;

    @NotNull
    private String runningTime;

    @NotNull
    private final Date startDate;
    private final int weekIndex;

    @NotNull
    private final String weekLabel;

    @NotNull
    private String weeklyFrequency;

    public WeekData(int i, @NotNull String weekLabel, @NotNull Date startDate, @NotNull Date endDate, @Nullable RunCalendarModel runCalendarModel, @NotNull String dailyDistance, @NotNull String weeklyFrequency, @NotNull String runningTime) {
        Intrinsics.checkNotNullParameter(weekLabel, "weekLabel");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(dailyDistance, "dailyDistance");
        Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
        Intrinsics.checkNotNullParameter(runningTime, "runningTime");
        this.weekIndex = i;
        this.weekLabel = weekLabel;
        this.startDate = startDate;
        this.endDate = endDate;
        this.runCalendarData = runCalendarModel;
        this.dailyDistance = dailyDistance;
        this.weeklyFrequency = weeklyFrequency;
        this.runningTime = runningTime;
    }

    /* renamed from: component1, reason: from getter */
    public final int getWeekIndex() {
        return this.weekIndex;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getWeekLabel() {
        return this.weekLabel;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Date getEndDate() {
        return this.endDate;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final RunCalendarModel getRunCalendarData() {
        return this.runCalendarData;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getDailyDistance() {
        return this.dailyDistance;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getWeeklyFrequency() {
        return this.weeklyFrequency;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getRunningTime() {
        return this.runningTime;
    }

    @NotNull
    public final WeekData copy(int weekIndex, @NotNull String weekLabel, @NotNull Date startDate, @NotNull Date endDate, @Nullable RunCalendarModel runCalendarData, @NotNull String dailyDistance, @NotNull String weeklyFrequency, @NotNull String runningTime) {
        Intrinsics.checkNotNullParameter(weekLabel, "weekLabel");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(dailyDistance, "dailyDistance");
        Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
        Intrinsics.checkNotNullParameter(runningTime, "runningTime");
        return new WeekData(weekIndex, weekLabel, startDate, endDate, runCalendarData, dailyDistance, weeklyFrequency, runningTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeekData)) {
            return false;
        }
        WeekData weekData = (WeekData) other;
        return this.weekIndex == weekData.weekIndex && Intrinsics.areEqual(this.weekLabel, weekData.weekLabel) && Intrinsics.areEqual(this.startDate, weekData.startDate) && Intrinsics.areEqual(this.endDate, weekData.endDate) && Intrinsics.areEqual(this.runCalendarData, weekData.runCalendarData) && Intrinsics.areEqual(this.dailyDistance, weekData.dailyDistance) && Intrinsics.areEqual(this.weeklyFrequency, weekData.weeklyFrequency) && Intrinsics.areEqual(this.runningTime, weekData.runningTime);
    }

    @NotNull
    public final String getDailyDistance() {
        return this.dailyDistance;
    }

    @NotNull
    public final Date getEndDate() {
        return this.endDate;
    }

    @Nullable
    public final RunCalendarModel getRunCalendarData() {
        return this.runCalendarData;
    }

    @NotNull
    public final String getRunningTime() {
        return this.runningTime;
    }

    @NotNull
    public final Date getStartDate() {
        return this.startDate;
    }

    public final int getWeekIndex() {
        return this.weekIndex;
    }

    @NotNull
    public final String getWeekLabel() {
        return this.weekLabel;
    }

    @NotNull
    public final String getWeeklyFrequency() {
        return this.weeklyFrequency;
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.weekIndex) * 31) + this.weekLabel.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31;
        RunCalendarModel runCalendarModel = this.runCalendarData;
        return ((((((hashCode + (runCalendarModel == null ? 0 : runCalendarModel.hashCode())) * 31) + this.dailyDistance.hashCode()) * 31) + this.weeklyFrequency.hashCode()) * 31) + this.runningTime.hashCode();
    }

    public final void setDailyDistance(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dailyDistance = str;
    }

    public final void setRunCalendarData(@Nullable RunCalendarModel runCalendarModel) {
        this.runCalendarData = runCalendarModel;
    }

    public final void setRunningTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.runningTime = str;
    }

    public final void setWeeklyFrequency(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.weeklyFrequency = str;
    }

    @NotNull
    public String toString() {
        return "WeekData(weekIndex=" + this.weekIndex + ", weekLabel=" + this.weekLabel + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", runCalendarData=" + this.runCalendarData + ", dailyDistance=" + this.dailyDistance + ", weeklyFrequency=" + this.weeklyFrequency + ", runningTime=" + this.runningTime + ")";
    }

    public /* synthetic */ WeekData(int i, String str, Date date, Date date2, RunCalendarModel runCalendarModel, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, date2, (i2 & 16) != 0 ? null : runCalendarModel, (i2 & 32) != 0 ? "0公里" : str2, (i2 & 64) != 0 ? "0次" : str3, (i2 & 128) != 0 ? "" : str4);
    }
}
