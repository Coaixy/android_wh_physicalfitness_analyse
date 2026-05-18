package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JG\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserRunSkinDetailModel;", "", "homeRunSkinModel", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/HomeRunSkinModel;", "id", "", "name", "", "superscript", "privilegeRoleUse", "", "used", "(Lcom/zjwh/android_wh_physicalfitness/entity/mine/HomeRunSkinModel;ILjava/lang/String;Ljava/lang/String;ZI)V", "getHomeRunSkinModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/mine/HomeRunSkinModel;", "getId", "()I", "getName", "()Ljava/lang/String;", "getPrivilegeRoleUse", "()Z", "getSuperscript", "setSuperscript", "(Ljava/lang/String;)V", "getUsed", "setUsed", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UserRunSkinDetailModel {

    @NotNull
    private final HomeRunSkinModel homeRunSkinModel;
    private final int id;

    @NotNull
    private final String name;
    private final boolean privilegeRoleUse;

    @Nullable
    private String superscript;
    private int used;

    public UserRunSkinDetailModel(@NotNull HomeRunSkinModel homeRunSkinModel, int i, @NotNull String name, @Nullable String str, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(homeRunSkinModel, "homeRunSkinModel");
        Intrinsics.checkNotNullParameter(name, "name");
        this.homeRunSkinModel = homeRunSkinModel;
        this.id = i;
        this.name = name;
        this.superscript = str;
        this.privilegeRoleUse = z;
        this.used = i2;
    }

    public static /* synthetic */ UserRunSkinDetailModel copy$default(UserRunSkinDetailModel userRunSkinDetailModel, HomeRunSkinModel homeRunSkinModel, int i, String str, String str2, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            homeRunSkinModel = userRunSkinDetailModel.homeRunSkinModel;
        }
        if ((i3 & 2) != 0) {
            i = userRunSkinDetailModel.id;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            str = userRunSkinDetailModel.name;
        }
        String str3 = str;
        if ((i3 & 8) != 0) {
            str2 = userRunSkinDetailModel.superscript;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            z = userRunSkinDetailModel.privilegeRoleUse;
        }
        boolean z2 = z;
        if ((i3 & 32) != 0) {
            i2 = userRunSkinDetailModel.used;
        }
        return userRunSkinDetailModel.copy(homeRunSkinModel, i4, str3, str4, z2, i2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HomeRunSkinModel getHomeRunSkinModel() {
        return this.homeRunSkinModel;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getSuperscript() {
        return this.superscript;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getPrivilegeRoleUse() {
        return this.privilegeRoleUse;
    }

    /* renamed from: component6, reason: from getter */
    public final int getUsed() {
        return this.used;
    }

    @NotNull
    public final UserRunSkinDetailModel copy(@NotNull HomeRunSkinModel homeRunSkinModel, int id, @NotNull String name, @Nullable String superscript, boolean privilegeRoleUse, int used) {
        Intrinsics.checkNotNullParameter(homeRunSkinModel, "homeRunSkinModel");
        Intrinsics.checkNotNullParameter(name, "name");
        return new UserRunSkinDetailModel(homeRunSkinModel, id, name, superscript, privilegeRoleUse, used);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserRunSkinDetailModel)) {
            return false;
        }
        UserRunSkinDetailModel userRunSkinDetailModel = (UserRunSkinDetailModel) other;
        return Intrinsics.areEqual(this.homeRunSkinModel, userRunSkinDetailModel.homeRunSkinModel) && this.id == userRunSkinDetailModel.id && Intrinsics.areEqual(this.name, userRunSkinDetailModel.name) && Intrinsics.areEqual(this.superscript, userRunSkinDetailModel.superscript) && this.privilegeRoleUse == userRunSkinDetailModel.privilegeRoleUse && this.used == userRunSkinDetailModel.used;
    }

    @NotNull
    public final HomeRunSkinModel getHomeRunSkinModel() {
        return this.homeRunSkinModel;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getPrivilegeRoleUse() {
        return this.privilegeRoleUse;
    }

    @Nullable
    public final String getSuperscript() {
        return this.superscript;
    }

    public final int getUsed() {
        return this.used;
    }

    public int hashCode() {
        int hashCode = ((((this.homeRunSkinModel.hashCode() * 31) + Integer.hashCode(this.id)) * 31) + this.name.hashCode()) * 31;
        String str = this.superscript;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.privilegeRoleUse)) * 31) + Integer.hashCode(this.used);
    }

    public final void setSuperscript(@Nullable String str) {
        this.superscript = str;
    }

    public final void setUsed(int i) {
        this.used = i;
    }

    @NotNull
    public String toString() {
        return "UserRunSkinDetailModel(homeRunSkinModel=" + this.homeRunSkinModel + ", id=" + this.id + ", name=" + this.name + ", superscript=" + this.superscript + ", privilegeRoleUse=" + this.privilegeRoleUse + ", used=" + this.used + ")";
    }
}
