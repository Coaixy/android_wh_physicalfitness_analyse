package com.zjwh.android_wh_physicalfitness.entity.mine;

import com.zjwh.android_wh_physicalfitness.entity.MineFragmentListBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserModuleTypeEntity;", "", "sportList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/MineFragmentListBean;", "normalList", "(Ljava/util/List;Ljava/util/List;)V", "getNormalList", "()Ljava/util/List;", "getSportList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UserModuleTypeEntity {

    @Nullable
    private final List<MineFragmentListBean> normalList;

    @Nullable
    private final List<MineFragmentListBean> sportList;

    /* JADX WARN: Multi-variable type inference failed */
    public UserModuleTypeEntity(@Nullable List<? extends MineFragmentListBean> list, @Nullable List<? extends MineFragmentListBean> list2) {
        this.sportList = list;
        this.normalList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserModuleTypeEntity copy$default(UserModuleTypeEntity userModuleTypeEntity, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = userModuleTypeEntity.sportList;
        }
        if ((i & 2) != 0) {
            list2 = userModuleTypeEntity.normalList;
        }
        return userModuleTypeEntity.copy(list, list2);
    }

    @Nullable
    public final List<MineFragmentListBean> component1() {
        return this.sportList;
    }

    @Nullable
    public final List<MineFragmentListBean> component2() {
        return this.normalList;
    }

    @NotNull
    public final UserModuleTypeEntity copy(@Nullable List<? extends MineFragmentListBean> sportList, @Nullable List<? extends MineFragmentListBean> normalList) {
        return new UserModuleTypeEntity(sportList, normalList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserModuleTypeEntity)) {
            return false;
        }
        UserModuleTypeEntity userModuleTypeEntity = (UserModuleTypeEntity) other;
        return Intrinsics.areEqual(this.sportList, userModuleTypeEntity.sportList) && Intrinsics.areEqual(this.normalList, userModuleTypeEntity.normalList);
    }

    @Nullable
    public final List<MineFragmentListBean> getNormalList() {
        return this.normalList;
    }

    @Nullable
    public final List<MineFragmentListBean> getSportList() {
        return this.sportList;
    }

    public int hashCode() {
        List<MineFragmentListBean> list = this.sportList;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<MineFragmentListBean> list2 = this.normalList;
        return hashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserModuleTypeEntity(sportList=" + this.sportList + ", normalList=" + this.normalList + ")";
    }
}
