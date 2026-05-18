package com.zjwh.android_wh_physicalfitness.entity.exam;

import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001)BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Ja\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0006\u0010#\u001a\u00020\u0006J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean;", "", "examId", "", "totalScore", b.s, "", "duration", "sysTime", "levelMap", "", "", "questions", "", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean$Questions;", "(IIJJJLjava/util/Map;Ljava/util/List;)V", "getDuration", "()J", "getExamId", "()I", "getLevelMap", "()Ljava/util/Map;", "getQuestions", "()Ljava/util/List;", "getStartDate", "getSysTime", "getTotalScore", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "countDownTime", "equals", "", "other", "hashCode", "toString", "Questions", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExamBean {
    private final long duration;
    private final int examId;

    @NotNull
    private final Map<String, Integer> levelMap;

    @NotNull
    private final List<Questions> questions;
    private final long startDate;
    private final long sysTime;
    private final int totalScore;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\nHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\fHÆ\u0003Jc\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\bHÖ\u0001R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean$Questions;", "", "order", "", "questionId", "kind", "score", UMengHelper.UMengEventId.TOPIC, "", "options", "", "answers", "", "(IIIILjava/lang/String;Ljava/util/Map;Ljava/util/Set;)V", "getAnswers", "()Ljava/util/Set;", "getKind", "()I", "getOptions", "()Ljava/util/Map;", "getOrder", "getQuestionId", "getScore", "getTopic", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Questions {

        @NotNull
        private final Set<String> answers;
        private final int kind;

        @Nullable
        private final Map<String, String> options;
        private final int order;
        private final int questionId;
        private final int score;

        @NotNull
        private final String topic;

        public Questions(int i, int i2, int i3, int i4, @NotNull String topic, @Nullable Map<String, String> map, @NotNull Set<String> answers) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(answers, "answers");
            this.order = i;
            this.questionId = i2;
            this.kind = i3;
            this.score = i4;
            this.topic = topic;
            this.options = map;
            this.answers = answers;
        }

        public static /* synthetic */ Questions copy$default(Questions questions, int i, int i2, int i3, int i4, String str, Map map, Set set, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = questions.order;
            }
            if ((i5 & 2) != 0) {
                i2 = questions.questionId;
            }
            int i6 = i2;
            if ((i5 & 4) != 0) {
                i3 = questions.kind;
            }
            int i7 = i3;
            if ((i5 & 8) != 0) {
                i4 = questions.score;
            }
            int i8 = i4;
            if ((i5 & 16) != 0) {
                str = questions.topic;
            }
            String str2 = str;
            if ((i5 & 32) != 0) {
                map = questions.options;
            }
            Map map2 = map;
            if ((i5 & 64) != 0) {
                set = questions.answers;
            }
            return questions.copy(i, i6, i7, i8, str2, map2, set);
        }

        /* renamed from: component1, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        /* renamed from: component2, reason: from getter */
        public final int getQuestionId() {
            return this.questionId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getKind() {
            return this.kind;
        }

        /* renamed from: component4, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final String getTopic() {
            return this.topic;
        }

        @Nullable
        public final Map<String, String> component6() {
            return this.options;
        }

        @NotNull
        public final Set<String> component7() {
            return this.answers;
        }

        @NotNull
        public final Questions copy(int order, int questionId, int kind, int score, @NotNull String topic, @Nullable Map<String, String> options, @NotNull Set<String> answers) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(answers, "answers");
            return new Questions(order, questionId, kind, score, topic, options, answers);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Questions)) {
                return false;
            }
            Questions questions = (Questions) other;
            return this.order == questions.order && this.questionId == questions.questionId && this.kind == questions.kind && this.score == questions.score && Intrinsics.areEqual(this.topic, questions.topic) && Intrinsics.areEqual(this.options, questions.options) && Intrinsics.areEqual(this.answers, questions.answers);
        }

        @NotNull
        public final Set<String> getAnswers() {
            return this.answers;
        }

        public final int getKind() {
            return this.kind;
        }

        @Nullable
        public final Map<String, String> getOptions() {
            return this.options;
        }

        public final int getOrder() {
            return this.order;
        }

        public final int getQuestionId() {
            return this.questionId;
        }

        public final int getScore() {
            return this.score;
        }

        @NotNull
        public final String getTopic() {
            return this.topic;
        }

        public int hashCode() {
            int hashCode = ((((((((Integer.hashCode(this.order) * 31) + Integer.hashCode(this.questionId)) * 31) + Integer.hashCode(this.kind)) * 31) + Integer.hashCode(this.score)) * 31) + this.topic.hashCode()) * 31;
            Map<String, String> map = this.options;
            return ((hashCode + (map == null ? 0 : map.hashCode())) * 31) + this.answers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Questions(order=" + this.order + ", questionId=" + this.questionId + ", kind=" + this.kind + ", score=" + this.score + ", topic=" + this.topic + ", options=" + this.options + ", answers=" + this.answers + ")";
        }
    }

    public ExamBean(int i, int i2, long j, long j2, long j3, @NotNull Map<String, Integer> levelMap, @NotNull List<Questions> questions) {
        Intrinsics.checkNotNullParameter(levelMap, "levelMap");
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.examId = i;
        this.totalScore = i2;
        this.startDate = j;
        this.duration = j2;
        this.sysTime = j3;
        this.levelMap = levelMap;
        this.questions = questions;
    }

    /* renamed from: component1, reason: from getter */
    public final int getExamId() {
        return this.examId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalScore() {
        return this.totalScore;
    }

    /* renamed from: component3, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component4, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* renamed from: component5, reason: from getter */
    public final long getSysTime() {
        return this.sysTime;
    }

    @NotNull
    public final Map<String, Integer> component6() {
        return this.levelMap;
    }

    @NotNull
    public final List<Questions> component7() {
        return this.questions;
    }

    @NotNull
    public final ExamBean copy(int examId, int totalScore, long startDate, long duration, long sysTime, @NotNull Map<String, Integer> levelMap, @NotNull List<Questions> questions) {
        Intrinsics.checkNotNullParameter(levelMap, "levelMap");
        Intrinsics.checkNotNullParameter(questions, "questions");
        return new ExamBean(examId, totalScore, startDate, duration, sysTime, levelMap, questions);
    }

    public final long countDownTime() {
        return ((this.startDate / 1000) + this.duration) - (this.sysTime / 1000);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamBean)) {
            return false;
        }
        ExamBean examBean = (ExamBean) other;
        return this.examId == examBean.examId && this.totalScore == examBean.totalScore && this.startDate == examBean.startDate && this.duration == examBean.duration && this.sysTime == examBean.sysTime && Intrinsics.areEqual(this.levelMap, examBean.levelMap) && Intrinsics.areEqual(this.questions, examBean.questions);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getExamId() {
        return this.examId;
    }

    @NotNull
    public final Map<String, Integer> getLevelMap() {
        return this.levelMap;
    }

    @NotNull
    public final List<Questions> getQuestions() {
        return this.questions;
    }

    public final long getStartDate() {
        return this.startDate;
    }

    public final long getSysTime() {
        return this.sysTime;
    }

    public final int getTotalScore() {
        return this.totalScore;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.examId) * 31) + Integer.hashCode(this.totalScore)) * 31) + Long.hashCode(this.startDate)) * 31) + Long.hashCode(this.duration)) * 31) + Long.hashCode(this.sysTime)) * 31) + this.levelMap.hashCode()) * 31) + this.questions.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExamBean(examId=" + this.examId + ", totalScore=" + this.totalScore + ", startDate=" + this.startDate + ", duration=" + this.duration + ", sysTime=" + this.sysTime + ", levelMap=" + this.levelMap + ", questions=" + this.questions + ")";
    }
}
