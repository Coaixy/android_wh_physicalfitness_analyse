package com.zjwh.android_wh_physicalfitness.entity;

import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/MachineListBean;", "", "pageNum", "", "pageSize", FileDownloadModel.TOTAL, "recordInfoListModels", "", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineListEntity;", "(IIILjava/util/List;)V", "hasNextPage", "", "getHasNextPage", "()Z", "getPageNum", "()I", "getPageSize", "getRecordInfoListModels", "()Ljava/util/List;", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class MachineListBean {
    private final int pageNum;
    private final int pageSize;

    @Nullable
    private final List<MachineListEntity> recordInfoListModels;
    private final int total;

    public MachineListBean(int i, int i2, int i3, @Nullable List<MachineListEntity> list) {
        this.pageNum = i;
        this.pageSize = i2;
        this.total = i3;
        this.recordInfoListModels = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MachineListBean copy$default(MachineListBean machineListBean, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = machineListBean.pageNum;
        }
        if ((i4 & 2) != 0) {
            i2 = machineListBean.pageSize;
        }
        if ((i4 & 4) != 0) {
            i3 = machineListBean.total;
        }
        if ((i4 & 8) != 0) {
            list = machineListBean.recordInfoListModels;
        }
        return machineListBean.copy(i, i2, i3, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPageNum() {
        return this.pageNum;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @Nullable
    public final List<MachineListEntity> component4() {
        return this.recordInfoListModels;
    }

    @NotNull
    public final MachineListBean copy(int pageNum, int pageSize, int total, @Nullable List<MachineListEntity> recordInfoListModels) {
        return new MachineListBean(pageNum, pageSize, total, recordInfoListModels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MachineListBean)) {
            return false;
        }
        MachineListBean machineListBean = (MachineListBean) other;
        return this.pageNum == machineListBean.pageNum && this.pageSize == machineListBean.pageSize && this.total == machineListBean.total && Intrinsics.areEqual(this.recordInfoListModels, machineListBean.recordInfoListModels);
    }

    public final boolean getHasNextPage() {
        return this.pageNum * this.pageSize <= this.total;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @Nullable
    public final List<MachineListEntity> getRecordInfoListModels() {
        return this.recordInfoListModels;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.total)) * 31;
        List<MachineListEntity> list = this.recordInfoListModels;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "MachineListBean(pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ", total=" + this.total + ", recordInfoListModels=" + this.recordInfoListModels + ")";
    }
}
