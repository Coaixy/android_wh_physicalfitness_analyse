package com.zjwh.android_wh_physicalfitness.entity.rank;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankHistoryBean;", "", "date", "", "length", "", "rank", "", "type", "(JDII)V", "getDate", "()J", "setDate", "(J)V", "getLength", "()D", "setLength", "(D)V", "getRank", "()I", "setRank", "(I)V", "getType", "setType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RankHistoryBean {
    private long date;
    private double length;
    private int rank;
    private int type;

    public RankHistoryBean(long j, double d, int i, int i2) {
        this.date = j;
        this.length = d;
        this.rank = i;
        this.type = i2;
    }

    public static /* synthetic */ RankHistoryBean copy$default(RankHistoryBean rankHistoryBean, long j, double d, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = rankHistoryBean.date;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            d = rankHistoryBean.length;
        }
        double d2 = d;
        if ((i3 & 4) != 0) {
            i = rankHistoryBean.rank;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = rankHistoryBean.type;
        }
        return rankHistoryBean.copy(j2, d2, i4, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLength() {
        return this.length;
    }

    /* renamed from: component3, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    /* renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final RankHistoryBean copy(long date, double length, int rank, int type) {
        return new RankHistoryBean(date, length, rank, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankHistoryBean)) {
            return false;
        }
        RankHistoryBean rankHistoryBean = (RankHistoryBean) other;
        return this.date == rankHistoryBean.date && Double.compare(this.length, rankHistoryBean.length) == 0 && this.rank == rankHistoryBean.rank && this.type == rankHistoryBean.type;
    }

    public final long getDate() {
        return this.date;
    }

    public final double getLength() {
        return this.length;
    }

    public final int getRank() {
        return this.rank;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.date) * 31) + Double.hashCode(this.length)) * 31) + Integer.hashCode(this.rank)) * 31) + Integer.hashCode(this.type);
    }

    public final void setDate(long j) {
        this.date = j;
    }

    public final void setLength(double d) {
        this.length = d;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public String toString() {
        return "RankHistoryBean(date=" + this.date + ", length=" + this.length + ", rank=" + this.rank + ", type=" + this.type + ")";
    }

    public /* synthetic */ RankHistoryBean(long j, double d, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, d, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 1 : i2);
    }
}
