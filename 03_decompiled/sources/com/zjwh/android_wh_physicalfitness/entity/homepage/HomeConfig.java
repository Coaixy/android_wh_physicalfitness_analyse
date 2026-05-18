package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeConfig;", "", "PINAAN_GIFT_LINK", "", "PINAAN_GIFT_IMAGE", "(Ljava/lang/String;Ljava/lang/String;)V", "getPINAAN_GIFT_IMAGE", "()Ljava/lang/String;", "getPINAAN_GIFT_LINK", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeConfig {

    @NotNull
    private final String PINAAN_GIFT_IMAGE;

    @NotNull
    private final String PINAAN_GIFT_LINK;

    public HomeConfig(@NotNull String PINAAN_GIFT_LINK, @NotNull String PINAAN_GIFT_IMAGE) {
        Intrinsics.checkNotNullParameter(PINAAN_GIFT_LINK, "PINAAN_GIFT_LINK");
        Intrinsics.checkNotNullParameter(PINAAN_GIFT_IMAGE, "PINAAN_GIFT_IMAGE");
        this.PINAAN_GIFT_LINK = PINAAN_GIFT_LINK;
        this.PINAAN_GIFT_IMAGE = PINAAN_GIFT_IMAGE;
    }

    public static /* synthetic */ HomeConfig copy$default(HomeConfig homeConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = homeConfig.PINAAN_GIFT_LINK;
        }
        if ((i & 2) != 0) {
            str2 = homeConfig.PINAAN_GIFT_IMAGE;
        }
        return homeConfig.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPINAAN_GIFT_LINK() {
        return this.PINAAN_GIFT_LINK;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPINAAN_GIFT_IMAGE() {
        return this.PINAAN_GIFT_IMAGE;
    }

    @NotNull
    public final HomeConfig copy(@NotNull String PINAAN_GIFT_LINK, @NotNull String PINAAN_GIFT_IMAGE) {
        Intrinsics.checkNotNullParameter(PINAAN_GIFT_LINK, "PINAAN_GIFT_LINK");
        Intrinsics.checkNotNullParameter(PINAAN_GIFT_IMAGE, "PINAAN_GIFT_IMAGE");
        return new HomeConfig(PINAAN_GIFT_LINK, PINAAN_GIFT_IMAGE);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeConfig)) {
            return false;
        }
        HomeConfig homeConfig = (HomeConfig) other;
        return Intrinsics.areEqual(this.PINAAN_GIFT_LINK, homeConfig.PINAAN_GIFT_LINK) && Intrinsics.areEqual(this.PINAAN_GIFT_IMAGE, homeConfig.PINAAN_GIFT_IMAGE);
    }

    @NotNull
    public final String getPINAAN_GIFT_IMAGE() {
        return this.PINAAN_GIFT_IMAGE;
    }

    @NotNull
    public final String getPINAAN_GIFT_LINK() {
        return this.PINAAN_GIFT_LINK;
    }

    public int hashCode() {
        return (this.PINAAN_GIFT_LINK.hashCode() * 31) + this.PINAAN_GIFT_IMAGE.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeConfig(PINAAN_GIFT_LINK=" + this.PINAAN_GIFT_LINK + ", PINAAN_GIFT_IMAGE=" + this.PINAAN_GIFT_IMAGE + ")";
    }
}
