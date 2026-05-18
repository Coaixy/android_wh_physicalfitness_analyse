package com.zjwh.android_wh_physicalfitness.entity.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/response/UploadVideoBean;", "", "videoId", "", "thumbnailId", "(ILjava/lang/Integer;)V", "getThumbnailId", "()Ljava/lang/Integer;", "setThumbnailId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVideoId", "()I", "component1", "component2", "copy", "(ILjava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/entity/response/UploadVideoBean;", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UploadVideoBean {

    @Nullable
    private Integer thumbnailId;
    private final int videoId;

    public UploadVideoBean(int i, @Nullable Integer num) {
        this.videoId = i;
        this.thumbnailId = num;
    }

    public static /* synthetic */ UploadVideoBean copy$default(UploadVideoBean uploadVideoBean, int i, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = uploadVideoBean.videoId;
        }
        if ((i2 & 2) != 0) {
            num = uploadVideoBean.thumbnailId;
        }
        return uploadVideoBean.copy(i, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getVideoId() {
        return this.videoId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getThumbnailId() {
        return this.thumbnailId;
    }

    @NotNull
    public final UploadVideoBean copy(int videoId, @Nullable Integer thumbnailId) {
        return new UploadVideoBean(videoId, thumbnailId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadVideoBean)) {
            return false;
        }
        UploadVideoBean uploadVideoBean = (UploadVideoBean) other;
        return this.videoId == uploadVideoBean.videoId && Intrinsics.areEqual(this.thumbnailId, uploadVideoBean.thumbnailId);
    }

    @Nullable
    public final Integer getThumbnailId() {
        return this.thumbnailId;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.videoId) * 31;
        Integer num = this.thumbnailId;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final void setThumbnailId(@Nullable Integer num) {
        this.thumbnailId = num;
    }

    @NotNull
    public String toString() {
        return "UploadVideoBean(videoId=" + this.videoId + ", thumbnailId=" + this.thumbnailId + ")";
    }
}
