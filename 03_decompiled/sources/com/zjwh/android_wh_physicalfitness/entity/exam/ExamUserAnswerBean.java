package com.zjwh.android_wh_physicalfitness.entity.exam;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamUserAnswerBean;", "", "order", "", "questionId", "answers", "", "", "(IILjava/util/Set;)V", "getAnswers", "()Ljava/util/Set;", "getOrder", "()I", "getQuestionId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExamUserAnswerBean {

    @NotNull
    private final Set<String> answers;
    private final int order;
    private final int questionId;

    public ExamUserAnswerBean(int i, int i2, @NotNull Set<String> answers) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.order = i;
        this.questionId = i2;
        this.answers = answers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExamUserAnswerBean copy$default(ExamUserAnswerBean examUserAnswerBean, int i, int i2, Set set, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = examUserAnswerBean.order;
        }
        if ((i3 & 2) != 0) {
            i2 = examUserAnswerBean.questionId;
        }
        if ((i3 & 4) != 0) {
            set = examUserAnswerBean.answers;
        }
        return examUserAnswerBean.copy(i, i2, set);
    }

    /* renamed from: component1, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* renamed from: component2, reason: from getter */
    public final int getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final Set<String> component3() {
        return this.answers;
    }

    @NotNull
    public final ExamUserAnswerBean copy(int order, int questionId, @NotNull Set<String> answers) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        return new ExamUserAnswerBean(order, questionId, answers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamUserAnswerBean)) {
            return false;
        }
        ExamUserAnswerBean examUserAnswerBean = (ExamUserAnswerBean) other;
        return this.order == examUserAnswerBean.order && this.questionId == examUserAnswerBean.questionId && Intrinsics.areEqual(this.answers, examUserAnswerBean.answers);
    }

    @NotNull
    public final Set<String> getAnswers() {
        return this.answers;
    }

    public final int getOrder() {
        return this.order;
    }

    public final int getQuestionId() {
        return this.questionId;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.order) * 31) + Integer.hashCode(this.questionId)) * 31) + this.answers.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExamUserAnswerBean(order=" + this.order + ", questionId=" + this.questionId + ", answers=" + this.answers + ")";
    }
}
