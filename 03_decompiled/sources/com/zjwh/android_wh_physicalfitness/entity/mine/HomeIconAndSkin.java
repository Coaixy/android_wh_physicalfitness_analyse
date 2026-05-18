package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/HomeIconAndSkin;", "", "homeIconModel", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IndividuationBottomBean;", "userRunSkinDetailModel", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserRunSkinDetailModel;", "(Lcom/zjwh/android_wh_physicalfitness/entity/mine/IndividuationBottomBean;Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserRunSkinDetailModel;)V", "getHomeIconModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/mine/IndividuationBottomBean;", "setHomeIconModel", "(Lcom/zjwh/android_wh_physicalfitness/entity/mine/IndividuationBottomBean;)V", "getUserRunSkinDetailModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserRunSkinDetailModel;", "setUserRunSkinDetailModel", "(Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserRunSkinDetailModel;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeIconAndSkin {

    @Nullable
    private IndividuationBottomBean homeIconModel;

    @Nullable
    private UserRunSkinDetailModel userRunSkinDetailModel;

    public HomeIconAndSkin(@Nullable IndividuationBottomBean individuationBottomBean, @Nullable UserRunSkinDetailModel userRunSkinDetailModel) {
        this.homeIconModel = individuationBottomBean;
        this.userRunSkinDetailModel = userRunSkinDetailModel;
    }

    public static /* synthetic */ HomeIconAndSkin copy$default(HomeIconAndSkin homeIconAndSkin, IndividuationBottomBean individuationBottomBean, UserRunSkinDetailModel userRunSkinDetailModel, int i, Object obj) {
        if ((i & 1) != 0) {
            individuationBottomBean = homeIconAndSkin.homeIconModel;
        }
        if ((i & 2) != 0) {
            userRunSkinDetailModel = homeIconAndSkin.userRunSkinDetailModel;
        }
        return homeIconAndSkin.copy(individuationBottomBean, userRunSkinDetailModel);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final IndividuationBottomBean getHomeIconModel() {
        return this.homeIconModel;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final UserRunSkinDetailModel getUserRunSkinDetailModel() {
        return this.userRunSkinDetailModel;
    }

    @NotNull
    public final HomeIconAndSkin copy(@Nullable IndividuationBottomBean homeIconModel, @Nullable UserRunSkinDetailModel userRunSkinDetailModel) {
        return new HomeIconAndSkin(homeIconModel, userRunSkinDetailModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeIconAndSkin)) {
            return false;
        }
        HomeIconAndSkin homeIconAndSkin = (HomeIconAndSkin) other;
        return Intrinsics.areEqual(this.homeIconModel, homeIconAndSkin.homeIconModel) && Intrinsics.areEqual(this.userRunSkinDetailModel, homeIconAndSkin.userRunSkinDetailModel);
    }

    @Nullable
    public final IndividuationBottomBean getHomeIconModel() {
        return this.homeIconModel;
    }

    @Nullable
    public final UserRunSkinDetailModel getUserRunSkinDetailModel() {
        return this.userRunSkinDetailModel;
    }

    public int hashCode() {
        IndividuationBottomBean individuationBottomBean = this.homeIconModel;
        int hashCode = (individuationBottomBean == null ? 0 : individuationBottomBean.hashCode()) * 31;
        UserRunSkinDetailModel userRunSkinDetailModel = this.userRunSkinDetailModel;
        return hashCode + (userRunSkinDetailModel != null ? userRunSkinDetailModel.hashCode() : 0);
    }

    public final void setHomeIconModel(@Nullable IndividuationBottomBean individuationBottomBean) {
        this.homeIconModel = individuationBottomBean;
    }

    public final void setUserRunSkinDetailModel(@Nullable UserRunSkinDetailModel userRunSkinDetailModel) {
        this.userRunSkinDetailModel = userRunSkinDetailModel;
    }

    @NotNull
    public String toString() {
        return "HomeIconAndSkin(homeIconModel=" + this.homeIconModel + ", userRunSkinDetailModel=" + this.userRunSkinDetailModel + ")";
    }
}
