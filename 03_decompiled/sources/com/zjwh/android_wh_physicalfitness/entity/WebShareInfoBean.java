package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/WebShareInfoBean;", "", "title", "", "summary", "thumb", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSummary", "()Ljava/lang/String;", "getThumb", "getTitle", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class WebShareInfoBean {

    @NotNull
    private final String summary;

    @NotNull
    private final String thumb;

    @NotNull
    private final String title;

    @NotNull
    private final String url;

    public WebShareInfoBean(@NotNull String title, @NotNull String summary, @NotNull String thumb, @NotNull String url) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        Intrinsics.checkNotNullParameter(url, "url");
        this.title = title;
        this.summary = summary;
        this.thumb = thumb;
        this.url = url;
    }

    public static /* synthetic */ WebShareInfoBean copy$default(WebShareInfoBean webShareInfoBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webShareInfoBean.title;
        }
        if ((i & 2) != 0) {
            str2 = webShareInfoBean.summary;
        }
        if ((i & 4) != 0) {
            str3 = webShareInfoBean.thumb;
        }
        if ((i & 8) != 0) {
            str4 = webShareInfoBean.url;
        }
        return webShareInfoBean.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final WebShareInfoBean copy(@NotNull String title, @NotNull String summary, @NotNull String thumb, @NotNull String url) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        Intrinsics.checkNotNullParameter(url, "url");
        return new WebShareInfoBean(title, summary, thumb, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebShareInfoBean)) {
            return false;
        }
        WebShareInfoBean webShareInfoBean = (WebShareInfoBean) other;
        return Intrinsics.areEqual(this.title, webShareInfoBean.title) && Intrinsics.areEqual(this.summary, webShareInfoBean.summary) && Intrinsics.areEqual(this.thumb, webShareInfoBean.thumb) && Intrinsics.areEqual(this.url, webShareInfoBean.url);
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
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
        return (((((this.title.hashCode() * 31) + this.summary.hashCode()) * 31) + this.thumb.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "WebShareInfoBean(title=" + this.title + ", summary=" + this.summary + ", thumb=" + this.thumb + ", url=" + this.url + ")";
    }
}
