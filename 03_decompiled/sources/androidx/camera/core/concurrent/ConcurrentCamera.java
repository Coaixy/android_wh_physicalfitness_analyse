package androidx.camera.core.concurrent;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.Camera;
import java.util.List;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ConcurrentCamera {

    @NonNull
    private List<Camera> mCameras;

    public static class Builder {

        @NonNull
        private List<Camera> mCameras;

        @NonNull
        public ConcurrentCamera builder() {
            return new ConcurrentCamera(this.mCameras);
        }

        @NonNull
        public Builder setCameras(@NonNull List<Camera> list) {
            this.mCameras = list;
            return this;
        }
    }

    public ConcurrentCamera(@NonNull List<Camera> list) {
        this.mCameras = list;
    }

    @NonNull
    public List<Camera> getCameras() {
        return this.mCameras;
    }
}
