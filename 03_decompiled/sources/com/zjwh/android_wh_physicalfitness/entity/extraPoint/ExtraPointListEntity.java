package com.zjwh.android_wh_physicalfitness.entity.extraPoint;

import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J1\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListEntity;", "", FileDownloadModel.TOTAL, "", "detailModels", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListModelEntity;", "Lkotlin/collections/ArrayList;", "(ILjava/util/ArrayList;)V", "getDetailModels", "()Ljava/util/ArrayList;", "getTotal", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExtraPointListEntity {

    @Nullable
    private final ArrayList<ExtraPointListModelEntity> detailModels;
    private final int total;

    public ExtraPointListEntity(int i, @Nullable ArrayList<ExtraPointListModelEntity> arrayList) {
        this.total = i;
        this.detailModels = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtraPointListEntity copy$default(ExtraPointListEntity extraPointListEntity, int i, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = extraPointListEntity.total;
        }
        if ((i2 & 2) != 0) {
            arrayList = extraPointListEntity.detailModels;
        }
        return extraPointListEntity.copy(i, arrayList);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @Nullable
    public final ArrayList<ExtraPointListModelEntity> component2() {
        return this.detailModels;
    }

    @NotNull
    public final ExtraPointListEntity copy(int total, @Nullable ArrayList<ExtraPointListModelEntity> detailModels) {
        return new ExtraPointListEntity(total, detailModels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraPointListEntity)) {
            return false;
        }
        ExtraPointListEntity extraPointListEntity = (ExtraPointListEntity) other;
        return this.total == extraPointListEntity.total && Intrinsics.areEqual(this.detailModels, extraPointListEntity.detailModels);
    }

    @Nullable
    public final ArrayList<ExtraPointListModelEntity> getDetailModels() {
        return this.detailModels;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.total) * 31;
        ArrayList<ExtraPointListModelEntity> arrayList = this.detailModels;
        return hashCode + (arrayList == null ? 0 : arrayList.hashCode());
    }

    @NotNull
    public String toString() {
        return "ExtraPointListEntity(total=" + this.total + ", detailModels=" + this.detailModels + ")";
    }

    public /* synthetic */ ExtraPointListEntity(int i, ArrayList arrayList, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : arrayList);
    }
}
