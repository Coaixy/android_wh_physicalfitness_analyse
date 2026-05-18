package com.zjwh.android_wh_physicalfitness.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", "", "runCalendarConfigModels", "", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarConfigModel;", "runRecordResModels", "Lcom/zjwh/android_wh_physicalfitness/model/RunRecordResModel;", "individuationDTOS", "Lcom/zjwh/android_wh_physicalfitness/model/IndividuationDTOS;", "(Ljava/util/List;Lcom/zjwh/android_wh_physicalfitness/model/RunRecordResModel;Ljava/util/List;)V", "getIndividuationDTOS", "()Ljava/util/List;", "getRunCalendarConfigModels", "getRunRecordResModels", "()Lcom/zjwh/android_wh_physicalfitness/model/RunRecordResModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class RunCalendarModel {

    @Nullable
    private final List<IndividuationDTOS> individuationDTOS;

    @NotNull
    private final List<RunCalendarConfigModel> runCalendarConfigModels;

    @Nullable
    private final RunRecordResModel runRecordResModels;

    public RunCalendarModel(@NotNull List<RunCalendarConfigModel> runCalendarConfigModels, @Nullable RunRecordResModel runRecordResModel, @Nullable List<IndividuationDTOS> list) {
        Intrinsics.checkNotNullParameter(runCalendarConfigModels, "runCalendarConfigModels");
        this.runCalendarConfigModels = runCalendarConfigModels;
        this.runRecordResModels = runRecordResModel;
        this.individuationDTOS = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunCalendarModel copy$default(RunCalendarModel runCalendarModel, List list, RunRecordResModel runRecordResModel, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = runCalendarModel.runCalendarConfigModels;
        }
        if ((i & 2) != 0) {
            runRecordResModel = runCalendarModel.runRecordResModels;
        }
        if ((i & 4) != 0) {
            list2 = runCalendarModel.individuationDTOS;
        }
        return runCalendarModel.copy(list, runRecordResModel, list2);
    }

    @NotNull
    public final List<RunCalendarConfigModel> component1() {
        return this.runCalendarConfigModels;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final RunRecordResModel getRunRecordResModels() {
        return this.runRecordResModels;
    }

    @Nullable
    public final List<IndividuationDTOS> component3() {
        return this.individuationDTOS;
    }

    @NotNull
    public final RunCalendarModel copy(@NotNull List<RunCalendarConfigModel> runCalendarConfigModels, @Nullable RunRecordResModel runRecordResModels, @Nullable List<IndividuationDTOS> individuationDTOS) {
        Intrinsics.checkNotNullParameter(runCalendarConfigModels, "runCalendarConfigModels");
        return new RunCalendarModel(runCalendarConfigModels, runRecordResModels, individuationDTOS);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunCalendarModel)) {
            return false;
        }
        RunCalendarModel runCalendarModel = (RunCalendarModel) other;
        return Intrinsics.areEqual(this.runCalendarConfigModels, runCalendarModel.runCalendarConfigModels) && Intrinsics.areEqual(this.runRecordResModels, runCalendarModel.runRecordResModels) && Intrinsics.areEqual(this.individuationDTOS, runCalendarModel.individuationDTOS);
    }

    @Nullable
    public final List<IndividuationDTOS> getIndividuationDTOS() {
        return this.individuationDTOS;
    }

    @NotNull
    public final List<RunCalendarConfigModel> getRunCalendarConfigModels() {
        return this.runCalendarConfigModels;
    }

    @Nullable
    public final RunRecordResModel getRunRecordResModels() {
        return this.runRecordResModels;
    }

    public int hashCode() {
        int hashCode = this.runCalendarConfigModels.hashCode() * 31;
        RunRecordResModel runRecordResModel = this.runRecordResModels;
        int hashCode2 = (hashCode + (runRecordResModel == null ? 0 : runRecordResModel.hashCode())) * 31;
        List<IndividuationDTOS> list = this.individuationDTOS;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RunCalendarModel(runCalendarConfigModels=" + this.runCalendarConfigModels + ", runRecordResModels=" + this.runRecordResModels + ", individuationDTOS=" + this.individuationDTOS + ")";
    }

    public /* synthetic */ RunCalendarModel(List list, RunRecordResModel runRecordResModel, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? new RunRecordResModel(null, null, null, null, null, 31, null) : runRecordResModel, list2);
    }
}
