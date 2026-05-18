package com.zjwh.android_wh_physicalfitness.entity.mine.teachplan;

import com.huawei.openalliance.ad.constant.ba;
import com.vivo.push.PushClientConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanClassBean;", "", "semesterName", "", PushClientConstants.TAG_CLASS_NAME, ba.D, "", "classNum", "(Ljava/lang/String;Ljava/lang/String;II)V", "getCid", "()I", "setCid", "(I)V", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "getClassNum", "setClassNum", "getSemesterName", "setSemesterName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TeachPlanClassBean {
    private int cid;

    @Nullable
    private String className;
    private int classNum;

    @Nullable
    private String semesterName;

    public TeachPlanClassBean() {
        this(null, null, 0, 0, 15, null);
    }

    public static /* synthetic */ TeachPlanClassBean copy$default(TeachPlanClassBean teachPlanClassBean, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = teachPlanClassBean.semesterName;
        }
        if ((i3 & 2) != 0) {
            str2 = teachPlanClassBean.className;
        }
        if ((i3 & 4) != 0) {
            i = teachPlanClassBean.cid;
        }
        if ((i3 & 8) != 0) {
            i2 = teachPlanClassBean.classNum;
        }
        return teachPlanClassBean.copy(str, str2, i, i2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getSemesterName() {
        return this.semesterName;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCid() {
        return this.cid;
    }

    /* renamed from: component4, reason: from getter */
    public final int getClassNum() {
        return this.classNum;
    }

    @NotNull
    public final TeachPlanClassBean copy(@Nullable String semesterName, @Nullable String className, int cid, int classNum) {
        return new TeachPlanClassBean(semesterName, className, cid, classNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachPlanClassBean)) {
            return false;
        }
        TeachPlanClassBean teachPlanClassBean = (TeachPlanClassBean) other;
        return Intrinsics.areEqual(this.semesterName, teachPlanClassBean.semesterName) && Intrinsics.areEqual(this.className, teachPlanClassBean.className) && this.cid == teachPlanClassBean.cid && this.classNum == teachPlanClassBean.classNum;
    }

    public final int getCid() {
        return this.cid;
    }

    @Nullable
    public final String getClassName() {
        return this.className;
    }

    public final int getClassNum() {
        return this.classNum;
    }

    @Nullable
    public final String getSemesterName() {
        return this.semesterName;
    }

    public int hashCode() {
        String str = this.semesterName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.className;
        return ((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.cid)) * 31) + Integer.hashCode(this.classNum);
    }

    public final void setCid(int i) {
        this.cid = i;
    }

    public final void setClassName(@Nullable String str) {
        this.className = str;
    }

    public final void setClassNum(int i) {
        this.classNum = i;
    }

    public final void setSemesterName(@Nullable String str) {
        this.semesterName = str;
    }

    @NotNull
    public String toString() {
        return "TeachPlanClassBean(semesterName=" + this.semesterName + ", className=" + this.className + ", cid=" + this.cid + ", classNum=" + this.classNum + ")";
    }

    public TeachPlanClassBean(@Nullable String str, @Nullable String str2, int i, int i2) {
        this.semesterName = str;
        this.className = str2;
        this.cid = i;
        this.classNum = i2;
    }

    public /* synthetic */ TeachPlanClassBean(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
