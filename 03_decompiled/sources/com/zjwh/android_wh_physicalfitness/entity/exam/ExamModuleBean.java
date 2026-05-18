package com.zjwh.android_wh_physicalfitness.entity.exam;

import com.heytap.mcssdk.constant.b;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean;", "Ljava/io/Serializable;", "mockExam", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;", "realExam", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;", "timestamp", "", "(Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;J)V", "getMockExam", "()Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;", "getRealExam", "()Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;", "getTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "MockExam", "RealExam", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExamModuleBean implements Serializable {

    @NotNull
    private final MockExam mockExam;

    @NotNull
    private final RealExam realExam;
    private final long timestamp;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;", "Ljava/io/Serializable;", "examId", "", "name", "", "validDateBegin", "", "validDateEnd", "duration", "totalScore", "components", "(ILjava/lang/String;JJJILjava/lang/String;)V", "getComponents", "()Ljava/lang/String;", "getDuration", "()J", "getExamId", "()I", "getName", "getTotalScore", "getValidDateBegin", "getValidDateEnd", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MockExam implements Serializable {

        @NotNull
        private final String components;
        private final long duration;
        private final int examId;

        @NotNull
        private final String name;
        private final int totalScore;
        private final long validDateBegin;
        private final long validDateEnd;

        public MockExam(int i, @NotNull String name, long j, long j2, long j3, int i2, @NotNull String components) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(components, "components");
            this.examId = i;
            this.name = name;
            this.validDateBegin = j;
            this.validDateEnd = j2;
            this.duration = j3;
            this.totalScore = i2;
            this.components = components;
        }

        /* renamed from: component1, reason: from getter */
        public final int getExamId() {
            return this.examId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final long getValidDateBegin() {
            return this.validDateBegin;
        }

        /* renamed from: component4, reason: from getter */
        public final long getValidDateEnd() {
            return this.validDateEnd;
        }

        /* renamed from: component5, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        /* renamed from: component6, reason: from getter */
        public final int getTotalScore() {
            return this.totalScore;
        }

        @NotNull
        /* renamed from: component7, reason: from getter */
        public final String getComponents() {
            return this.components;
        }

        @NotNull
        public final MockExam copy(int examId, @NotNull String name, long validDateBegin, long validDateEnd, long duration, int totalScore, @NotNull String components) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(components, "components");
            return new MockExam(examId, name, validDateBegin, validDateEnd, duration, totalScore, components);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MockExam)) {
                return false;
            }
            MockExam mockExam = (MockExam) other;
            return this.examId == mockExam.examId && Intrinsics.areEqual(this.name, mockExam.name) && this.validDateBegin == mockExam.validDateBegin && this.validDateEnd == mockExam.validDateEnd && this.duration == mockExam.duration && this.totalScore == mockExam.totalScore && Intrinsics.areEqual(this.components, mockExam.components);
        }

        @NotNull
        public final String getComponents() {
            return this.components;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final int getExamId() {
            return this.examId;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getTotalScore() {
            return this.totalScore;
        }

        public final long getValidDateBegin() {
            return this.validDateBegin;
        }

        public final long getValidDateEnd() {
            return this.validDateEnd;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.examId) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.validDateBegin)) * 31) + Long.hashCode(this.validDateEnd)) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.totalScore)) * 31) + this.components.hashCode();
        }

        @NotNull
        public String toString() {
            return "MockExam(examId=" + this.examId + ", name=" + this.name + ", validDateBegin=" + this.validDateBegin + ", validDateEnd=" + this.validDateEnd + ", duration=" + this.duration + ", totalScore=" + this.totalScore + ", components=" + this.components + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u000fHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003Jm\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\u0006\u0010.\u001a\u00020\u0005J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\f\u00100\u001a\u00020\u0005*\u00020\u0007H\u0002R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;", "Ljava/io/Serializable;", "examId", "", "name", "", b.s, "", b.t, "status", "score", "duration", "totalScore", "components", "haveTakenExam", "", "(ILjava/lang/String;JJIIJILjava/lang/String;Z)V", "getComponents", "()Ljava/lang/String;", "getDuration", "()J", "getEndDate", "getExamId", "()I", "getHaveTakenExam", "()Z", "getName", "getScore", "getStartDate", "getStatus", "getTotalScore", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "timeSection", "toString", CrashHianalyticsData.TIME, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RealExam implements Serializable {

        @NotNull
        private final String components;
        private final long duration;
        private final long endDate;
        private final int examId;
        private final boolean haveTakenExam;

        @NotNull
        private final String name;
        private final int score;
        private final long startDate;
        private final int status;
        private final int totalScore;

        public RealExam(int i, @NotNull String name, long j, long j2, int i2, int i3, long j3, int i4, @NotNull String components, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(components, "components");
            this.examId = i;
            this.name = name;
            this.startDate = j;
            this.endDate = j2;
            this.status = i2;
            this.score = i3;
            this.duration = j3;
            this.totalScore = i4;
            this.components = components;
            this.haveTakenExam = z;
        }

        private final String time(long j) {
            return DateUtil.INSTANCE.dateFormat("yyyy.MM.dd HH.mm.ss", j);
        }

        /* renamed from: component1, reason: from getter */
        public final int getExamId() {
            return this.examId;
        }

        /* renamed from: component10, reason: from getter */
        public final boolean getHaveTakenExam() {
            return this.haveTakenExam;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final long getStartDate() {
            return this.startDate;
        }

        /* renamed from: component4, reason: from getter */
        public final long getEndDate() {
            return this.endDate;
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
        public final long getDuration() {
            return this.duration;
        }

        /* renamed from: component8, reason: from getter */
        public final int getTotalScore() {
            return this.totalScore;
        }

        @NotNull
        /* renamed from: component9, reason: from getter */
        public final String getComponents() {
            return this.components;
        }

        @NotNull
        public final RealExam copy(int examId, @NotNull String name, long startDate, long endDate, int status, int score, long duration, int totalScore, @NotNull String components, boolean haveTakenExam) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(components, "components");
            return new RealExam(examId, name, startDate, endDate, status, score, duration, totalScore, components, haveTakenExam);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RealExam)) {
                return false;
            }
            RealExam realExam = (RealExam) other;
            return this.examId == realExam.examId && Intrinsics.areEqual(this.name, realExam.name) && this.startDate == realExam.startDate && this.endDate == realExam.endDate && this.status == realExam.status && this.score == realExam.score && this.duration == realExam.duration && this.totalScore == realExam.totalScore && Intrinsics.areEqual(this.components, realExam.components) && this.haveTakenExam == realExam.haveTakenExam;
        }

        @NotNull
        public final String getComponents() {
            return this.components;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final long getEndDate() {
            return this.endDate;
        }

        public final int getExamId() {
            return this.examId;
        }

        public final boolean getHaveTakenExam() {
            return this.haveTakenExam;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getScore() {
            return this.score;
        }

        public final long getStartDate() {
            return this.startDate;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getTotalScore() {
            return this.totalScore;
        }

        public int hashCode() {
            return (((((((((((((((((Integer.hashCode(this.examId) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.startDate)) * 31) + Long.hashCode(this.endDate)) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.score)) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.totalScore)) * 31) + this.components.hashCode()) * 31) + Boolean.hashCode(this.haveTakenExam);
        }

        @NotNull
        public final String timeSection() {
            return time(this.startDate) + "至" + time(this.endDate);
        }

        @NotNull
        public String toString() {
            return "RealExam(examId=" + this.examId + ", name=" + this.name + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", status=" + this.status + ", score=" + this.score + ", duration=" + this.duration + ", totalScore=" + this.totalScore + ", components=" + this.components + ", haveTakenExam=" + this.haveTakenExam + ")";
        }
    }

    public ExamModuleBean(@NotNull MockExam mockExam, @NotNull RealExam realExam, long j) {
        Intrinsics.checkNotNullParameter(mockExam, "mockExam");
        Intrinsics.checkNotNullParameter(realExam, "realExam");
        this.mockExam = mockExam;
        this.realExam = realExam;
        this.timestamp = j;
    }

    public static /* synthetic */ ExamModuleBean copy$default(ExamModuleBean examModuleBean, MockExam mockExam, RealExam realExam, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            mockExam = examModuleBean.mockExam;
        }
        if ((i & 2) != 0) {
            realExam = examModuleBean.realExam;
        }
        if ((i & 4) != 0) {
            j = examModuleBean.timestamp;
        }
        return examModuleBean.copy(mockExam, realExam, j);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MockExam getMockExam() {
        return this.mockExam;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final RealExam getRealExam() {
        return this.realExam;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final ExamModuleBean copy(@NotNull MockExam mockExam, @NotNull RealExam realExam, long timestamp) {
        Intrinsics.checkNotNullParameter(mockExam, "mockExam");
        Intrinsics.checkNotNullParameter(realExam, "realExam");
        return new ExamModuleBean(mockExam, realExam, timestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamModuleBean)) {
            return false;
        }
        ExamModuleBean examModuleBean = (ExamModuleBean) other;
        return Intrinsics.areEqual(this.mockExam, examModuleBean.mockExam) && Intrinsics.areEqual(this.realExam, examModuleBean.realExam) && this.timestamp == examModuleBean.timestamp;
    }

    @NotNull
    public final MockExam getMockExam() {
        return this.mockExam;
    }

    @NotNull
    public final RealExam getRealExam() {
        return this.realExam;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((this.mockExam.hashCode() * 31) + this.realExam.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "ExamModuleBean(mockExam=" + this.mockExam + ", realExam=" + this.realExam + ", timestamp=" + this.timestamp + ")";
    }
}
