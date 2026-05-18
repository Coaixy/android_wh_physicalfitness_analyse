package com.life.humanaction.staisport.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/life/humanaction/staisport/entity/LegState;", "", "splayed", "", "closed", "cycle", "(III)V", "getClosed", "()I", "setClosed", "(I)V", "getCycle", "setCycle", "getSplayed", "setSplayed", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final /* data */ class LegState {
    private int closed;
    private int cycle;
    private int splayed;

    public LegState(int i, int i2, int i3) {
        this.splayed = i;
        this.closed = i2;
        this.cycle = i3;
    }

    public static /* synthetic */ LegState copy$default(LegState legState, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = legState.splayed;
        }
        if ((i4 & 2) != 0) {
            i2 = legState.closed;
        }
        if ((i4 & 4) != 0) {
            i3 = legState.cycle;
        }
        return legState.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSplayed() {
        return this.splayed;
    }

    /* renamed from: component2, reason: from getter */
    public final int getClosed() {
        return this.closed;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCycle() {
        return this.cycle;
    }

    @NotNull
    public final LegState copy(int splayed, int closed, int cycle) {
        return new LegState(splayed, closed, cycle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegState)) {
            return false;
        }
        LegState legState = (LegState) other;
        return this.splayed == legState.splayed && this.closed == legState.closed && this.cycle == legState.cycle;
    }

    public final int getClosed() {
        return this.closed;
    }

    public final int getCycle() {
        return this.cycle;
    }

    public final int getSplayed() {
        return this.splayed;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.splayed) * 31) + Integer.hashCode(this.closed)) * 31) + Integer.hashCode(this.cycle);
    }

    public final void setClosed(int i) {
        this.closed = i;
    }

    public final void setCycle(int i) {
        this.cycle = i;
    }

    public final void setSplayed(int i) {
        this.splayed = i;
    }

    @NotNull
    public String toString() {
        return "LegState(splayed=" + this.splayed + ", closed=" + this.closed + ", cycle=" + this.cycle + ')';
    }
}
