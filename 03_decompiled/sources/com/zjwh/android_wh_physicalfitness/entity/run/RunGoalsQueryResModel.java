package com.zjwh.android_wh_physicalfitness.entity.run;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsQueryResModel;", "", "goals", "", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeOptionsModel;", "lastGoals", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsLastModel;", "(Ljava/util/List;Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsLastModel;)V", "getGoals", "()Ljava/util/List;", "getLastGoals", "()Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsLastModel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunGoalsQueryResModel {

    @SerializedName(alternate = {"goalTypes"}, value = "goals")
    @Nullable
    private final List<RunGoalsTypeOptionsModel> goals;

    @Nullable
    private final RunGoalsLastModel lastGoals;

    /* JADX WARN: Multi-variable type inference failed */
    public RunGoalsQueryResModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunGoalsQueryResModel copy$default(RunGoalsQueryResModel runGoalsQueryResModel, List list, RunGoalsLastModel runGoalsLastModel, int i, Object obj) {
        if ((i & 1) != 0) {
            list = runGoalsQueryResModel.goals;
        }
        if ((i & 2) != 0) {
            runGoalsLastModel = runGoalsQueryResModel.lastGoals;
        }
        return runGoalsQueryResModel.copy(list, runGoalsLastModel);
    }

    @Nullable
    public final List<RunGoalsTypeOptionsModel> component1() {
        return this.goals;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final RunGoalsLastModel getLastGoals() {
        return this.lastGoals;
    }

    @NotNull
    public final RunGoalsQueryResModel copy(@Nullable List<RunGoalsTypeOptionsModel> goals, @Nullable RunGoalsLastModel lastGoals) {
        return new RunGoalsQueryResModel(goals, lastGoals);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunGoalsQueryResModel)) {
            return false;
        }
        RunGoalsQueryResModel runGoalsQueryResModel = (RunGoalsQueryResModel) other;
        return Intrinsics.areEqual(this.goals, runGoalsQueryResModel.goals) && Intrinsics.areEqual(this.lastGoals, runGoalsQueryResModel.lastGoals);
    }

    @Nullable
    public final List<RunGoalsTypeOptionsModel> getGoals() {
        return this.goals;
    }

    @Nullable
    public final RunGoalsLastModel getLastGoals() {
        return this.lastGoals;
    }

    public int hashCode() {
        List<RunGoalsTypeOptionsModel> list = this.goals;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        RunGoalsLastModel runGoalsLastModel = this.lastGoals;
        return hashCode + (runGoalsLastModel != null ? runGoalsLastModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RunGoalsQueryResModel(goals=" + this.goals + ", lastGoals=" + this.lastGoals + ")";
    }

    public RunGoalsQueryResModel(@Nullable List<RunGoalsTypeOptionsModel> list, @Nullable RunGoalsLastModel runGoalsLastModel) {
        this.goals = list;
        this.lastGoals = runGoalsLastModel;
    }

    public /* synthetic */ RunGoalsQueryResModel(List list, RunGoalsLastModel runGoalsLastModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : runGoalsLastModel);
    }
}
