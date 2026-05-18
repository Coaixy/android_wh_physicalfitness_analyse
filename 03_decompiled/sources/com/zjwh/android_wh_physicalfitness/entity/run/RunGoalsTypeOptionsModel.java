package com.zjwh.android_wh_physicalfitness.entity.run;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeOptionsModel;", "", "goalType", "", "optionsList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeModel;", "text", "", "(ILjava/util/List;Ljava/lang/String;)V", "getGoalType", "()I", "getOptionsList", "()Ljava/util/List;", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunGoalsTypeOptionsModel {

    @SerializedName(alternate = {"type"}, value = "goalType")
    private final int goalType;

    @Nullable
    private final List<RunGoalsTypeModel> optionsList;

    @Nullable
    private final String text;

    public RunGoalsTypeOptionsModel(int i, @Nullable List<RunGoalsTypeModel> list, @Nullable String str) {
        this.goalType = i;
        this.optionsList = list;
        this.text = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunGoalsTypeOptionsModel copy$default(RunGoalsTypeOptionsModel runGoalsTypeOptionsModel, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = runGoalsTypeOptionsModel.goalType;
        }
        if ((i2 & 2) != 0) {
            list = runGoalsTypeOptionsModel.optionsList;
        }
        if ((i2 & 4) != 0) {
            str = runGoalsTypeOptionsModel.text;
        }
        return runGoalsTypeOptionsModel.copy(i, list, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getGoalType() {
        return this.goalType;
    }

    @Nullable
    public final List<RunGoalsTypeModel> component2() {
        return this.optionsList;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final RunGoalsTypeOptionsModel copy(int goalType, @Nullable List<RunGoalsTypeModel> optionsList, @Nullable String text) {
        return new RunGoalsTypeOptionsModel(goalType, optionsList, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunGoalsTypeOptionsModel)) {
            return false;
        }
        RunGoalsTypeOptionsModel runGoalsTypeOptionsModel = (RunGoalsTypeOptionsModel) other;
        return this.goalType == runGoalsTypeOptionsModel.goalType && Intrinsics.areEqual(this.optionsList, runGoalsTypeOptionsModel.optionsList) && Intrinsics.areEqual(this.text, runGoalsTypeOptionsModel.text);
    }

    public final int getGoalType() {
        return this.goalType;
    }

    @Nullable
    public final List<RunGoalsTypeModel> getOptionsList() {
        return this.optionsList;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.goalType) * 31;
        List<RunGoalsTypeModel> list = this.optionsList;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.text;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RunGoalsTypeOptionsModel(goalType=" + this.goalType + ", optionsList=" + this.optionsList + ", text=" + this.text + ")";
    }

    public /* synthetic */ RunGoalsTypeOptionsModel(int i, List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : str);
    }
}
