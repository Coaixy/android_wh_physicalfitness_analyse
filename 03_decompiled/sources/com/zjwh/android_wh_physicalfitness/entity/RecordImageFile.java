package com.zjwh.android_wh_physicalfitness.entity;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/RecordImageFile;", "", "image", "", CrashHianalyticsData.TIME, "", "title", "(Ljava/lang/String;JLjava/lang/String;)V", "getImage", "()Ljava/lang/String;", "getTime", "()J", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RecordImageFile {

    @NotNull
    private final String image;
    private final long time;

    @NotNull
    private final String title;

    public RecordImageFile(@NotNull String image, long j, @NotNull String title) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(title, "title");
        this.image = image;
        this.time = j;
        this.title = title;
    }

    public static /* synthetic */ RecordImageFile copy$default(RecordImageFile recordImageFile, String str, long j, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recordImageFile.image;
        }
        if ((i & 2) != 0) {
            j = recordImageFile.time;
        }
        if ((i & 4) != 0) {
            str2 = recordImageFile.title;
        }
        return recordImageFile.copy(str, j, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final RecordImageFile copy(@NotNull String image, long time, @NotNull String title) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RecordImageFile(image, time, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordImageFile)) {
            return false;
        }
        RecordImageFile recordImageFile = (RecordImageFile) other;
        return Intrinsics.areEqual(this.image, recordImageFile.image) && this.time == recordImageFile.time && Intrinsics.areEqual(this.title, recordImageFile.title);
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.image.hashCode() * 31) + Long.hashCode(this.time)) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecordImageFile(image=" + this.image + ", time=" + this.time + ", title=" + this.title + ")";
    }
}
