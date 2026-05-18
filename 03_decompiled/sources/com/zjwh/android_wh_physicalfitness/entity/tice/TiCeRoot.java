package com.zjwh.android_wh_physicalfitness.entity.tice;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot;", "", "name", "", "itemList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeItem;", "(Ljava/lang/String;Ljava/util/List;)V", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TiCeRoot {

    @Nullable
    private List<TiCeItem> itemList;

    @NotNull
    private String name;

    public TiCeRoot(@NotNull String name, @Nullable List<TiCeItem> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.itemList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TiCeRoot copy$default(TiCeRoot tiCeRoot, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tiCeRoot.name;
        }
        if ((i & 2) != 0) {
            list = tiCeRoot.itemList;
        }
        return tiCeRoot.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<TiCeItem> component2() {
        return this.itemList;
    }

    @NotNull
    public final TiCeRoot copy(@NotNull String name, @Nullable List<TiCeItem> itemList) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new TiCeRoot(name, itemList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TiCeRoot)) {
            return false;
        }
        TiCeRoot tiCeRoot = (TiCeRoot) other;
        return Intrinsics.areEqual(this.name, tiCeRoot.name) && Intrinsics.areEqual(this.itemList, tiCeRoot.itemList);
    }

    @Nullable
    public final List<TiCeItem> getItemList() {
        return this.itemList;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        List<TiCeItem> list = this.itemList;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setItemList(@Nullable List<TiCeItem> list) {
        this.itemList = list;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @NotNull
    public String toString() {
        return "TiCeRoot(name=" + this.name + ", itemList=" + this.itemList + ")";
    }
}
