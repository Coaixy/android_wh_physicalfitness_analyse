package com.zjwh.android_wh_physicalfitness.entity.mine;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.opos.acs.st.STManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u007f\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0010J\u0011\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0000H\u0096\u0002J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008d\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u0010$\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\"¨\u00067"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/IconBean;", "", STManager.KEY_MODULE_ID, "", "text", "", "iconNormal", "iconSelected", "colorNormal", "colorSelected", "order", "backToTop", "backgroundImage", "homeBackgroundImage", "myBackgroundImage", "superscript", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackToTop", "()Ljava/lang/String;", "getBackgroundImage", "getColorNormal", "getColorSelected", "getHomeBackgroundImage", "getIconNormal", "getIconSelected", "getModuleId", "()I", "setModuleId", "(I)V", "getMyBackgroundImage", "getOrder", "getSuperscript", "getText", "setText", "(Ljava/lang/String;)V", "compareTo", "other", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class IconBean implements Comparable<IconBean> {

    @Nullable
    private final String backToTop;

    @Nullable
    private final String backgroundImage;

    @NotNull
    private final String colorNormal;

    @NotNull
    private final String colorSelected;

    @Nullable
    private final String homeBackgroundImage;

    @NotNull
    private final String iconNormal;

    @NotNull
    private final String iconSelected;
    private int moduleId;

    @Nullable
    private final String myBackgroundImage;
    private final int order;

    @Nullable
    private final String superscript;

    @Nullable
    private String text;

    @JSONCreator
    public IconBean(int i, @Nullable String str, @NotNull String iconNormal, @NotNull String iconSelected, @NotNull String colorNormal, @NotNull String colorSelected, int i2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(iconNormal, "iconNormal");
        Intrinsics.checkNotNullParameter(iconSelected, "iconSelected");
        Intrinsics.checkNotNullParameter(colorNormal, "colorNormal");
        Intrinsics.checkNotNullParameter(colorSelected, "colorSelected");
        this.moduleId = i;
        this.text = str;
        this.iconNormal = iconNormal;
        this.iconSelected = iconSelected;
        this.colorNormal = colorNormal;
        this.colorSelected = colorSelected;
        this.order = i2;
        this.backToTop = str2;
        this.backgroundImage = str3;
        this.homeBackgroundImage = str4;
        this.myBackgroundImage = str5;
        this.superscript = str6;
    }

    /* renamed from: component1, reason: from getter */
    public final int getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getHomeBackgroundImage() {
        return this.homeBackgroundImage;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getMyBackgroundImage() {
        return this.myBackgroundImage;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getSuperscript() {
        return this.superscript;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getIconNormal() {
        return this.iconNormal;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getIconSelected() {
        return this.iconSelected;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getColorNormal() {
        return this.colorNormal;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getColorSelected() {
        return this.colorSelected;
    }

    /* renamed from: component7, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getBackToTop() {
        return this.backToTop;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final IconBean copy(int moduleId, @Nullable String text, @NotNull String iconNormal, @NotNull String iconSelected, @NotNull String colorNormal, @NotNull String colorSelected, int order, @Nullable String backToTop, @Nullable String backgroundImage, @Nullable String homeBackgroundImage, @Nullable String myBackgroundImage, @Nullable String superscript) {
        Intrinsics.checkNotNullParameter(iconNormal, "iconNormal");
        Intrinsics.checkNotNullParameter(iconSelected, "iconSelected");
        Intrinsics.checkNotNullParameter(colorNormal, "colorNormal");
        Intrinsics.checkNotNullParameter(colorSelected, "colorSelected");
        return new IconBean(moduleId, text, iconNormal, iconSelected, colorNormal, colorSelected, order, backToTop, backgroundImage, homeBackgroundImage, myBackgroundImage, superscript);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconBean)) {
            return false;
        }
        IconBean iconBean = (IconBean) other;
        return this.moduleId == iconBean.moduleId && Intrinsics.areEqual(this.text, iconBean.text) && Intrinsics.areEqual(this.iconNormal, iconBean.iconNormal) && Intrinsics.areEqual(this.iconSelected, iconBean.iconSelected) && Intrinsics.areEqual(this.colorNormal, iconBean.colorNormal) && Intrinsics.areEqual(this.colorSelected, iconBean.colorSelected) && this.order == iconBean.order && Intrinsics.areEqual(this.backToTop, iconBean.backToTop) && Intrinsics.areEqual(this.backgroundImage, iconBean.backgroundImage) && Intrinsics.areEqual(this.homeBackgroundImage, iconBean.homeBackgroundImage) && Intrinsics.areEqual(this.myBackgroundImage, iconBean.myBackgroundImage) && Intrinsics.areEqual(this.superscript, iconBean.superscript);
    }

    @Nullable
    public final String getBackToTop() {
        return this.backToTop;
    }

    @Nullable
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final String getColorNormal() {
        return this.colorNormal;
    }

    @NotNull
    public final String getColorSelected() {
        return this.colorSelected;
    }

    @Nullable
    public final String getHomeBackgroundImage() {
        return this.homeBackgroundImage;
    }

    @NotNull
    public final String getIconNormal() {
        return this.iconNormal;
    }

    @NotNull
    public final String getIconSelected() {
        return this.iconSelected;
    }

    public final int getModuleId() {
        return this.moduleId;
    }

    @Nullable
    public final String getMyBackgroundImage() {
        return this.myBackgroundImage;
    }

    public final int getOrder() {
        return this.order;
    }

    @Nullable
    public final String getSuperscript() {
        return this.superscript;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.moduleId) * 31;
        String str = this.text;
        int hashCode2 = (((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.iconNormal.hashCode()) * 31) + this.iconSelected.hashCode()) * 31) + this.colorNormal.hashCode()) * 31) + this.colorSelected.hashCode()) * 31) + Integer.hashCode(this.order)) * 31;
        String str2 = this.backToTop;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundImage;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.homeBackgroundImage;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.myBackgroundImage;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.superscript;
        return hashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setModuleId(int i) {
        this.moduleId = i;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    @NotNull
    public String toString() {
        return "IconBean(moduleId=" + this.moduleId + ", text=" + this.text + ", iconNormal=" + this.iconNormal + ", iconSelected=" + this.iconSelected + ", colorNormal=" + this.colorNormal + ", colorSelected=" + this.colorSelected + ", order=" + this.order + ", backToTop=" + this.backToTop + ", backgroundImage=" + this.backgroundImage + ", homeBackgroundImage=" + this.homeBackgroundImage + ", myBackgroundImage=" + this.myBackgroundImage + ", superscript=" + this.superscript + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull IconBean other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.order - other.order;
    }

    public /* synthetic */ IconBean(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, String str9, String str10, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, str2, str3, str4, str5, (i3 & 64) != 0 ? 0 : i2, str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? null : str8, (i3 & 1024) != 0 ? null : str9, (i3 & 2048) != 0 ? null : str10);
    }
}
