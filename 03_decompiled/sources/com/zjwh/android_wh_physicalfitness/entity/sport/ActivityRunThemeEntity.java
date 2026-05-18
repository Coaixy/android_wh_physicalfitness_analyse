package com.zjwh.android_wh_physicalfitness.entity.sport;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b1\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J§\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\b\u00105\u001a\u00020\u0003H\u0016J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\u0018\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006A"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ActivityRunThemeEntity;", "Landroid/os/Parcelable;", "id", "", "name", "", "url", "jumpUrl", "listImg", "backgroundImg", "prizeImg", "prizeUrl", "slideStartImg", "beginTime", br.f.h, "optionalImg", "optionalVideo", MediationConstant.KEY_REWARD_TYPE, "rewardValue", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundImg", "()Ljava/lang/String;", "getBeginTime", "getEndTime", "getId", "()I", "getJumpUrl", "getListImg", "getName", "getOptionalImg", "getOptionalVideo", "getPrizeImg", "getPrizeUrl", "getRewardType", "getRewardValue", "getSlideStartImg", "getUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", br.f.z, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ActivityRunThemeEntity implements Parcelable {

    @NotNull
    private final String backgroundImg;

    @NotNull
    private final String beginTime;

    @NotNull
    private final String endTime;
    private final int id;

    @NotNull
    private final String jumpUrl;

    @NotNull
    private final String listImg;

    @NotNull
    private final String name;

    @Nullable
    private final String optionalImg;

    @Nullable
    private final String optionalVideo;

    @NotNull
    private final String prizeImg;

    @NotNull
    private final String prizeUrl;

    @Nullable
    private final String rewardType;

    @Nullable
    private final String rewardValue;

    @NotNull
    private final String slideStartImg;

    @NotNull
    private final String url;

    public ActivityRunThemeEntity(int i, @NotNull String name, @NotNull String url, @NotNull String jumpUrl, @NotNull String listImg, @NotNull String backgroundImg, @NotNull String prizeImg, @NotNull String prizeUrl, @NotNull String slideStartImg, @NotNull String beginTime, @NotNull String endTime, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(listImg, "listImg");
        Intrinsics.checkNotNullParameter(backgroundImg, "backgroundImg");
        Intrinsics.checkNotNullParameter(prizeImg, "prizeImg");
        Intrinsics.checkNotNullParameter(prizeUrl, "prizeUrl");
        Intrinsics.checkNotNullParameter(slideStartImg, "slideStartImg");
        Intrinsics.checkNotNullParameter(beginTime, "beginTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.id = i;
        this.name = name;
        this.url = url;
        this.jumpUrl = jumpUrl;
        this.listImg = listImg;
        this.backgroundImg = backgroundImg;
        this.prizeImg = prizeImg;
        this.prizeUrl = prizeUrl;
        this.slideStartImg = slideStartImg;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.optionalImg = str;
        this.optionalVideo = str2;
        this.rewardType = str3;
        this.rewardValue = str4;
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getBeginTime() {
        return this.beginTime;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getOptionalImg() {
        return this.optionalImg;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getOptionalVideo() {
        return this.optionalVideo;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getRewardType() {
        return this.rewardType;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getRewardValue() {
        return this.rewardValue;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getListImg() {
        return this.listImg;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getBackgroundImg() {
        return this.backgroundImg;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getPrizeImg() {
        return this.prizeImg;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getPrizeUrl() {
        return this.prizeUrl;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getSlideStartImg() {
        return this.slideStartImg;
    }

    @NotNull
    public final ActivityRunThemeEntity copy(int id, @NotNull String name, @NotNull String url, @NotNull String jumpUrl, @NotNull String listImg, @NotNull String backgroundImg, @NotNull String prizeImg, @NotNull String prizeUrl, @NotNull String slideStartImg, @NotNull String beginTime, @NotNull String endTime, @Nullable String optionalImg, @Nullable String optionalVideo, @Nullable String rewardType, @Nullable String rewardValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(listImg, "listImg");
        Intrinsics.checkNotNullParameter(backgroundImg, "backgroundImg");
        Intrinsics.checkNotNullParameter(prizeImg, "prizeImg");
        Intrinsics.checkNotNullParameter(prizeUrl, "prizeUrl");
        Intrinsics.checkNotNullParameter(slideStartImg, "slideStartImg");
        Intrinsics.checkNotNullParameter(beginTime, "beginTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new ActivityRunThemeEntity(id, name, url, jumpUrl, listImg, backgroundImg, prizeImg, prizeUrl, slideStartImg, beginTime, endTime, optionalImg, optionalVideo, rewardType, rewardValue);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityRunThemeEntity)) {
            return false;
        }
        ActivityRunThemeEntity activityRunThemeEntity = (ActivityRunThemeEntity) other;
        return this.id == activityRunThemeEntity.id && Intrinsics.areEqual(this.name, activityRunThemeEntity.name) && Intrinsics.areEqual(this.url, activityRunThemeEntity.url) && Intrinsics.areEqual(this.jumpUrl, activityRunThemeEntity.jumpUrl) && Intrinsics.areEqual(this.listImg, activityRunThemeEntity.listImg) && Intrinsics.areEqual(this.backgroundImg, activityRunThemeEntity.backgroundImg) && Intrinsics.areEqual(this.prizeImg, activityRunThemeEntity.prizeImg) && Intrinsics.areEqual(this.prizeUrl, activityRunThemeEntity.prizeUrl) && Intrinsics.areEqual(this.slideStartImg, activityRunThemeEntity.slideStartImg) && Intrinsics.areEqual(this.beginTime, activityRunThemeEntity.beginTime) && Intrinsics.areEqual(this.endTime, activityRunThemeEntity.endTime) && Intrinsics.areEqual(this.optionalImg, activityRunThemeEntity.optionalImg) && Intrinsics.areEqual(this.optionalVideo, activityRunThemeEntity.optionalVideo) && Intrinsics.areEqual(this.rewardType, activityRunThemeEntity.rewardType) && Intrinsics.areEqual(this.rewardValue, activityRunThemeEntity.rewardValue);
    }

    @NotNull
    public final String getBackgroundImg() {
        return this.backgroundImg;
    }

    @NotNull
    public final String getBeginTime() {
        return this.beginTime;
    }

    @NotNull
    public final String getEndTime() {
        return this.endTime;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getListImg() {
        return this.listImg;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getOptionalImg() {
        return this.optionalImg;
    }

    @Nullable
    public final String getOptionalVideo() {
        return this.optionalVideo;
    }

    @NotNull
    public final String getPrizeImg() {
        return this.prizeImg;
    }

    @NotNull
    public final String getPrizeUrl() {
        return this.prizeUrl;
    }

    @Nullable
    public final String getRewardType() {
        return this.rewardType;
    }

    @Nullable
    public final String getRewardValue() {
        return this.rewardValue;
    }

    @NotNull
    public final String getSlideStartImg() {
        return this.slideStartImg;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31) + this.jumpUrl.hashCode()) * 31) + this.listImg.hashCode()) * 31) + this.backgroundImg.hashCode()) * 31) + this.prizeImg.hashCode()) * 31) + this.prizeUrl.hashCode()) * 31) + this.slideStartImg.hashCode()) * 31) + this.beginTime.hashCode()) * 31) + this.endTime.hashCode()) * 31;
        String str = this.optionalImg;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.optionalVideo;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rewardType;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rewardValue;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityRunThemeEntity(id=" + this.id + ", name=" + this.name + ", url=" + this.url + ", jumpUrl=" + this.jumpUrl + ", listImg=" + this.listImg + ", backgroundImg=" + this.backgroundImg + ", prizeImg=" + this.prizeImg + ", prizeUrl=" + this.prizeUrl + ", slideStartImg=" + this.slideStartImg + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", optionalImg=" + this.optionalImg + ", optionalVideo=" + this.optionalVideo + ", rewardType=" + this.rewardType + ", rewardValue=" + this.rewardValue + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
    }
}
