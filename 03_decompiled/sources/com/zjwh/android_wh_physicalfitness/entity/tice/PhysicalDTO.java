package com.zjwh.android_wh_physicalfitness.entity.tice;

import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/PhysicalDTO;", "", br.f.h, "", "startTime", "finish", "", "name", "", "physicalId", "(JJILjava/lang/String;J)V", "getEndTime", "()J", "getFinish", "()I", "getName", "()Ljava/lang/String;", "getPhysicalId", "getStartTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PhysicalDTO {
    private final long endTime;
    private final int finish;

    @NotNull
    private final String name;
    private final long physicalId;
    private final long startTime;

    public PhysicalDTO(long j, long j2, int i, @NotNull String name, long j3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.endTime = j;
        this.startTime = j2;
        this.finish = i;
        this.name = name;
        this.physicalId = j3;
    }

    /* renamed from: component1, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: component2, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: component3, reason: from getter */
    public final int getFinish() {
        return this.finish;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component5, reason: from getter */
    public final long getPhysicalId() {
        return this.physicalId;
    }

    @NotNull
    public final PhysicalDTO copy(long endTime, long startTime, int finish, @NotNull String name, long physicalId) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PhysicalDTO(endTime, startTime, finish, name, physicalId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhysicalDTO)) {
            return false;
        }
        PhysicalDTO physicalDTO = (PhysicalDTO) other;
        return this.endTime == physicalDTO.endTime && this.startTime == physicalDTO.startTime && this.finish == physicalDTO.finish && Intrinsics.areEqual(this.name, physicalDTO.name) && this.physicalId == physicalDTO.physicalId;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getFinish() {
        return this.finish;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getPhysicalId() {
        return this.physicalId;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.endTime) * 31) + Long.hashCode(this.startTime)) * 31) + Integer.hashCode(this.finish)) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.physicalId);
    }

    @NotNull
    public String toString() {
        return "PhysicalDTO(endTime=" + this.endTime + ", startTime=" + this.startTime + ", finish=" + this.finish + ", name=" + this.name + ", physicalId=" + this.physicalId + ")";
    }
}
