package com.life.humanaction.staisport.utils.camera.standard;

import android.content.Context;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.video.FallbackStrategy;
import androidx.camera.video.FileOutputOptions;
import androidx.camera.video.PendingRecording;
import androidx.camera.video.Quality;
import androidx.camera.video.QualitySelector;
import androidx.camera.video.Recorder;
import androidx.camera.video.Recording;
import androidx.camera.video.VideoCapture;
import androidx.camera.video.VideoRecordEvent;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import androidx.lifecycle.LifecycleOwner;
import com.google.common.util.concurrent.ListenableFuture;
import com.hjq.permissions.Permission;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.utils.AiTimer;
import com.life.humanaction.staisport.utils.camera.ImageAnalyzerManger;
import com.life.humanaction.staisport.utils.camera.standard.CameraControl;
import java.io.File;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 92\u00020\u0001:\u00019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0002J\u0018\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u0013J\u0006\u0010-\u001a\u00020&J$\u0010.\u001a\u00020\r2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010,\u001a\u00020\u0013H\u0016J\u0006\u00101\u001a\u00020\rJ\u0006\u00102\u001a\u00020\rJ\u0006\u00103\u001a\u00020\rJ\u001a\u00104\u001a\u00020\r2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\r0\fJ\u0006\u00107\u001a\u00020\rJ\u0006\u00108\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/life/humanaction/staisport/utils/camera/standard/CameraControl;", "", "context", "Landroid/content/Context;", "previewView", "Landroidx/camera/view/PreviewView;", "fileName", "", "(Landroid/content/Context;Landroidx/camera/view/PreviewView;Ljava/lang/String;)V", "imageAnalyzerManger", "Lcom/life/humanaction/staisport/utils/camera/ImageAnalyzerManger;", "imageErrorCallBack", "Lkotlin/Function1;", "", "getImageErrorCallBack", "()Lkotlin/jvm/functions/Function1;", "setImageErrorCallBack", "(Lkotlin/jvm/functions/Function1;)V", "isFrontCamera", "", "()Z", "setFrontCamera", "(Z)V", "mVideoPath", "preview", "Landroidx/camera/core/Preview;", "recording", "Landroidx/camera/video/Recording;", "timer", "Lcom/life/humanaction/staisport/utils/AiTimer;", "getTimer", "()Lcom/life/humanaction/staisport/utils/AiTimer;", "timer$delegate", "Lkotlin/Lazy;", "videoCapture", "Landroidx/camera/video/VideoCapture;", "Landroidx/camera/video/Recorder;", "aspectRatio", "", "width", "height", "changeCamera", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "isRecordVideo", "getCameraFPS", "openCamera", "cameraSelector", "Landroidx/camera/core/CameraSelector;", "pauseRecord", "recordVideo", "resumeRecord", "setImageAnalyzeCallBack", "callBack", "Landroidx/camera/core/ImageProxy;", "stopImageAnalyze", "stopRecord", "Companion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CameraControl {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static long MAX_RECORD_TIME = 300000;

    @NotNull
    private final Context context;

    @NotNull
    private final String fileName;

    @NotNull
    private final ImageAnalyzerManger imageAnalyzerManger;

    @Nullable
    private Function1<? super String, Unit> imageErrorCallBack;
    private boolean isFrontCamera;

    @NotNull
    private String mVideoPath;

    @NotNull
    private final Preview preview;

    @NotNull
    private final PreviewView previewView;

    @Nullable
    private Recording recording;

    /* renamed from: timer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy timer;

    @Nullable
    private VideoCapture<Recorder> videoCapture;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/life/humanaction/staisport/utils/camera/standard/CameraControl$Companion;", "", "()V", "MAX_RECORD_TIME", "", "getMAX_RECORD_TIME", "()J", "setMAX_RECORD_TIME", "(J)V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getMAX_RECORD_TIME() {
            return CameraControl.MAX_RECORD_TIME;
        }

        public final void setMAX_RECORD_TIME(long j) {
            CameraControl.MAX_RECORD_TIME = j;
        }

        private Companion() {
        }
    }

    public CameraControl(@NotNull Context context, @NotNull PreviewView previewView, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.context = context;
        this.previewView = previewView;
        this.fileName = fileName;
        this.imageAnalyzerManger = new ImageAnalyzerManger();
        this.timer = LazyKt.lazy(new Function0<AiTimer>() { // from class: com.life.humanaction.staisport.utils.camera.standard.CameraControl$timer$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AiTimer invoke() {
                return new AiTimer();
            }
        });
        this.mVideoPath = fileName;
        Preview build = new Preview.Builder().build();
        Intrinsics.checkNotNullExpressionValue(build, "Builder()\n//        .set…rotation\n        .build()");
        this.preview = build;
        this.isFrontCamera = true;
    }

    private final int aspectRatio(int width, int height) {
        double max = Math.max(width, height) / Math.min(width, height);
        return Math.abs(max - 1.3333333333333333d) <= Math.abs(max - 1.7777777777777777d) ? 0 : 1;
    }

    public static /* synthetic */ void changeCamera$default(CameraControl cameraControl, LifecycleOwner lifecycleOwner, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeCamera");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        cameraControl.changeCamera(lifecycleOwner, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AiTimer getTimer() {
        return (AiTimer) this.timer.getValue();
    }

    public static /* synthetic */ void openCamera$default(CameraControl cameraControl, LifecycleOwner lifecycleOwner, CameraSelector DEFAULT_FRONT_CAMERA, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openCamera");
        }
        if ((i & 2) != 0) {
            DEFAULT_FRONT_CAMERA = CameraSelector.DEFAULT_FRONT_CAMERA;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_FRONT_CAMERA, "DEFAULT_FRONT_CAMERA");
        }
        if ((i & 4) != 0) {
            z = true;
        }
        cameraControl.openCamera(lifecycleOwner, DEFAULT_FRONT_CAMERA, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void openCamera$lambda$1(ListenableFuture cameraProviderFuture, CameraControl this$0, LifecycleOwner lifecycleOwner, CameraSelector cameraSelector) {
        Intrinsics.checkNotNullParameter(cameraProviderFuture, "$cameraProviderFuture");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "$lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "$cameraSelector");
        ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) cameraProviderFuture.get();
        ImageCapture build = new ImageCapture.Builder().setCaptureMode(1).build();
        Intrinsics.checkNotNullExpressionValue(build, "Builder()\n              …\n                .build()");
        Recorder.Builder executor = new Recorder.Builder().setExecutor(Executors.newSingleThreadExecutor());
        Quality quality = Quality.SD;
        Recorder build2 = executor.setQualitySelector(QualitySelector.from(quality, FallbackStrategy.higherQualityThan(quality))).build();
        Intrinsics.checkNotNullExpressionValue(build2, "Builder()\n              …\n                .build()");
        this$0.videoCapture = VideoCapture.withOutput(build2);
        this$0.previewView.setScaleType(PreviewView.ScaleType.FILL_CENTER);
        this$0.previewView.setImplementationMode(PreviewView.ImplementationMode.COMPATIBLE);
        if (processCameraProvider != null) {
            try {
                processCameraProvider.unbindAll();
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (processCameraProvider != null) {
            processCameraProvider.bindToLifecycle(lifecycleOwner, cameraSelector, this$0.preview, this$0.imageAnalyzerManger.getImageAnalyzer(), build, this$0.videoCapture);
        }
        this$0.preview.setSurfaceProvider(this$0.previewView.getSurfaceProvider());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordVideo$lambda$4(final CameraControl this$0, VideoRecordEvent videoRecordEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (videoRecordEvent instanceof VideoRecordEvent.Start) {
            this$0.getTimer().start();
            this$0.getTimer().setTimestampCallback(new Function1<Long, Unit>() { // from class: com.life.humanaction.staisport.utils.camera.standard.CameraControl$recordVideo$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    invoke(l.longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(long j) {
                    AiTimer timer;
                    Recording recording;
                    if (j >= CameraControl.INSTANCE.getMAX_RECORD_TIME()) {
                        timer = CameraControl.this.getTimer();
                        timer.stop();
                        recording = CameraControl.this.recording;
                        if (recording != null) {
                            recording.stop();
                        }
                    }
                }
            });
            return;
        }
        if (!(videoRecordEvent instanceof VideoRecordEvent.Finalize)) {
            boolean z = videoRecordEvent instanceof VideoRecordEvent.Pause;
            return;
        }
        Intrinsics.checkNotNull(videoRecordEvent, "null cannot be cast to non-null type androidx.camera.video.VideoRecordEvent.Finalize");
        VideoRecordEvent.Finalize finalize = (VideoRecordEvent.Finalize) videoRecordEvent;
        Function1<? super String, Unit> function1 = this$0.imageErrorCallBack;
        if (function1 != null) {
            function1.invoke(String.valueOf(finalize.getError()));
        }
        if (finalize.getError() == 3) {
            AiSDKExtKt.log("内存不足");
            return;
        }
        if (finalize.getError() == 6) {
            AiSDKExtKt.log("编码时录制失败");
            return;
        }
        if (finalize.getError() == 5) {
            AiSDKExtKt.log("输出选项无效，录制失败。");
        } else if (finalize.getError() == 7) {
            AiSDKExtKt.log("录制失败，因为Recorder处于不可恢复的错误状态。");
        } else if (finalize.getError() == 1) {
            AiSDKExtKt.log("发生未知错误。");
        }
    }

    public final void changeCamera(@NotNull LifecycleOwner lifecycleOwner, boolean isRecordVideo) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        CameraSelector cameraSelector = this.isFrontCamera ? CameraSelector.DEFAULT_BACK_CAMERA : CameraSelector.DEFAULT_FRONT_CAMERA;
        Intrinsics.checkNotNullExpressionValue(cameraSelector, "if (isFrontCamera) Camer…ctor.DEFAULT_FRONT_CAMERA");
        openCamera(lifecycleOwner, cameraSelector, isRecordVideo);
    }

    public final int getCameraFPS() {
        return this.imageAnalyzerManger.getFps();
    }

    @Nullable
    public final Function1<String, Unit> getImageErrorCallBack() {
        return this.imageErrorCallBack;
    }

    /* renamed from: isFrontCamera, reason: from getter */
    public final boolean getIsFrontCamera() {
        return this.isFrontCamera;
    }

    public void openCamera(@NotNull final LifecycleOwner lifecycleOwner, @NotNull final CameraSelector cameraSelector, boolean isRecordVideo) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        this.isFrontCamera = Intrinsics.areEqual(cameraSelector, CameraSelector.DEFAULT_FRONT_CAMERA);
        final ListenableFuture<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(this.context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(context.applicationContext)");
        processCameraProvider.addListener(new Runnable() { // from class: w4
            @Override // java.lang.Runnable
            public final void run() {
                CameraControl.openCamera$lambda$1(ListenableFuture.this, this, lifecycleOwner, cameraSelector);
            }
        }, ContextCompat.getMainExecutor(this.context.getApplicationContext()));
    }

    public final void pauseRecord() {
        try {
            Recording recording = this.recording;
            if (recording != null) {
                recording.pause();
            }
            getTimer().pause();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public final void recordVideo() {
        if (this.videoCapture == null) {
            throw new IllegalStateException("Camera initialization failed.");
        }
        Recording recording = this.recording;
        if (recording != null) {
            if (recording != null) {
                recording.stop();
            }
            this.recording = null;
        } else {
            if (this.mVideoPath.length() == 0) {
                return;
            }
            FileOutputOptions build = new FileOutputOptions.Builder(new File(this.mVideoPath)).build();
            Intrinsics.checkNotNullExpressionValue(build, "Builder(File(mVideoPath)…D_TIME)\n        }.build()");
            VideoCapture<Recorder> videoCapture = this.videoCapture;
            Intrinsics.checkNotNull(videoCapture);
            PendingRecording prepareRecording = videoCapture.getOutput().prepareRecording(this.context, build);
            if (ContextCompat.checkSelfPermission(this.context, Permission.RECORD_AUDIO) != 0) {
                prepareRecording.withAudioEnabled();
            }
            this.recording = prepareRecording.start(ContextCompat.getMainExecutor(this.context), new Consumer() { // from class: v4
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CameraControl.recordVideo$lambda$4(CameraControl.this, (VideoRecordEvent) obj);
                }
            });
        }
    }

    public final void resumeRecord() {
        try {
            Recording recording = this.recording;
            if (recording != null) {
                recording.resume();
            }
            getTimer().start();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public final void setFrontCamera(boolean z) {
        this.isFrontCamera = z;
    }

    public final void setImageAnalyzeCallBack(@NotNull Function1<? super ImageProxy, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.imageAnalyzerManger.setImageAnalyzerCallBack(callBack);
    }

    public final void setImageErrorCallBack(@Nullable Function1<? super String, Unit> function1) {
        this.imageErrorCallBack = function1;
    }

    public final void stopImageAnalyze() {
        this.imageAnalyzerManger.stopAnalyze();
    }

    public final void stopRecord() {
        try {
            Recording recording = this.recording;
            if (recording != null) {
                recording.stop();
            }
            getTimer().stop();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }
}
