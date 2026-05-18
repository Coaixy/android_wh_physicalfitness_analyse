package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import androidx.camera.core.Camera;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.hjq.permissions.Permission;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel;
import com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u0015H\u0014J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0003J\b\u0010\u001c\u001a\u00020\u0015H\u0003J\b\u0010\u001d\u001a\u00020\u0015H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/FaceActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityMineFaceBinding;", "()V", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "imageCapture", "Landroidx/camera/core/ImageCapture;", "imageUrl", "Landroid/net/Uri;", "mediaStoreUtils", "Lcom/zjwh/android_wh_physicalfitness/utils/MediaStoreUtils;", "preview", "Landroidx/camera/core/Preview;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/FaceViewModel;", "bindCameraUseCases", "", a.c, "initView", "setGalleryThumbnail", "filename", "", "setUpCamera", "startCamera", "updateCameraUi", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFaceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/FaceActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,392:1\n298#2,2:393\n*S KotlinDebug\n*F\n+ 1 FaceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/FaceActivity\n*L\n82#1:393,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceActivity extends BaseActivity<ActivityMineFaceBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FILENAME = "yyyy-MM-dd-HH-mm-ss-SSS";

    @NotNull
    private static final String PHOTO_TYPE = "image/jpeg";
    private static final double RATIO_16_9_VALUE = 1.7777777777777777d;
    private static final double RATIO_4_3_VALUE = 1.3333333333333333d;

    @Nullable
    private Camera camera;
    private ExecutorService cameraExecutor;

    @Nullable
    private ProcessCameraProvider cameraProvider;

    @Nullable
    private ImageCapture imageCapture;

    @Nullable
    private Uri imageUrl;
    private MediaStoreUtils mediaStoreUtils;

    @Nullable
    private Preview preview;
    private volatile AndroidAopJoinPoint setUpCamera$$3d4cfb99cf4313573a240aceeb3eba52$$AndroidAOPField;
    private volatile AndroidAopJoinPoint startCamera$$3d4cfb99cf4313573a240aceeb3eba52$$AndroidAOPField;

    @NotNull
    private final FaceViewModel viewModel = new FaceViewModel();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/FaceActivity$Companion;", "", "()V", "FILENAME", "", "PHOTO_TYPE", "RATIO_16_9_VALUE", "", "RATIO_4_3_VALUE", "start", "", "context", "Landroid/content/Context;", "nickName", "faceUrl", "modelStatus", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFaceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/FaceActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,392:1\n325#2,4:393\n329#2,11:398\n340#2,2:410\n13309#3:397\n13310#3:409\n*S KotlinDebug\n*F\n+ 1 FaceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/FaceActivity$Companion\n*L\n67#1:393,4\n67#1:398,11\n67#1:410,2\n67#1:397\n67#1:409\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, @NotNull String nickName, @Nullable String faceUrl, int modelStatus);

        private Companion() {
        }
    }

    public class Invoke24937db6f9f6b4e99e40d14aaa025e7e implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public native Object invoke(Object obj, Object[] objArr);
    }

    public class Invokeeb43932cbd29de85d13712b7c097240a implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public native Object invoke(Object obj, Object[] objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void bindCameraUseCases();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setGalleryThumbnail(String filename);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setGalleryThumbnail$lambda$8$lambda$7(FaceActivity faceActivity, String str);

    /* JADX INFO: Access modifiers changed from: private */
    @Permissions(requestCode = {"用于拍摄人脸照片", "用于存储拍摄的图片"}, value = {Permission.CAMERA, Permission.READ_MEDIA_IMAGES})
    @SuppressLint({"RestrictedApi"})
    @AopKeep
    public final native void setUpCamera();

    /* JADX INFO: Access modifiers changed from: private */
    @Permissions(requestCode = {"用于拍摄人脸照片", "用于存储拍摄的图片"}, value = {Permission.CAMERA, Permission.READ_MEDIA_IMAGES})
    @AopKeep
    public final native void startCamera();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void startCamera$lambda$2(FaceActivity faceActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void startCamera$lambda$4(FaceActivity faceActivity);

    private final native void updateCameraUi();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @AopKeep
    public final native void setUpCamera$$3d4cfb99cf4313573a240aceeb3eba52$$AndroidAOP();

    @AopKeep
    public final native void startCamera$$3d4cfb99cf4313573a240aceeb3eba52$$AndroidAOP();
}
