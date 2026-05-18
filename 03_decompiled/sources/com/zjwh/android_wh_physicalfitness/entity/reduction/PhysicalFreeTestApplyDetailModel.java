package com.zjwh.android_wh_physicalfitness.entity.reduction;

import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.UploadStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0085\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\nHÖ\u0001J\u0006\u00105\u001a\u00020\u0006J\u000e\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006J\t\u00108\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018¨\u00069"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyDetailModel;", "", "id", "", "createTime", "updateTime", "", "reason", "images", "status", "", "reviewerId", "reviewerName", "reviewReason", "freeTestType", "testNameTypeDesc", "reviewTime", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;ILjava/lang/String;J)V", "getCreateTime", "()J", "getFreeTestType", "()I", "getId", "getImages", "()Ljava/lang/String;", "getReason", "getReviewReason", "getReviewTime", "getReviewerId", "getReviewerName", "getStatus", "getTestNameTypeDesc", "getUpdateTime", "adapterData", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "statusStr", "timeFormat", "date", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalFreeTestEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalFreeTestEntity.kt\ncom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyDetailModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1549#2:68\n1620#2,3:69\n*S KotlinDebug\n*F\n+ 1 PhysicalFreeTestEntity.kt\ncom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyDetailModel\n*L\n52#1:68\n52#1:69,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PhysicalFreeTestApplyDetailModel {
    private final long createTime;
    private final int freeTestType;
    private final long id;

    @NotNull
    private final String images;

    @NotNull
    private final String reason;

    @Nullable
    private final String reviewReason;
    private final long reviewTime;
    private final long reviewerId;

    @NotNull
    private final String reviewerName;
    private final int status;

    @Nullable
    private final String testNameTypeDesc;

    @NotNull
    private final String updateTime;

    public PhysicalFreeTestApplyDetailModel(long j, long j2, @NotNull String updateTime, @NotNull String reason, @NotNull String images, int i, long j3, @NotNull String reviewerName, @Nullable String str, int i2, @Nullable String str2, long j4) {
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(reviewerName, "reviewerName");
        this.id = j;
        this.createTime = j2;
        this.updateTime = updateTime;
        this.reason = reason;
        this.images = images;
        this.status = i;
        this.reviewerId = j3;
        this.reviewerName = reviewerName;
        this.reviewReason = str;
        this.freeTestType = i2;
        this.testNameTypeDesc = str2;
        this.reviewTime = j4;
    }

    @NotNull
    public final List<ImageUploadItem> adapterData() {
        ArrayList arrayList = new ArrayList();
        if (this.images.length() > 0) {
            List split$default = StringsKt.split$default((CharSequence) this.images, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
            Iterator it = split$default.iterator();
            while (it.hasNext()) {
                arrayList2.add(new ImageUploadItem((String) it.next(), UploadStatus.NONE));
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getFreeTestType() {
        return this.freeTestType;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getTestNameTypeDesc() {
        return this.testNameTypeDesc;
    }

    /* renamed from: component12, reason: from getter */
    public final long getReviewTime() {
        return this.reviewTime;
    }

    /* renamed from: component2, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getImages() {
        return this.images;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final long getReviewerId() {
        return this.reviewerId;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getReviewerName() {
        return this.reviewerName;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getReviewReason() {
        return this.reviewReason;
    }

    @NotNull
    public final PhysicalFreeTestApplyDetailModel copy(long id, long createTime, @NotNull String updateTime, @NotNull String reason, @NotNull String images, int status, long reviewerId, @NotNull String reviewerName, @Nullable String reviewReason, int freeTestType, @Nullable String testNameTypeDesc, long reviewTime) {
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(reviewerName, "reviewerName");
        return new PhysicalFreeTestApplyDetailModel(id, createTime, updateTime, reason, images, status, reviewerId, reviewerName, reviewReason, freeTestType, testNameTypeDesc, reviewTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhysicalFreeTestApplyDetailModel)) {
            return false;
        }
        PhysicalFreeTestApplyDetailModel physicalFreeTestApplyDetailModel = (PhysicalFreeTestApplyDetailModel) other;
        return this.id == physicalFreeTestApplyDetailModel.id && this.createTime == physicalFreeTestApplyDetailModel.createTime && Intrinsics.areEqual(this.updateTime, physicalFreeTestApplyDetailModel.updateTime) && Intrinsics.areEqual(this.reason, physicalFreeTestApplyDetailModel.reason) && Intrinsics.areEqual(this.images, physicalFreeTestApplyDetailModel.images) && this.status == physicalFreeTestApplyDetailModel.status && this.reviewerId == physicalFreeTestApplyDetailModel.reviewerId && Intrinsics.areEqual(this.reviewerName, physicalFreeTestApplyDetailModel.reviewerName) && Intrinsics.areEqual(this.reviewReason, physicalFreeTestApplyDetailModel.reviewReason) && this.freeTestType == physicalFreeTestApplyDetailModel.freeTestType && Intrinsics.areEqual(this.testNameTypeDesc, physicalFreeTestApplyDetailModel.testNameTypeDesc) && this.reviewTime == physicalFreeTestApplyDetailModel.reviewTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getFreeTestType() {
        return this.freeTestType;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getImages() {
        return this.images;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    public final String getReviewReason() {
        return this.reviewReason;
    }

    public final long getReviewTime() {
        return this.reviewTime;
    }

    public final long getReviewerId() {
        return this.reviewerId;
    }

    @NotNull
    public final String getReviewerName() {
        return this.reviewerName;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final String getTestNameTypeDesc() {
        return this.testNameTypeDesc;
    }

    @NotNull
    public final String getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.createTime)) * 31) + this.updateTime.hashCode()) * 31) + this.reason.hashCode()) * 31) + this.images.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Long.hashCode(this.reviewerId)) * 31) + this.reviewerName.hashCode()) * 31;
        String str = this.reviewReason;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.freeTestType)) * 31;
        String str2 = this.testNameTypeDesc;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.reviewTime);
    }

    @NotNull
    public final String statusStr() {
        int i = this.status;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : "已撤回" : "已拒绝" : "已通过" : "审核中";
    }

    @NotNull
    public final String timeFormat(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return date;
    }

    @NotNull
    public String toString() {
        return "PhysicalFreeTestApplyDetailModel(id=" + this.id + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ", reason=" + this.reason + ", images=" + this.images + ", status=" + this.status + ", reviewerId=" + this.reviewerId + ", reviewerName=" + this.reviewerName + ", reviewReason=" + this.reviewReason + ", freeTestType=" + this.freeTestType + ", testNameTypeDesc=" + this.testNameTypeDesc + ", reviewTime=" + this.reviewTime + ")";
    }
}
