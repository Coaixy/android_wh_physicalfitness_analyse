package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001dJ\u0006\u0010\u0004\u001a\u00020 J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0006\u0010#\u001a\u00020 J\t\u0010$\u001a\u00020 HÖ\u0001J\f\u0010%\u001a\u00020 *\u00020\u0005H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportDongleMovement;", "", "exerciseCount", "", "exerciseDuration", "", "finishUserCount", "finishUserList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/FinishUser;", "sportCount", "(IJJLjava/util/List;I)V", "getExerciseCount", "()I", "getExerciseDuration", "()J", "getFinishUserCount", "getFinishUserList", "()Ljava/util/List;", "getSportCount", "completePeople", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "exerciseCountDuration", "", "isTimeModel", "hashCode", "sportNumString", "toString", "ss2Hour", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpResponse.kt\ncom/zjwh/android_wh_physicalfitness/entity/ai/SportDongleMovement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1855#2,2:140\n*S KotlinDebug\n*F\n+ 1 HttpResponse.kt\ncom/zjwh/android_wh_physicalfitness/entity/ai/SportDongleMovement\n*L\n112#1:140,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportDongleMovement {
    private final int exerciseCount;
    private final long exerciseDuration;
    private final long finishUserCount;

    @Nullable
    private final List<FinishUser> finishUserList;
    private final int sportCount;

    public SportDongleMovement(int i, long j, long j2, @Nullable List<FinishUser> list, int i2) {
        this.exerciseCount = i;
        this.exerciseDuration = j;
        this.finishUserCount = j2;
        this.finishUserList = list;
        this.sportCount = i2;
    }

    public static /* synthetic */ SportDongleMovement copy$default(SportDongleMovement sportDongleMovement, int i, long j, long j2, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sportDongleMovement.exerciseCount;
        }
        if ((i3 & 2) != 0) {
            j = sportDongleMovement.exerciseDuration;
        }
        long j3 = j;
        if ((i3 & 4) != 0) {
            j2 = sportDongleMovement.finishUserCount;
        }
        long j4 = j2;
        if ((i3 & 8) != 0) {
            list = sportDongleMovement.finishUserList;
        }
        List list2 = list;
        if ((i3 & 16) != 0) {
            i2 = sportDongleMovement.sportCount;
        }
        return sportDongleMovement.copy(i, j3, j4, list2, i2);
    }

    private final String ss2Hour(long j) {
        return String.valueOf(new BigDecimal(String.valueOf((this.exerciseDuration / 1000) / 3600.0f)).setScale(1, RoundingMode.DOWN).floatValue());
    }

    @NotNull
    public final List<Object> completePeople() {
        ArrayList arrayList = new ArrayList();
        List<FinishUser> list = this.finishUserList;
        if (list != null) {
            for (FinishUser finishUser : list) {
                String headImgUrl = finishUser.getHeadImgUrl();
                if (headImgUrl != null && headImgUrl.length() > 0) {
                    arrayList.add(finishUser.getHeadImgUrl());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: component1, reason: from getter */
    public final int getExerciseCount() {
        return this.exerciseCount;
    }

    /* renamed from: component2, reason: from getter */
    public final long getExerciseDuration() {
        return this.exerciseDuration;
    }

    /* renamed from: component3, reason: from getter */
    public final long getFinishUserCount() {
        return this.finishUserCount;
    }

    @Nullable
    public final List<FinishUser> component4() {
        return this.finishUserList;
    }

    /* renamed from: component5, reason: from getter */
    public final int getSportCount() {
        return this.sportCount;
    }

    @NotNull
    public final SportDongleMovement copy(int exerciseCount, long exerciseDuration, long finishUserCount, @Nullable List<FinishUser> finishUserList, int sportCount) {
        return new SportDongleMovement(exerciseCount, exerciseDuration, finishUserCount, finishUserList, sportCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportDongleMovement)) {
            return false;
        }
        SportDongleMovement sportDongleMovement = (SportDongleMovement) other;
        return this.exerciseCount == sportDongleMovement.exerciseCount && this.exerciseDuration == sportDongleMovement.exerciseDuration && this.finishUserCount == sportDongleMovement.finishUserCount && Intrinsics.areEqual(this.finishUserList, sportDongleMovement.finishUserList) && this.sportCount == sportDongleMovement.sportCount;
    }

    @NotNull
    public final String exerciseCountDuration(boolean isTimeModel) {
        return (String) AppExtendKt.go(TuplesKt.to(ss2Hour(this.exerciseDuration), String.valueOf(this.exerciseCount)), isTimeModel);
    }

    @NotNull
    public final String exerciseDuration() {
        return ss2Hour(this.exerciseDuration);
    }

    public final int getExerciseCount() {
        return this.exerciseCount;
    }

    public final long getExerciseDuration() {
        return this.exerciseDuration;
    }

    public final long getFinishUserCount() {
        return this.finishUserCount;
    }

    @Nullable
    public final List<FinishUser> getFinishUserList() {
        return this.finishUserList;
    }

    public final int getSportCount() {
        return this.sportCount;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.exerciseCount) * 31) + Long.hashCode(this.exerciseDuration)) * 31) + Long.hashCode(this.finishUserCount)) * 31;
        List<FinishUser> list = this.finishUserList;
        return ((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.sportCount);
    }

    @NotNull
    public final String sportNumString() {
        return this.finishUserCount + "人完成了项目~";
    }

    @NotNull
    public String toString() {
        return "SportDongleMovement(exerciseCount=" + this.exerciseCount + ", exerciseDuration=" + this.exerciseDuration + ", finishUserCount=" + this.finishUserCount + ", finishUserList=" + this.finishUserList + ", sportCount=" + this.sportCount + ")";
    }

    public /* synthetic */ SportDongleMovement(int i, long j, long j2, List list, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, (i3 & 8) != 0 ? null : list, i2);
    }
}
