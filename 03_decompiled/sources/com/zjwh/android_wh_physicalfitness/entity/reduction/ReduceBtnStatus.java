package com.zjwh.android_wh_physicalfitness.entity.reduction;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\rJ\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReduceBtnStatus;", "", "status", "", "hasUnRead", "(II)V", "getHasUnRead", "()I", "getStatus", "component1", "component2", "copy", "endOfSemester", "", "equals", "other", "hashCode", "isCommitCan", "isGoReductionListActivity", "toString", "", "unSelectTeacher", "underReview", "wholeReduction", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ReduceBtnStatus {
    private final int hasUnRead;
    private final int status;

    public ReduceBtnStatus(int i, int i2) {
        this.status = i;
        this.hasUnRead = i2;
    }

    public static /* synthetic */ ReduceBtnStatus copy$default(ReduceBtnStatus reduceBtnStatus, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = reduceBtnStatus.status;
        }
        if ((i3 & 2) != 0) {
            i2 = reduceBtnStatus.hasUnRead;
        }
        return reduceBtnStatus.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final int getHasUnRead() {
        return this.hasUnRead;
    }

    @NotNull
    public final ReduceBtnStatus copy(int status, int hasUnRead) {
        return new ReduceBtnStatus(status, hasUnRead);
    }

    public final boolean endOfSemester() {
        return this.status == 2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReduceBtnStatus)) {
            return false;
        }
        ReduceBtnStatus reduceBtnStatus = (ReduceBtnStatus) other;
        return this.status == reduceBtnStatus.status && this.hasUnRead == reduceBtnStatus.hasUnRead;
    }

    public final int getHasUnRead() {
        return this.hasUnRead;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (Integer.hashCode(this.status) * 31) + Integer.hashCode(this.hasUnRead);
    }

    public final boolean isCommitCan() {
        return this.status == 4;
    }

    public final boolean isGoReductionListActivity() {
        int i = this.status;
        return i == 1 || i == 2 || i == 3;
    }

    @NotNull
    public String toString() {
        return "ReduceBtnStatus(status=" + this.status + ", hasUnRead=" + this.hasUnRead + ")";
    }

    public final boolean unSelectTeacher() {
        return this.status == 3;
    }

    public final boolean underReview() {
        return this.status == 1;
    }

    public final boolean wholeReduction() {
        return this.status == 5;
    }
}
