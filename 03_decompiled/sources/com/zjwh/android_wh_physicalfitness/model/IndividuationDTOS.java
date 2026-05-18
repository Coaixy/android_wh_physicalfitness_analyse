package com.zjwh.android_wh_physicalfitness.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/IndividuationDTOS;", "", "dayTime", "", "id", "", "status", "uid", "(Ljava/lang/String;III)V", "getDayTime", "()Ljava/lang/String;", "getId", "()I", "getStatus", "getUid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class IndividuationDTOS {

    @NotNull
    private final String dayTime;
    private final int id;
    private final int status;
    private final int uid;

    public IndividuationDTOS(@NotNull String dayTime, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(dayTime, "dayTime");
        this.dayTime = dayTime;
        this.id = i;
        this.status = i2;
        this.uid = i3;
    }

    public static /* synthetic */ IndividuationDTOS copy$default(IndividuationDTOS individuationDTOS, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = individuationDTOS.dayTime;
        }
        if ((i4 & 2) != 0) {
            i = individuationDTOS.id;
        }
        if ((i4 & 4) != 0) {
            i2 = individuationDTOS.status;
        }
        if ((i4 & 8) != 0) {
            i3 = individuationDTOS.uid;
        }
        return individuationDTOS.copy(str, i, i2, i3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDayTime() {
        return this.dayTime;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component4, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    @NotNull
    public final IndividuationDTOS copy(@NotNull String dayTime, int id, int status, int uid) {
        Intrinsics.checkNotNullParameter(dayTime, "dayTime");
        return new IndividuationDTOS(dayTime, id, status, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndividuationDTOS)) {
            return false;
        }
        IndividuationDTOS individuationDTOS = (IndividuationDTOS) other;
        return Intrinsics.areEqual(this.dayTime, individuationDTOS.dayTime) && this.id == individuationDTOS.id && this.status == individuationDTOS.status && this.uid == individuationDTOS.uid;
    }

    @NotNull
    public final String getDayTime() {
        return this.dayTime;
    }

    public final int getId() {
        return this.id;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((this.dayTime.hashCode() * 31) + Integer.hashCode(this.id)) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.uid);
    }

    @NotNull
    public String toString() {
        return "IndividuationDTOS(dayTime=" + this.dayTime + ", id=" + this.id + ", status=" + this.status + ", uid=" + this.uid + ")";
    }
}
