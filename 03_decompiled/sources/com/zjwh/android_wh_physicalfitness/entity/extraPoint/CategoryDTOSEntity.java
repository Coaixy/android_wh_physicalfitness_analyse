package com.zjwh.android_wh_physicalfitness.entity.extraPoint;

import com.cdo.oaps.ad.OapsKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/CategoryDTOSEntity;", "", "id", "", "name", "", OapsKey.KEY_POINT, "rootUnid", "", "(ILjava/lang/String;Ljava/lang/String;J)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPoint", "getRootUnid", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CategoryDTOSEntity {
    private final int id;

    @NotNull
    private final String name;

    @NotNull
    private final String point;
    private final long rootUnid;

    public CategoryDTOSEntity(int i, @NotNull String name, @NotNull String point, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(point, "point");
        this.id = i;
        this.name = name;
        this.point = point;
        this.rootUnid = j;
    }

    public static /* synthetic */ CategoryDTOSEntity copy$default(CategoryDTOSEntity categoryDTOSEntity, int i, String str, String str2, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = categoryDTOSEntity.id;
        }
        if ((i2 & 2) != 0) {
            str = categoryDTOSEntity.name;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = categoryDTOSEntity.point;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            j = categoryDTOSEntity.rootUnid;
        }
        return categoryDTOSEntity.copy(i, str3, str4, j);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPoint() {
        return this.point;
    }

    /* renamed from: component4, reason: from getter */
    public final long getRootUnid() {
        return this.rootUnid;
    }

    @NotNull
    public final CategoryDTOSEntity copy(int id, @NotNull String name, @NotNull String point, long rootUnid) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(point, "point");
        return new CategoryDTOSEntity(id, name, point, rootUnid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryDTOSEntity)) {
            return false;
        }
        CategoryDTOSEntity categoryDTOSEntity = (CategoryDTOSEntity) other;
        return this.id == categoryDTOSEntity.id && Intrinsics.areEqual(this.name, categoryDTOSEntity.name) && Intrinsics.areEqual(this.point, categoryDTOSEntity.point) && this.rootUnid == categoryDTOSEntity.rootUnid;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPoint() {
        return this.point;
    }

    public final long getRootUnid() {
        return this.rootUnid;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.point.hashCode()) * 31) + Long.hashCode(this.rootUnid);
    }

    @NotNull
    public String toString() {
        return "CategoryDTOSEntity(id=" + this.id + ", name=" + this.name + ", point=" + this.point + ", rootUnid=" + this.rootUnid + ")";
    }
}
