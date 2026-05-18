package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/InterestLabelBean;", "", "id", "", "categoryName", "", "imgUrl", "isSelect", "", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getCategoryName", "()Ljava/lang/String;", "getId", "()I", "getImgUrl", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class InterestLabelBean {

    @Nullable
    private final String categoryName;
    private final int id;

    @Nullable
    private final String imgUrl;
    private final boolean isSelect;

    public InterestLabelBean(int i, @Nullable String str, @Nullable String str2, boolean z) {
        this.id = i;
        this.categoryName = str;
        this.imgUrl = str2;
        this.isSelect = z;
    }

    public static /* synthetic */ InterestLabelBean copy$default(InterestLabelBean interestLabelBean, int i, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = interestLabelBean.id;
        }
        if ((i2 & 2) != 0) {
            str = interestLabelBean.categoryName;
        }
        if ((i2 & 4) != 0) {
            str2 = interestLabelBean.imgUrl;
        }
        if ((i2 & 8) != 0) {
            z = interestLabelBean.isSelect;
        }
        return interestLabelBean.copy(i, str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    @NotNull
    public final InterestLabelBean copy(int id, @Nullable String categoryName, @Nullable String imgUrl, boolean isSelect) {
        return new InterestLabelBean(id, categoryName, imgUrl, isSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterestLabelBean)) {
            return false;
        }
        InterestLabelBean interestLabelBean = (InterestLabelBean) other;
        return this.id == interestLabelBean.id && Intrinsics.areEqual(this.categoryName, interestLabelBean.categoryName) && Intrinsics.areEqual(this.imgUrl, interestLabelBean.imgUrl) && this.isSelect == interestLabelBean.isSelect;
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.categoryName;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imgUrl;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSelect);
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    @NotNull
    public String toString() {
        return "InterestLabelBean(id=" + this.id + ", categoryName=" + this.categoryName + ", imgUrl=" + this.imgUrl + ", isSelect=" + this.isSelect + ")";
    }
}
