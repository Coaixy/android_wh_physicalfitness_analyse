package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010J\u0006\u0010!\u001a\u00020\tJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J~\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\u0006\u00103\u001a\u000200J\t\u00104\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001b¨\u00065"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiTaskItem;", "", "allDate", "", "hasFinish", "id", "", "leftDate", "name", "", "status", "successDate", "taskEndTime", "taskStartTime", "updateTime", "mid", "(IIJILjava/lang/String;IIJJLjava/lang/String;Ljava/lang/Integer;)V", "getAllDate", "()I", "getHasFinish", "getId", "()J", "getLeftDate", "getMid", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "()Ljava/lang/String;", "getStatus", "getSuccessDate", "getTaskEndTime", "getTaskStartTime", "getUpdateTime", "completeStatus", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIJILjava/lang/String;IIJJLjava/lang/String;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiTaskItem;", "equals", "", "other", "hashCode", "isShowDay", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AiTaskItem {
    private final int allDate;
    private final int hasFinish;
    private final long id;
    private final int leftDate;

    @Nullable
    private final Integer mid;

    @NotNull
    private final String name;
    private final int status;
    private final int successDate;
    private final long taskEndTime;
    private final long taskStartTime;

    @NotNull
    private final String updateTime;

    public AiTaskItem(int i, int i2, long j, int i3, @NotNull String name, int i4, int i5, long j2, long j3, @NotNull String updateTime, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        this.allDate = i;
        this.hasFinish = i2;
        this.id = j;
        this.leftDate = i3;
        this.name = name;
        this.status = i4;
        this.successDate = i5;
        this.taskEndTime = j2;
        this.taskStartTime = j3;
        this.updateTime = updateTime;
        this.mid = num;
    }

    @NotNull
    public final String completeStatus() {
        return (String) AppExtendKt.go(TuplesKt.to("已完成", "未完成"), this.hasFinish == 1);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAllDate() {
        return this.allDate;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getMid() {
        return this.mid;
    }

    /* renamed from: component2, reason: from getter */
    public final int getHasFinish() {
        return this.hasFinish;
    }

    /* renamed from: component3, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLeftDate() {
        return this.leftDate;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final int getSuccessDate() {
        return this.successDate;
    }

    /* renamed from: component8, reason: from getter */
    public final long getTaskEndTime() {
        return this.taskEndTime;
    }

    /* renamed from: component9, reason: from getter */
    public final long getTaskStartTime() {
        return this.taskStartTime;
    }

    @NotNull
    public final AiTaskItem copy(int allDate, int hasFinish, long id, int leftDate, @NotNull String name, int status, int successDate, long taskEndTime, long taskStartTime, @NotNull String updateTime, @Nullable Integer mid) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        return new AiTaskItem(allDate, hasFinish, id, leftDate, name, status, successDate, taskEndTime, taskStartTime, updateTime, mid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiTaskItem)) {
            return false;
        }
        AiTaskItem aiTaskItem = (AiTaskItem) other;
        return this.allDate == aiTaskItem.allDate && this.hasFinish == aiTaskItem.hasFinish && this.id == aiTaskItem.id && this.leftDate == aiTaskItem.leftDate && Intrinsics.areEqual(this.name, aiTaskItem.name) && this.status == aiTaskItem.status && this.successDate == aiTaskItem.successDate && this.taskEndTime == aiTaskItem.taskEndTime && this.taskStartTime == aiTaskItem.taskStartTime && Intrinsics.areEqual(this.updateTime, aiTaskItem.updateTime) && Intrinsics.areEqual(this.mid, aiTaskItem.mid);
    }

    public final int getAllDate() {
        return this.allDate;
    }

    public final int getHasFinish() {
        return this.hasFinish;
    }

    public final long getId() {
        return this.id;
    }

    public final int getLeftDate() {
        return this.leftDate;
    }

    @Nullable
    public final Integer getMid() {
        return this.mid;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getSuccessDate() {
        return this.successDate;
    }

    public final long getTaskEndTime() {
        return this.taskEndTime;
    }

    public final long getTaskStartTime() {
        return this.taskStartTime;
    }

    @NotNull
    public final String getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((Integer.hashCode(this.allDate) * 31) + Integer.hashCode(this.hasFinish)) * 31) + Long.hashCode(this.id)) * 31) + Integer.hashCode(this.leftDate)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.successDate)) * 31) + Long.hashCode(this.taskEndTime)) * 31) + Long.hashCode(this.taskStartTime)) * 31) + this.updateTime.hashCode()) * 31;
        Integer num = this.mid;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final boolean isShowDay() {
        return this.hasFinish == 0 && this.status == 1;
    }

    @NotNull
    public String toString() {
        return "AiTaskItem(allDate=" + this.allDate + ", hasFinish=" + this.hasFinish + ", id=" + this.id + ", leftDate=" + this.leftDate + ", name=" + this.name + ", status=" + this.status + ", successDate=" + this.successDate + ", taskEndTime=" + this.taskEndTime + ", taskStartTime=" + this.taskStartTime + ", updateTime=" + this.updateTime + ", mid=" + this.mid + ")";
    }

    public /* synthetic */ AiTaskItem(int i, int i2, long j, int i3, String str, int i4, int i5, long j2, long j3, String str2, Integer num, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, j, i3, str, i4, i5, j2, j3, str2, (i6 & 1024) != 0 ? 0 : num);
    }
}
