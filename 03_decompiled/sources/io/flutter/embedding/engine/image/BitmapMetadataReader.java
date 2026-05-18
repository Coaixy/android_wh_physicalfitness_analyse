package io.flutter.embedding.engine.image;

import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import io.flutter.Log;

@RequiresApi(28)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class BitmapMetadataReader {
    private static final String TAG = "BitmapMetadataReader";

    public static void read(byte[] bArr, @NonNull Metadata metadata) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            metadata.mimeType = options.outMimeType;
            metadata.originalHeight = options.outHeight;
            metadata.originalWidth = options.outWidth;
        } catch (Exception e) {
            Log.e(TAG, "Failed to decode image for mime type", e);
        }
    }
}
