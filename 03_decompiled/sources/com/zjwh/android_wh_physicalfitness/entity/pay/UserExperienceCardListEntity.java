package com.zjwh.android_wh_physicalfitness.entity.pay;

import com.huawei.hms.support.feature.result.CommonConstant;
import com.vivo.push.PushClientConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003Jq\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015¨\u0006,"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardListEntity;", "", "uid", "", CommonConstant.KEY_GENDER, "headImgUrl", "", PushClientConstants.TAG_CLASS_NAME, "name", "campusName", "enrollmentYear", "privilegeRole", "", "sendModelList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardEntity;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;)V", "getCampusName", "()Ljava/lang/String;", "getClassName", "getEnrollmentYear", "()I", "getGender", "getHeadImgUrl", "getName", "getPrivilegeRole", "()Z", "getSendModelList", "()Ljava/util/List;", "getUid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UserExperienceCardListEntity {

    @Nullable
    private final String campusName;

    @NotNull
    private final String className;
    private final int enrollmentYear;
    private final int gender;

    @Nullable
    private final String headImgUrl;

    @Nullable
    private final String name;
    private final boolean privilegeRole;

    @Nullable
    private final List<UserExperienceCardEntity> sendModelList;
    private final int uid;

    public UserExperienceCardListEntity(int i, int i2, @Nullable String str, @NotNull String className, @Nullable String str2, @Nullable String str3, int i3, boolean z, @Nullable List<UserExperienceCardEntity> list) {
        Intrinsics.checkNotNullParameter(className, "className");
        this.uid = i;
        this.gender = i2;
        this.headImgUrl = str;
        this.className = className;
        this.name = str2;
        this.campusName = str3;
        this.enrollmentYear = i3;
        this.privilegeRole = z;
        this.sendModelList = list;
    }

    /* renamed from: component1, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    /* renamed from: component2, reason: from getter */
    public final int getGender() {
        return this.gender;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getCampusName() {
        return this.campusName;
    }

    /* renamed from: component7, reason: from getter */
    public final int getEnrollmentYear() {
        return this.enrollmentYear;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getPrivilegeRole() {
        return this.privilegeRole;
    }

    @Nullable
    public final List<UserExperienceCardEntity> component9() {
        return this.sendModelList;
    }

    @NotNull
    public final UserExperienceCardListEntity copy(int uid, int gender, @Nullable String headImgUrl, @NotNull String className, @Nullable String name, @Nullable String campusName, int enrollmentYear, boolean privilegeRole, @Nullable List<UserExperienceCardEntity> sendModelList) {
        Intrinsics.checkNotNullParameter(className, "className");
        return new UserExperienceCardListEntity(uid, gender, headImgUrl, className, name, campusName, enrollmentYear, privilegeRole, sendModelList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserExperienceCardListEntity)) {
            return false;
        }
        UserExperienceCardListEntity userExperienceCardListEntity = (UserExperienceCardListEntity) other;
        return this.uid == userExperienceCardListEntity.uid && this.gender == userExperienceCardListEntity.gender && Intrinsics.areEqual(this.headImgUrl, userExperienceCardListEntity.headImgUrl) && Intrinsics.areEqual(this.className, userExperienceCardListEntity.className) && Intrinsics.areEqual(this.name, userExperienceCardListEntity.name) && Intrinsics.areEqual(this.campusName, userExperienceCardListEntity.campusName) && this.enrollmentYear == userExperienceCardListEntity.enrollmentYear && this.privilegeRole == userExperienceCardListEntity.privilegeRole && Intrinsics.areEqual(this.sendModelList, userExperienceCardListEntity.sendModelList);
    }

    @Nullable
    public final String getCampusName() {
        return this.campusName;
    }

    @NotNull
    public final String getClassName() {
        return this.className;
    }

    public final int getEnrollmentYear() {
        return this.enrollmentYear;
    }

    public final int getGender() {
        return this.gender;
    }

    @Nullable
    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final boolean getPrivilegeRole() {
        return this.privilegeRole;
    }

    @Nullable
    public final List<UserExperienceCardEntity> getSendModelList() {
        return this.sendModelList;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.uid) * 31) + Integer.hashCode(this.gender)) * 31;
        String str = this.headImgUrl;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.className.hashCode()) * 31;
        String str2 = this.name;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.campusName;
        int hashCode4 = (((((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.enrollmentYear)) * 31) + Boolean.hashCode(this.privilegeRole)) * 31;
        List<UserExperienceCardEntity> list = this.sendModelList;
        return hashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserExperienceCardListEntity(uid=" + this.uid + ", gender=" + this.gender + ", headImgUrl=" + this.headImgUrl + ", className=" + this.className + ", name=" + this.name + ", campusName=" + this.campusName + ", enrollmentYear=" + this.enrollmentYear + ", privilegeRole=" + this.privilegeRole + ", sendModelList=" + this.sendModelList + ")";
    }

    public /* synthetic */ UserExperienceCardListEntity(int i, int i2, String str, String str2, String str3, String str4, int i3, boolean z, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, str3, str4, i3, z, (i4 & 256) != 0 ? CollectionsKt.emptyList() : list);
    }
}
