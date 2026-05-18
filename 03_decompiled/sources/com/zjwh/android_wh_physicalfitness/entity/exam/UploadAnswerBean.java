package com.zjwh.android_wh_physicalfitness.entity.exam;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/UploadAnswerBean;", "", "examId", "", "score", "examType", "data", "", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamUserAnswerBean;", "(IIILjava/util/List;)V", "getData", "()Ljava/util/List;", "getExamId", "()I", "getExamType", "getScore", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UploadAnswerBean {

    @NotNull
    private final List<ExamUserAnswerBean> data;
    private final int examId;
    private final int examType;
    private final int score;

    public UploadAnswerBean(int i, int i2, int i3, @NotNull List<ExamUserAnswerBean> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.examId = i;
        this.score = i2;
        this.examType = i3;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadAnswerBean copy$default(UploadAnswerBean uploadAnswerBean, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = uploadAnswerBean.examId;
        }
        if ((i4 & 2) != 0) {
            i2 = uploadAnswerBean.score;
        }
        if ((i4 & 4) != 0) {
            i3 = uploadAnswerBean.examType;
        }
        if ((i4 & 8) != 0) {
            list = uploadAnswerBean.data;
        }
        return uploadAnswerBean.copy(i, i2, i3, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getExamId() {
        return this.examId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    /* renamed from: component3, reason: from getter */
    public final int getExamType() {
        return this.examType;
    }

    @NotNull
    public final List<ExamUserAnswerBean> component4() {
        return this.data;
    }

    @NotNull
    public final UploadAnswerBean copy(int examId, int score, int examType, @NotNull List<ExamUserAnswerBean> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new UploadAnswerBean(examId, score, examType, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadAnswerBean)) {
            return false;
        }
        UploadAnswerBean uploadAnswerBean = (UploadAnswerBean) other;
        return this.examId == uploadAnswerBean.examId && this.score == uploadAnswerBean.score && this.examType == uploadAnswerBean.examType && Intrinsics.areEqual(this.data, uploadAnswerBean.data);
    }

    @NotNull
    public final List<ExamUserAnswerBean> getData() {
        return this.data;
    }

    public final int getExamId() {
        return this.examId;
    }

    public final int getExamType() {
        return this.examType;
    }

    public final int getScore() {
        return this.score;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.examId) * 31) + Integer.hashCode(this.score)) * 31) + Integer.hashCode(this.examType)) * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "UploadAnswerBean(examId=" + this.examId + ", score=" + this.score + ", examType=" + this.examType + ", data=" + this.data + ")";
    }
}
