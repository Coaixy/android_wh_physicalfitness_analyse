package androidx.camera.core.concurrent;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.List;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class ConcurrentCameraConfig {

    @NonNull
    private List<SingleCameraConfig> mSingleCameraConfigs;

    public static class Builder {

        @NonNull
        private List<SingleCameraConfig> mSingleCameraConfigs;

        @NonNull
        public ConcurrentCameraConfig build() {
            return new ConcurrentCameraConfig(this.mSingleCameraConfigs);
        }

        @NonNull
        public Builder setCameraConfigs(@NonNull List<SingleCameraConfig> list) {
            this.mSingleCameraConfigs = list;
            return this;
        }
    }

    public ConcurrentCameraConfig(@NonNull List<SingleCameraConfig> list) {
        this.mSingleCameraConfigs = list;
    }

    @NonNull
    public List<SingleCameraConfig> getSingleCameraConfigs() {
        return this.mSingleCameraConfigs;
    }
}
