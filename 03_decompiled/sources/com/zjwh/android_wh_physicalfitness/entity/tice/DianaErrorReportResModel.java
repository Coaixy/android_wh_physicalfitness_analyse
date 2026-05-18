package com.zjwh.android_wh_physicalfitness.entity.tice;

import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/DianaErrorReportResModel;", "", "pageNum", "", "pageSize", FileDownloadModel.TOTAL, "physicalName", "", "recordInfoListModels", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TrainRecordInfoListModel;", "(IIILjava/lang/String;Ljava/util/List;)V", "getPageNum", "()I", "getPageSize", "getPhysicalName", "()Ljava/lang/String;", "getRecordInfoListModels", "()Ljava/util/List;", "getTotal", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class DianaErrorReportResModel {
    private final int pageNum;
    private final int pageSize;

    @Nullable
    private final String physicalName;

    @NotNull
    private final List<TrainRecordInfoListModel> recordInfoListModels;
    private final int total;

    public DianaErrorReportResModel(int i, int i2, int i3, @Nullable String str, @NotNull List<TrainRecordInfoListModel> recordInfoListModels) {
        Intrinsics.checkNotNullParameter(recordInfoListModels, "recordInfoListModels");
        this.pageNum = i;
        this.pageSize = i2;
        this.total = i3;
        this.physicalName = str;
        this.recordInfoListModels = recordInfoListModels;
    }

    public static /* synthetic */ DianaErrorReportResModel copy$default(DianaErrorReportResModel dianaErrorReportResModel, int i, int i2, int i3, String str, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = dianaErrorReportResModel.pageNum;
        }
        if ((i4 & 2) != 0) {
            i2 = dianaErrorReportResModel.pageSize;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = dianaErrorReportResModel.total;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            str = dianaErrorReportResModel.physicalName;
        }
        String str2 = str;
        if ((i4 & 16) != 0) {
            list = dianaErrorReportResModel.recordInfoListModels;
        }
        return dianaErrorReportResModel.copy(i, i5, i6, str2, list);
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
    /* renamed from: component4, reason: from getter */
    public final String getPhysicalName() {
        return this.physicalName;
    }

    @NotNull
    public final List<TrainRecordInfoListModel> component5() {
        return this.recordInfoListModels;
    }

    @NotNull
    public final DianaErrorReportResModel copy(int pageNum, int pageSize, int total, @Nullable String physicalName, @NotNull List<TrainRecordInfoListModel> recordInfoListModels) {
        Intrinsics.checkNotNullParameter(recordInfoListModels, "recordInfoListModels");
        return new DianaErrorReportResModel(pageNum, pageSize, total, physicalName, recordInfoListModels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DianaErrorReportResModel)) {
            return false;
        }
        DianaErrorReportResModel dianaErrorReportResModel = (DianaErrorReportResModel) other;
        return this.pageNum == dianaErrorReportResModel.pageNum && this.pageSize == dianaErrorReportResModel.pageSize && this.total == dianaErrorReportResModel.total && Intrinsics.areEqual(this.physicalName, dianaErrorReportResModel.physicalName) && Intrinsics.areEqual(this.recordInfoListModels, dianaErrorReportResModel.recordInfoListModels);
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @Nullable
    public final String getPhysicalName() {
        return this.physicalName;
    }

    @NotNull
    public final List<TrainRecordInfoListModel> getRecordInfoListModels() {
        return this.recordInfoListModels;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.total)) * 31;
        String str = this.physicalName;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.recordInfoListModels.hashCode();
    }

    @NotNull
    public String toString() {
        return "DianaErrorReportResModel(pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ", total=" + this.total + ", physicalName=" + this.physicalName + ", recordInfoListModels=" + this.recordInfoListModels + ")";
    }

    public /* synthetic */ DianaErrorReportResModel(int i, int i2, int i3, String str, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, str, (i4 & 16) != 0 ? CollectionsKt.emptyList() : list);
    }
}
