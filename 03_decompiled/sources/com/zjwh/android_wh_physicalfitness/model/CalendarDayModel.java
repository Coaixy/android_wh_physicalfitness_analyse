package com.zjwh.android_wh_physicalfitness.model;

import com.huawei.hms.hihealth.data.Field;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0010HÆ\u0003Jc\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010,\u001a\u00020\u000bJ\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006/"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayModel;", "", "date", "Ljava/util/Date;", "dayOfMonth", "", "dayOfWeek", "", "status", "Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayStatus;", "goal", "", "actualDistance", "validDistance", Field.NUTRIENTS_FACTS_CALORIES, "isToday", "", "(Ljava/util/Date;ILjava/lang/String;Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayStatus;FFFIZ)V", "getActualDistance", "()F", "getCalories", "()I", "getDate", "()Ljava/util/Date;", "getDayOfMonth", "getDayOfWeek", "()Ljava/lang/String;", "getGoal", "()Z", "getStatus", "()Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayStatus;", "getValidDistance", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getInvalidDistance", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class CalendarDayModel {
    private final float actualDistance;
    private final int calories;

    @NotNull
    private final Date date;
    private final int dayOfMonth;

    @NotNull
    private final String dayOfWeek;
    private final float goal;
    private final boolean isToday;

    @NotNull
    private final CalendarDayStatus status;
    private final float validDistance;

    public CalendarDayModel(@NotNull Date date, int i, @NotNull String dayOfWeek, @NotNull CalendarDayStatus status, float f, float f2, float f3, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(status, "status");
        this.date = date;
        this.dayOfMonth = i;
        this.dayOfWeek = dayOfWeek;
        this.status = status;
        this.goal = f;
        this.actualDistance = f2;
        this.validDistance = f3;
        this.calories = i2;
        this.isToday = z;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDayOfWeek() {
        return this.dayOfWeek;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final CalendarDayStatus getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final float getGoal() {
        return this.goal;
    }

    /* renamed from: component6, reason: from getter */
    public final float getActualDistance() {
        return this.actualDistance;
    }

    /* renamed from: component7, reason: from getter */
    public final float getValidDistance() {
        return this.validDistance;
    }

    /* renamed from: component8, reason: from getter */
    public final int getCalories() {
        return this.calories;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsToday() {
        return this.isToday;
    }

    @NotNull
    public final CalendarDayModel copy(@NotNull Date date, int dayOfMonth, @NotNull String dayOfWeek, @NotNull CalendarDayStatus status, float goal, float actualDistance, float validDistance, int calories, boolean isToday) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(status, "status");
        return new CalendarDayModel(date, dayOfMonth, dayOfWeek, status, goal, actualDistance, validDistance, calories, isToday);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarDayModel)) {
            return false;
        }
        CalendarDayModel calendarDayModel = (CalendarDayModel) other;
        return Intrinsics.areEqual(this.date, calendarDayModel.date) && this.dayOfMonth == calendarDayModel.dayOfMonth && Intrinsics.areEqual(this.dayOfWeek, calendarDayModel.dayOfWeek) && this.status == calendarDayModel.status && Float.compare(this.goal, calendarDayModel.goal) == 0 && Float.compare(this.actualDistance, calendarDayModel.actualDistance) == 0 && Float.compare(this.validDistance, calendarDayModel.validDistance) == 0 && this.calories == calendarDayModel.calories && this.isToday == calendarDayModel.isToday;
    }

    public final float getActualDistance() {
        return this.actualDistance;
    }

    public final int getCalories() {
        return this.calories;
    }

    @NotNull
    public final Date getDate() {
        return this.date;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    @NotNull
    public final String getDayOfWeek() {
        return this.dayOfWeek;
    }

    public final float getGoal() {
        return this.goal;
    }

    public final float getInvalidDistance() {
        return Math.min(this.actualDistance, this.goal) - this.validDistance;
    }

    @NotNull
    public final CalendarDayStatus getStatus() {
        return this.status;
    }

    public final float getValidDistance() {
        return this.validDistance;
    }

    public int hashCode() {
        return (((((((((((((((this.date.hashCode() * 31) + Integer.hashCode(this.dayOfMonth)) * 31) + this.dayOfWeek.hashCode()) * 31) + this.status.hashCode()) * 31) + Float.hashCode(this.goal)) * 31) + Float.hashCode(this.actualDistance)) * 31) + Float.hashCode(this.validDistance)) * 31) + Integer.hashCode(this.calories)) * 31) + Boolean.hashCode(this.isToday);
    }

    public final boolean isToday() {
        return this.isToday;
    }

    @NotNull
    public String toString() {
        return "CalendarDayModel(date=" + this.date + ", dayOfMonth=" + this.dayOfMonth + ", dayOfWeek=" + this.dayOfWeek + ", status=" + this.status + ", goal=" + this.goal + ", actualDistance=" + this.actualDistance + ", validDistance=" + this.validDistance + ", calories=" + this.calories + ", isToday=" + this.isToday + ")";
    }

    public /* synthetic */ CalendarDayModel(Date date, int i, String str, CalendarDayStatus calendarDayStatus, float f, float f2, float f3, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(date, i, str, calendarDayStatus, (i3 & 16) != 0 ? 0.0f : f, (i3 & 32) != 0 ? 0.0f : f2, (i3 & 64) != 0 ? 0.0f : f3, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? false : z);
    }
}
