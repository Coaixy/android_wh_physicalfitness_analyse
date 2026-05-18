package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/RunPlanUpdateEvt;", "", "isUpdate", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunPlanUpdateEvt {
    private final boolean isUpdate;

    public RunPlanUpdateEvt(boolean z) {
        this.isUpdate = z;
    }

    public static /* synthetic */ RunPlanUpdateEvt copy$default(RunPlanUpdateEvt runPlanUpdateEvt, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = runPlanUpdateEvt.isUpdate;
        }
        return runPlanUpdateEvt.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsUpdate() {
        return this.isUpdate;
    }

    @NotNull
    public final RunPlanUpdateEvt copy(boolean isUpdate) {
        return new RunPlanUpdateEvt(isUpdate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RunPlanUpdateEvt) && this.isUpdate == ((RunPlanUpdateEvt) other).isUpdate;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isUpdate);
    }

    public final boolean isUpdate() {
        return this.isUpdate;
    }

    @NotNull
    public String toString() {
        return "RunPlanUpdateEvt(isUpdate=" + this.isUpdate + ")";
    }
}
