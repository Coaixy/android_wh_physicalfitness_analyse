package com.zjwh.android_wh_physicalfitness.entity;

import android.graphics.Bitmap;
import com.tencent.connect.share.QzonePublish;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0003J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/VideoFrameResult;", "", QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, "", "videoFrameMap", "", "Landroid/graphics/Bitmap;", "(JLjava/util/Map;)V", "getVideoDuration", "()J", "getVideoFrameMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "getFrameByTimestamp", "timestamp", "getVideoCover", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class VideoFrameResult {
    private final long videoDuration;

    @NotNull
    private final Map<Long, Bitmap> videoFrameMap;

    public VideoFrameResult(long j, @NotNull Map<Long, Bitmap> videoFrameMap) {
        Intrinsics.checkNotNullParameter(videoFrameMap, "videoFrameMap");
        this.videoDuration = j;
        this.videoFrameMap = videoFrameMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoFrameResult copy$default(VideoFrameResult videoFrameResult, long j, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            j = videoFrameResult.videoDuration;
        }
        if ((i & 2) != 0) {
            map = videoFrameResult.videoFrameMap;
        }
        return videoFrameResult.copy(j, map);
    }

    /* renamed from: component1, reason: from getter */
    public final long getVideoDuration() {
        return this.videoDuration;
    }

    @NotNull
    public final Map<Long, Bitmap> component2() {
        return this.videoFrameMap;
    }

    @NotNull
    public final VideoFrameResult copy(long videoDuration, @NotNull Map<Long, Bitmap> videoFrameMap) {
        Intrinsics.checkNotNullParameter(videoFrameMap, "videoFrameMap");
        return new VideoFrameResult(videoDuration, videoFrameMap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoFrameResult)) {
            return false;
        }
        VideoFrameResult videoFrameResult = (VideoFrameResult) other;
        return this.videoDuration == videoFrameResult.videoDuration && Intrinsics.areEqual(this.videoFrameMap, videoFrameResult.videoFrameMap);
    }

    @Nullable
    public final Bitmap getFrameByTimestamp(long timestamp) {
        return this.videoFrameMap.get(Long.valueOf(timestamp));
    }

    @Nullable
    public final Bitmap getVideoCover() {
        return this.videoFrameMap.get(0L);
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    @NotNull
    public final Map<Long, Bitmap> getVideoFrameMap() {
        return this.videoFrameMap;
    }

    public int hashCode() {
        return (Long.hashCode(this.videoDuration) * 31) + this.videoFrameMap.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoFrameResult(videoDuration=" + this.videoDuration + ", videoFrameMap=" + this.videoFrameMap + ")";
    }
}
