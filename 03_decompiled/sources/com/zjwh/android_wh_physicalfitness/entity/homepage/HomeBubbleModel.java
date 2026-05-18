package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeBubbleModel;", "", "id", "", "url", "", "picturesUrl", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getPicturesUrl", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeBubbleModel {
    private final int id;

    @Nullable
    private final String picturesUrl;

    @Nullable
    private final String url;

    public HomeBubbleModel(int i, @Nullable String str, @Nullable String str2) {
        this.id = i;
        this.url = str;
        this.picturesUrl = str2;
    }

    public static /* synthetic */ HomeBubbleModel copy$default(HomeBubbleModel homeBubbleModel, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = homeBubbleModel.id;
        }
        if ((i2 & 2) != 0) {
            str = homeBubbleModel.url;
        }
        if ((i2 & 4) != 0) {
            str2 = homeBubbleModel.picturesUrl;
        }
        return homeBubbleModel.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPicturesUrl() {
        return this.picturesUrl;
    }

    @NotNull
    public final HomeBubbleModel copy(int id, @Nullable String url, @Nullable String picturesUrl) {
        return new HomeBubbleModel(id, url, picturesUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeBubbleModel)) {
            return false;
        }
        HomeBubbleModel homeBubbleModel = (HomeBubbleModel) other;
        return this.id == homeBubbleModel.id && Intrinsics.areEqual(this.url, homeBubbleModel.url) && Intrinsics.areEqual(this.picturesUrl, homeBubbleModel.picturesUrl);
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getPicturesUrl() {
        return this.picturesUrl;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.url;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.picturesUrl;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HomeBubbleModel(id=" + this.id + ", url=" + this.url + ", picturesUrl=" + this.picturesUrl + ")";
    }
}
