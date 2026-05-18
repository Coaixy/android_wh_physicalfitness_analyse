package com.zjwh.android_wh_physicalfitness.entity.ai;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiTaskParent;", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiTaskItem;", "pageNumber", "", "pageTotal", "totalCount", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "getPageNumber", "()Ljava/lang/String;", "getPageTotal", "getTotalCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AiTaskParent {

    @NotNull
    private final List<AiTaskItem> list;

    @NotNull
    private final String pageNumber;

    @NotNull
    private final String pageTotal;

    @NotNull
    private final String totalCount;

    public AiTaskParent(@NotNull List<AiTaskItem> list, @NotNull String pageNumber, @NotNull String pageTotal, @NotNull String totalCount) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(pageNumber, "pageNumber");
        Intrinsics.checkNotNullParameter(pageTotal, "pageTotal");
        Intrinsics.checkNotNullParameter(totalCount, "totalCount");
        this.list = list;
        this.pageNumber = pageNumber;
        this.pageTotal = pageTotal;
        this.totalCount = totalCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiTaskParent copy$default(AiTaskParent aiTaskParent, List list, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aiTaskParent.list;
        }
        if ((i & 2) != 0) {
            str = aiTaskParent.pageNumber;
        }
        if ((i & 4) != 0) {
            str2 = aiTaskParent.pageTotal;
        }
        if ((i & 8) != 0) {
            str3 = aiTaskParent.totalCount;
        }
        return aiTaskParent.copy(list, str, str2, str3);
    }

    @NotNull
    public final List<AiTaskItem> component1() {
        return this.list;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPageNumber() {
        return this.pageNumber;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPageTotal() {
        return this.pageTotal;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final AiTaskParent copy(@NotNull List<AiTaskItem> list, @NotNull String pageNumber, @NotNull String pageTotal, @NotNull String totalCount) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(pageNumber, "pageNumber");
        Intrinsics.checkNotNullParameter(pageTotal, "pageTotal");
        Intrinsics.checkNotNullParameter(totalCount, "totalCount");
        return new AiTaskParent(list, pageNumber, pageTotal, totalCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiTaskParent)) {
            return false;
        }
        AiTaskParent aiTaskParent = (AiTaskParent) other;
        return Intrinsics.areEqual(this.list, aiTaskParent.list) && Intrinsics.areEqual(this.pageNumber, aiTaskParent.pageNumber) && Intrinsics.areEqual(this.pageTotal, aiTaskParent.pageTotal) && Intrinsics.areEqual(this.totalCount, aiTaskParent.totalCount);
    }

    @NotNull
    public final List<AiTaskItem> getList() {
        return this.list;
    }

    @NotNull
    public final String getPageNumber() {
        return this.pageNumber;
    }

    @NotNull
    public final String getPageTotal() {
        return this.pageTotal;
    }

    @NotNull
    public final String getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return (((((this.list.hashCode() * 31) + this.pageNumber.hashCode()) * 31) + this.pageTotal.hashCode()) * 31) + this.totalCount.hashCode();
    }

    @NotNull
    public String toString() {
        return "AiTaskParent(list=" + this.list + ", pageNumber=" + this.pageNumber + ", pageTotal=" + this.pageTotal + ", totalCount=" + this.totalCount + ")";
    }
}
