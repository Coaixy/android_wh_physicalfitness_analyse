package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/TaskRuleDetail;", "", "taskStartDate", "", "taskEndDate", "taskDays", "", "dailyGoals", "minimumDuration", "evaluationCriteria", "", "Lcom/zjwh/android_wh_physicalfitness/entity/EvaluationCriteria;", "areaList", "Lcom/zjwh/android_wh_physicalfitness/entity/AreaInfo;", "(JJIIILjava/util/List;Ljava/util/List;)V", "getAreaList", "()Ljava/util/List;", "getDailyGoals", "()I", "getEvaluationCriteria", "getMinimumDuration", "getTaskDays", "getTaskEndDate", "()J", "getTaskStartDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TaskRuleDetail {

    @NotNull
    private final List<AreaInfo> areaList;
    private final int dailyGoals;

    @NotNull
    private final List<EvaluationCriteria> evaluationCriteria;
    private final int minimumDuration;
    private final int taskDays;
    private final long taskEndDate;
    private final long taskStartDate;

    public TaskRuleDetail(long j, long j2, int i, int i2, int i3, @NotNull List<EvaluationCriteria> evaluationCriteria, @NotNull List<AreaInfo> areaList) {
        Intrinsics.checkNotNullParameter(evaluationCriteria, "evaluationCriteria");
        Intrinsics.checkNotNullParameter(areaList, "areaList");
        this.taskStartDate = j;
        this.taskEndDate = j2;
        this.taskDays = i;
        this.dailyGoals = i2;
        this.minimumDuration = i3;
        this.evaluationCriteria = evaluationCriteria;
        this.areaList = areaList;
    }

    /* renamed from: component1, reason: from getter */
    public final long getTaskStartDate() {
        return this.taskStartDate;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTaskEndDate() {
        return this.taskEndDate;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTaskDays() {
        return this.taskDays;
    }

    /* renamed from: component4, reason: from getter */
    public final int getDailyGoals() {
        return this.dailyGoals;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMinimumDuration() {
        return this.minimumDuration;
    }

    @NotNull
    public final List<EvaluationCriteria> component6() {
        return this.evaluationCriteria;
    }

    @NotNull
    public final List<AreaInfo> component7() {
        return this.areaList;
    }

    @NotNull
    public final TaskRuleDetail copy(long taskStartDate, long taskEndDate, int taskDays, int dailyGoals, int minimumDuration, @NotNull List<EvaluationCriteria> evaluationCriteria, @NotNull List<AreaInfo> areaList) {
        Intrinsics.checkNotNullParameter(evaluationCriteria, "evaluationCriteria");
        Intrinsics.checkNotNullParameter(areaList, "areaList");
        return new TaskRuleDetail(taskStartDate, taskEndDate, taskDays, dailyGoals, minimumDuration, evaluationCriteria, areaList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskRuleDetail)) {
            return false;
        }
        TaskRuleDetail taskRuleDetail = (TaskRuleDetail) other;
        return this.taskStartDate == taskRuleDetail.taskStartDate && this.taskEndDate == taskRuleDetail.taskEndDate && this.taskDays == taskRuleDetail.taskDays && this.dailyGoals == taskRuleDetail.dailyGoals && this.minimumDuration == taskRuleDetail.minimumDuration && Intrinsics.areEqual(this.evaluationCriteria, taskRuleDetail.evaluationCriteria) && Intrinsics.areEqual(this.areaList, taskRuleDetail.areaList);
    }

    @NotNull
    public final List<AreaInfo> getAreaList() {
        return this.areaList;
    }

    public final int getDailyGoals() {
        return this.dailyGoals;
    }

    @NotNull
    public final List<EvaluationCriteria> getEvaluationCriteria() {
        return this.evaluationCriteria;
    }

    public final int getMinimumDuration() {
        return this.minimumDuration;
    }

    public final int getTaskDays() {
        return this.taskDays;
    }

    public final long getTaskEndDate() {
        return this.taskEndDate;
    }

    public final long getTaskStartDate() {
        return this.taskStartDate;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.taskStartDate) * 31) + Long.hashCode(this.taskEndDate)) * 31) + Integer.hashCode(this.taskDays)) * 31) + Integer.hashCode(this.dailyGoals)) * 31) + Integer.hashCode(this.minimumDuration)) * 31) + this.evaluationCriteria.hashCode()) * 31) + this.areaList.hashCode();
    }

    @NotNull
    public String toString() {
        return "TaskRuleDetail(taskStartDate=" + this.taskStartDate + ", taskEndDate=" + this.taskEndDate + ", taskDays=" + this.taskDays + ", dailyGoals=" + this.dailyGoals + ", minimumDuration=" + this.minimumDuration + ", evaluationCriteria=" + this.evaluationCriteria + ", areaList=" + this.areaList + ")";
    }
}
