package com.zjwh.android_wh_physicalfitness.entity.ai;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportEntity;", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportItemEntity;", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportEntity {

    @NotNull
    private final List<SportItemEntity> list;

    public SportEntity(@NotNull List<SportItemEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SportEntity copy$default(SportEntity sportEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sportEntity.list;
        }
        return sportEntity.copy(list);
    }

    @NotNull
    public final List<SportItemEntity> component1() {
        return this.list;
    }

    @NotNull
    public final SportEntity copy(@NotNull List<SportItemEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new SportEntity(list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SportEntity) && Intrinsics.areEqual(this.list, ((SportEntity) other).list);
    }

    @NotNull
    public final List<SportItemEntity> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportEntity(list=" + this.list + ")";
    }
}
