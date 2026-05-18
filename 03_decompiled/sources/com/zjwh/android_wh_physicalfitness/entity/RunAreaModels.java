package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "", "id", "", "valid", "", "name", "", "fenceIds", "", "select", "(IZLjava/lang/String;Ljava/util/List;Z)V", "getFenceIds", "()Ljava/util/List;", "getId", "()I", "getName", "()Ljava/lang/String;", "getSelect", "()Z", "setSelect", "(Z)V", "getValid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunAreaModels {

    @NotNull
    private final List<Integer> fenceIds;
    private final int id;

    @NotNull
    private final String name;
    private boolean select;
    private final boolean valid;

    public RunAreaModels(int i, boolean z, @NotNull String name, @NotNull List<Integer> fenceIds, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fenceIds, "fenceIds");
        this.id = i;
        this.valid = z;
        this.name = name;
        this.fenceIds = fenceIds;
        this.select = z2;
    }

    public static /* synthetic */ RunAreaModels copy$default(RunAreaModels runAreaModels, int i, boolean z, String str, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = runAreaModels.id;
        }
        if ((i2 & 2) != 0) {
            z = runAreaModels.valid;
        }
        boolean z3 = z;
        if ((i2 & 4) != 0) {
            str = runAreaModels.name;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            list = runAreaModels.fenceIds;
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            z2 = runAreaModels.select;
        }
        return runAreaModels.copy(i, z3, str2, list2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getValid() {
        return this.valid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<Integer> component4() {
        return this.fenceIds;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    public final RunAreaModels copy(int id, boolean valid, @NotNull String name, @NotNull List<Integer> fenceIds, boolean select) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fenceIds, "fenceIds");
        return new RunAreaModels(id, valid, name, fenceIds, select);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunAreaModels)) {
            return false;
        }
        RunAreaModels runAreaModels = (RunAreaModels) other;
        return this.id == runAreaModels.id && this.valid == runAreaModels.valid && Intrinsics.areEqual(this.name, runAreaModels.name) && Intrinsics.areEqual(this.fenceIds, runAreaModels.fenceIds) && this.select == runAreaModels.select;
    }

    @NotNull
    public final List<Integer> getFenceIds() {
        return this.fenceIds;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getSelect() {
        return this.select;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.valid)) * 31) + this.name.hashCode()) * 31) + this.fenceIds.hashCode()) * 31) + Boolean.hashCode(this.select);
    }

    public final void setSelect(boolean z) {
        this.select = z;
    }

    @NotNull
    public String toString() {
        return "RunAreaModels(id=" + this.id + ", valid=" + this.valid + ", name=" + this.name + ", fenceIds=" + this.fenceIds + ", select=" + this.select + ")";
    }

    public /* synthetic */ RunAreaModels(int i, boolean z, String str, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, str, list, (i2 & 16) != 0 ? false : z2);
    }
}
