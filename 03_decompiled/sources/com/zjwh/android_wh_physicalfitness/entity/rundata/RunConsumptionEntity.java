package com.zjwh.android_wh_physicalfitness.entity.rundata;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity(tableName = "RunConsumption")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunConsumptionEntity;", "", "sessionTimestamp", "", "segmentStartSec", "deltaKcal", "", "totalKcal", "id", "(JJIIJ)V", "getDeltaKcal", "()I", "getId", "()J", "getSegmentStartSec", "getSessionTimestamp", "getTotalKcal", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunConsumptionEntity {

    @ColumnInfo(name = "delta_kcal")
    private final int deltaKcal;

    @PrimaryKey(autoGenerate = true)
    private final long id;

    @ColumnInfo(name = "segment_start_sec")
    private final long segmentStartSec;

    @ColumnInfo(name = "session_timestamp")
    private final long sessionTimestamp;

    @ColumnInfo(name = "total_kcal")
    private final int totalKcal;

    public RunConsumptionEntity(long j, long j2, int i, int i2, long j3) {
        this.sessionTimestamp = j;
        this.segmentStartSec = j2;
        this.deltaKcal = i;
        this.totalKcal = i2;
        this.id = j3;
    }

    /* renamed from: component1, reason: from getter */
    public final long getSessionTimestamp() {
        return this.sessionTimestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final long getSegmentStartSec() {
        return this.segmentStartSec;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDeltaKcal() {
        return this.deltaKcal;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalKcal() {
        return this.totalKcal;
    }

    /* renamed from: component5, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    public final RunConsumptionEntity copy(long sessionTimestamp, long segmentStartSec, int deltaKcal, int totalKcal, long id) {
        return new RunConsumptionEntity(sessionTimestamp, segmentStartSec, deltaKcal, totalKcal, id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunConsumptionEntity)) {
            return false;
        }
        RunConsumptionEntity runConsumptionEntity = (RunConsumptionEntity) other;
        return this.sessionTimestamp == runConsumptionEntity.sessionTimestamp && this.segmentStartSec == runConsumptionEntity.segmentStartSec && this.deltaKcal == runConsumptionEntity.deltaKcal && this.totalKcal == runConsumptionEntity.totalKcal && this.id == runConsumptionEntity.id;
    }

    public final int getDeltaKcal() {
        return this.deltaKcal;
    }

    public final long getId() {
        return this.id;
    }

    public final long getSegmentStartSec() {
        return this.segmentStartSec;
    }

    public final long getSessionTimestamp() {
        return this.sessionTimestamp;
    }

    public final int getTotalKcal() {
        return this.totalKcal;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.sessionTimestamp) * 31) + Long.hashCode(this.segmentStartSec)) * 31) + Integer.hashCode(this.deltaKcal)) * 31) + Integer.hashCode(this.totalKcal)) * 31) + Long.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        return "RunConsumptionEntity(sessionTimestamp=" + this.sessionTimestamp + ", segmentStartSec=" + this.segmentStartSec + ", deltaKcal=" + this.deltaKcal + ", totalKcal=" + this.totalKcal + ", id=" + this.id + ")";
    }

    public /* synthetic */ RunConsumptionEntity(long j, long j2, int i, int i2, long j3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, i, i2, (i3 & 16) != 0 ? 0L : j3);
    }
}
