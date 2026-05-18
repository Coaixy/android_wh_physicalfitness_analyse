package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003¢\u0006\u0002\u0010\u0013J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003Jy\u0010-\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0006HÖ\u0001J\t\u00102\u001a\u00020\tHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017¨\u00063"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/GymTrainingData;", "", "calendarList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/CalendarItem;", "finishCount", "", "totalCount", "stuCode", "", "stuName", "score", "taskStartDate", "", "taskEndDate", "taskRuleDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/TaskRuleDetail;", "sportRecordList", "Lcom/zjwh/android_wh_physicalfitness/entity/SportRecordData;", "(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;IJJLcom/zjwh/android_wh_physicalfitness/entity/TaskRuleDetail;Ljava/util/List;)V", "getCalendarList", "()Ljava/util/List;", "getFinishCount", "()I", "getScore", "getSportRecordList", "getStuCode", "()Ljava/lang/String;", "getStuName", "getTaskEndDate", "()J", "getTaskRuleDetail", "()Lcom/zjwh/android_wh_physicalfitness/entity/TaskRuleDetail;", "getTaskStartDate", "getTotalCount", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class GymTrainingData {

    @NotNull
    private final List<CalendarItem> calendarList;
    private final int finishCount;
    private final int score;

    @NotNull
    private final List<SportRecordData> sportRecordList;

    @NotNull
    private final String stuCode;

    @NotNull
    private final String stuName;
    private final long taskEndDate;

    @NotNull
    private final TaskRuleDetail taskRuleDetail;
    private final long taskStartDate;
    private final int totalCount;

    public GymTrainingData(@NotNull List<CalendarItem> calendarList, int i, int i2, @NotNull String stuCode, @NotNull String stuName, int i3, long j, long j2, @NotNull TaskRuleDetail taskRuleDetail, @NotNull List<SportRecordData> sportRecordList) {
        Intrinsics.checkNotNullParameter(calendarList, "calendarList");
        Intrinsics.checkNotNullParameter(stuCode, "stuCode");
        Intrinsics.checkNotNullParameter(stuName, "stuName");
        Intrinsics.checkNotNullParameter(taskRuleDetail, "taskRuleDetail");
        Intrinsics.checkNotNullParameter(sportRecordList, "sportRecordList");
        this.calendarList = calendarList;
        this.finishCount = i;
        this.totalCount = i2;
        this.stuCode = stuCode;
        this.stuName = stuName;
        this.score = i3;
        this.taskStartDate = j;
        this.taskEndDate = j2;
        this.taskRuleDetail = taskRuleDetail;
        this.sportRecordList = sportRecordList;
    }

    @NotNull
    public final List<CalendarItem> component1() {
        return this.calendarList;
    }

    @NotNull
    public final List<SportRecordData> component10() {
        return this.sportRecordList;
    }

    /* renamed from: component2, reason: from getter */
    public final int getFinishCount() {
        return this.finishCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getStuCode() {
        return this.stuCode;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getStuName() {
        return this.stuName;
    }

    /* renamed from: component6, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    /* renamed from: component7, reason: from getter */
    public final long getTaskStartDate() {
        return this.taskStartDate;
    }

    /* renamed from: component8, reason: from getter */
    public final long getTaskEndDate() {
        return this.taskEndDate;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final TaskRuleDetail getTaskRuleDetail() {
        return this.taskRuleDetail;
    }

    @NotNull
    public final GymTrainingData copy(@NotNull List<CalendarItem> calendarList, int finishCount, int totalCount, @NotNull String stuCode, @NotNull String stuName, int score, long taskStartDate, long taskEndDate, @NotNull TaskRuleDetail taskRuleDetail, @NotNull List<SportRecordData> sportRecordList) {
        Intrinsics.checkNotNullParameter(calendarList, "calendarList");
        Intrinsics.checkNotNullParameter(stuCode, "stuCode");
        Intrinsics.checkNotNullParameter(stuName, "stuName");
        Intrinsics.checkNotNullParameter(taskRuleDetail, "taskRuleDetail");
        Intrinsics.checkNotNullParameter(sportRecordList, "sportRecordList");
        return new GymTrainingData(calendarList, finishCount, totalCount, stuCode, stuName, score, taskStartDate, taskEndDate, taskRuleDetail, sportRecordList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GymTrainingData)) {
            return false;
        }
        GymTrainingData gymTrainingData = (GymTrainingData) other;
        return Intrinsics.areEqual(this.calendarList, gymTrainingData.calendarList) && this.finishCount == gymTrainingData.finishCount && this.totalCount == gymTrainingData.totalCount && Intrinsics.areEqual(this.stuCode, gymTrainingData.stuCode) && Intrinsics.areEqual(this.stuName, gymTrainingData.stuName) && this.score == gymTrainingData.score && this.taskStartDate == gymTrainingData.taskStartDate && this.taskEndDate == gymTrainingData.taskEndDate && Intrinsics.areEqual(this.taskRuleDetail, gymTrainingData.taskRuleDetail) && Intrinsics.areEqual(this.sportRecordList, gymTrainingData.sportRecordList);
    }

    @NotNull
    public final List<CalendarItem> getCalendarList() {
        return this.calendarList;
    }

    public final int getFinishCount() {
        return this.finishCount;
    }

    public final int getScore() {
        return this.score;
    }

    @NotNull
    public final List<SportRecordData> getSportRecordList() {
        return this.sportRecordList;
    }

    @NotNull
    public final String getStuCode() {
        return this.stuCode;
    }

    @NotNull
    public final String getStuName() {
        return this.stuName;
    }

    public final long getTaskEndDate() {
        return this.taskEndDate;
    }

    @NotNull
    public final TaskRuleDetail getTaskRuleDetail() {
        return this.taskRuleDetail;
    }

    public final long getTaskStartDate() {
        return this.taskStartDate;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return (((((((((((((((((this.calendarList.hashCode() * 31) + Integer.hashCode(this.finishCount)) * 31) + Integer.hashCode(this.totalCount)) * 31) + this.stuCode.hashCode()) * 31) + this.stuName.hashCode()) * 31) + Integer.hashCode(this.score)) * 31) + Long.hashCode(this.taskStartDate)) * 31) + Long.hashCode(this.taskEndDate)) * 31) + this.taskRuleDetail.hashCode()) * 31) + this.sportRecordList.hashCode();
    }

    @NotNull
    public String toString() {
        return "GymTrainingData(calendarList=" + this.calendarList + ", finishCount=" + this.finishCount + ", totalCount=" + this.totalCount + ", stuCode=" + this.stuCode + ", stuName=" + this.stuName + ", score=" + this.score + ", taskStartDate=" + this.taskStartDate + ", taskEndDate=" + this.taskEndDate + ", taskRuleDetail=" + this.taskRuleDetail + ", sportRecordList=" + this.sportRecordList + ")";
    }
}
