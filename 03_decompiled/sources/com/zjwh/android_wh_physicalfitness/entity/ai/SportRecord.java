package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0002\u0010\u0012J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003Jo\u0010)\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\u0006\u0010.\u001a\u00020+J\u0006\u0010/\u001a\u00020+J\u0010\u00100\u001a\u0004\u0018\u00010\u00042\u0006\u00101\u001a\u00020\u000fJ\u0006\u00102\u001a\u00020\u0006J\u0006\u00103\u001a\u00020\u000fJ\u0006\u00104\u001a\u00020\u0006J\t\u00105\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001d¨\u00066"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord;", "", "calendarList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/Calendar;", "finishCount", "", "goalCount", "goalSportCount", "scoreDate", "", "scoreList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/Score;", "systemDate", "", "taskEndDate", "taskStartDate", "(Ljava/util/List;IIILjava/lang/String;Ljava/util/List;JJJ)V", "getCalendarList", "()Ljava/util/List;", "getFinishCount", "()I", "getGoalCount", "getGoalSportCount", "getScoreDate", "()Ljava/lang/String;", "getScoreList", "getSystemDate", "()J", "getTaskEndDate", "getTaskStartDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "isEnd", "isNotStandard", "isStandard", "timeStamp", "needCompleteNumber", "surplusDay", "toDayStand", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpResponse.kt\ncom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n766#2:140\n857#2,2:141\n*S KotlinDebug\n*F\n+ 1 HttpResponse.kt\ncom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord\n*L\n62#1:140\n62#1:141,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportRecord {

    @NotNull
    private final List<Calendar> calendarList;
    private final int finishCount;
    private final int goalCount;
    private final int goalSportCount;

    @NotNull
    private final String scoreDate;

    @NotNull
    private final List<Score> scoreList;
    private final long systemDate;
    private final long taskEndDate;
    private final long taskStartDate;

    public SportRecord(@NotNull List<Calendar> calendarList, int i, int i2, int i3, @NotNull String scoreDate, @NotNull List<Score> scoreList, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(calendarList, "calendarList");
        Intrinsics.checkNotNullParameter(scoreDate, "scoreDate");
        Intrinsics.checkNotNullParameter(scoreList, "scoreList");
        this.calendarList = calendarList;
        this.finishCount = i;
        this.goalCount = i2;
        this.goalSportCount = i3;
        this.scoreDate = scoreDate;
        this.scoreList = scoreList;
        this.systemDate = j;
        this.taskEndDate = j2;
        this.taskStartDate = j3;
    }

    @NotNull
    public final List<Calendar> component1() {
        return this.calendarList;
    }

    /* renamed from: component2, reason: from getter */
    public final int getFinishCount() {
        return this.finishCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getGoalCount() {
        return this.goalCount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getGoalSportCount() {
        return this.goalSportCount;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getScoreDate() {
        return this.scoreDate;
    }

    @NotNull
    public final List<Score> component6() {
        return this.scoreList;
    }

    /* renamed from: component7, reason: from getter */
    public final long getSystemDate() {
        return this.systemDate;
    }

    /* renamed from: component8, reason: from getter */
    public final long getTaskEndDate() {
        return this.taskEndDate;
    }

    /* renamed from: component9, reason: from getter */
    public final long getTaskStartDate() {
        return this.taskStartDate;
    }

    @NotNull
    public final SportRecord copy(@NotNull List<Calendar> calendarList, int finishCount, int goalCount, int goalSportCount, @NotNull String scoreDate, @NotNull List<Score> scoreList, long systemDate, long taskEndDate, long taskStartDate) {
        Intrinsics.checkNotNullParameter(calendarList, "calendarList");
        Intrinsics.checkNotNullParameter(scoreDate, "scoreDate");
        Intrinsics.checkNotNullParameter(scoreList, "scoreList");
        return new SportRecord(calendarList, finishCount, goalCount, goalSportCount, scoreDate, scoreList, systemDate, taskEndDate, taskStartDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRecord)) {
            return false;
        }
        SportRecord sportRecord = (SportRecord) other;
        return Intrinsics.areEqual(this.calendarList, sportRecord.calendarList) && this.finishCount == sportRecord.finishCount && this.goalCount == sportRecord.goalCount && this.goalSportCount == sportRecord.goalSportCount && Intrinsics.areEqual(this.scoreDate, sportRecord.scoreDate) && Intrinsics.areEqual(this.scoreList, sportRecord.scoreList) && this.systemDate == sportRecord.systemDate && this.taskEndDate == sportRecord.taskEndDate && this.taskStartDate == sportRecord.taskStartDate;
    }

    @NotNull
    public final List<Calendar> getCalendarList() {
        return this.calendarList;
    }

    public final int getFinishCount() {
        return this.finishCount;
    }

    public final int getGoalCount() {
        return this.goalCount;
    }

    public final int getGoalSportCount() {
        return this.goalSportCount;
    }

    @NotNull
    public final String getScoreDate() {
        return this.scoreDate;
    }

    @NotNull
    public final List<Score> getScoreList() {
        return this.scoreList;
    }

    public final long getSystemDate() {
        return this.systemDate;
    }

    public final long getTaskEndDate() {
        return this.taskEndDate;
    }

    public final long getTaskStartDate() {
        return this.taskStartDate;
    }

    public int hashCode() {
        return (((((((((((((((this.calendarList.hashCode() * 31) + Integer.hashCode(this.finishCount)) * 31) + Integer.hashCode(this.goalCount)) * 31) + Integer.hashCode(this.goalSportCount)) * 31) + this.scoreDate.hashCode()) * 31) + this.scoreList.hashCode()) * 31) + Long.hashCode(this.systemDate)) * 31) + Long.hashCode(this.taskEndDate)) * 31) + Long.hashCode(this.taskStartDate);
    }

    public final boolean isEnd() {
        return this.taskEndDate <= this.systemDate;
    }

    public final boolean isNotStandard() {
        return this.goalSportCount > toDayStand();
    }

    @Nullable
    public final Calendar isStandard(long timeStamp) {
        int size = this.calendarList.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(AppExtendKt.dateFormat(this.calendarList.get(i).getScoreDate()), AppExtendKt.dateFormat(timeStamp))) {
                return this.calendarList.get(i);
            }
        }
        return null;
    }

    public final int needCompleteNumber() {
        return this.goalSportCount - toDayStand();
    }

    public final long surplusDay() {
        return (this.taskEndDate - this.systemDate) / 86400000;
    }

    public final int toDayStand() {
        List<Score> list = this.scoreList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Score) obj).isStandard()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @NotNull
    public String toString() {
        return "SportRecord(calendarList=" + this.calendarList + ", finishCount=" + this.finishCount + ", goalCount=" + this.goalCount + ", goalSportCount=" + this.goalSportCount + ", scoreDate=" + this.scoreDate + ", scoreList=" + this.scoreList + ", systemDate=" + this.systemDate + ", taskEndDate=" + this.taskEndDate + ", taskStartDate=" + this.taskStartDate + ")";
    }
}
