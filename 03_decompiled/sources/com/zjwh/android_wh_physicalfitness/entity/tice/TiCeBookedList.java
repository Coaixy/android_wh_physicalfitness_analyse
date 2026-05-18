package com.zjwh.android_wh_physicalfitness.entity.tice;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeBookedList;", "", "recordCount", "", "recordList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot3;", "(ILjava/util/List;)V", "getRecordCount", "()I", "setRecordCount", "(I)V", "getRecordList", "()Ljava/util/List;", "setRecordList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TiCeBookedList {
    private int recordCount;

    @Nullable
    private List<TiCeRoot3> recordList;

    public TiCeBookedList(int i, @Nullable List<TiCeRoot3> list) {
        this.recordCount = i;
        this.recordList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TiCeBookedList copy$default(TiCeBookedList tiCeBookedList, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tiCeBookedList.recordCount;
        }
        if ((i2 & 2) != 0) {
            list = tiCeBookedList.recordList;
        }
        return tiCeBookedList.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getRecordCount() {
        return this.recordCount;
    }

    @Nullable
    public final List<TiCeRoot3> component2() {
        return this.recordList;
    }

    @NotNull
    public final TiCeBookedList copy(int recordCount, @Nullable List<TiCeRoot3> recordList) {
        return new TiCeBookedList(recordCount, recordList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TiCeBookedList)) {
            return false;
        }
        TiCeBookedList tiCeBookedList = (TiCeBookedList) other;
        return this.recordCount == tiCeBookedList.recordCount && Intrinsics.areEqual(this.recordList, tiCeBookedList.recordList);
    }

    public final int getRecordCount() {
        return this.recordCount;
    }

    @Nullable
    public final List<TiCeRoot3> getRecordList() {
        return this.recordList;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.recordCount) * 31;
        List<TiCeRoot3> list = this.recordList;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setRecordCount(int i) {
        this.recordCount = i;
    }

    public final void setRecordList(@Nullable List<TiCeRoot3> list) {
        this.recordList = list;
    }

    @NotNull
    public String toString() {
        return "TiCeBookedList(recordCount=" + this.recordCount + ", recordList=" + this.recordList + ")";
    }
}
