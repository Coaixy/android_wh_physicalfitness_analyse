package com.zjwh.android_wh_physicalfitness.entity;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JG\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/TeacherResModel;", "Ljava/io/Serializable;", "mid", "", "teacherName", "", "campusId", "myTeacher", "", "classResModels", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ClassResModel;", "(ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getCampusId", "()Ljava/lang/String;", "setCampusId", "(Ljava/lang/String;)V", "getClassResModels", "()Ljava/util/List;", "setClassResModels", "(Ljava/util/List;)V", "getMid", "()I", "setMid", "(I)V", "getMyTeacher", "()Z", "setMyTeacher", "(Z)V", "getTeacherName", "setTeacherName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TeacherResModel implements Serializable {

    @Nullable
    private String campusId;

    @Nullable
    private List<ClassResModel> classResModels;
    private int mid;
    private boolean myTeacher;

    @Nullable
    private String teacherName;

    public TeacherResModel(int i, @Nullable String str, @Nullable String str2, boolean z, @Nullable List<ClassResModel> list) {
        this.mid = i;
        this.teacherName = str;
        this.campusId = str2;
        this.myTeacher = z;
        this.classResModels = list;
    }

    public static /* synthetic */ TeacherResModel copy$default(TeacherResModel teacherResModel, int i, String str, String str2, boolean z, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = teacherResModel.mid;
        }
        if ((i2 & 2) != 0) {
            str = teacherResModel.teacherName;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = teacherResModel.campusId;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            z = teacherResModel.myTeacher;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            list = teacherResModel.classResModels;
        }
        return teacherResModel.copy(i, str3, str4, z2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMid() {
        return this.mid;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getTeacherName() {
        return this.teacherName;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getCampusId() {
        return this.campusId;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getMyTeacher() {
        return this.myTeacher;
    }

    @Nullable
    public final List<ClassResModel> component5() {
        return this.classResModels;
    }

    @NotNull
    public final TeacherResModel copy(int mid, @Nullable String teacherName, @Nullable String campusId, boolean myTeacher, @Nullable List<ClassResModel> classResModels) {
        return new TeacherResModel(mid, teacherName, campusId, myTeacher, classResModels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeacherResModel)) {
            return false;
        }
        TeacherResModel teacherResModel = (TeacherResModel) other;
        return this.mid == teacherResModel.mid && Intrinsics.areEqual(this.teacherName, teacherResModel.teacherName) && Intrinsics.areEqual(this.campusId, teacherResModel.campusId) && this.myTeacher == teacherResModel.myTeacher && Intrinsics.areEqual(this.classResModels, teacherResModel.classResModels);
    }

    @Nullable
    public final String getCampusId() {
        return this.campusId;
    }

    @Nullable
    public final List<ClassResModel> getClassResModels() {
        return this.classResModels;
    }

    public final int getMid() {
        return this.mid;
    }

    public final boolean getMyTeacher() {
        return this.myTeacher;
    }

    @Nullable
    public final String getTeacherName() {
        return this.teacherName;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.mid) * 31;
        String str = this.teacherName;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.campusId;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.myTeacher)) * 31;
        List<ClassResModel> list = this.classResModels;
        return hashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setCampusId(@Nullable String str) {
        this.campusId = str;
    }

    public final void setClassResModels(@Nullable List<ClassResModel> list) {
        this.classResModels = list;
    }

    public final void setMid(int i) {
        this.mid = i;
    }

    public final void setMyTeacher(boolean z) {
        this.myTeacher = z;
    }

    public final void setTeacherName(@Nullable String str) {
        this.teacherName = str;
    }

    @NotNull
    public String toString() {
        return "TeacherResModel(mid=" + this.mid + ", teacherName=" + this.teacherName + ", campusId=" + this.campusId + ", myTeacher=" + this.myTeacher + ", classResModels=" + this.classResModels + ")";
    }

    public /* synthetic */ TeacherResModel(int i, String str, String str2, boolean z, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str, str2, (i2 & 8) != 0 ? false : z, list);
    }
}
