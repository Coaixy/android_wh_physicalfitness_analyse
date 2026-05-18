package com.zjwh.android_wh_physicalfitness.entity;

import com.huawei.openalliance.ad.constant.br;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003JZ\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\fHÖ\u0001J\u0006\u00100\u001a\u00020,J\t\u00101\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00062"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/TeaClassResModel;", "Ljava/io/Serializable;", "startTime", "", br.f.h, "systemTime", "semesterName", "", "teacherResModels", "", "Lcom/zjwh/android_wh_physicalfitness/entity/TeacherResModel;", "quitClass", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;I)V", "getEndTime", "()Ljava/lang/Long;", "setEndTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getQuitClass", "()I", "setQuitClass", "(I)V", "getSemesterName", "()Ljava/lang/String;", "setSemesterName", "(Ljava/lang/String;)V", "getStartTime", "setStartTime", "getSystemTime", "setSystemTime", "getTeacherResModels", "()Ljava/util/List;", "setTeacherResModels", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;I)Lcom/zjwh/android_wh_physicalfitness/entity/TeaClassResModel;", "equals", "", "other", "", "hashCode", "isQuit", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TeaClassResModel implements Serializable {

    @Nullable
    private Long endTime;
    private int quitClass;

    @Nullable
    private String semesterName;

    @Nullable
    private Long startTime;

    @Nullable
    private Long systemTime;

    @Nullable
    private List<TeacherResModel> teacherResModels;

    public TeaClassResModel(@Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable String str, @Nullable List<TeacherResModel> list, int i) {
        this.startTime = l;
        this.endTime = l2;
        this.systemTime = l3;
        this.semesterName = str;
        this.teacherResModels = list;
        this.quitClass = i;
    }

    public static /* synthetic */ TeaClassResModel copy$default(TeaClassResModel teaClassResModel, Long l, Long l2, Long l3, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l = teaClassResModel.startTime;
        }
        if ((i2 & 2) != 0) {
            l2 = teaClassResModel.endTime;
        }
        Long l4 = l2;
        if ((i2 & 4) != 0) {
            l3 = teaClassResModel.systemTime;
        }
        Long l5 = l3;
        if ((i2 & 8) != 0) {
            str = teaClassResModel.semesterName;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            list = teaClassResModel.teacherResModels;
        }
        List list2 = list;
        if ((i2 & 32) != 0) {
            i = teaClassResModel.quitClass;
        }
        return teaClassResModel.copy(l, l4, l5, str2, list2, i);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Long getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Long getSystemTime() {
        return this.systemTime;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getSemesterName() {
        return this.semesterName;
    }

    @Nullable
    public final List<TeacherResModel> component5() {
        return this.teacherResModels;
    }

    /* renamed from: component6, reason: from getter */
    public final int getQuitClass() {
        return this.quitClass;
    }

    @NotNull
    public final TeaClassResModel copy(@Nullable Long startTime, @Nullable Long endTime, @Nullable Long systemTime, @Nullable String semesterName, @Nullable List<TeacherResModel> teacherResModels, int quitClass) {
        return new TeaClassResModel(startTime, endTime, systemTime, semesterName, teacherResModels, quitClass);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeaClassResModel)) {
            return false;
        }
        TeaClassResModel teaClassResModel = (TeaClassResModel) other;
        return Intrinsics.areEqual(this.startTime, teaClassResModel.startTime) && Intrinsics.areEqual(this.endTime, teaClassResModel.endTime) && Intrinsics.areEqual(this.systemTime, teaClassResModel.systemTime) && Intrinsics.areEqual(this.semesterName, teaClassResModel.semesterName) && Intrinsics.areEqual(this.teacherResModels, teaClassResModel.teacherResModels) && this.quitClass == teaClassResModel.quitClass;
    }

    @Nullable
    public final Long getEndTime() {
        return this.endTime;
    }

    public final int getQuitClass() {
        return this.quitClass;
    }

    @Nullable
    public final String getSemesterName() {
        return this.semesterName;
    }

    @Nullable
    public final Long getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final Long getSystemTime() {
        return this.systemTime;
    }

    @Nullable
    public final List<TeacherResModel> getTeacherResModels() {
        return this.teacherResModels;
    }

    public int hashCode() {
        Long l = this.startTime;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.endTime;
        int hashCode2 = (hashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.systemTime;
        int hashCode3 = (hashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.semesterName;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<TeacherResModel> list = this.teacherResModels;
        return ((hashCode4 + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.quitClass);
    }

    public final boolean isQuit() {
        return this.quitClass == 1;
    }

    public final void setEndTime(@Nullable Long l) {
        this.endTime = l;
    }

    public final void setQuitClass(int i) {
        this.quitClass = i;
    }

    public final void setSemesterName(@Nullable String str) {
        this.semesterName = str;
    }

    public final void setStartTime(@Nullable Long l) {
        this.startTime = l;
    }

    public final void setSystemTime(@Nullable Long l) {
        this.systemTime = l;
    }

    public final void setTeacherResModels(@Nullable List<TeacherResModel> list) {
        this.teacherResModels = list;
    }

    @NotNull
    public String toString() {
        return "TeaClassResModel(startTime=" + this.startTime + ", endTime=" + this.endTime + ", systemTime=" + this.systemTime + ", semesterName=" + this.semesterName + ", teacherResModels=" + this.teacherResModels + ", quitClass=" + this.quitClass + ")";
    }

    public /* synthetic */ TeaClassResModel(Long l, Long l2, Long l3, String str, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : l, (i2 & 2) != 0 ? 0L : l2, (i2 & 4) != 0 ? 0L : l3, str, list, (i2 & 32) != 0 ? 0 : i);
    }
}
