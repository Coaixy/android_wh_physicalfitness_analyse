package com.zjwh.android_wh_physicalfitness.entity.ai;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/Calendar;", "", "scoreDate", "", "status", "", "(JI)V", "getScoreDate", "()J", "getStatus", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Calendar {
    private final long scoreDate;
    private final int status;

    public Calendar(long j, int i) {
        this.scoreDate = j;
        this.status = i;
    }

    public static /* synthetic */ Calendar copy$default(Calendar calendar, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = calendar.scoreDate;
        }
        if ((i2 & 2) != 0) {
            i = calendar.status;
        }
        return calendar.copy(j, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getScoreDate() {
        return this.scoreDate;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final Calendar copy(long scoreDate, int status) {
        return new Calendar(scoreDate, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Calendar)) {
            return false;
        }
        Calendar calendar = (Calendar) other;
        return this.scoreDate == calendar.scoreDate && this.status == calendar.status;
    }

    public final long getScoreDate() {
        return this.scoreDate;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (Long.hashCode(this.scoreDate) * 31) + Integer.hashCode(this.status);
    }

    @NotNull
    public String toString() {
        return "Calendar(scoreDate=" + this.scoreDate + ", status=" + this.status + ")";
    }
}
