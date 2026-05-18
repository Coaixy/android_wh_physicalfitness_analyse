package com.zjwh.android_wh_physicalfitness.entity.pay;

import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceEntity;", "", FileDownloadModel.TOTAL, "", "models", "", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardEntity;", "(ILjava/util/List;)V", "getModels", "()Ljava/util/List;", "getTotal", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UserExperienceEntity {

    @Nullable
    private final List<UserExperienceCardEntity> models;
    private final int total;

    public UserExperienceEntity(int i, @Nullable List<UserExperienceCardEntity> list) {
        this.total = i;
        this.models = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserExperienceEntity copy$default(UserExperienceEntity userExperienceEntity, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = userExperienceEntity.total;
        }
        if ((i2 & 2) != 0) {
            list = userExperienceEntity.models;
        }
        return userExperienceEntity.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @Nullable
    public final List<UserExperienceCardEntity> component2() {
        return this.models;
    }

    @NotNull
    public final UserExperienceEntity copy(int total, @Nullable List<UserExperienceCardEntity> models) {
        return new UserExperienceEntity(total, models);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserExperienceEntity)) {
            return false;
        }
        UserExperienceEntity userExperienceEntity = (UserExperienceEntity) other;
        return this.total == userExperienceEntity.total && Intrinsics.areEqual(this.models, userExperienceEntity.models);
    }

    @Nullable
    public final List<UserExperienceCardEntity> getModels() {
        return this.models;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.total) * 31;
        List<UserExperienceCardEntity> list = this.models;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "UserExperienceEntity(total=" + this.total + ", models=" + this.models + ")";
    }

    public /* synthetic */ UserExperienceEntity(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
