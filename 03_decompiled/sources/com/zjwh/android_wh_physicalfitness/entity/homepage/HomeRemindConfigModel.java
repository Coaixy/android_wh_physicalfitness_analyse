package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JO\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeRemindConfigModel;", "", "id", "", "url", "", "picturesUrl", "title", "content", "guidance", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getGuidance", "getId", "()I", "getPicturesUrl", "getTitle", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeRemindConfigModel {

    @Nullable
    private final String content;

    @Nullable
    private final String guidance;
    private final int id;

    @Nullable
    private final String picturesUrl;

    @Nullable
    private final String title;

    @Nullable
    private final String url;

    public HomeRemindConfigModel(int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.id = i;
        this.url = str;
        this.picturesUrl = str2;
        this.title = str3;
        this.content = str4;
        this.guidance = str5;
    }

    public static /* synthetic */ HomeRemindConfigModel copy$default(HomeRemindConfigModel homeRemindConfigModel, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = homeRemindConfigModel.id;
        }
        if ((i2 & 2) != 0) {
            str = homeRemindConfigModel.url;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = homeRemindConfigModel.picturesUrl;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = homeRemindConfigModel.title;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            str4 = homeRemindConfigModel.content;
        }
        String str9 = str4;
        if ((i2 & 32) != 0) {
            str5 = homeRemindConfigModel.guidance;
        }
        return homeRemindConfigModel.copy(i, str6, str7, str8, str9, str5);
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

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getGuidance() {
        return this.guidance;
    }

    @NotNull
    public final HomeRemindConfigModel copy(int id, @Nullable String url, @Nullable String picturesUrl, @Nullable String title, @Nullable String content, @Nullable String guidance) {
        return new HomeRemindConfigModel(id, url, picturesUrl, title, content, guidance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeRemindConfigModel)) {
            return false;
        }
        HomeRemindConfigModel homeRemindConfigModel = (HomeRemindConfigModel) other;
        return this.id == homeRemindConfigModel.id && Intrinsics.areEqual(this.url, homeRemindConfigModel.url) && Intrinsics.areEqual(this.picturesUrl, homeRemindConfigModel.picturesUrl) && Intrinsics.areEqual(this.title, homeRemindConfigModel.title) && Intrinsics.areEqual(this.content, homeRemindConfigModel.content) && Intrinsics.areEqual(this.guidance, homeRemindConfigModel.guidance);
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getGuidance() {
        return this.guidance;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getPicturesUrl() {
        return this.picturesUrl;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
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
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.guidance;
        return hashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HomeRemindConfigModel(id=" + this.id + ", url=" + this.url + ", picturesUrl=" + this.picturesUrl + ", title=" + this.title + ", content=" + this.content + ", guidance=" + this.guidance + ")";
    }
}
