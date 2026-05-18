package com.zjwh.android_wh_physicalfitness.entity.run;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsLastModel;", "", "goalType", "", "goalValue", "(II)V", "getGoalType", "()I", "getGoalValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunGoalsLastModel {
    private final int goalType;
    private final int goalValue;

    public RunGoalsLastModel(int i, int i2) {
        this.goalType = i;
        this.goalValue = i2;
    }

    public static /* synthetic */ RunGoalsLastModel copy$default(RunGoalsLastModel runGoalsLastModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = runGoalsLastModel.goalType;
        }
        if ((i3 & 2) != 0) {
            i2 = runGoalsLastModel.goalValue;
        }
        return runGoalsLastModel.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getGoalType() {
        return this.goalType;
    }

    /* renamed from: component2, reason: from getter */
    public final int getGoalValue() {
        return this.goalValue;
    }

    @NotNull
    public final RunGoalsLastModel copy(int goalType, int goalValue) {
        return new RunGoalsLastModel(goalType, goalValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunGoalsLastModel)) {
            return false;
        }
        RunGoalsLastModel runGoalsLastModel = (RunGoalsLastModel) other;
        return this.goalType == runGoalsLastModel.goalType && this.goalValue == runGoalsLastModel.goalValue;
    }

    public final int getGoalType() {
        return this.goalType;
    }

    public final int getGoalValue() {
        return this.goalValue;
    }

    public int hashCode() {
        return (Integer.hashCode(this.goalType) * 31) + Integer.hashCode(this.goalValue);
    }

    @NotNull
    public String toString() {
        return "RunGoalsLastModel(goalType=" + this.goalType + ", goalValue=" + this.goalValue + ")";
    }
}
