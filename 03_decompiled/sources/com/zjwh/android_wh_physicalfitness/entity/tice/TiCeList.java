package com.zjwh.android_wh_physicalfitness.entity.tice;

import com.hihonor.adsdk.base.g.j.e.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeList;", "", a.Q0, "", "pageNum", "pageSize", "physicalDTOList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/PhysicalDTO;", "(IIILjava/util/List;)V", "getCount", "()I", "getPageNum", "getPageSize", "getPhysicalDTOList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TiCeList {
    private final int count;
    private final int pageNum;
    private final int pageSize;

    @NotNull
    private final List<PhysicalDTO> physicalDTOList;

    public TiCeList(int i, int i2, int i3, @NotNull List<PhysicalDTO> physicalDTOList) {
        Intrinsics.checkNotNullParameter(physicalDTOList, "physicalDTOList");
        this.count = i;
        this.pageNum = i2;
        this.pageSize = i3;
        this.physicalDTOList = physicalDTOList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TiCeList copy$default(TiCeList tiCeList, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = tiCeList.count;
        }
        if ((i4 & 2) != 0) {
            i2 = tiCeList.pageNum;
        }
        if ((i4 & 4) != 0) {
            i3 = tiCeList.pageSize;
        }
        if ((i4 & 8) != 0) {
            list = tiCeList.physicalDTOList;
        }
        return tiCeList.copy(i, i2, i3, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPageNum() {
        return this.pageNum;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final List<PhysicalDTO> component4() {
        return this.physicalDTOList;
    }

    @NotNull
    public final TiCeList copy(int count, int pageNum, int pageSize, @NotNull List<PhysicalDTO> physicalDTOList) {
        Intrinsics.checkNotNullParameter(physicalDTOList, "physicalDTOList");
        return new TiCeList(count, pageNum, pageSize, physicalDTOList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TiCeList)) {
            return false;
        }
        TiCeList tiCeList = (TiCeList) other;
        return this.count == tiCeList.count && this.pageNum == tiCeList.pageNum && this.pageSize == tiCeList.pageSize && Intrinsics.areEqual(this.physicalDTOList, tiCeList.physicalDTOList);
    }

    public final int getCount() {
        return this.count;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final List<PhysicalDTO> getPhysicalDTOList() {
        return this.physicalDTOList;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.count) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize)) * 31) + this.physicalDTOList.hashCode();
    }

    @NotNull
    public String toString() {
        return "TiCeList(count=" + this.count + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ", physicalDTOList=" + this.physicalDTOList + ")";
    }
}
