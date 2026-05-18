package com.yfanads.android.libs.thirdpart.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.yfanads.android.libs.thirdpart.lottie.LottieComposition;
import com.yfanads.android.libs.thirdpart.lottie.utils.Utils;
import com.yfanads.android.libs.thirdpart.lottie.value.Keyframe;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class PathKeyframe extends Keyframe<PointF> {

    @Nullable
    private Path path;

    /* JADX WARN: Multi-variable type inference failed */
    public PathKeyframe(LottieComposition lottieComposition, Keyframe<PointF> keyframe) {
        super(lottieComposition, keyframe.startValue, keyframe.endValue, keyframe.interpolator, keyframe.startFrame, keyframe.endFrame);
        boolean z;
        T t;
        T t2;
        T t3 = this.endValue;
        if (t3 != 0 && (t2 = this.startValue) != 0) {
            PointF pointF = (PointF) t3;
            if (((PointF) t2).equals(pointF.x, pointF.y)) {
                z = true;
                t = this.endValue;
                if (t != 0 || z) {
                }
                this.path = Utils.createPath((PointF) this.startValue, (PointF) t, keyframe.pathCp1, keyframe.pathCp2);
                return;
            }
        }
        z = false;
        t = this.endValue;
        if (t != 0) {
        }
    }

    @Nullable
    public Path getPath() {
        return this.path;
    }
}
