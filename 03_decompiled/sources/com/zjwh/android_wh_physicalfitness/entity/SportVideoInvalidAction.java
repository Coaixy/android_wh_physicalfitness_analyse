package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/SportVideoInvalidAction;", "", "startPosition", "", "endPosition", "action", "", "(JJLjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getEndPosition", "()J", "getStartPosition", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportVideoInvalidAction {

    @NotNull
    private final String action;
    private final long endPosition;
    private final long startPosition;

    public SportVideoInvalidAction(long j, long j2, @NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.startPosition = j;
        this.endPosition = j2;
        this.action = action;
    }

    public static /* synthetic */ SportVideoInvalidAction copy$default(SportVideoInvalidAction sportVideoInvalidAction, long j, long j2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sportVideoInvalidAction.startPosition;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = sportVideoInvalidAction.endPosition;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = sportVideoInvalidAction.action;
        }
        return sportVideoInvalidAction.copy(j3, j4, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getStartPosition() {
        return this.startPosition;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEndPosition() {
        return this.endPosition;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @NotNull
    public final SportVideoInvalidAction copy(long startPosition, long endPosition, @NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new SportVideoInvalidAction(startPosition, endPosition, action);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportVideoInvalidAction)) {
            return false;
        }
        SportVideoInvalidAction sportVideoInvalidAction = (SportVideoInvalidAction) other;
        return this.startPosition == sportVideoInvalidAction.startPosition && this.endPosition == sportVideoInvalidAction.endPosition && Intrinsics.areEqual(this.action, sportVideoInvalidAction.action);
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    public final long getEndPosition() {
        return this.endPosition;
    }

    public final long getStartPosition() {
        return this.startPosition;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startPosition) * 31) + Long.hashCode(this.endPosition)) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportVideoInvalidAction(startPosition=" + this.startPosition + ", endPosition=" + this.endPosition + ", action=" + this.action + ")";
    }
}
