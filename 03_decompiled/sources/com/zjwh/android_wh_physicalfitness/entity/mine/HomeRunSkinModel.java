package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/HomeRunSkinModel;", "", "endScoreNoReach", "", "endScoreReach", "publicityPicture", "runGo", "slideStart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEndScoreNoReach", "()Ljava/lang/String;", "getEndScoreReach", "getPublicityPicture", "getRunGo", "getSlideStart", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeRunSkinModel {

    @NotNull
    private final String endScoreNoReach;

    @NotNull
    private final String endScoreReach;

    @NotNull
    private final String publicityPicture;

    @NotNull
    private final String runGo;

    @NotNull
    private final String slideStart;

    public HomeRunSkinModel(@NotNull String endScoreNoReach, @NotNull String endScoreReach, @NotNull String publicityPicture, @NotNull String runGo, @NotNull String slideStart) {
        Intrinsics.checkNotNullParameter(endScoreNoReach, "endScoreNoReach");
        Intrinsics.checkNotNullParameter(endScoreReach, "endScoreReach");
        Intrinsics.checkNotNullParameter(publicityPicture, "publicityPicture");
        Intrinsics.checkNotNullParameter(runGo, "runGo");
        Intrinsics.checkNotNullParameter(slideStart, "slideStart");
        this.endScoreNoReach = endScoreNoReach;
        this.endScoreReach = endScoreReach;
        this.publicityPicture = publicityPicture;
        this.runGo = runGo;
        this.slideStart = slideStart;
    }

    public static /* synthetic */ HomeRunSkinModel copy$default(HomeRunSkinModel homeRunSkinModel, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = homeRunSkinModel.endScoreNoReach;
        }
        if ((i & 2) != 0) {
            str2 = homeRunSkinModel.endScoreReach;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = homeRunSkinModel.publicityPicture;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = homeRunSkinModel.runGo;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = homeRunSkinModel.slideStart;
        }
        return homeRunSkinModel.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEndScoreNoReach() {
        return this.endScoreNoReach;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEndScoreReach() {
        return this.endScoreReach;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPublicityPicture() {
        return this.publicityPicture;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getRunGo() {
        return this.runGo;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSlideStart() {
        return this.slideStart;
    }

    @NotNull
    public final HomeRunSkinModel copy(@NotNull String endScoreNoReach, @NotNull String endScoreReach, @NotNull String publicityPicture, @NotNull String runGo, @NotNull String slideStart) {
        Intrinsics.checkNotNullParameter(endScoreNoReach, "endScoreNoReach");
        Intrinsics.checkNotNullParameter(endScoreReach, "endScoreReach");
        Intrinsics.checkNotNullParameter(publicityPicture, "publicityPicture");
        Intrinsics.checkNotNullParameter(runGo, "runGo");
        Intrinsics.checkNotNullParameter(slideStart, "slideStart");
        return new HomeRunSkinModel(endScoreNoReach, endScoreReach, publicityPicture, runGo, slideStart);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeRunSkinModel)) {
            return false;
        }
        HomeRunSkinModel homeRunSkinModel = (HomeRunSkinModel) other;
        return Intrinsics.areEqual(this.endScoreNoReach, homeRunSkinModel.endScoreNoReach) && Intrinsics.areEqual(this.endScoreReach, homeRunSkinModel.endScoreReach) && Intrinsics.areEqual(this.publicityPicture, homeRunSkinModel.publicityPicture) && Intrinsics.areEqual(this.runGo, homeRunSkinModel.runGo) && Intrinsics.areEqual(this.slideStart, homeRunSkinModel.slideStart);
    }

    @NotNull
    public final String getEndScoreNoReach() {
        return this.endScoreNoReach;
    }

    @NotNull
    public final String getEndScoreReach() {
        return this.endScoreReach;
    }

    @NotNull
    public final String getPublicityPicture() {
        return this.publicityPicture;
    }

    @NotNull
    public final String getRunGo() {
        return this.runGo;
    }

    @NotNull
    public final String getSlideStart() {
        return this.slideStart;
    }

    public int hashCode() {
        return (((((((this.endScoreNoReach.hashCode() * 31) + this.endScoreReach.hashCode()) * 31) + this.publicityPicture.hashCode()) * 31) + this.runGo.hashCode()) * 31) + this.slideStart.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeRunSkinModel(endScoreNoReach=" + this.endScoreNoReach + ", endScoreReach=" + this.endScoreReach + ", publicityPicture=" + this.publicityPicture + ", runGo=" + this.runGo + ", slideStart=" + this.slideStart + ")";
    }
}
