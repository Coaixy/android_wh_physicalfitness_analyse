package com.zjwh.android_wh_physicalfitness.adapter;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/PhysicalTestProjectItem;", "", "name", "", "value", "", "level", "(Ljava/lang/String;II)V", "getLevel", "()I", "getName", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PhysicalTestProjectItem {
    private final int level;

    @NotNull
    private final String name;
    private final int value;

    public PhysicalTestProjectItem(@NotNull String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = i;
        this.level = i2;
    }

    public static /* synthetic */ PhysicalTestProjectItem copy$default(PhysicalTestProjectItem physicalTestProjectItem, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = physicalTestProjectItem.name;
        }
        if ((i3 & 2) != 0) {
            i = physicalTestProjectItem.value;
        }
        if ((i3 & 4) != 0) {
            i2 = physicalTestProjectItem.level;
        }
        return physicalTestProjectItem.copy(str, i, i2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    @NotNull
    public final PhysicalTestProjectItem copy(@NotNull String name, int value, int level) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PhysicalTestProjectItem(name, value, level);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhysicalTestProjectItem)) {
            return false;
        }
        PhysicalTestProjectItem physicalTestProjectItem = (PhysicalTestProjectItem) other;
        return Intrinsics.areEqual(this.name, physicalTestProjectItem.name) && this.value == physicalTestProjectItem.value && this.level == physicalTestProjectItem.level;
    }

    public final int getLevel() {
        return this.level;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Integer.hashCode(this.value)) * 31) + Integer.hashCode(this.level);
    }

    @NotNull
    public String toString() {
        return "PhysicalTestProjectItem(name=" + this.name + ", value=" + this.value + ", level=" + this.level + ")";
    }
}
