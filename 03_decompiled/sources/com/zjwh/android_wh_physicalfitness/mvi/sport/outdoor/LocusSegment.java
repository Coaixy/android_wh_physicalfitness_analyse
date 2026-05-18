package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import com.zjwh.sw.map.entity.LineBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/LocusSegment;", "", "lastLine", "Lcom/zjwh/sw/map/entity/LineBean;", "curLine", "(Lcom/zjwh/sw/map/entity/LineBean;Lcom/zjwh/sw/map/entity/LineBean;)V", "getCurLine", "()Lcom/zjwh/sw/map/entity/LineBean;", "getLastLine", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class LocusSegment {

    @NotNull
    private final LineBean curLine;

    @NotNull
    private final LineBean lastLine;

    public LocusSegment(@NotNull LineBean lastLine, @NotNull LineBean curLine) {
        Intrinsics.checkNotNullParameter(lastLine, "lastLine");
        Intrinsics.checkNotNullParameter(curLine, "curLine");
        this.lastLine = lastLine;
        this.curLine = curLine;
    }

    public static /* synthetic */ LocusSegment copy$default(LocusSegment locusSegment, LineBean lineBean, LineBean lineBean2, int i, Object obj) {
        if ((i & 1) != 0) {
            lineBean = locusSegment.lastLine;
        }
        if ((i & 2) != 0) {
            lineBean2 = locusSegment.curLine;
        }
        return locusSegment.copy(lineBean, lineBean2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LineBean getLastLine() {
        return this.lastLine;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LineBean getCurLine() {
        return this.curLine;
    }

    @NotNull
    public final LocusSegment copy(@NotNull LineBean lastLine, @NotNull LineBean curLine) {
        Intrinsics.checkNotNullParameter(lastLine, "lastLine");
        Intrinsics.checkNotNullParameter(curLine, "curLine");
        return new LocusSegment(lastLine, curLine);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocusSegment)) {
            return false;
        }
        LocusSegment locusSegment = (LocusSegment) other;
        return Intrinsics.areEqual(this.lastLine, locusSegment.lastLine) && Intrinsics.areEqual(this.curLine, locusSegment.curLine);
    }

    @NotNull
    public final LineBean getCurLine() {
        return this.curLine;
    }

    @NotNull
    public final LineBean getLastLine() {
        return this.lastLine;
    }

    public int hashCode() {
        return (this.lastLine.hashCode() * 31) + this.curLine.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocusSegment(lastLine=" + this.lastLine + ", curLine=" + this.curLine + ")";
    }
}
