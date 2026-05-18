package com.zjwh.android_wh_physicalfitness.entity.exam;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0004\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamRecordBean;", "", "index", "", "isRight", "", "(ILjava/lang/Boolean;)V", "getIndex", "()I", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(ILjava/lang/Boolean;)Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamRecordBean;", "equals", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExamRecordBean {
    private final int index;

    @Nullable
    private final Boolean isRight;

    public ExamRecordBean(int i, @Nullable Boolean bool) {
        this.index = i;
        this.isRight = bool;
    }

    public static /* synthetic */ ExamRecordBean copy$default(ExamRecordBean examRecordBean, int i, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = examRecordBean.index;
        }
        if ((i2 & 2) != 0) {
            bool = examRecordBean.isRight;
        }
        return examRecordBean.copy(i, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Boolean getIsRight() {
        return this.isRight;
    }

    @NotNull
    public final ExamRecordBean copy(int index, @Nullable Boolean isRight) {
        return new ExamRecordBean(index, isRight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamRecordBean)) {
            return false;
        }
        ExamRecordBean examRecordBean = (ExamRecordBean) other;
        return this.index == examRecordBean.index && Intrinsics.areEqual(this.isRight, examRecordBean.isRight);
    }

    public final int getIndex() {
        return this.index;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.index) * 31;
        Boolean bool = this.isRight;
        return hashCode + (bool == null ? 0 : bool.hashCode());
    }

    @Nullable
    public final Boolean isRight() {
        return this.isRight;
    }

    @NotNull
    public String toString() {
        return "ExamRecordBean(index=" + this.index + ", isRight=" + this.isRight + ")";
    }

    public /* synthetic */ ExamRecordBean(int i, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : bool);
    }
}
