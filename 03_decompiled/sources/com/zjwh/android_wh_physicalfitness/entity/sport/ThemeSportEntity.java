package com.zjwh.android_wh_physicalfitness.entity.sport;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ThemeSportEntity;", "", "hasOngoingActivity", "", "activityRunThemeList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ActivityRunThemeEntity;", "(Ljava/lang/Integer;Ljava/util/List;)V", "getActivityRunThemeList", "()Ljava/util/List;", "getHasOngoingActivity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/zjwh/android_wh_physicalfitness/entity/sport/ThemeSportEntity;", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ThemeSportEntity {

    @Nullable
    private final List<ActivityRunThemeEntity> activityRunThemeList;

    @Nullable
    private final Integer hasOngoingActivity;

    /* JADX WARN: Multi-variable type inference failed */
    public ThemeSportEntity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ThemeSportEntity copy$default(ThemeSportEntity themeSportEntity, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = themeSportEntity.hasOngoingActivity;
        }
        if ((i & 2) != 0) {
            list = themeSportEntity.activityRunThemeList;
        }
        return themeSportEntity.copy(num, list);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getHasOngoingActivity() {
        return this.hasOngoingActivity;
    }

    @Nullable
    public final List<ActivityRunThemeEntity> component2() {
        return this.activityRunThemeList;
    }

    @NotNull
    public final ThemeSportEntity copy(@Nullable Integer hasOngoingActivity, @Nullable List<ActivityRunThemeEntity> activityRunThemeList) {
        return new ThemeSportEntity(hasOngoingActivity, activityRunThemeList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeSportEntity)) {
            return false;
        }
        ThemeSportEntity themeSportEntity = (ThemeSportEntity) other;
        return Intrinsics.areEqual(this.hasOngoingActivity, themeSportEntity.hasOngoingActivity) && Intrinsics.areEqual(this.activityRunThemeList, themeSportEntity.activityRunThemeList);
    }

    @Nullable
    public final List<ActivityRunThemeEntity> getActivityRunThemeList() {
        return this.activityRunThemeList;
    }

    @Nullable
    public final Integer getHasOngoingActivity() {
        return this.hasOngoingActivity;
    }

    public int hashCode() {
        Integer num = this.hasOngoingActivity;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<ActivityRunThemeEntity> list = this.activityRunThemeList;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ThemeSportEntity(hasOngoingActivity=" + this.hasOngoingActivity + ", activityRunThemeList=" + this.activityRunThemeList + ")";
    }

    public ThemeSportEntity(@Nullable Integer num, @Nullable List<ActivityRunThemeEntity> list) {
        this.hasOngoingActivity = num;
        this.activityRunThemeList = list;
    }

    public /* synthetic */ ThemeSportEntity(Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : list);
    }
}
