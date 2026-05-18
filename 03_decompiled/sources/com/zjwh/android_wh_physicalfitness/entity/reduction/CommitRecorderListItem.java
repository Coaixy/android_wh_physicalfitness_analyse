package com.zjwh.android_wh_physicalfitness.entity.reduction;

import com.huawei.hms.support.feature.result.CommonConstant;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0002\u0010\u0017J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0015HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J½\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0003HÆ\u0001J\u0006\u0010@\u001a\u00020\u0003J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u0015HÖ\u0001J\u0006\u0010E\u001a\u00020BJ\u0006\u0010F\u001a\u00020\u0003J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019¨\u0006H"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/reduction/CommitRecorderListItem;", "", "adminApproveTime", "", "adminId", "campusId", "createTime", "", CommonConstant.KEY_GENDER, "id", "indoor", "indoorUnit", "mid", "midApproveTime", "morningRun", "morningRunUnit", "name", "outRun", "outRunUnit", "semesterName", "status", "", "unid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getAdminApproveTime", "()Ljava/lang/String;", "getAdminId", "getCampusId", "getCreateTime", "()J", "getGender", "getId", "getIndoor", "getIndoorUnit", "getMid", "getMidApproveTime", "getMorningRun", "getMorningRunUnit", "getName", "getOutRun", "getOutRunUnit", "getSemesterName", "getStatus", "()I", "getUnid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "createTimeFormat", "equals", "", "other", "hashCode", "isHaveUnderReview", "statusStr", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CommitRecorderListItem {

    @NotNull
    private final String adminApproveTime;

    @NotNull
    private final String adminId;

    @NotNull
    private final String campusId;
    private final long createTime;

    @NotNull
    private final String gender;
    private final long id;

    @NotNull
    private final String indoor;

    @NotNull
    private final String indoorUnit;

    @NotNull
    private final String mid;

    @NotNull
    private final String midApproveTime;

    @NotNull
    private final String morningRun;

    @NotNull
    private final String morningRunUnit;

    @NotNull
    private final String name;

    @NotNull
    private final String outRun;

    @NotNull
    private final String outRunUnit;

    @NotNull
    private final String semesterName;
    private final int status;

    @NotNull
    private final String unid;

    public CommitRecorderListItem(@NotNull String adminApproveTime, @NotNull String adminId, @NotNull String campusId, long j, @NotNull String gender, long j2, @NotNull String indoor, @NotNull String indoorUnit, @NotNull String mid, @NotNull String midApproveTime, @NotNull String morningRun, @NotNull String morningRunUnit, @NotNull String name, @NotNull String outRun, @NotNull String outRunUnit, @NotNull String semesterName, int i, @NotNull String unid) {
        Intrinsics.checkNotNullParameter(adminApproveTime, "adminApproveTime");
        Intrinsics.checkNotNullParameter(adminId, "adminId");
        Intrinsics.checkNotNullParameter(campusId, "campusId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(indoor, "indoor");
        Intrinsics.checkNotNullParameter(indoorUnit, "indoorUnit");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(midApproveTime, "midApproveTime");
        Intrinsics.checkNotNullParameter(morningRun, "morningRun");
        Intrinsics.checkNotNullParameter(morningRunUnit, "morningRunUnit");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outRun, "outRun");
        Intrinsics.checkNotNullParameter(outRunUnit, "outRunUnit");
        Intrinsics.checkNotNullParameter(semesterName, "semesterName");
        Intrinsics.checkNotNullParameter(unid, "unid");
        this.adminApproveTime = adminApproveTime;
        this.adminId = adminId;
        this.campusId = campusId;
        this.createTime = j;
        this.gender = gender;
        this.id = j2;
        this.indoor = indoor;
        this.indoorUnit = indoorUnit;
        this.mid = mid;
        this.midApproveTime = midApproveTime;
        this.morningRun = morningRun;
        this.morningRunUnit = morningRunUnit;
        this.name = name;
        this.outRun = outRun;
        this.outRunUnit = outRunUnit;
        this.semesterName = semesterName;
        this.status = i;
        this.unid = unid;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAdminApproveTime() {
        return this.adminApproveTime;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getMidApproveTime() {
        return this.midApproveTime;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getMorningRun() {
        return this.morningRun;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getMorningRunUnit() {
        return this.morningRunUnit;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getOutRun() {
        return this.outRun;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getOutRunUnit() {
        return this.outRunUnit;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getSemesterName() {
        return this.semesterName;
    }

    /* renamed from: component17, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final String getUnid() {
        return this.unid;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAdminId() {
        return this.adminId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCampusId() {
        return this.campusId;
    }

    /* renamed from: component4, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* renamed from: component6, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getIndoor() {
        return this.indoor;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getIndoorUnit() {
        return this.indoorUnit;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    @NotNull
    public final CommitRecorderListItem copy(@NotNull String adminApproveTime, @NotNull String adminId, @NotNull String campusId, long createTime, @NotNull String gender, long id, @NotNull String indoor, @NotNull String indoorUnit, @NotNull String mid, @NotNull String midApproveTime, @NotNull String morningRun, @NotNull String morningRunUnit, @NotNull String name, @NotNull String outRun, @NotNull String outRunUnit, @NotNull String semesterName, int status, @NotNull String unid) {
        Intrinsics.checkNotNullParameter(adminApproveTime, "adminApproveTime");
        Intrinsics.checkNotNullParameter(adminId, "adminId");
        Intrinsics.checkNotNullParameter(campusId, "campusId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(indoor, "indoor");
        Intrinsics.checkNotNullParameter(indoorUnit, "indoorUnit");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(midApproveTime, "midApproveTime");
        Intrinsics.checkNotNullParameter(morningRun, "morningRun");
        Intrinsics.checkNotNullParameter(morningRunUnit, "morningRunUnit");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outRun, "outRun");
        Intrinsics.checkNotNullParameter(outRunUnit, "outRunUnit");
        Intrinsics.checkNotNullParameter(semesterName, "semesterName");
        Intrinsics.checkNotNullParameter(unid, "unid");
        return new CommitRecorderListItem(adminApproveTime, adminId, campusId, createTime, gender, id, indoor, indoorUnit, mid, midApproveTime, morningRun, morningRunUnit, name, outRun, outRunUnit, semesterName, status, unid);
    }

    @NotNull
    public final String createTimeFormat() {
        return DateUtil.INSTANCE.dateFormat("yyyy-MM-dd HH:mm:ss", this.createTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommitRecorderListItem)) {
            return false;
        }
        CommitRecorderListItem commitRecorderListItem = (CommitRecorderListItem) other;
        return Intrinsics.areEqual(this.adminApproveTime, commitRecorderListItem.adminApproveTime) && Intrinsics.areEqual(this.adminId, commitRecorderListItem.adminId) && Intrinsics.areEqual(this.campusId, commitRecorderListItem.campusId) && this.createTime == commitRecorderListItem.createTime && Intrinsics.areEqual(this.gender, commitRecorderListItem.gender) && this.id == commitRecorderListItem.id && Intrinsics.areEqual(this.indoor, commitRecorderListItem.indoor) && Intrinsics.areEqual(this.indoorUnit, commitRecorderListItem.indoorUnit) && Intrinsics.areEqual(this.mid, commitRecorderListItem.mid) && Intrinsics.areEqual(this.midApproveTime, commitRecorderListItem.midApproveTime) && Intrinsics.areEqual(this.morningRun, commitRecorderListItem.morningRun) && Intrinsics.areEqual(this.morningRunUnit, commitRecorderListItem.morningRunUnit) && Intrinsics.areEqual(this.name, commitRecorderListItem.name) && Intrinsics.areEqual(this.outRun, commitRecorderListItem.outRun) && Intrinsics.areEqual(this.outRunUnit, commitRecorderListItem.outRunUnit) && Intrinsics.areEqual(this.semesterName, commitRecorderListItem.semesterName) && this.status == commitRecorderListItem.status && Intrinsics.areEqual(this.unid, commitRecorderListItem.unid);
    }

    @NotNull
    public final String getAdminApproveTime() {
        return this.adminApproveTime;
    }

    @NotNull
    public final String getAdminId() {
        return this.adminId;
    }

    @NotNull
    public final String getCampusId() {
        return this.campusId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final String getGender() {
        return this.gender;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getIndoor() {
        return this.indoor;
    }

    @NotNull
    public final String getIndoorUnit() {
        return this.indoorUnit;
    }

    @NotNull
    public final String getMid() {
        return this.mid;
    }

    @NotNull
    public final String getMidApproveTime() {
        return this.midApproveTime;
    }

    @NotNull
    public final String getMorningRun() {
        return this.morningRun;
    }

    @NotNull
    public final String getMorningRunUnit() {
        return this.morningRunUnit;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOutRun() {
        return this.outRun;
    }

    @NotNull
    public final String getOutRunUnit() {
        return this.outRunUnit;
    }

    @NotNull
    public final String getSemesterName() {
        return this.semesterName;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getUnid() {
        return this.unid;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.adminApproveTime.hashCode() * 31) + this.adminId.hashCode()) * 31) + this.campusId.hashCode()) * 31) + Long.hashCode(this.createTime)) * 31) + this.gender.hashCode()) * 31) + Long.hashCode(this.id)) * 31) + this.indoor.hashCode()) * 31) + this.indoorUnit.hashCode()) * 31) + this.mid.hashCode()) * 31) + this.midApproveTime.hashCode()) * 31) + this.morningRun.hashCode()) * 31) + this.morningRunUnit.hashCode()) * 31) + this.name.hashCode()) * 31) + this.outRun.hashCode()) * 31) + this.outRunUnit.hashCode()) * 31) + this.semesterName.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.unid.hashCode();
    }

    public final boolean isHaveUnderReview() {
        int i = this.status;
        return i == 1 || i == 5;
    }

    @NotNull
    public final String statusStr() {
        int i = this.status;
        if (i != 1) {
            if (i == 2) {
                return "拒绝";
            }
            if (i == 3) {
                return "同意";
            }
            if (i == 4) {
                return "撤回";
            }
            if (i != 5) {
                return "";
            }
        }
        return "审核中";
    }

    @NotNull
    public String toString() {
        return "CommitRecorderListItem(adminApproveTime=" + this.adminApproveTime + ", adminId=" + this.adminId + ", campusId=" + this.campusId + ", createTime=" + this.createTime + ", gender=" + this.gender + ", id=" + this.id + ", indoor=" + this.indoor + ", indoorUnit=" + this.indoorUnit + ", mid=" + this.mid + ", midApproveTime=" + this.midApproveTime + ", morningRun=" + this.morningRun + ", morningRunUnit=" + this.morningRunUnit + ", name=" + this.name + ", outRun=" + this.outRun + ", outRunUnit=" + this.outRunUnit + ", semesterName=" + this.semesterName + ", status=" + this.status + ", unid=" + this.unid + ")";
    }
}
