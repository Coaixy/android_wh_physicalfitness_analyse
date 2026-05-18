package com.zjwh.android_wh_physicalfitness.entity.exam;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamReadySimulateHistoryBean;", "", "id", "", CrashHianalyticsData.TIME, "", "score", "level", "(IJII)V", "getId", "()I", "getLevel", "getScore", "getTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExamReadySimulateHistoryBean {
    private final int id;
    private final int level;
    private final int score;
    private final long time;

    public ExamReadySimulateHistoryBean(int i, long j, int i2, int i3) {
        this.id = i;
        this.time = j;
        this.score = i2;
        this.level = i3;
    }

    public static /* synthetic */ ExamReadySimulateHistoryBean copy$default(ExamReadySimulateHistoryBean examReadySimulateHistoryBean, int i, long j, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = examReadySimulateHistoryBean.id;
        }
        if ((i4 & 2) != 0) {
            j = examReadySimulateHistoryBean.time;
        }
        long j2 = j;
        if ((i4 & 4) != 0) {
            i2 = examReadySimulateHistoryBean.score;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = examReadySimulateHistoryBean.level;
        }
        return examReadySimulateHistoryBean.copy(i, j2, i5, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* renamed from: component3, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    @NotNull
    public final ExamReadySimulateHistoryBean copy(int id, long time, int score, int level) {
        return new ExamReadySimulateHistoryBean(id, time, score, level);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamReadySimulateHistoryBean)) {
            return false;
        }
        ExamReadySimulateHistoryBean examReadySimulateHistoryBean = (ExamReadySimulateHistoryBean) other;
        return this.id == examReadySimulateHistoryBean.id && this.time == examReadySimulateHistoryBean.time && this.score == examReadySimulateHistoryBean.score && this.level == examReadySimulateHistoryBean.level;
    }

    public final int getId() {
        return this.id;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getScore() {
        return this.score;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + Long.hashCode(this.time)) * 31) + Integer.hashCode(this.score)) * 31) + Integer.hashCode(this.level);
    }

    @NotNull
    public String toString() {
        return "ExamReadySimulateHistoryBean(id=" + this.id + ", time=" + this.time + ", score=" + this.score + ", level=" + this.level + ")";
    }
}
