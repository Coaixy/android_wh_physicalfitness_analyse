package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\r¨\u0006\""}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/SelectedComponentsBean;", "", "id", "", "content", "", "name", "inUse", "superscript", "privilegeRoleUse", "", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)V", "getContent", "()Ljava/lang/String;", "getId", "()I", "getInUse", "setInUse", "(I)V", "getName", "getPrivilegeRoleUse", "()Z", "getSuperscript", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SelectedComponentsBean {

    @NotNull
    private final String content;
    private final int id;
    private int inUse;

    @NotNull
    private final String name;
    private final boolean privilegeRoleUse;

    @Nullable
    private final String superscript;

    public SelectedComponentsBean(int i, @NotNull String content, @NotNull String name, int i2, @Nullable String str, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.content = content;
        this.name = name;
        this.inUse = i2;
        this.superscript = str;
        this.privilegeRoleUse = z;
    }

    public static /* synthetic */ SelectedComponentsBean copy$default(SelectedComponentsBean selectedComponentsBean, int i, String str, String str2, int i2, String str3, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = selectedComponentsBean.id;
        }
        if ((i3 & 2) != 0) {
            str = selectedComponentsBean.content;
        }
        String str4 = str;
        if ((i3 & 4) != 0) {
            str2 = selectedComponentsBean.name;
        }
        String str5 = str2;
        if ((i3 & 8) != 0) {
            i2 = selectedComponentsBean.inUse;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            str3 = selectedComponentsBean.superscript;
        }
        String str6 = str3;
        if ((i3 & 32) != 0) {
            z = selectedComponentsBean.privilegeRoleUse;
        }
        return selectedComponentsBean.copy(i, str4, str5, i4, str6, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final int getInUse() {
        return this.inUse;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getSuperscript() {
        return this.superscript;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getPrivilegeRoleUse() {
        return this.privilegeRoleUse;
    }

    @NotNull
    public final SelectedComponentsBean copy(int id, @NotNull String content, @NotNull String name, int inUse, @Nullable String superscript, boolean privilegeRoleUse) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(name, "name");
        return new SelectedComponentsBean(id, content, name, inUse, superscript, privilegeRoleUse);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedComponentsBean)) {
            return false;
        }
        SelectedComponentsBean selectedComponentsBean = (SelectedComponentsBean) other;
        return this.id == selectedComponentsBean.id && Intrinsics.areEqual(this.content, selectedComponentsBean.content) && Intrinsics.areEqual(this.name, selectedComponentsBean.name) && this.inUse == selectedComponentsBean.inUse && Intrinsics.areEqual(this.superscript, selectedComponentsBean.superscript) && this.privilegeRoleUse == selectedComponentsBean.privilegeRoleUse;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getId() {
        return this.id;
    }

    public final int getInUse() {
        return this.inUse;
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

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + this.content.hashCode()) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.inUse)) * 31;
        String str = this.superscript;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.privilegeRoleUse);
    }

    public final void setInUse(int i) {
        this.inUse = i;
    }

    @NotNull
    public String toString() {
        return "SelectedComponentsBean(id=" + this.id + ", content=" + this.content + ", name=" + this.name + ", inUse=" + this.inUse + ", superscript=" + this.superscript + ", privilegeRoleUse=" + this.privilegeRoleUse + ")";
    }
}
