package com.zjwh.android_wh_physicalfitness.entity.extraPoint;

import com.opos.acs.st.STManager;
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

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J{\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\fHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00065"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointDetailEntity;", "", "sname", "", "categoryName", STManager.KEY_CATEGORY_ID, "applyContent", "teacherName", "applyTime", "", "images", "sid", "", "applyStatus", "teacherVerify", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/TeacherVerifyEntity;", "adminVerify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;IILcom/zjwh/android_wh_physicalfitness/entity/extraPoint/TeacherVerifyEntity;Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/TeacherVerifyEntity;)V", "getAdminVerify", "()Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/TeacherVerifyEntity;", "getApplyContent", "()Ljava/lang/String;", "getApplyStatus", "()I", "getApplyTime", "()J", "getCategoryId", "getCategoryName", "getImages", "getSid", "getSname", "getTeacherName", "getTeacherVerify", "adapterData", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointAddInfoEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointAddInfoEntity.kt\ncom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointDetailEntity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1549#2:73\n1620#2,3:74\n*S KotlinDebug\n*F\n+ 1 ExtraPointAddInfoEntity.kt\ncom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointDetailEntity\n*L\n61#1:73\n61#1:74,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExtraPointDetailEntity {

    @Nullable
    private final TeacherVerifyEntity adminVerify;

    @NotNull
    private final String applyContent;
    private final int applyStatus;
    private final long applyTime;

    @NotNull
    private final String categoryId;

    @NotNull
    private final String categoryName;

    @NotNull
    private final String images;
    private final int sid;

    @NotNull
    private final String sname;

    @NotNull
    private final String teacherName;

    @Nullable
    private final TeacherVerifyEntity teacherVerify;

    public ExtraPointDetailEntity(@NotNull String sname, @NotNull String categoryName, @NotNull String categoryId, @NotNull String applyContent, @NotNull String teacherName, long j, @NotNull String images, int i, int i2, @Nullable TeacherVerifyEntity teacherVerifyEntity, @Nullable TeacherVerifyEntity teacherVerifyEntity2) {
        Intrinsics.checkNotNullParameter(sname, "sname");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(applyContent, "applyContent");
        Intrinsics.checkNotNullParameter(teacherName, "teacherName");
        Intrinsics.checkNotNullParameter(images, "images");
        this.sname = sname;
        this.categoryName = categoryName;
        this.categoryId = categoryId;
        this.applyContent = applyContent;
        this.teacherName = teacherName;
        this.applyTime = j;
        this.images = images;
        this.sid = i;
        this.applyStatus = i2;
        this.teacherVerify = teacherVerifyEntity;
        this.adminVerify = teacherVerifyEntity2;
    }

    @NotNull
    public final List<ImageUploadItem> adapterData() {
        ArrayList arrayList = new ArrayList();
        List split$default = StringsKt.split$default((CharSequence) this.images, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ImageUploadItem((String) it.next(), UploadStatus.NONE));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSname() {
        return this.sname;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final TeacherVerifyEntity getTeacherVerify() {
        return this.teacherVerify;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final TeacherVerifyEntity getAdminVerify() {
        return this.adminVerify;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getApplyContent() {
        return this.applyContent;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTeacherName() {
        return this.teacherName;
    }

    /* renamed from: component6, reason: from getter */
    public final long getApplyTime() {
        return this.applyTime;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getImages() {
        return this.images;
    }

    /* renamed from: component8, reason: from getter */
    public final int getSid() {
        return this.sid;
    }

    /* renamed from: component9, reason: from getter */
    public final int getApplyStatus() {
        return this.applyStatus;
    }

    @NotNull
    public final ExtraPointDetailEntity copy(@NotNull String sname, @NotNull String categoryName, @NotNull String categoryId, @NotNull String applyContent, @NotNull String teacherName, long applyTime, @NotNull String images, int sid, int applyStatus, @Nullable TeacherVerifyEntity teacherVerify, @Nullable TeacherVerifyEntity adminVerify) {
        Intrinsics.checkNotNullParameter(sname, "sname");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(applyContent, "applyContent");
        Intrinsics.checkNotNullParameter(teacherName, "teacherName");
        Intrinsics.checkNotNullParameter(images, "images");
        return new ExtraPointDetailEntity(sname, categoryName, categoryId, applyContent, teacherName, applyTime, images, sid, applyStatus, teacherVerify, adminVerify);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraPointDetailEntity)) {
            return false;
        }
        ExtraPointDetailEntity extraPointDetailEntity = (ExtraPointDetailEntity) other;
        return Intrinsics.areEqual(this.sname, extraPointDetailEntity.sname) && Intrinsics.areEqual(this.categoryName, extraPointDetailEntity.categoryName) && Intrinsics.areEqual(this.categoryId, extraPointDetailEntity.categoryId) && Intrinsics.areEqual(this.applyContent, extraPointDetailEntity.applyContent) && Intrinsics.areEqual(this.teacherName, extraPointDetailEntity.teacherName) && this.applyTime == extraPointDetailEntity.applyTime && Intrinsics.areEqual(this.images, extraPointDetailEntity.images) && this.sid == extraPointDetailEntity.sid && this.applyStatus == extraPointDetailEntity.applyStatus && Intrinsics.areEqual(this.teacherVerify, extraPointDetailEntity.teacherVerify) && Intrinsics.areEqual(this.adminVerify, extraPointDetailEntity.adminVerify);
    }

    @Nullable
    public final TeacherVerifyEntity getAdminVerify() {
        return this.adminVerify;
    }

    @NotNull
    public final String getApplyContent() {
        return this.applyContent;
    }

    public final int getApplyStatus() {
        return this.applyStatus;
    }

    public final long getApplyTime() {
        return this.applyTime;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    public final String getImages() {
        return this.images;
    }

    public final int getSid() {
        return this.sid;
    }

    @NotNull
    public final String getSname() {
        return this.sname;
    }

    @NotNull
    public final String getTeacherName() {
        return this.teacherName;
    }

    @Nullable
    public final TeacherVerifyEntity getTeacherVerify() {
        return this.teacherVerify;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((this.sname.hashCode() * 31) + this.categoryName.hashCode()) * 31) + this.categoryId.hashCode()) * 31) + this.applyContent.hashCode()) * 31) + this.teacherName.hashCode()) * 31) + Long.hashCode(this.applyTime)) * 31) + this.images.hashCode()) * 31) + Integer.hashCode(this.sid)) * 31) + Integer.hashCode(this.applyStatus)) * 31;
        TeacherVerifyEntity teacherVerifyEntity = this.teacherVerify;
        int hashCode2 = (hashCode + (teacherVerifyEntity == null ? 0 : teacherVerifyEntity.hashCode())) * 31;
        TeacherVerifyEntity teacherVerifyEntity2 = this.adminVerify;
        return hashCode2 + (teacherVerifyEntity2 != null ? teacherVerifyEntity2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExtraPointDetailEntity(sname=" + this.sname + ", categoryName=" + this.categoryName + ", categoryId=" + this.categoryId + ", applyContent=" + this.applyContent + ", teacherName=" + this.teacherName + ", applyTime=" + this.applyTime + ", images=" + this.images + ", sid=" + this.sid + ", applyStatus=" + this.applyStatus + ", teacherVerify=" + this.teacherVerify + ", adminVerify=" + this.adminVerify + ")";
    }
}
