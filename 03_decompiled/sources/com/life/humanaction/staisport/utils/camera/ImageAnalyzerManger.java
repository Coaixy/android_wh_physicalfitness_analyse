package com.life.humanaction.staisport.utils.camera;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0016H\u0016J\b\u0010 \u001a\u00020\u0017H\u0002J\u0006\u0010!\u001a\u00020\u000bJ\u0006\u0010\"\u001a\u00020\u0017R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/life/humanaction/staisport/utils/camera/ImageAnalyzerManger;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "()V", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getCameraExecutor", "()Ljava/util/concurrent/ExecutorService;", "cameraExecutor$delegate", "Lkotlin/Lazy;", "fps", "", "fpsArray", "", "fpsIndex", "imageAnalyzer", "Landroidx/camera/core/ImageAnalysis;", "getImageAnalyzer", "()Landroidx/camera/core/ImageAnalysis;", "imageAnalyzer$delegate", "imageAnalyzerCallBack", "Lkotlin/Function1;", "Landroidx/camera/core/ImageProxy;", "", "getImageAnalyzerCallBack", "()Lkotlin/jvm/functions/Function1;", "setImageAnalyzerCallBack", "(Lkotlin/jvm/functions/Function1;)V", "loadFirstFrameTime", "", "analyze", "image", "calculateFPS", "getFPS", "stopAnalyze", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageAnalyzerManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageAnalyzerManger.kt\ncom/life/humanaction/staisport/utils/camera/ImageAnalyzerManger\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,75:1\n13600#2,2:76\n*S KotlinDebug\n*F\n+ 1 ImageAnalyzerManger.kt\ncom/life/humanaction/staisport/utils/camera/ImageAnalyzerManger\n*L\n67#1:76,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ImageAnalyzerManger implements ImageAnalysis.Analyzer {
    private int fps;
    private int fpsIndex;

    @Nullable
    private Function1<? super ImageProxy, Unit> imageAnalyzerCallBack;
    private long loadFirstFrameTime;

    /* renamed from: cameraExecutor$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cameraExecutor = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.life.humanaction.staisport.utils.camera.ImageAnalyzerManger$cameraExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });

    /* renamed from: imageAnalyzer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imageAnalyzer = LazyKt.lazy(new Function0<ImageAnalysis>() { // from class: com.life.humanaction.staisport.utils.camera.ImageAnalyzerManger$imageAnalyzer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageAnalysis invoke() {
            ExecutorService cameraExecutor;
            ImageAnalysis build = new ImageAnalysis.Builder().setBackpressureStrategy(0).setOutputImageFormat(1).build();
            ImageAnalyzerManger imageAnalyzerManger = ImageAnalyzerManger.this;
            cameraExecutor = imageAnalyzerManger.getCameraExecutor();
            build.setAnalyzer(cameraExecutor, imageAnalyzerManger);
            return build;
        }
    });

    @NotNull
    private final int[] fpsArray = new int[10];

    private final void calculateFPS() {
        if (this.loadFirstFrameTime == 0) {
            this.loadFirstFrameTime = System.currentTimeMillis();
            return;
        }
        long currentTimeMillis = 1000 / (System.currentTimeMillis() - this.loadFirstFrameTime);
        int[] iArr = this.fpsArray;
        int i = this.fpsIndex;
        iArr[i] = (int) currentTimeMillis;
        this.fpsIndex = i + 1;
        this.loadFirstFrameTime = System.currentTimeMillis();
        int[] iArr2 = this.fpsArray;
        if (iArr2[iArr2.length - 1] != 0) {
            int i2 = 0;
            for (int i3 : iArr2) {
                i2 += i3;
            }
            this.fps = i2 / this.fpsArray.length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService getCameraExecutor() {
        return (ExecutorService) this.cameraExecutor.getValue();
    }

    @Override // androidx.camera.core.ImageAnalysis.Analyzer
    public void analyze(@NotNull ImageProxy image) {
        Intrinsics.checkNotNullParameter(image, "image");
        if (this.fps <= 0) {
            calculateFPS();
        } else {
            Function1<? super ImageProxy, Unit> function1 = this.imageAnalyzerCallBack;
            if (function1 != null) {
                function1.invoke(image);
            }
        }
        image.close();
    }

    /* renamed from: getFPS, reason: from getter */
    public final int getFps() {
        return this.fps;
    }

    @NotNull
    public final ImageAnalysis getImageAnalyzer() {
        return (ImageAnalysis) this.imageAnalyzer.getValue();
    }

    @Nullable
    public final Function1<ImageProxy, Unit> getImageAnalyzerCallBack() {
        return this.imageAnalyzerCallBack;
    }

    public final void setImageAnalyzerCallBack(@Nullable Function1<? super ImageProxy, Unit> function1) {
        this.imageAnalyzerCallBack = function1;
    }

    public final void stopAnalyze() {
        getCameraExecutor().shutdown();
    }
}
