package com.zjwh.android_wh_physicalfitness.entity.run;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeModel;", "", "value", "", "text", "", "goalType", "(ILjava/lang/String;Ljava/lang/Integer;)V", "getGoalType", "()Ljava/lang/Integer;", "setGoalType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getText", "()Ljava/lang/String;", "getValue", "()I", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeModel;", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunGoalsTypeModel {

    @Nullable
    private Integer goalType;

    @Nullable
    private final String text;
    private final int value;

    public RunGoalsTypeModel(int i, @Nullable String str, @Nullable Integer num) {
        this.value = i;
        this.text = str;
        this.goalType = num;
    }

    public static /* synthetic */ RunGoalsTypeModel copy$default(RunGoalsTypeModel runGoalsTypeModel, int i, String str, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = runGoalsTypeModel.value;
        }
        if ((i2 & 2) != 0) {
            str = runGoalsTypeModel.text;
        }
        if ((i2 & 4) != 0) {
            num = runGoalsTypeModel.goalType;
        }
        return runGoalsTypeModel.copy(i, str, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getGoalType() {
        return this.goalType;
    }

    @NotNull
    public final RunGoalsTypeModel copy(int value, @Nullable String text, @Nullable Integer goalType) {
        return new RunGoalsTypeModel(value, text, goalType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunGoalsTypeModel)) {
            return false;
        }
        RunGoalsTypeModel runGoalsTypeModel = (RunGoalsTypeModel) other;
        return this.value == runGoalsTypeModel.value && Intrinsics.areEqual(this.text, runGoalsTypeModel.text) && Intrinsics.areEqual(this.goalType, runGoalsTypeModel.goalType);
    }

    @Nullable
    public final Integer getGoalType() {
        return this.goalType;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.value) * 31;
        String str = this.text;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.goalType;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final void setGoalType(@Nullable Integer num) {
        this.goalType = num;
    }

    @NotNull
    public String toString() {
        return "RunGoalsTypeModel(value=" + this.value + ", text=" + this.text + ", goalType=" + this.goalType + ")";
    }

    public /* synthetic */ RunGoalsTypeModel(int i, String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 1 : num);
    }
}
