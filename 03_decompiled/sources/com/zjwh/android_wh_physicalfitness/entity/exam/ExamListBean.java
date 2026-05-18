package com.zjwh.android_wh_physicalfitness.entity.exam;

import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean;", "", "timestamp", "", "planList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean$PlanBean;", "(JLjava/util/List;)V", "getPlanList", "()Ljava/util/List;", "getTimestamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PlanBean", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExamListBean {

    @NotNull
    private final List<PlanBean> planList;
    private final long timestamp;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003Jc\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0006\u0010+\u001a\u00020\u0005J\u0013\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean$PlanBean;", "", "id", "", "name", "", "date", "", "examEnd", "status", "score", "level", "haveTakenExam", "", "showUpload", "(ILjava/lang/String;JJIIIZZ)V", "getDate", "()J", "getExamEnd", "getHaveTakenExam", "()Z", "getId", "()I", "getLevel", "getName", "()Ljava/lang/String;", "getScore", "getShowUpload", "setShowUpload", "(Z)V", "getStatus", "setStatus", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "dateSection", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlanBean {
        private final long date;
        private final long examEnd;
        private final boolean haveTakenExam;
        private final int id;
        private final int level;

        @NotNull
        private final String name;
        private final int score;
        private boolean showUpload;
        private int status;

        public PlanBean(int i, @NotNull String name, long j, long j2, int i2, int i3, int i4, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = i;
            this.name = name;
            this.date = j;
            this.examEnd = j2;
            this.status = i2;
            this.score = i3;
            this.level = i4;
            this.haveTakenExam = z;
            this.showUpload = z2;
        }

        /* renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final long getDate() {
            return this.date;
        }

        /* renamed from: component4, reason: from getter */
        public final long getExamEnd() {
            return this.examEnd;
        }

        /* renamed from: component5, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* renamed from: component6, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        /* renamed from: component7, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getHaveTakenExam() {
            return this.haveTakenExam;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getShowUpload() {
            return this.showUpload;
        }

        @NotNull
        public final PlanBean copy(int id, @NotNull String name, long date, long examEnd, int status, int score, int level, boolean haveTakenExam, boolean showUpload) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new PlanBean(id, name, date, examEnd, status, score, level, haveTakenExam, showUpload);
        }

        @NotNull
        public final String dateSection() {
            DateUtil dateUtil = DateUtil.INSTANCE;
            return dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, this.date) + "-" + dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, this.examEnd);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlanBean)) {
                return false;
            }
            PlanBean planBean = (PlanBean) other;
            return this.id == planBean.id && Intrinsics.areEqual(this.name, planBean.name) && this.date == planBean.date && this.examEnd == planBean.examEnd && this.status == planBean.status && this.score == planBean.score && this.level == planBean.level && this.haveTakenExam == planBean.haveTakenExam && this.showUpload == planBean.showUpload;
        }

        public final long getDate() {
            return this.date;
        }

        public final long getExamEnd() {
            return this.examEnd;
        }

        public final boolean getHaveTakenExam() {
            return this.haveTakenExam;
        }

        public final int getId() {
            return this.id;
        }

        public final int getLevel() {
            return this.level;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getScore() {
            return this.score;
        }

        public final boolean getShowUpload() {
            return this.showUpload;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            return (((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.date)) * 31) + Long.hashCode(this.examEnd)) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.score)) * 31) + Integer.hashCode(this.level)) * 31) + Boolean.hashCode(this.haveTakenExam)) * 31) + Boolean.hashCode(this.showUpload);
        }

        public final void setShowUpload(boolean z) {
            this.showUpload = z;
        }

        public final void setStatus(int i) {
            this.status = i;
        }

        @NotNull
        public String toString() {
            return "PlanBean(id=" + this.id + ", name=" + this.name + ", date=" + this.date + ", examEnd=" + this.examEnd + ", status=" + this.status + ", score=" + this.score + ", level=" + this.level + ", haveTakenExam=" + this.haveTakenExam + ", showUpload=" + this.showUpload + ")";
        }
    }

    public ExamListBean(long j, @NotNull List<PlanBean> planList) {
        Intrinsics.checkNotNullParameter(planList, "planList");
        this.timestamp = j;
        this.planList = planList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExamListBean copy$default(ExamListBean examListBean, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = examListBean.timestamp;
        }
        if ((i & 2) != 0) {
            list = examListBean.planList;
        }
        return examListBean.copy(j, list);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final List<PlanBean> component2() {
        return this.planList;
    }

    @NotNull
    public final ExamListBean copy(long timestamp, @NotNull List<PlanBean> planList) {
        Intrinsics.checkNotNullParameter(planList, "planList");
        return new ExamListBean(timestamp, planList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamListBean)) {
            return false;
        }
        ExamListBean examListBean = (ExamListBean) other;
        return this.timestamp == examListBean.timestamp && Intrinsics.areEqual(this.planList, examListBean.planList);
    }

    @NotNull
    public final List<PlanBean> getPlanList() {
        return this.planList;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (Long.hashCode(this.timestamp) * 31) + this.planList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExamListBean(timestamp=" + this.timestamp + ", planList=" + this.planList + ")";
    }
}
