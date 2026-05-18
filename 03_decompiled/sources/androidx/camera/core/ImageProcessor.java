package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public interface ImageProcessor {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface OutputFormats {
    }

    public interface Request {
        @NonNull
        ImageProxy getInputImage();

        int getOutputFormat();
    }

    public interface Response {
        @Nullable
        ImageProxy getOutputImage();
    }

    @NonNull
    Response process(@NonNull Request request) throws ProcessingException;
}
