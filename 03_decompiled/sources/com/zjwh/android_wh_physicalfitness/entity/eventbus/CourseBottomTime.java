package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/CourseBottomTime;", "", "startTime", "", br.f.h, "systemTime", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getEndTime", "()Ljava/lang/Long;", "setEndTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getStartTime", "setStartTime", "getSystemTime", "setSystemTime", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/CourseBottomTime;", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CourseBottomTime {

    @Nullable
    private Long endTime;

    @Nullable
    private Long startTime;

    @Nullable
    private Long systemTime;

    public CourseBottomTime(@Nullable Long l, @Nullable Long l2, @Nullable Long l3) {
        this.startTime = l;
        this.endTime = l2;
        this.systemTime = l3;
    }

    public static /* synthetic */ CourseBottomTime copy$default(CourseBottomTime courseBottomTime, Long l, Long l2, Long l3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = courseBottomTime.startTime;
        }
        if ((i & 2) != 0) {
            l2 = courseBottomTime.endTime;
        }
        if ((i & 4) != 0) {
            l3 = courseBottomTime.systemTime;
        }
        return courseBottomTime.copy(l, l2, l3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Long getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Long getSystemTime() {
        return this.systemTime;
    }

    @NotNull
    public final CourseBottomTime copy(@Nullable Long startTime, @Nullable Long endTime, @Nullable Long systemTime) {
        return new CourseBottomTime(startTime, endTime, systemTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseBottomTime)) {
            return false;
        }
        CourseBottomTime courseBottomTime = (CourseBottomTime) other;
        return Intrinsics.areEqual(this.startTime, courseBottomTime.startTime) && Intrinsics.areEqual(this.endTime, courseBottomTime.endTime) && Intrinsics.areEqual(this.systemTime, courseBottomTime.systemTime);
    }

    @Nullable
    public final Long getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final Long getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final Long getSystemTime() {
        return this.systemTime;
    }

    public int hashCode() {
        Long l = this.startTime;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.endTime;
        int hashCode2 = (hashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.systemTime;
        return hashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    public final void setEndTime(@Nullable Long l) {
        this.endTime = l;
    }

    public final void setStartTime(@Nullable Long l) {
        this.startTime = l;
    }

    public final void setSystemTime(@Nullable Long l) {
        this.systemTime = l;
    }

    @NotNull
    public String toString() {
        return "CourseBottomTime(startTime=" + this.startTime + ", endTime=" + this.endTime + ", systemTime=" + this.systemTime + ")";
    }
}
