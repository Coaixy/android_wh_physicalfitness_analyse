package com.zjwh.android_wh_physicalfitness.entity.config;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0002\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0091\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\tHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"¨\u00068"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/config/CampusConfigModel;", "", "rootUnid", "", "mode", "", "maleDayUpper", "", "maleWeekTimeUpper", "", "femaleDayUpper", "femaleWeekTimeUpper", "maleMinSingleDis", "femaleMinSingleDis", "randomValidTimes", "", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RandomValidTime;", "unid", "runDateWeek", "startTime", "(ILjava/lang/String;FJFJFFLjava/util/List;ILjava/util/List;J)V", "getFemaleDayUpper", "()F", "getFemaleMinSingleDis", "getFemaleWeekTimeUpper", "()J", "getMaleDayUpper", "getMaleMinSingleDis", "getMaleWeekTimeUpper", "getMode", "()Ljava/lang/String;", "getRandomValidTimes", "()Ljava/util/List;", "getRootUnid", "()I", "getRunDateWeek", "getStartTime", "getUnid", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CampusConfigModel {
    private final float femaleDayUpper;
    private final float femaleMinSingleDis;
    private final long femaleWeekTimeUpper;
    private final float maleDayUpper;
    private final float maleMinSingleDis;
    private final long maleWeekTimeUpper;

    @NotNull
    private final String mode;

    @Nullable
    private final List<RandomValidTime> randomValidTimes;
    private final int rootUnid;

    @Nullable
    private final List<Integer> runDateWeek;
    private final long startTime;
    private final int unid;

    public CampusConfigModel(int i, @NotNull String mode, float f, long j, float f2, long j2, float f3, float f4, @Nullable List<RandomValidTime> list, int i2, @Nullable List<Integer> list2, long j3) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.rootUnid = i;
        this.mode = mode;
        this.maleDayUpper = f;
        this.maleWeekTimeUpper = j;
        this.femaleDayUpper = f2;
        this.femaleWeekTimeUpper = j2;
        this.maleMinSingleDis = f3;
        this.femaleMinSingleDis = f4;
        this.randomValidTimes = list;
        this.unid = i2;
        this.runDateWeek = list2;
        this.startTime = j3;
    }

    /* renamed from: component1, reason: from getter */
    public final int getRootUnid() {
        return this.rootUnid;
    }

    /* renamed from: component10, reason: from getter */
    public final int getUnid() {
        return this.unid;
    }

    @Nullable
    public final List<Integer> component11() {
        return this.runDateWeek;
    }

    /* renamed from: component12, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* renamed from: component3, reason: from getter */
    public final float getMaleDayUpper() {
        return this.maleDayUpper;
    }

    /* renamed from: component4, reason: from getter */
    public final long getMaleWeekTimeUpper() {
        return this.maleWeekTimeUpper;
    }

    /* renamed from: component5, reason: from getter */
    public final float getFemaleDayUpper() {
        return this.femaleDayUpper;
    }

    /* renamed from: component6, reason: from getter */
    public final long getFemaleWeekTimeUpper() {
        return this.femaleWeekTimeUpper;
    }

    /* renamed from: component7, reason: from getter */
    public final float getMaleMinSingleDis() {
        return this.maleMinSingleDis;
    }

    /* renamed from: component8, reason: from getter */
    public final float getFemaleMinSingleDis() {
        return this.femaleMinSingleDis;
    }

    @Nullable
    public final List<RandomValidTime> component9() {
        return this.randomValidTimes;
    }

    @NotNull
    public final CampusConfigModel copy(int rootUnid, @NotNull String mode, float maleDayUpper, long maleWeekTimeUpper, float femaleDayUpper, long femaleWeekTimeUpper, float maleMinSingleDis, float femaleMinSingleDis, @Nullable List<RandomValidTime> randomValidTimes, int unid, @Nullable List<Integer> runDateWeek, long startTime) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new CampusConfigModel(rootUnid, mode, maleDayUpper, maleWeekTimeUpper, femaleDayUpper, femaleWeekTimeUpper, maleMinSingleDis, femaleMinSingleDis, randomValidTimes, unid, runDateWeek, startTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampusConfigModel)) {
            return false;
        }
        CampusConfigModel campusConfigModel = (CampusConfigModel) other;
        return this.rootUnid == campusConfigModel.rootUnid && Intrinsics.areEqual(this.mode, campusConfigModel.mode) && Float.compare(this.maleDayUpper, campusConfigModel.maleDayUpper) == 0 && this.maleWeekTimeUpper == campusConfigModel.maleWeekTimeUpper && Float.compare(this.femaleDayUpper, campusConfigModel.femaleDayUpper) == 0 && this.femaleWeekTimeUpper == campusConfigModel.femaleWeekTimeUpper && Float.compare(this.maleMinSingleDis, campusConfigModel.maleMinSingleDis) == 0 && Float.compare(this.femaleMinSingleDis, campusConfigModel.femaleMinSingleDis) == 0 && Intrinsics.areEqual(this.randomValidTimes, campusConfigModel.randomValidTimes) && this.unid == campusConfigModel.unid && Intrinsics.areEqual(this.runDateWeek, campusConfigModel.runDateWeek) && this.startTime == campusConfigModel.startTime;
    }

    public final float getFemaleDayUpper() {
        return this.femaleDayUpper;
    }

    public final float getFemaleMinSingleDis() {
        return this.femaleMinSingleDis;
    }

    public final long getFemaleWeekTimeUpper() {
        return this.femaleWeekTimeUpper;
    }

    public final float getMaleDayUpper() {
        return this.maleDayUpper;
    }

    public final float getMaleMinSingleDis() {
        return this.maleMinSingleDis;
    }

    public final long getMaleWeekTimeUpper() {
        return this.maleWeekTimeUpper;
    }

    @NotNull
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    public final List<RandomValidTime> getRandomValidTimes() {
        return this.randomValidTimes;
    }

    public final int getRootUnid() {
        return this.rootUnid;
    }

    @Nullable
    public final List<Integer> getRunDateWeek() {
        return this.runDateWeek;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getUnid() {
        return this.unid;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((Integer.hashCode(this.rootUnid) * 31) + this.mode.hashCode()) * 31) + Float.hashCode(this.maleDayUpper)) * 31) + Long.hashCode(this.maleWeekTimeUpper)) * 31) + Float.hashCode(this.femaleDayUpper)) * 31) + Long.hashCode(this.femaleWeekTimeUpper)) * 31) + Float.hashCode(this.maleMinSingleDis)) * 31) + Float.hashCode(this.femaleMinSingleDis)) * 31;
        List<RandomValidTime> list = this.randomValidTimes;
        int hashCode2 = (((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.unid)) * 31;
        List<Integer> list2 = this.runDateWeek;
        return ((hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + Long.hashCode(this.startTime);
    }

    @NotNull
    public String toString() {
        return "CampusConfigModel(rootUnid=" + this.rootUnid + ", mode=" + this.mode + ", maleDayUpper=" + this.maleDayUpper + ", maleWeekTimeUpper=" + this.maleWeekTimeUpper + ", femaleDayUpper=" + this.femaleDayUpper + ", femaleWeekTimeUpper=" + this.femaleWeekTimeUpper + ", maleMinSingleDis=" + this.maleMinSingleDis + ", femaleMinSingleDis=" + this.femaleMinSingleDis + ", randomValidTimes=" + this.randomValidTimes + ", unid=" + this.unid + ", runDateWeek=" + this.runDateWeek + ", startTime=" + this.startTime + ")";
    }

    public /* synthetic */ CampusConfigModel(int i, String str, float f, long j, float f2, long j2, float f3, float f4, List list, int i2, List list2, long j3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, f, j, f2, j2, f3, f4, list, i2, (i3 & 1024) != 0 ? null : list2, j3);
    }
}
