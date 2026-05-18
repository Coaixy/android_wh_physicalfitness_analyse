package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceActivity$updateCameraUi$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ FaceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceActivity$updateCameraUi$1$2(FaceActivity faceActivity) {
        super(0);
        this.this$0 = faceActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ImageCapture imageCapture;
        ExecutorService executorService;
        imageCapture = this.this$0.imageCapture;
        if (imageCapture != null) {
            final FaceActivity faceActivity = this.this$0;
            String format = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.CHINA).format(Long.valueOf(System.currentTimeMillis()));
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", format);
            contentValues.put("mime_type", "image/jpeg");
            if (Build.VERSION.SDK_INT > 28) {
                contentValues.put("relative_path", "Pictures/运动世界");
            }
            ImageCapture.OutputFileOptions.Builder builder = new ImageCapture.OutputFileOptions.Builder(faceActivity.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            ImageCapture.Metadata metadata = new ImageCapture.Metadata();
            metadata.setReversedHorizontal(true);
            ImageCapture.OutputFileOptions build = builder.setMetadata(metadata).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            executorService = faceActivity.cameraExecutor;
            if (executorService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraExecutor");
                executorService = null;
            }
            imageCapture.lambda$takePicture$3(build, executorService, new ImageCapture.OnImageSavedCallback() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.FaceActivity$updateCameraUi$1$2$1$1
                @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
                public void onError(@NotNull ImageCaptureException exc) {
                    Intrinsics.checkNotNullParameter(exc, "exc");
                    AppExtendKt.log("Photo capture failed: " + exc.getMessage() + "," + exc);
                }

                @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
                public void onImageSaved(@NotNull ImageCapture.OutputFileResults output) {
                    FaceViewModel faceViewModel;
                    Intrinsics.checkNotNullParameter(output, "output");
                    Uri savedUri = output.getSavedUri();
                    AppExtendKt.log("Photo capture succeeded: " + savedUri);
                    FaceActivity.this.imageUrl = savedUri;
                    faceViewModel = FaceActivity.this.viewModel;
                    faceViewModel.getFaceState().setValue(2);
                    FaceActivity.this.setGalleryThumbnail(String.valueOf(savedUri));
                }
            });
        }
    }
}
