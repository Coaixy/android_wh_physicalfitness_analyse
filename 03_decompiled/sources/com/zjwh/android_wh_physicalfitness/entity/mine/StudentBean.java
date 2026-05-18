package com.zjwh.android_wh_physicalfitness.entity.mine;

import com.zjwh.android_wh_physicalfitness.entity.StudentResModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/StudentBean;", "", "goalMethod", "", "studentInfo", "", "Lcom/zjwh/android_wh_physicalfitness/entity/StudentResModel;", "(ILjava/util/List;)V", "getGoalMethod", "()I", "setGoalMethod", "(I)V", "getStudentInfo", "()Ljava/util/List;", "setStudentInfo", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class StudentBean {
    private int goalMethod;

    @NotNull
    private List<StudentResModel> studentInfo;

    public StudentBean(int i, @NotNull List<StudentResModel> studentInfo) {
        Intrinsics.checkNotNullParameter(studentInfo, "studentInfo");
        this.goalMethod = i;
        this.studentInfo = studentInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudentBean copy$default(StudentBean studentBean, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = studentBean.goalMethod;
        }
        if ((i2 & 2) != 0) {
            list = studentBean.studentInfo;
        }
        return studentBean.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getGoalMethod() {
        return this.goalMethod;
    }

    @NotNull
    public final List<StudentResModel> component2() {
        return this.studentInfo;
    }

    @NotNull
    public final StudentBean copy(int goalMethod, @NotNull List<StudentResModel> studentInfo) {
        Intrinsics.checkNotNullParameter(studentInfo, "studentInfo");
        return new StudentBean(goalMethod, studentInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudentBean)) {
            return false;
        }
        StudentBean studentBean = (StudentBean) other;
        return this.goalMethod == studentBean.goalMethod && Intrinsics.areEqual(this.studentInfo, studentBean.studentInfo);
    }

    public final int getGoalMethod() {
        return this.goalMethod;
    }

    @NotNull
    public final List<StudentResModel> getStudentInfo() {
        return this.studentInfo;
    }

    public int hashCode() {
        return (Integer.hashCode(this.goalMethod) * 31) + this.studentInfo.hashCode();
    }

    public final void setGoalMethod(int i) {
        this.goalMethod = i;
    }

    public final void setStudentInfo(@NotNull List<StudentResModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.studentInfo = list;
    }

    @NotNull
    public String toString() {
        return "StudentBean(goalMethod=" + this.goalMethod + ", studentInfo=" + this.studentInfo + ")";
    }
}
