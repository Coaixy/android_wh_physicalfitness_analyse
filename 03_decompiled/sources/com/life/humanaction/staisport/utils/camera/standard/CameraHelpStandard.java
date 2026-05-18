package com.life.humanaction.staisport.utils.camera.standard;

import androidx.camera.core.CameraSelector;
import androidx.lifecycle.LifecycleEventObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/life/humanaction/staisport/utils/camera/standard/CameraHelpStandard;", "Landroidx/lifecycle/LifecycleEventObserver;", "changeCamera", "", "complete", "detection", "isShowDrawView", "isShow", "", "openCamera", "cameraSelector", "Landroidx/camera/core/CameraSelector;", "start", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface CameraHelpStandard extends LifecycleEventObserver {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void openCamera$default(CameraHelpStandard cameraHelpStandard, CameraSelector DEFAULT_FRONT_CAMERA, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openCamera");
            }
            if ((i & 1) != 0) {
                DEFAULT_FRONT_CAMERA = CameraSelector.DEFAULT_FRONT_CAMERA;
                Intrinsics.checkNotNullExpressionValue(DEFAULT_FRONT_CAMERA, "DEFAULT_FRONT_CAMERA");
            }
            cameraHelpStandard.openCamera(DEFAULT_FRONT_CAMERA);
        }
    }

    void changeCamera();

    void complete();

    void detection();

    void isShowDrawView(boolean isShow);

    void openCamera(@NotNull CameraSelector cameraSelector);

    void start();
}
