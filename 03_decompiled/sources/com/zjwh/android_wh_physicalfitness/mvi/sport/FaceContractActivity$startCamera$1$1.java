package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.net.Uri;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.lifecycle.LifecycleOwnerKt;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startCamera$1$1;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$startCamera$1$1", "Landroidx/camera/core/ImageCapture$OnImageSavedCallback;", "onError", "", "exc", "Landroidx/camera/core/ImageCaptureException;", "onImageSaved", "output", "Landroidx/camera/core/ImageCapture$OutputFileResults;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$startCamera$1$1 implements ImageCapture.OnImageSavedCallback {
    final /* synthetic */ FaceContractActivity this$0;

    public FaceContractActivity$startCamera$1$1(FaceContractActivity faceContractActivity) {
        this.this$0 = faceContractActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$0(FaceContractActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.contractFailed("照片拍摄失败", FaceContractFailureReason.CAMERA_OPEN_FAILED.getCode());
    }

    @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
    public void onError(@NotNull ImageCaptureException exc) {
        Intrinsics.checkNotNullParameter(exc, "exc");
        AppExtendKt.log("Photo capture failed: " + exc.getMessage() + "," + exc);
        final FaceContractActivity faceContractActivity = this.this$0;
        faceContractActivity.runOnUiThread(new Runnable() { // from class: wn
            @Override // java.lang.Runnable
            public final void run() {
                FaceContractActivity$startCamera$1$1.onError$lambda$0(FaceContractActivity.this);
            }
        });
    }

    @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
    public void onImageSaved(@NotNull ImageCapture.OutputFileResults output) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(output, "output");
        Uri savedUri = output.getSavedUri();
        AppExtendKt.log("Photo capture succeeded: " + savedUri);
        this.this$0.imageUrl = savedUri;
        if (savedUri != null) {
            FaceContractActivity faceContractActivity = this.this$0;
            launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(faceContractActivity), Dispatchers.getIO(), null, new FaceContractActivity$startCamera$1$1$onImageSaved$1$1(savedUri, faceContractActivity, null), 2, null);
            if (launch$default != null) {
                return;
            }
        }
        this.this$0.contractFailed("人脸uri获取失败", FaceContractFailureReason.FACE_GENERATION_FAILED.getCode());
        Unit unit = Unit.INSTANCE;
    }
}
