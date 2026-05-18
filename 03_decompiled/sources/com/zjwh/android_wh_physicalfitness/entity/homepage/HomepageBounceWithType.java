package com.zjwh.android_wh_physicalfitness.entity.homepage;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceWithType;", "", "originalItem", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceBean;", "dialogType", "", "(Ljava/util/List;I)V", "getDialogType", "()I", "getOriginalItem", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomepageBounceWithType {
    private final int dialogType;

    @NotNull
    private final List<HomepageBounceBean> originalItem;

    public HomepageBounceWithType(@NotNull List<HomepageBounceBean> originalItem, int i) {
        Intrinsics.checkNotNullParameter(originalItem, "originalItem");
        this.originalItem = originalItem;
        this.dialogType = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomepageBounceWithType copy$default(HomepageBounceWithType homepageBounceWithType, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = homepageBounceWithType.originalItem;
        }
        if ((i2 & 2) != 0) {
            i = homepageBounceWithType.dialogType;
        }
        return homepageBounceWithType.copy(list, i);
    }

    @NotNull
    public final List<HomepageBounceBean> component1() {
        return this.originalItem;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDialogType() {
        return this.dialogType;
    }

    @NotNull
    public final HomepageBounceWithType copy(@NotNull List<HomepageBounceBean> originalItem, int dialogType) {
        Intrinsics.checkNotNullParameter(originalItem, "originalItem");
        return new HomepageBounceWithType(originalItem, dialogType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomepageBounceWithType)) {
            return false;
        }
        HomepageBounceWithType homepageBounceWithType = (HomepageBounceWithType) other;
        return Intrinsics.areEqual(this.originalItem, homepageBounceWithType.originalItem) && this.dialogType == homepageBounceWithType.dialogType;
    }

    public final int getDialogType() {
        return this.dialogType;
    }

    @NotNull
    public final List<HomepageBounceBean> getOriginalItem() {
        return this.originalItem;
    }

    public int hashCode() {
        return (this.originalItem.hashCode() * 31) + Integer.hashCode(this.dialogType);
    }

    @NotNull
    public String toString() {
        return "HomepageBounceWithType(originalItem=" + this.originalItem + ", dialogType=" + this.dialogType + ")";
    }
}
