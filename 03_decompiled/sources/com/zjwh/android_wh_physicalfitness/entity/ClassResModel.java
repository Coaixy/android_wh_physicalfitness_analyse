package com.zjwh.android_wh_physicalfitness.entity;

import com.huawei.openalliance.ad.constant.ba;
import com.vivo.push.PushClientConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0006\u0010%\u001a\u00020\u0007J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ClassResModel;", "Ljava/io/Serializable;", ba.D, "", PushClientConstants.TAG_CLASS_NAME, "", "myClass", "", "studentCount", "maxStudent", "(ILjava/lang/String;ZII)V", "getCid", "()I", "setCid", "(I)V", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "getMaxStudent", "setMaxStudent", "getMyClass", "()Z", "setMyClass", "(Z)V", "getStudentCount", "setStudentCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "isMax", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ClassResModel implements Serializable {
    private int cid;

    @NotNull
    private String className;
    private int maxStudent;
    private boolean myClass;
    private int studentCount;

    public ClassResModel(int i, @NotNull String className, boolean z, int i2, int i3) {
        Intrinsics.checkNotNullParameter(className, "className");
        this.cid = i;
        this.className = className;
        this.myClass = z;
        this.studentCount = i2;
        this.maxStudent = i3;
    }

    public static /* synthetic */ ClassResModel copy$default(ClassResModel classResModel, int i, String str, boolean z, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = classResModel.cid;
        }
        if ((i4 & 2) != 0) {
            str = classResModel.className;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            z = classResModel.myClass;
        }
        boolean z2 = z;
        if ((i4 & 8) != 0) {
            i2 = classResModel.studentCount;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            i3 = classResModel.maxStudent;
        }
        return classResModel.copy(i, str2, z2, i5, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCid() {
        return this.cid;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getMyClass() {
        return this.myClass;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStudentCount() {
        return this.studentCount;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMaxStudent() {
        return this.maxStudent;
    }

    @NotNull
    public final ClassResModel copy(int cid, @NotNull String className, boolean myClass, int studentCount, int maxStudent) {
        Intrinsics.checkNotNullParameter(className, "className");
        return new ClassResModel(cid, className, myClass, studentCount, maxStudent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassResModel)) {
            return false;
        }
        ClassResModel classResModel = (ClassResModel) other;
        return this.cid == classResModel.cid && Intrinsics.areEqual(this.className, classResModel.className) && this.myClass == classResModel.myClass && this.studentCount == classResModel.studentCount && this.maxStudent == classResModel.maxStudent;
    }

    public final int getCid() {
        return this.cid;
    }

    @NotNull
    public final String getClassName() {
        return this.className;
    }

    public final int getMaxStudent() {
        return this.maxStudent;
    }

    public final boolean getMyClass() {
        return this.myClass;
    }

    public final int getStudentCount() {
        return this.studentCount;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.cid) * 31) + this.className.hashCode()) * 31) + Boolean.hashCode(this.myClass)) * 31) + Integer.hashCode(this.studentCount)) * 31) + Integer.hashCode(this.maxStudent);
    }

    public final boolean isMax() {
        return this.maxStudent == -1;
    }

    public final void setCid(int i) {
        this.cid = i;
    }

    public final void setClassName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.className = str;
    }

    public final void setMaxStudent(int i) {
        this.maxStudent = i;
    }

    public final void setMyClass(boolean z) {
        this.myClass = z;
    }

    public final void setStudentCount(int i) {
        this.studentCount = i;
    }

    @NotNull
    public String toString() {
        return "ClassResModel(cid=" + this.cid + ", className=" + this.className + ", myClass=" + this.myClass + ", studentCount=" + this.studentCount + ", maxStudent=" + this.maxStudent + ")";
    }

    public /* synthetic */ ClassResModel(int i, String str, boolean z, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, str, (i4 & 4) != 0 ? false : z, i2, i3);
    }
}
