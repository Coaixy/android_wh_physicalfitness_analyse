package com.life.humanaction.staisport.utils.camera;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.camera.core.ImageProxy;
import com.life.humanaction.staisport.entity.CameraParams;
import com.life.humanaction.staisport.sdk.AiSportTFLiteManger;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.utils.camera.CameraHelp;
import com.life.humanaction.staisport.wigth.DrawView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JF\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0019JH\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0019H\u0007J\u0006\u0010\u001f\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0019J\u0006\u0010\"\u001a\u00020\nJ\u0006\u0010#\u001a\u00020\nJ\u0006\u0010$\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/life/humanaction/staisport/utils/camera/AiSportSDKManager;", "", "builder", "Lcom/life/humanaction/staisport/utils/camera/CameraHelp$Builder;", "(Lcom/life/humanaction/staisport/utils/camera/CameraHelp$Builder;)V", "aiSportSDK", "Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger;", "onAnalyzerBitmapCallback", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "getOnAnalyzerBitmapCallback", "()Lkotlin/jvm/functions/Function1;", "setOnAnalyzerBitmapCallback", "(Lkotlin/jvm/functions/Function1;)V", "params", "Lcom/life/humanaction/staisport/entity/CameraParams;", "analyzerImage", "context", "Landroid/content/Context;", "imageProxy", "previewWidth", "", "previewHeight", "isFrontCamera", "", "drawView", "Lcom/life/humanaction/staisport/wigth/DrawView;", "rotation", "isLandSpace", "Landroidx/camera/core/ImageProxy;", "detection", "isShowDrawView", "isShow", "release", "start", "timerPause", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSportSDKManager {

    @NotNull
    private AiSportTFLiteManger aiSportSDK;

    @NotNull
    private Function1<? super Bitmap, Unit> onAnalyzerBitmapCallback;

    @NotNull
    private final CameraParams params;

    public AiSportSDKManager(@NotNull CameraHelp.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.params = new CameraParams(null, null, null, null, 0, 0, 0, 0, 0, false, 0, 2047, null);
        this.aiSportSDK = new AiSportTFLiteManger.Builder(builder.getContext(), builder.getSportEnum()).setDrawView(builder.getDrawView()).setLandscape(builder.getIsLandscape()).setSportCallBack(builder.getCallBack()).setAlgorithmType(builder.getAlgorithmType()).builder();
        this.onAnalyzerBitmapCallback = new Function1<Bitmap, Unit>() { // from class: com.life.humanaction.staisport.utils.camera.AiSportSDKManager$onAnalyzerBitmapCallback$1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Bitmap it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                invoke2(bitmap);
                return Unit.INSTANCE;
            }
        };
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public final void analyzerImage(@NotNull Context context, @NotNull ImageProxy imageProxy, int previewWidth, int previewHeight, boolean isFrontCamera, @NotNull DrawView drawView, int rotation, boolean isLandSpace) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        Intrinsics.checkNotNullParameter(drawView, "drawView");
        Image image = imageProxy.getImage();
        Bitmap bitmap = image != null ? AiSDKExtKt.toBitmap(image, context) : null;
        Matrix matrix = new Matrix();
        if (isLandSpace && isFrontCamera) {
            matrix.postScale(-1.0f, 1.0f);
        } else {
            matrix.postRotate(imageProxy.getImageInfo().getRotationDegrees());
        }
        Intrinsics.checkNotNull(bitmap);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, imageProxy.getWidth(), imageProxy.getHeight(), matrix, false);
        CameraParams cameraParams = this.params;
        cameraParams.setBitmap(createBitmap);
        cameraParams.setCameraFacing(Integer.valueOf(isFrontCamera ? 1 : 0));
        cameraParams.setRotation(rotation);
        cameraParams.setCameraViewWidth(createBitmap.getWidth());
        cameraParams.setCameraViewHeight(createBitmap.getHeight());
        cameraParams.setDrawViewWidth(previewWidth);
        cameraParams.setDrawViewHeight(previewHeight);
        cameraParams.setLandSpace(isLandSpace);
        Function1<? super Bitmap, Unit> function1 = this.onAnalyzerBitmapCallback;
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap);
        Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(imageBitmap)");
        function1.invoke(createBitmap2);
        this.aiSportSDK.onAnalyzeRoteData(this.params, context);
    }

    public final void detection() {
    }

    @NotNull
    public final Function1<Bitmap, Unit> getOnAnalyzerBitmapCallback() {
        return this.onAnalyzerBitmapCallback;
    }

    public final void isShowDrawView(boolean isShow) {
        this.aiSportSDK.isShowDrawView(isShow);
    }

    public final void release() {
        this.aiSportSDK.release();
    }

    public final void setOnAnalyzerBitmapCallback(@NotNull Function1<? super Bitmap, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onAnalyzerBitmapCallback = function1;
    }

    public final void start() {
        this.aiSportSDK.onStart();
    }

    public final void timerPause() {
        this.aiSportSDK.timerPause();
    }

    public final void analyzerImage(@NotNull Context context, @NotNull Bitmap imageProxy, int previewWidth, int previewHeight, boolean isFrontCamera, @NotNull DrawView drawView, int rotation, boolean isLandSpace) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        Intrinsics.checkNotNullParameter(drawView, "drawView");
        CameraParams cameraParams = this.params;
        cameraParams.setBitmap(imageProxy);
        cameraParams.setCameraFacing(Integer.valueOf(isFrontCamera ? 1 : 0));
        cameraParams.setRotation(rotation);
        cameraParams.setCameraViewWidth(imageProxy.getWidth());
        cameraParams.setCameraViewHeight(imageProxy.getHeight());
        cameraParams.setDrawViewWidth(previewWidth);
        cameraParams.setDrawViewHeight(previewHeight);
        cameraParams.setLandSpace(isLandSpace);
        Function1<? super Bitmap, Unit> function1 = this.onAnalyzerBitmapCallback;
        Bitmap createBitmap = Bitmap.createBitmap(imageProxy);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(imageProxy)");
        function1.invoke(createBitmap);
        this.aiSportSDK.onAnalyzeRoteData(this.params, context);
    }
}
