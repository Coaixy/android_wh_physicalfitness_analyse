package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/PermissionsEntity;", "", "icon", "", "name", "", "tip", "iconTitle", "showIcon", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getIcon", "()I", "getIconTitle", "()Ljava/lang/String;", "getName", "getShowIcon", "()Z", "getTip", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PermissionsEntity {
    private final int icon;

    @Nullable
    private final String iconTitle;

    @NotNull
    private final String name;
    private final boolean showIcon;

    @NotNull
    private final String tip;

    public PermissionsEntity(int i, @NotNull String name, @NotNull String tip, @Nullable String str, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tip, "tip");
        this.icon = i;
        this.name = name;
        this.tip = tip;
        this.iconTitle = str;
        this.showIcon = z;
    }

    public static /* synthetic */ PermissionsEntity copy$default(PermissionsEntity permissionsEntity, int i, String str, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = permissionsEntity.icon;
        }
        if ((i2 & 2) != 0) {
            str = permissionsEntity.name;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = permissionsEntity.tip;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = permissionsEntity.iconTitle;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            z = permissionsEntity.showIcon;
        }
        return permissionsEntity.copy(i, str4, str5, str6, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTip() {
        return this.tip;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getIconTitle() {
        return this.iconTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShowIcon() {
        return this.showIcon;
    }

    @NotNull
    public final PermissionsEntity copy(int icon, @NotNull String name, @NotNull String tip, @Nullable String iconTitle, boolean showIcon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tip, "tip");
        return new PermissionsEntity(icon, name, tip, iconTitle, showIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionsEntity)) {
            return false;
        }
        PermissionsEntity permissionsEntity = (PermissionsEntity) other;
        return this.icon == permissionsEntity.icon && Intrinsics.areEqual(this.name, permissionsEntity.name) && Intrinsics.areEqual(this.tip, permissionsEntity.tip) && Intrinsics.areEqual(this.iconTitle, permissionsEntity.iconTitle) && this.showIcon == permissionsEntity.showIcon;
    }

    public final int getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getIconTitle() {
        return this.iconTitle;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getShowIcon() {
        return this.showIcon;
    }

    @NotNull
    public final String getTip() {
        return this.tip;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.icon) * 31) + this.name.hashCode()) * 31) + this.tip.hashCode()) * 31;
        String str = this.iconTitle;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showIcon);
    }

    @NotNull
    public String toString() {
        return "PermissionsEntity(icon=" + this.icon + ", name=" + this.name + ", tip=" + this.tip + ", iconTitle=" + this.iconTitle + ", showIcon=" + this.showIcon + ")";
    }

    public /* synthetic */ PermissionsEntity(int i, String str, String str2, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str, str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? true : z);
    }
}
