package com.life.humanaction.staisport.utils.camera;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.OrientationEventListener;
import android.view.View;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageProxy;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.life.humanaction.staisport.interfaces.ISportCallback;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.utils.camera.CameraHelp$orientationEventListener$2;
import com.life.humanaction.staisport.utils.camera.standard.CameraControl;
import com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard;
import com.life.humanaction.staisport.utils.record.WindfallRecordManager;
import com.life.humanaction.staisport.wigth.DrawView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0010\b\u0007\u0018\u00002\u00020\u0001:\u00013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\u001cJ\"\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\u001cH\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020\u001cH\u0016J\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\bH\u0016J\u0018\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/life/humanaction/staisport/utils/camera/CameraHelp;", "Lcom/life/humanaction/staisport/utils/camera/standard/CameraHelpStandard;", "builder", "Lcom/life/humanaction/staisport/utils/camera/CameraHelp$Builder;", "(Lcom/life/humanaction/staisport/utils/camera/CameraHelp$Builder;)V", "cameraControl", "Lcom/life/humanaction/staisport/utils/camera/standard/CameraControl;", "isAngleCalibrateSuccess", "", "isComplete", "isLifecyclePause", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "mSurfaceViewOverlap", "Lcom/life/humanaction/staisport/wigth/DrawView;", "orientationEventListener", "com/life/humanaction/staisport/utils/camera/CameraHelp$orientationEventListener$2$1", "getOrientationEventListener", "()Lcom/life/humanaction/staisport/utils/camera/CameraHelp$orientationEventListener$2$1;", "orientationEventListener$delegate", "Lkotlin/Lazy;", "recordManager", "Lcom/life/humanaction/staisport/utils/record/WindfallRecordManager;", "rotation", "", "sportSDKManager", "Lcom/life/humanaction/staisport/utils/camera/AiSportSDKManager;", "angleCalibrateSuccess", "", "caretRecordManager", "recordFilePath", "", "fps", "shotView", "Landroid/view/View;", "changeCamera", "complete", "crateRecordBitmap", "Landroid/graphics/Bitmap;", "bitmap", "detection", "isShowDrawView", "isShow", "onStateChanged", "source", "event", "Landroidx/lifecycle/Lifecycle$Event;", "openCamera", "cameraSelector", "Landroidx/camera/core/CameraSelector;", "start", "Builder", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class CameraHelp implements CameraHelpStandard {

    @NotNull
    private final Builder builder;

    @NotNull
    private final CameraControl cameraControl;
    private boolean isAngleCalibrateSuccess;
    private boolean isComplete;
    private boolean isLifecyclePause;

    @NotNull
    private final LifecycleOwner lifecycleOwner;

    @NotNull
    private DrawView mSurfaceViewOverlap;

    /* renamed from: orientationEventListener$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy orientationEventListener;

    @Nullable
    private WindfallRecordManager recordManager;
    private int rotation;

    @NotNull
    private final AiSportSDKManager sportSDKManager;

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010>\u001a\u00020?R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/life/humanaction/staisport/utils/camera/CameraHelp$Builder;", "", "()V", "algorithmType", "", "getAlgorithmType", "()I", "setAlgorithmType", "(I)V", "callBack", "Lcom/life/humanaction/staisport/interfaces/ISportCallback;", "getCallBack", "()Lcom/life/humanaction/staisport/interfaces/ISportCallback;", "setCallBack", "(Lcom/life/humanaction/staisport/interfaces/ISportCallback;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "drawView", "Lcom/life/humanaction/staisport/wigth/DrawView;", "getDrawView", "()Lcom/life/humanaction/staisport/wigth/DrawView;", "setDrawView", "(Lcom/life/humanaction/staisport/wigth/DrawView;)V", "isLandscape", "", "()Z", "setLandscape", "(Z)V", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "previewView", "Landroidx/camera/view/PreviewView;", "getPreviewView", "()Landroidx/camera/view/PreviewView;", "setPreviewView", "(Landroidx/camera/view/PreviewView;)V", "recordFilePath", "", "getRecordFilePath", "()Ljava/lang/String;", "setRecordFilePath", "(Ljava/lang/String;)V", "shotView", "Landroid/view/View;", "getShotView", "()Landroid/view/View;", "setShotView", "(Landroid/view/View;)V", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "getSportEnum", "()Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "setSportEnum", "(Lcom/life/humanaction/staisport/sdk/AiSportEnum;)V", "builder", "Lcom/life/humanaction/staisport/utils/camera/CameraHelp;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private int algorithmType;
        public ISportCallback callBack;
        public Context context;

        @Nullable
        private DrawView drawView;
        private boolean isLandscape;
        public LifecycleOwner lifecycleOwner;
        public PreviewView previewView;
        public String recordFilePath;

        @Nullable
        private View shotView;
        public AiSportEnum sportEnum;

        @NotNull
        public final CameraHelp builder() {
            return new CameraHelp(this);
        }

        public final int getAlgorithmType() {
            return this.algorithmType;
        }

        @NotNull
        public final ISportCallback getCallBack() {
            ISportCallback iSportCallback = this.callBack;
            if (iSportCallback != null) {
                return iSportCallback;
            }
            Intrinsics.throwUninitializedPropertyAccessException("callBack");
            return null;
        }

        @NotNull
        public final Context getContext() {
            Context context = this.context;
            if (context != null) {
                return context;
            }
            Intrinsics.throwUninitializedPropertyAccessException("context");
            return null;
        }

        @Nullable
        public final DrawView getDrawView() {
            return this.drawView;
        }

        @NotNull
        public final LifecycleOwner getLifecycleOwner() {
            LifecycleOwner lifecycleOwner = this.lifecycleOwner;
            if (lifecycleOwner != null) {
                return lifecycleOwner;
            }
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            return null;
        }

        @NotNull
        public final PreviewView getPreviewView() {
            PreviewView previewView = this.previewView;
            if (previewView != null) {
                return previewView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("previewView");
            return null;
        }

        @NotNull
        public final String getRecordFilePath() {
            String str = this.recordFilePath;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("recordFilePath");
            return null;
        }

        @Nullable
        public final View getShotView() {
            return this.shotView;
        }

        @NotNull
        public final AiSportEnum getSportEnum() {
            AiSportEnum aiSportEnum = this.sportEnum;
            if (aiSportEnum != null) {
                return aiSportEnum;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sportEnum");
            return null;
        }

        /* renamed from: isLandscape, reason: from getter */
        public final boolean getIsLandscape() {
            return this.isLandscape;
        }

        public final void setAlgorithmType(int i) {
            this.algorithmType = i;
        }

        public final void setCallBack(@NotNull ISportCallback iSportCallback) {
            Intrinsics.checkNotNullParameter(iSportCallback, "<set-?>");
            this.callBack = iSportCallback;
        }

        public final void setContext(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        public final void setDrawView(@Nullable DrawView drawView) {
            this.drawView = drawView;
        }

        public final void setLandscape(boolean z) {
            this.isLandscape = z;
        }

        public final void setLifecycleOwner(@NotNull LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<set-?>");
            this.lifecycleOwner = lifecycleOwner;
        }

        public final void setPreviewView(@NotNull PreviewView previewView) {
            Intrinsics.checkNotNullParameter(previewView, "<set-?>");
            this.previewView = previewView;
        }

        public final void setRecordFilePath(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.recordFilePath = str;
        }

        public final void setShotView(@Nullable View view) {
            this.shotView = view;
        }

        public final void setSportEnum(@NotNull AiSportEnum aiSportEnum) {
            Intrinsics.checkNotNullParameter(aiSportEnum, "<set-?>");
            this.sportEnum = aiSportEnum;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CameraHelp(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.lifecycleOwner = builder.getLifecycleOwner();
        CameraControl cameraControl = new CameraControl(builder.getContext(), builder.getPreviewView(), builder.getRecordFilePath());
        this.cameraControl = cameraControl;
        this.sportSDKManager = new AiSportSDKManager(builder);
        DrawView drawView = builder.getDrawView();
        Intrinsics.checkNotNull(drawView);
        this.mSurfaceViewOverlap = drawView;
        cameraControl.setImageAnalyzeCallBack(new Function1<ImageProxy, Unit>() { // from class: com.life.humanaction.staisport.utils.camera.CameraHelp.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageProxy imageProxy) {
                invoke2(imageProxy);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ImageProxy it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (CameraHelp.this.isComplete) {
                    return;
                }
                if (CameraHelp.this.isLifecyclePause) {
                    CameraHelp.this.sportSDKManager.timerPause();
                } else if (CameraHelp.this.isAngleCalibrateSuccess) {
                    CameraHelp.this.sportSDKManager.analyzerImage(CameraHelp.this.builder.getContext(), it, it.getWidth(), it.getHeight(), CameraHelp.this.cameraControl.getIsFrontCamera(), CameraHelp.this.mSurfaceViewOverlap, CameraHelp.this.rotation, CameraHelp.this.builder.getIsLandscape());
                }
            }
        });
        this.orientationEventListener = LazyKt.lazy(new Function0<CameraHelp$orientationEventListener$2.AnonymousClass1>() { // from class: com.life.humanaction.staisport.utils.camera.CameraHelp$orientationEventListener$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r1v0, types: [com.life.humanaction.staisport.utils.camera.CameraHelp$orientationEventListener$2$1] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AnonymousClass1 invoke() {
                Context context = CameraHelp.this.builder.getContext();
                final CameraHelp cameraHelp = CameraHelp.this;
                return new OrientationEventListener(context) { // from class: com.life.humanaction.staisport.utils.camera.CameraHelp$orientationEventListener$2.1
                    @Override // android.view.OrientationEventListener
                    public void onOrientationChanged(int orientation) {
                        if (orientation == -1) {
                            return;
                        }
                        if (45 <= orientation && orientation < 135) {
                            CameraHelp.this.rotation = 180;
                            return;
                        }
                        if (135 <= orientation && orientation < 225) {
                            CameraHelp.this.rotation = 270;
                        } else if (225 > orientation || orientation >= 315) {
                            CameraHelp.this.rotation = 0;
                        } else {
                            CameraHelp.this.rotation = 90;
                        }
                    }
                };
            }
        });
    }

    private final void caretRecordManager(String recordFilePath, int fps, View shotView) {
    }

    private final Bitmap crateRecordBitmap(Bitmap bitmap) {
        if (this.builder.getIsLandscape()) {
            int width = (bitmap.getWidth() * 9) / 16;
            int height = (bitmap.getHeight() - width) / 2;
            Matrix matrix = new Matrix();
            if (this.cameraControl.getIsFrontCamera()) {
                matrix.setScale(-1.0f, 1.0f);
            }
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, height, bitmap.getWidth(), width, matrix, false);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "{\n            val newHei…e\n            )\n        }");
            return createBitmap;
        }
        int height2 = (bitmap.getHeight() * 9) / 16;
        int width2 = (bitmap.getWidth() - height2) / 2;
        Matrix matrix2 = new Matrix();
        if (this.cameraControl.getIsFrontCamera()) {
            matrix2.setScale(-1.0f, 1.0f);
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(bitmap, width2, 0, height2, bitmap.getHeight(), matrix2, false);
        Intrinsics.checkNotNullExpressionValue(createBitmap2, "{\n            val newWid…e\n            )\n        }");
        return createBitmap2;
    }

    private final CameraHelp$orientationEventListener$2.AnonymousClass1 getOrientationEventListener() {
        return (CameraHelp$orientationEventListener$2.AnonymousClass1) this.orientationEventListener.getValue();
    }

    public final void angleCalibrateSuccess() {
        this.isAngleCalibrateSuccess = true;
    }

    @Override // com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard
    public void changeCamera() {
        CameraControl.changeCamera$default(this.cameraControl, this.lifecycleOwner, false, 2, null);
    }

    @Override // com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard
    public void complete() {
        this.isComplete = true;
        this.sportSDKManager.release();
        this.cameraControl.stopRecord();
    }

    @Override // com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard
    public void detection() {
        this.sportSDKManager.detection();
    }

    @Override // com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard
    public void isShowDrawView(boolean isShow) {
        this.sportSDKManager.isShowDrawView(isShow);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            this.isLifecyclePause = true;
            this.cameraControl.pauseRecord();
            return;
        }
        if (i == 2) {
            this.isLifecyclePause = false;
            this.cameraControl.resumeRecord();
            getOrientationEventListener().enable();
        } else {
            if (i != 3) {
                return;
            }
            this.sportSDKManager.release();
            this.cameraControl.stopImageAnalyze();
            this.cameraControl.stopRecord();
            getOrientationEventListener().disable();
        }
    }

    @Override // com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard
    public void openCamera(@NotNull CameraSelector cameraSelector) {
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        CameraControl.openCamera$default(this.cameraControl, this.lifecycleOwner, cameraSelector, false, 4, null);
    }

    @Override // com.life.humanaction.staisport.utils.camera.standard.CameraHelpStandard
    public void start() {
        this.sportSDKManager.start();
        this.cameraControl.recordVideo();
    }
}
