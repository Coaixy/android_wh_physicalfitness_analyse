package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.amap.api.navi.AmapRouteActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ThemeSportPrizeDetailsEntity;", "", AmapRouteActivity.THEME_ID, "", "prizeImg", "", "prizeUrl", "(ILjava/lang/String;Ljava/lang/String;)V", "getPrizeImg", "()Ljava/lang/String;", "getPrizeUrl", "getThemeId", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ThemeSportPrizeDetailsEntity {

    @NotNull
    private final String prizeImg;

    @NotNull
    private final String prizeUrl;
    private final int themeId;

    public ThemeSportPrizeDetailsEntity(int i, @NotNull String prizeImg, @NotNull String prizeUrl) {
        Intrinsics.checkNotNullParameter(prizeImg, "prizeImg");
        Intrinsics.checkNotNullParameter(prizeUrl, "prizeUrl");
        this.themeId = i;
        this.prizeImg = prizeImg;
        this.prizeUrl = prizeUrl;
    }

    public static /* synthetic */ ThemeSportPrizeDetailsEntity copy$default(ThemeSportPrizeDetailsEntity themeSportPrizeDetailsEntity, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = themeSportPrizeDetailsEntity.themeId;
        }
        if ((i2 & 2) != 0) {
            str = themeSportPrizeDetailsEntity.prizeImg;
        }
        if ((i2 & 4) != 0) {
            str2 = themeSportPrizeDetailsEntity.prizeUrl;
        }
        return themeSportPrizeDetailsEntity.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getThemeId() {
        return this.themeId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPrizeImg() {
        return this.prizeImg;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPrizeUrl() {
        return this.prizeUrl;
    }

    @NotNull
    public final ThemeSportPrizeDetailsEntity copy(int themeId, @NotNull String prizeImg, @NotNull String prizeUrl) {
        Intrinsics.checkNotNullParameter(prizeImg, "prizeImg");
        Intrinsics.checkNotNullParameter(prizeUrl, "prizeUrl");
        return new ThemeSportPrizeDetailsEntity(themeId, prizeImg, prizeUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeSportPrizeDetailsEntity)) {
            return false;
        }
        ThemeSportPrizeDetailsEntity themeSportPrizeDetailsEntity = (ThemeSportPrizeDetailsEntity) other;
        return this.themeId == themeSportPrizeDetailsEntity.themeId && Intrinsics.areEqual(this.prizeImg, themeSportPrizeDetailsEntity.prizeImg) && Intrinsics.areEqual(this.prizeUrl, themeSportPrizeDetailsEntity.prizeUrl);
    }

    @NotNull
    public final String getPrizeImg() {
        return this.prizeImg;
    }

    @NotNull
    public final String getPrizeUrl() {
        return this.prizeUrl;
    }

    public final int getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.themeId) * 31) + this.prizeImg.hashCode()) * 31) + this.prizeUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThemeSportPrizeDetailsEntity(themeId=" + this.themeId + ", prizeImg=" + this.prizeImg + ", prizeUrl=" + this.prizeUrl + ")";
    }
}
