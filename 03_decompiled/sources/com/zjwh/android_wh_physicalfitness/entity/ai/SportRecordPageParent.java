package com.zjwh.android_wh_physicalfitness.entity.ai;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecordPageParent;", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecordListEntity;", "totalCount", "", "(Ljava/util/List;Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "getTotalCount", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportRecordPageParent {

    @Nullable
    private final List<SportRecordListEntity> list;

    @NotNull
    private final String totalCount;

    public SportRecordPageParent(@Nullable List<SportRecordListEntity> list, @NotNull String totalCount) {
        Intrinsics.checkNotNullParameter(totalCount, "totalCount");
        this.list = list;
        this.totalCount = totalCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SportRecordPageParent copy$default(SportRecordPageParent sportRecordPageParent, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sportRecordPageParent.list;
        }
        if ((i & 2) != 0) {
            str = sportRecordPageParent.totalCount;
        }
        return sportRecordPageParent.copy(list, str);
    }

    @Nullable
    public final List<SportRecordListEntity> component1() {
        return this.list;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final SportRecordPageParent copy(@Nullable List<SportRecordListEntity> list, @NotNull String totalCount) {
        Intrinsics.checkNotNullParameter(totalCount, "totalCount");
        return new SportRecordPageParent(list, totalCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRecordPageParent)) {
            return false;
        }
        SportRecordPageParent sportRecordPageParent = (SportRecordPageParent) other;
        return Intrinsics.areEqual(this.list, sportRecordPageParent.list) && Intrinsics.areEqual(this.totalCount, sportRecordPageParent.totalCount);
    }

    @Nullable
    public final List<SportRecordListEntity> getList() {
        return this.list;
    }

    @NotNull
    public final String getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        List<SportRecordListEntity> list = this.list;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.totalCount.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportRecordPageParent(list=" + this.list + ", totalCount=" + this.totalCount + ")";
    }

    public /* synthetic */ SportRecordPageParent(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, str);
    }
}
