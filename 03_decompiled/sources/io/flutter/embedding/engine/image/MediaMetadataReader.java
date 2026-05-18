package io.flutter.embedding.engine.image;

import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import io.flutter.Log;
import java.io.IOException;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

@RequiresApi(28)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class MediaMetadataReader {
    private static final String TAG = "MediaMetadataReader";

    @NonNull
    private static MediaExtractor getMediaExtractor(final byte[] bArr) throws IOException {
        MediaDataSource mediaDataSource = new MediaDataSource() { // from class: io.flutter.embedding.engine.image.MediaMetadataReader.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // android.media.MediaDataSource
            public long getSize() throws IOException {
                return bArr.length;
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr2, int i, int i2) throws IOException {
                byte[] bArr3 = bArr;
                if (j >= bArr3.length) {
                    return -1;
                }
                if (i2 + j > bArr3.length) {
                    i2 = (int) (bArr3.length - j);
                }
                System.arraycopy(bArr3, (int) j, bArr2, i, i2);
                return i2;
            }
        };
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(mediaDataSource);
        return mediaExtractor;
    }

    public static void read(byte[] bArr, @NonNull Metadata metadata) {
        try {
            read(bArr, metadata, getMediaExtractor(bArr));
        } catch (Exception e) {
            Log.e(TAG, "Failed to decode HEIF image using MediaExtractor", e);
        }
    }

    @VisibleForTesting
    public static void read(byte[] bArr, @NonNull Metadata metadata, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i = 0; i < trackCount; i++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                String string = trackFormat.getString(IMediaFormat.KEY_MIME);
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i2 = metadata.originalWidth;
                    int i3 = metadata.originalHeight;
                    if (integer != 90 && integer != 270) {
                        i3 = i2;
                        i2 = i3;
                    }
                    metadata.height = i2;
                    metadata.width = i3;
                    metadata.rotation = integer;
                    return;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to decode HEIF image using MediaExtractor", e);
        }
    }
}
