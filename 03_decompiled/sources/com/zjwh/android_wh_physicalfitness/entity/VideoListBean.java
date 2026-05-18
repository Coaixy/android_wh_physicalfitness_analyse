package com.zjwh.android_wh_physicalfitness.entity;

import androidx.core.app.NotificationCompat;
import com.alipay.sdk.widget.d;
import com.cdo.oaps.ad.OapsKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/VideoListBean;", "", OapsKey.KEY_SIZE, "", "totalTime", "title", "", "fileUrl", "imageUrl", NotificationCompat.CATEGORY_PROGRESS, "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getFileUrl", "()Ljava/lang/String;", "setFileUrl", "(Ljava/lang/String;)V", "getImageUrl", "setImageUrl", "getProgress", "()I", "setProgress", "(I)V", "getSize", "setSize", "getTitle", d.f, "getTotalTime", "setTotalTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class VideoListBean {

    @NotNull
    private String fileUrl;

    @NotNull
    private String imageUrl;
    private int progress;
    private int size;

    @NotNull
    private String title;
    private int totalTime;

    public VideoListBean() {
        this(0, 0, null, null, null, 0, 63, null);
    }

    public static /* synthetic */ VideoListBean copy$default(VideoListBean videoListBean, int i, int i2, String str, String str2, String str3, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = videoListBean.size;
        }
        if ((i4 & 2) != 0) {
            i2 = videoListBean.totalTime;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            str = videoListBean.title;
        }
        String str4 = str;
        if ((i4 & 8) != 0) {
            str2 = videoListBean.fileUrl;
        }
        String str5 = str2;
        if ((i4 & 16) != 0) {
            str3 = videoListBean.imageUrl;
        }
        String str6 = str3;
        if ((i4 & 32) != 0) {
            i3 = videoListBean.progress;
        }
        return videoListBean.copy(i, i5, str4, str5, str6, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalTime() {
        return this.totalTime;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component6, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    @NotNull
    public final VideoListBean copy(int size, int totalTime, @NotNull String title, @NotNull String fileUrl, @NotNull String imageUrl, int progress) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new VideoListBean(size, totalTime, title, fileUrl, imageUrl, progress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoListBean)) {
            return false;
        }
        VideoListBean videoListBean = (VideoListBean) other;
        return this.size == videoListBean.size && this.totalTime == videoListBean.totalTime && Intrinsics.areEqual(this.title, videoListBean.title) && Intrinsics.areEqual(this.fileUrl, videoListBean.fileUrl) && Intrinsics.areEqual(this.imageUrl, videoListBean.imageUrl) && this.progress == videoListBean.progress;
    }

    @NotNull
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getSize() {
        return this.size;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getTotalTime() {
        return this.totalTime;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.size) * 31) + Integer.hashCode(this.totalTime)) * 31) + this.title.hashCode()) * 31) + this.fileUrl.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + Integer.hashCode(this.progress);
    }

    public final void setFileUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileUrl = str;
    }

    public final void setImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setSize(int i) {
        this.size = i;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTotalTime(int i) {
        this.totalTime = i;
    }

    @NotNull
    public String toString() {
        return "VideoListBean(size=" + this.size + ", totalTime=" + this.totalTime + ", title=" + this.title + ", fileUrl=" + this.fileUrl + ", imageUrl=" + this.imageUrl + ", progress=" + this.progress + ")";
    }

    public VideoListBean(int i, int i2, @NotNull String title, @NotNull String fileUrl, @NotNull String imageUrl, int i3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.size = i;
        this.totalTime = i2;
        this.title = title;
        this.fileUrl = fileUrl;
        this.imageUrl = imageUrl;
        this.progress = i3;
    }

    public /* synthetic */ VideoListBean(int i, int i2, String str, String str2, String str3, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? 0 : i3);
    }
}
