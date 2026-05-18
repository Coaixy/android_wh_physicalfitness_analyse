package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "", "imagePath", "", "uploadStatus", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/UploadStatus;", "(Ljava/lang/String;Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/UploadStatus;)V", "getImagePath", "()Ljava/lang/String;", "getUploadStatus", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/UploadStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class ImageUploadItem {

    @NotNull
    private final String imagePath;

    @NotNull
    private final UploadStatus uploadStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public ImageUploadItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ImageUploadItem copy$default(ImageUploadItem imageUploadItem, String str, UploadStatus uploadStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageUploadItem.imagePath;
        }
        if ((i & 2) != 0) {
            uploadStatus = imageUploadItem.uploadStatus;
        }
        return imageUploadItem.copy(str, uploadStatus);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getImagePath() {
        return this.imagePath;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UploadStatus getUploadStatus() {
        return this.uploadStatus;
    }

    @NotNull
    public final ImageUploadItem copy(@NotNull String imagePath, @NotNull UploadStatus uploadStatus) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(uploadStatus, "uploadStatus");
        return new ImageUploadItem(imagePath, uploadStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageUploadItem)) {
            return false;
        }
        ImageUploadItem imageUploadItem = (ImageUploadItem) other;
        return Intrinsics.areEqual(this.imagePath, imageUploadItem.imagePath) && this.uploadStatus == imageUploadItem.uploadStatus;
    }

    @NotNull
    public final String getImagePath() {
        return this.imagePath;
    }

    @NotNull
    public final UploadStatus getUploadStatus() {
        return this.uploadStatus;
    }

    public int hashCode() {
        return (this.imagePath.hashCode() * 31) + this.uploadStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageUploadItem(imagePath=" + this.imagePath + ", uploadStatus=" + this.uploadStatus + ")";
    }

    public ImageUploadItem(@NotNull String imagePath, @NotNull UploadStatus uploadStatus) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(uploadStatus, "uploadStatus");
        this.imagePath = imagePath;
        this.uploadStatus = uploadStatus;
    }

    public /* synthetic */ ImageUploadItem(String str, UploadStatus uploadStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? UploadStatus.NONE : uploadStatus);
    }
}
