package com.zjwh.android_wh_physicalfitness.entity.ai;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003Jx\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006."}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/HomeAiStatus;", "", "allDate", "", "hasFinish", "", "id", "leftDate", "name", "status", "successDate", "taskEndTime", "taskStartTime", "updateTime", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAllDate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasFinish", "()Ljava/lang/String;", "getId", "getLeftDate", "()I", "getName", "getStatus", "getSuccessDate", "getTaskEndTime", "getTaskStartTime", "getUpdateTime", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/zjwh/android_wh_physicalfitness/entity/ai/HomeAiStatus;", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeAiStatus {

    @Nullable
    private final Integer allDate;

    @Nullable
    private final String hasFinish;

    @NotNull
    private final String id;
    private final int leftDate;

    @NotNull
    private final String name;
    private final int status;

    @Nullable
    private final Integer successDate;

    @NotNull
    private final String taskEndTime;

    @NotNull
    private final String taskStartTime;

    @NotNull
    private final String updateTime;

    public HomeAiStatus(@Nullable Integer num, @Nullable String str, @NotNull String id, int i, @NotNull String name, int i2, @Nullable Integer num2, @NotNull String taskEndTime, @NotNull String taskStartTime, @NotNull String updateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(taskEndTime, "taskEndTime");
        Intrinsics.checkNotNullParameter(taskStartTime, "taskStartTime");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        this.allDate = num;
        this.hasFinish = str;
        this.id = id;
        this.leftDate = i;
        this.name = name;
        this.status = i2;
        this.successDate = num2;
        this.taskEndTime = taskEndTime;
        this.taskStartTime = taskStartTime;
        this.updateTime = updateTime;
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getAllDate() {
        return this.allDate;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getHasFinish() {
        return this.hasFinish;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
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

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getSuccessDate() {
        return this.successDate;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getTaskEndTime() {
        return this.taskEndTime;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getTaskStartTime() {
        return this.taskStartTime;
    }

    @NotNull
    public final HomeAiStatus copy(@Nullable Integer allDate, @Nullable String hasFinish, @NotNull String id, int leftDate, @NotNull String name, int status, @Nullable Integer successDate, @NotNull String taskEndTime, @NotNull String taskStartTime, @NotNull String updateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(taskEndTime, "taskEndTime");
        Intrinsics.checkNotNullParameter(taskStartTime, "taskStartTime");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        return new HomeAiStatus(allDate, hasFinish, id, leftDate, name, status, successDate, taskEndTime, taskStartTime, updateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeAiStatus)) {
            return false;
        }
        HomeAiStatus homeAiStatus = (HomeAiStatus) other;
        return Intrinsics.areEqual(this.allDate, homeAiStatus.allDate) && Intrinsics.areEqual(this.hasFinish, homeAiStatus.hasFinish) && Intrinsics.areEqual(this.id, homeAiStatus.id) && this.leftDate == homeAiStatus.leftDate && Intrinsics.areEqual(this.name, homeAiStatus.name) && this.status == homeAiStatus.status && Intrinsics.areEqual(this.successDate, homeAiStatus.successDate) && Intrinsics.areEqual(this.taskEndTime, homeAiStatus.taskEndTime) && Intrinsics.areEqual(this.taskStartTime, homeAiStatus.taskStartTime) && Intrinsics.areEqual(this.updateTime, homeAiStatus.updateTime);
    }

    @Nullable
    public final Integer getAllDate() {
        return this.allDate;
    }

    @Nullable
    public final String getHasFinish() {
        return this.hasFinish;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getLeftDate() {
        return this.leftDate;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final Integer getSuccessDate() {
        return this.successDate;
    }

    @NotNull
    public final String getTaskEndTime() {
        return this.taskEndTime;
    }

    @NotNull
    public final String getTaskStartTime() {
        return this.taskStartTime;
    }

    @NotNull
    public final String getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        Integer num = this.allDate;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.hasFinish;
        int hashCode2 = (((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.id.hashCode()) * 31) + Integer.hashCode(this.leftDate)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.status)) * 31;
        Integer num2 = this.successDate;
        return ((((((hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.taskEndTime.hashCode()) * 31) + this.taskStartTime.hashCode()) * 31) + this.updateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeAiStatus(allDate=" + this.allDate + ", hasFinish=" + this.hasFinish + ", id=" + this.id + ", leftDate=" + this.leftDate + ", name=" + this.name + ", status=" + this.status + ", successDate=" + this.successDate + ", taskEndTime=" + this.taskEndTime + ", taskStartTime=" + this.taskStartTime + ", updateTime=" + this.updateTime + ")";
    }

    public /* synthetic */ HomeAiStatus(Integer num, String str, String str2, int i, String str3, int i2, Integer num2, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? null : str, str2, i, str3, i2, (i3 & 64) != 0 ? null : num2, str4, str5, str6);
    }
}
