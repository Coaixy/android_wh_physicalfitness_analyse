package com.zjwh.android_wh_physicalfitness.utils;

import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/MediaStoreFile;", "", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "file", "Ljava/io/File;", "id", "", "(Landroid/net/Uri;Ljava/io/File;J)V", "getFile", "()Ljava/io/File;", "getId", "()J", "getUri", "()Landroid/net/Uri;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class MediaStoreFile {

    @NotNull
    private final File file;
    private final long id;

    @NotNull
    private final Uri uri;

    public MediaStoreFile(@NotNull Uri uri, @NotNull File file, long j) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(file, "file");
        this.uri = uri;
        this.file = file;
        this.id = j;
    }

    public static /* synthetic */ MediaStoreFile copy$default(MediaStoreFile mediaStoreFile, Uri uri, File file, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = mediaStoreFile.uri;
        }
        if ((i & 2) != 0) {
            file = mediaStoreFile.file;
        }
        if ((i & 4) != 0) {
            j = mediaStoreFile.id;
        }
        return mediaStoreFile.copy(uri, file, j);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    /* renamed from: component3, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    public final MediaStoreFile copy(@NotNull Uri uri, @NotNull File file, long id) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(file, "file");
        return new MediaStoreFile(uri, file, id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaStoreFile)) {
            return false;
        }
        MediaStoreFile mediaStoreFile = (MediaStoreFile) other;
        return Intrinsics.areEqual(this.uri, mediaStoreFile.uri) && Intrinsics.areEqual(this.file, mediaStoreFile.file) && this.id == mediaStoreFile.id;
    }

    @NotNull
    public final File getFile() {
        return this.file;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (((this.uri.hashCode() * 31) + this.file.hashCode()) * 31) + Long.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        return "MediaStoreFile(uri=" + this.uri + ", file=" + this.file + ", id=" + this.id + ")";
    }
}
