package com.zjwh.android_wh_physicalfitness.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarDetailModel;", "", "runNumber", "", "urls", "", "", "(ILjava/util/List;)V", "getRunNumber", "()I", "getUrls", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class RunCalendarDetailModel {
    private final int runNumber;

    @Nullable
    private final List<String> urls;

    public RunCalendarDetailModel(int i, @Nullable List<String> list) {
        this.runNumber = i;
        this.urls = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunCalendarDetailModel copy$default(RunCalendarDetailModel runCalendarDetailModel, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = runCalendarDetailModel.runNumber;
        }
        if ((i2 & 2) != 0) {
            list = runCalendarDetailModel.urls;
        }
        return runCalendarDetailModel.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getRunNumber() {
        return this.runNumber;
    }

    @Nullable
    public final List<String> component2() {
        return this.urls;
    }

    @NotNull
    public final RunCalendarDetailModel copy(int runNumber, @Nullable List<String> urls) {
        return new RunCalendarDetailModel(runNumber, urls);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunCalendarDetailModel)) {
            return false;
        }
        RunCalendarDetailModel runCalendarDetailModel = (RunCalendarDetailModel) other;
        return this.runNumber == runCalendarDetailModel.runNumber && Intrinsics.areEqual(this.urls, runCalendarDetailModel.urls);
    }

    public final int getRunNumber() {
        return this.runNumber;
    }

    @Nullable
    public final List<String> getUrls() {
        return this.urls;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.runNumber) * 31;
        List<String> list = this.urls;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "RunCalendarDetailModel(runNumber=" + this.runNumber + ", urls=" + this.urls + ")";
    }

    public /* synthetic */ RunCalendarDetailModel(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? new ArrayList() : list);
    }
}
