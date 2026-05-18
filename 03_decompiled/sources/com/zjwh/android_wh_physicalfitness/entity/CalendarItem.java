package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/CalendarItem;", "", "scoreDate", "", "status", "", "dateTime", "deviceUid", "", "pointName", "venueName", "(JIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDateTime", "()J", "getDeviceUid", "()Ljava/lang/String;", "getPointName", "getScoreDate", "getStatus", "()I", "getVenueName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CalendarItem {
    private final long dateTime;

    @NotNull
    private final String deviceUid;

    @NotNull
    private final String pointName;
    private final long scoreDate;
    private final int status;

    @NotNull
    private final String venueName;

    public CalendarItem(long j, int i, long j2, @NotNull String deviceUid, @NotNull String pointName, @NotNull String venueName) {
        Intrinsics.checkNotNullParameter(deviceUid, "deviceUid");
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Intrinsics.checkNotNullParameter(venueName, "venueName");
        this.scoreDate = j;
        this.status = i;
        this.dateTime = j2;
        this.deviceUid = deviceUid;
        this.pointName = pointName;
        this.venueName = venueName;
    }

    /* renamed from: component1, reason: from getter */
    public final long getScoreDate() {
        return this.scoreDate;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final long getDateTime() {
        return this.dateTime;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDeviceUid() {
        return this.deviceUid;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPointName() {
        return this.pointName;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getVenueName() {
        return this.venueName;
    }

    @NotNull
    public final CalendarItem copy(long scoreDate, int status, long dateTime, @NotNull String deviceUid, @NotNull String pointName, @NotNull String venueName) {
        Intrinsics.checkNotNullParameter(deviceUid, "deviceUid");
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Intrinsics.checkNotNullParameter(venueName, "venueName");
        return new CalendarItem(scoreDate, status, dateTime, deviceUid, pointName, venueName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarItem)) {
            return false;
        }
        CalendarItem calendarItem = (CalendarItem) other;
        return this.scoreDate == calendarItem.scoreDate && this.status == calendarItem.status && this.dateTime == calendarItem.dateTime && Intrinsics.areEqual(this.deviceUid, calendarItem.deviceUid) && Intrinsics.areEqual(this.pointName, calendarItem.pointName) && Intrinsics.areEqual(this.venueName, calendarItem.venueName);
    }

    public final long getDateTime() {
        return this.dateTime;
    }

    @NotNull
    public final String getDeviceUid() {
        return this.deviceUid;
    }

    @NotNull
    public final String getPointName() {
        return this.pointName;
    }

    public final long getScoreDate() {
        return this.scoreDate;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getVenueName() {
        return this.venueName;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.scoreDate) * 31) + Integer.hashCode(this.status)) * 31) + Long.hashCode(this.dateTime)) * 31) + this.deviceUid.hashCode()) * 31) + this.pointName.hashCode()) * 31) + this.venueName.hashCode();
    }

    @NotNull
    public String toString() {
        return "CalendarItem(scoreDate=" + this.scoreDate + ", status=" + this.status + ", dateTime=" + this.dateTime + ", deviceUid=" + this.deviceUid + ", pointName=" + this.pointName + ", venueName=" + this.venueName + ")";
    }
}
