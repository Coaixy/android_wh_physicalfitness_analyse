package androidx.camera.extensions.internal.sessionprocessor;

import android.view.Surface;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Logger;
import androidx.core.util.Preconditions;
import com.huawei.hms.ads.jv;

@RequiresApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
class YuvToJpegConverter {
    private static final String TAG = "YuvToJpegConverter";

    @IntRange(from = 1, to = jv.V)
    private volatile int mJpegQuality;
    private final Surface mOutputJpegSurface;
    private volatile int mRotationDegrees = 0;

    public static class ConversionFailedException extends Exception {
        public ConversionFailedException(String str) {
            super(str);
        }

        public ConversionFailedException(String str, Throwable th) {
            super(str, th);
        }
    }

    public YuvToJpegConverter(int i, @NonNull Surface surface) {
        this.mJpegQuality = i;
        this.mOutputJpegSurface = surface;
    }

    public void setJpegQuality(int i) {
        this.mJpegQuality = i;
    }

    public void setRotationDegrees(int i) {
        this.mRotationDegrees = i;
    }

    public void writeYuvImage(@NonNull ImageProxy imageProxy) throws ConversionFailedException {
        Preconditions.checkState(imageProxy.getFormat() == 35, "Input image is not expected YUV_420_888 image format");
        try {
            try {
                if (ImageProcessingUtil.convertYuvToJpegBytesIntoSurface(imageProxy, this.mJpegQuality, this.mRotationDegrees, this.mOutputJpegSurface)) {
                } else {
                    throw new ConversionFailedException("Failed to process YUV -> JPEG");
                }
            } catch (Exception e) {
                Logger.e(TAG, "Failed to process YUV -> JPEG", e);
                throw new ConversionFailedException("Failed to process YUV -> JPEG", e);
            }
        } finally {
            imageProxy.close();
        }
    }
}
