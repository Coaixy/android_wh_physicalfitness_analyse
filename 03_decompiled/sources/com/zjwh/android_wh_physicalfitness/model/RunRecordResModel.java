package com.zjwh.android_wh_physicalfitness.model;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J{\u0010\u0018\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0018\u00010\u00032\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R%\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/RunRecordResModel;", "", "prizeLength", "", "", "", "score", "scoreType", "timeDays", "", "dayLength", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getDayLength", "()Ljava/util/Map;", "getPrizeLength", "getScore", "getScoreType", "()Ljava/lang/String;", "getTimeDays", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class RunRecordResModel {

    @Nullable
    private final Map<Long, String> dayLength;

    @Nullable
    private final Map<Long, String> prizeLength;

    @Nullable
    private final Map<Long, String> score;

    @Nullable
    private final String scoreType;

    @Nullable
    private final Map<Long, List<Long>> timeDays;

    public RunRecordResModel() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ RunRecordResModel copy$default(RunRecordResModel runRecordResModel, Map map, Map map2, String str, Map map3, Map map4, int i, Object obj) {
        if ((i & 1) != 0) {
            map = runRecordResModel.prizeLength;
        }
        if ((i & 2) != 0) {
            map2 = runRecordResModel.score;
        }
        Map map5 = map2;
        if ((i & 4) != 0) {
            str = runRecordResModel.scoreType;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            map3 = runRecordResModel.timeDays;
        }
        Map map6 = map3;
        if ((i & 16) != 0) {
            map4 = runRecordResModel.dayLength;
        }
        return runRecordResModel.copy(map, map5, str2, map6, map4);
    }

    @Nullable
    public final Map<Long, String> component1() {
        return this.prizeLength;
    }

    @Nullable
    public final Map<Long, String> component2() {
        return this.score;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getScoreType() {
        return this.scoreType;
    }

    @Nullable
    public final Map<Long, List<Long>> component4() {
        return this.timeDays;
    }

    @Nullable
    public final Map<Long, String> component5() {
        return this.dayLength;
    }

    @NotNull
    public final RunRecordResModel copy(@Nullable Map<Long, String> prizeLength, @Nullable Map<Long, String> score, @Nullable String scoreType, @Nullable Map<Long, ? extends List<Long>> timeDays, @Nullable Map<Long, String> dayLength) {
        return new RunRecordResModel(prizeLength, score, scoreType, timeDays, dayLength);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunRecordResModel)) {
            return false;
        }
        RunRecordResModel runRecordResModel = (RunRecordResModel) other;
        return Intrinsics.areEqual(this.prizeLength, runRecordResModel.prizeLength) && Intrinsics.areEqual(this.score, runRecordResModel.score) && Intrinsics.areEqual(this.scoreType, runRecordResModel.scoreType) && Intrinsics.areEqual(this.timeDays, runRecordResModel.timeDays) && Intrinsics.areEqual(this.dayLength, runRecordResModel.dayLength);
    }

    @Nullable
    public final Map<Long, String> getDayLength() {
        return this.dayLength;
    }

    @Nullable
    public final Map<Long, String> getPrizeLength() {
        return this.prizeLength;
    }

    @Nullable
    public final Map<Long, String> getScore() {
        return this.score;
    }

    @Nullable
    public final String getScoreType() {
        return this.scoreType;
    }

    @Nullable
    public final Map<Long, List<Long>> getTimeDays() {
        return this.timeDays;
    }

    public int hashCode() {
        Map<Long, String> map = this.prizeLength;
        int hashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<Long, String> map2 = this.score;
        int hashCode2 = (hashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.scoreType;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<Long, List<Long>> map3 = this.timeDays;
        int hashCode4 = (hashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<Long, String> map4 = this.dayLength;
        return hashCode4 + (map4 != null ? map4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RunRecordResModel(prizeLength=" + this.prizeLength + ", score=" + this.score + ", scoreType=" + this.scoreType + ", timeDays=" + this.timeDays + ", dayLength=" + this.dayLength + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunRecordResModel(@Nullable Map<Long, String> map, @Nullable Map<Long, String> map2, @Nullable String str, @Nullable Map<Long, ? extends List<Long>> map3, @Nullable Map<Long, String> map4) {
        this.prizeLength = map;
        this.score = map2;
        this.scoreType = str;
        this.timeDays = map3;
        this.dayLength = map4;
    }

    public /* synthetic */ RunRecordResModel(Map map, Map map2, String str, Map map3, Map map4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2, (i & 4) != 0 ? "METERS" : str, (i & 8) != 0 ? MapsKt.emptyMap() : map3, (i & 16) != 0 ? MapsKt.emptyMap() : map4);
    }
}
