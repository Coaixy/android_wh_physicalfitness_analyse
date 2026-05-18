package com.zjwh.android_wh_physicalfitness.entity.homepage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0005\"\u0004\b\u0006\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModeModel;", "", "isFreedomRunCalculate", "", "(Z)V", "()Z", "setFreedomRunCalculate", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunModeModel {

    @SerializedName("freedomRunCalculate")
    private boolean isFreedomRunCalculate;

    public RunModeModel() {
        this(false, 1, null);
    }

    public static /* synthetic */ RunModeModel copy$default(RunModeModel runModeModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = runModeModel.isFreedomRunCalculate;
        }
        return runModeModel.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsFreedomRunCalculate() {
        return this.isFreedomRunCalculate;
    }

    @NotNull
    public final RunModeModel copy(boolean isFreedomRunCalculate) {
        return new RunModeModel(isFreedomRunCalculate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RunModeModel) && this.isFreedomRunCalculate == ((RunModeModel) other).isFreedomRunCalculate;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isFreedomRunCalculate);
    }

    public final boolean isFreedomRunCalculate() {
        return this.isFreedomRunCalculate;
    }

    public final void setFreedomRunCalculate(boolean z) {
        this.isFreedomRunCalculate = z;
    }

    @NotNull
    public String toString() {
        return "RunModeModel(isFreedomRunCalculate=" + this.isFreedomRunCalculate + ")";
    }

    public RunModeModel(boolean z) {
        this.isFreedomRunCalculate = z;
    }

    public /* synthetic */ RunModeModel(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
