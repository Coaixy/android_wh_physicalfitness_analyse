package com.zjwh.android_wh_physicalfitness.entity.survey;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003Jc\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/survey/SurveyDetailBean;", "", "id", "", "title", "", "coverImage", "activityDate", "reward", "estimatedTime", "status", "description", "url", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getActivityDate", "()Ljava/lang/String;", "getCoverImage", "getDescription", "getEstimatedTime", "getId", "()I", "getReward", "getStatus", "getTitle", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SurveyDetailBean {

    @SerializedName("activityDate")
    @NotNull
    private final String activityDate;

    @SerializedName("coverImage")
    @NotNull
    private final String coverImage;

    @SerializedName("description")
    @NotNull
    private final String description;

    @SerializedName("estimatedTime")
    @NotNull
    private final String estimatedTime;

    @SerializedName("id")
    private final int id;

    @SerializedName("reward")
    @NotNull
    private final String reward;

    @SerializedName("status")
    private final int status;

    @SerializedName("title")
    @NotNull
    private final String title;

    @SerializedName("url")
    @NotNull
    private final String url;

    public SurveyDetailBean() {
        this(0, null, null, null, null, null, 0, null, null, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getActivityDate() {
        return this.activityDate;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getReward() {
        return this.reward;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getEstimatedTime() {
        return this.estimatedTime;
    }

    /* renamed from: component7, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final SurveyDetailBean copy(int id, @NotNull String title, @NotNull String coverImage, @NotNull String activityDate, @NotNull String reward, @NotNull String estimatedTime, int status, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(activityDate, "activityDate");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(estimatedTime, "estimatedTime");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        return new SurveyDetailBean(id, title, coverImage, activityDate, reward, estimatedTime, status, description, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyDetailBean)) {
            return false;
        }
        SurveyDetailBean surveyDetailBean = (SurveyDetailBean) other;
        return this.id == surveyDetailBean.id && Intrinsics.areEqual(this.title, surveyDetailBean.title) && Intrinsics.areEqual(this.coverImage, surveyDetailBean.coverImage) && Intrinsics.areEqual(this.activityDate, surveyDetailBean.activityDate) && Intrinsics.areEqual(this.reward, surveyDetailBean.reward) && Intrinsics.areEqual(this.estimatedTime, surveyDetailBean.estimatedTime) && this.status == surveyDetailBean.status && Intrinsics.areEqual(this.description, surveyDetailBean.description) && Intrinsics.areEqual(this.url, surveyDetailBean.url);
    }

    @NotNull
    public final String getActivityDate() {
        return this.activityDate;
    }

    @NotNull
    public final String getCoverImage() {
        return this.coverImage;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getEstimatedTime() {
        return this.estimatedTime;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getReward() {
        return this.reward;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.coverImage.hashCode()) * 31) + this.activityDate.hashCode()) * 31) + this.reward.hashCode()) * 31) + this.estimatedTime.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.description.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "SurveyDetailBean(id=" + this.id + ", title=" + this.title + ", coverImage=" + this.coverImage + ", activityDate=" + this.activityDate + ", reward=" + this.reward + ", estimatedTime=" + this.estimatedTime + ", status=" + this.status + ", description=" + this.description + ", url=" + this.url + ")";
    }

    public SurveyDetailBean(int i, @NotNull String title, @NotNull String coverImage, @NotNull String activityDate, @NotNull String reward, @NotNull String estimatedTime, int i2, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(activityDate, "activityDate");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(estimatedTime, "estimatedTime");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = i;
        this.title = title;
        this.coverImage = coverImage;
        this.activityDate = activityDate;
        this.reward = reward;
        this.estimatedTime = estimatedTime;
        this.status = i2;
        this.description = description;
        this.url = url;
    }

    public /* synthetic */ SurveyDetailBean(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5, (i3 & 64) == 0 ? i2 : 0, (i3 & 128) != 0 ? "" : str6, (i3 & 256) == 0 ? str7 : "");
    }
}
