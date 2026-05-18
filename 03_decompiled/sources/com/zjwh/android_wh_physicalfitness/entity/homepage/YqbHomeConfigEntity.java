package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/YqbHomeConfigEntity;", "", "homeTopConfigModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeTopConfigModel;", "homeBubbleModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeBubbleModel;", "homeRemindConfigModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeRemindConfigModel;", "(Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeTopConfigModel;Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeBubbleModel;Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeRemindConfigModel;)V", "getHomeBubbleModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeBubbleModel;", "getHomeRemindConfigModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeRemindConfigModel;", "getHomeTopConfigModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeTopConfigModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class YqbHomeConfigEntity {

    @Nullable
    private final HomeBubbleModel homeBubbleModel;

    @Nullable
    private final HomeRemindConfigModel homeRemindConfigModel;

    @Nullable
    private final HomeTopConfigModel homeTopConfigModel;

    public YqbHomeConfigEntity() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ YqbHomeConfigEntity copy$default(YqbHomeConfigEntity yqbHomeConfigEntity, HomeTopConfigModel homeTopConfigModel, HomeBubbleModel homeBubbleModel, HomeRemindConfigModel homeRemindConfigModel, int i, Object obj) {
        if ((i & 1) != 0) {
            homeTopConfigModel = yqbHomeConfigEntity.homeTopConfigModel;
        }
        if ((i & 2) != 0) {
            homeBubbleModel = yqbHomeConfigEntity.homeBubbleModel;
        }
        if ((i & 4) != 0) {
            homeRemindConfigModel = yqbHomeConfigEntity.homeRemindConfigModel;
        }
        return yqbHomeConfigEntity.copy(homeTopConfigModel, homeBubbleModel, homeRemindConfigModel);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final HomeTopConfigModel getHomeTopConfigModel() {
        return this.homeTopConfigModel;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final HomeBubbleModel getHomeBubbleModel() {
        return this.homeBubbleModel;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final HomeRemindConfigModel getHomeRemindConfigModel() {
        return this.homeRemindConfigModel;
    }

    @NotNull
    public final YqbHomeConfigEntity copy(@Nullable HomeTopConfigModel homeTopConfigModel, @Nullable HomeBubbleModel homeBubbleModel, @Nullable HomeRemindConfigModel homeRemindConfigModel) {
        return new YqbHomeConfigEntity(homeTopConfigModel, homeBubbleModel, homeRemindConfigModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YqbHomeConfigEntity)) {
            return false;
        }
        YqbHomeConfigEntity yqbHomeConfigEntity = (YqbHomeConfigEntity) other;
        return Intrinsics.areEqual(this.homeTopConfigModel, yqbHomeConfigEntity.homeTopConfigModel) && Intrinsics.areEqual(this.homeBubbleModel, yqbHomeConfigEntity.homeBubbleModel) && Intrinsics.areEqual(this.homeRemindConfigModel, yqbHomeConfigEntity.homeRemindConfigModel);
    }

    @Nullable
    public final HomeBubbleModel getHomeBubbleModel() {
        return this.homeBubbleModel;
    }

    @Nullable
    public final HomeRemindConfigModel getHomeRemindConfigModel() {
        return this.homeRemindConfigModel;
    }

    @Nullable
    public final HomeTopConfigModel getHomeTopConfigModel() {
        return this.homeTopConfigModel;
    }

    public int hashCode() {
        HomeTopConfigModel homeTopConfigModel = this.homeTopConfigModel;
        int hashCode = (homeTopConfigModel == null ? 0 : homeTopConfigModel.hashCode()) * 31;
        HomeBubbleModel homeBubbleModel = this.homeBubbleModel;
        int hashCode2 = (hashCode + (homeBubbleModel == null ? 0 : homeBubbleModel.hashCode())) * 31;
        HomeRemindConfigModel homeRemindConfigModel = this.homeRemindConfigModel;
        return hashCode2 + (homeRemindConfigModel != null ? homeRemindConfigModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "YqbHomeConfigEntity(homeTopConfigModel=" + this.homeTopConfigModel + ", homeBubbleModel=" + this.homeBubbleModel + ", homeRemindConfigModel=" + this.homeRemindConfigModel + ")";
    }

    public YqbHomeConfigEntity(@Nullable HomeTopConfigModel homeTopConfigModel, @Nullable HomeBubbleModel homeBubbleModel, @Nullable HomeRemindConfigModel homeRemindConfigModel) {
        this.homeTopConfigModel = homeTopConfigModel;
        this.homeBubbleModel = homeBubbleModel;
        this.homeRemindConfigModel = homeRemindConfigModel;
    }

    public /* synthetic */ YqbHomeConfigEntity(HomeTopConfigModel homeTopConfigModel, HomeBubbleModel homeBubbleModel, HomeRemindConfigModel homeRemindConfigModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : homeTopConfigModel, (i & 2) != 0 ? null : homeBubbleModel, (i & 4) != 0 ? null : homeRemindConfigModel);
    }
}
