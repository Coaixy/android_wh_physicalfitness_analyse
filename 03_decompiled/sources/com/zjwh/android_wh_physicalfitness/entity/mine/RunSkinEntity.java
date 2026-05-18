package com.zjwh.android_wh_physicalfitness.entity.mine;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/RunSkinEntity;", "", "userRunSkinDetailModel", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserRunSkinDetailModel;", "(Ljava/util/List;)V", "getUserRunSkinDetailModel", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunSkinEntity {

    @Nullable
    private final List<UserRunSkinDetailModel> userRunSkinDetailModel;

    public RunSkinEntity(@Nullable List<UserRunSkinDetailModel> list) {
        this.userRunSkinDetailModel = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunSkinEntity copy$default(RunSkinEntity runSkinEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = runSkinEntity.userRunSkinDetailModel;
        }
        return runSkinEntity.copy(list);
    }

    @Nullable
    public final List<UserRunSkinDetailModel> component1() {
        return this.userRunSkinDetailModel;
    }

    @NotNull
    public final RunSkinEntity copy(@Nullable List<UserRunSkinDetailModel> userRunSkinDetailModel) {
        return new RunSkinEntity(userRunSkinDetailModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RunSkinEntity) && Intrinsics.areEqual(this.userRunSkinDetailModel, ((RunSkinEntity) other).userRunSkinDetailModel);
    }

    @Nullable
    public final List<UserRunSkinDetailModel> getUserRunSkinDetailModel() {
        return this.userRunSkinDetailModel;
    }

    public int hashCode() {
        List<UserRunSkinDetailModel> list = this.userRunSkinDetailModel;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "RunSkinEntity(userRunSkinDetailModel=" + this.userRunSkinDetailModel + ")";
    }
}
