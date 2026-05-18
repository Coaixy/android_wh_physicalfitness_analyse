package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Vibrator;
import android.view.KeyEvent;
import androidx.camera.core.Camera;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.hjq.bar.TitleBar;
import com.hjq.permissions.Permission;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import com.zjwh.android_wh_physicalfitness.entity.sport.FaceContractBean;
import com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils;
import com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 i2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002ijB\u0005¢\u0006\u0002\u0010\u0003J\b\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u000204H\u0002J\b\u00106\u001a\u000204H\u0002J\b\u00107\u001a\u000204H\u0002J\u0018\u00108\u001a\u0002042\u0006\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0017H\u0002J\b\u0010;\u001a\u000204H\u0002J\u0010\u0010<\u001a\u0002042\u0006\u0010=\u001a\u00020>H\u0002J\b\u0010?\u001a\u000204H\u0002J\u0012\u0010@\u001a\u0004\u0018\u00010>2\u0006\u0010A\u001a\u00020\u001fH\u0002J\u0012\u0010B\u001a\u0002042\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\b\u0010E\u001a\u000204H\u0002J\b\u0010F\u001a\u000204H\u0014J\b\u0010G\u001a\u000204H\u0014J\b\u0010H\u001a\u00020\tH\u0002J\b\u0010I\u001a\u000204H\u0002J\b\u0010J\u001a\u000204H\u0002J\b\u0010K\u001a\u000204H\u0014J\u001a\u0010L\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u00172\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u0012\u0010P\u001a\u0002042\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\b\u0010S\u001a\u000204H\u0014J\b\u0010T\u001a\u000204H\u0002J\u0012\u0010U\u001a\u0002042\b\b\u0002\u0010V\u001a\u00020\tH\u0002J\u0012\u0010W\u001a\u0002042\b\b\u0002\u0010V\u001a\u00020\tH\u0002J\b\u0010X\u001a\u000204H\u0002J\b\u0010Y\u001a\u000204H\u0002J\b\u0010Z\u001a\u000204H\u0002J\u0010\u0010[\u001a\u0002042\u0006\u0010\\\u001a\u00020\u000fH\u0002J\b\u0010]\u001a\u000204H\u0003J\b\u0010^\u001a\u000204H\u0002J\b\u0010_\u001a\u000204H\u0002J\b\u0010`\u001a\u000204H\u0002J\b\u0010a\u001a\u000204H\u0003J\b\u0010b\u001a\u000204H\u0002J\b\u0010c\u001a\u000204H\u0002J\b\u0010d\u001a\u000204H\u0002J\b\u0010e\u001a\u000204H\u0002J\b\u0010f\u001a\u000204H\u0002J\b\u0010g\u001a\u000204H\u0002J\b\u0010h\u001a\u000204H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityMineFaceBinding;", "()V", "alipayCertifyPollJob", "Lkotlinx/coroutines/Job;", "alipayCertifyQueryDialogBuilder", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/AlipayFaceCertifyQueryDialog$Builder;", "alipayFaceEnable", "", "alipayPreRunPollTimeoutJob", "alipayRunCertifyDeadlineElapsed", "", "alipayRunCertifyDialogShownAtElapsed", "alipayUuid", "", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "checkValidTime", "", "faceContractCount", "faceTimeJob", "finishTimeJob", "finishTimeTime", "imageCapture", "Landroidx/camera/core/ImageCapture;", "imageUrl", "Landroid/net/Uri;", "isCheckStatus", "isCloseActivity", "isNetworkAvailable", "isShowDialog", "isTimerRunning", "isUsingAlipayFace", "lastFailureReason", "lastFailureUrl", "mediaStoreUtils", "Lcom/zjwh/android_wh_physicalfitness/utils/MediaStoreUtils;", "preview", "Landroidx/camera/core/Preview;", "remainingTime", "runAlipayCertifySessionActive", "runAlipayCertifySuccessScheduled", "status", "vibrator", "Landroid/os/Vibrator;", "waitingForAlipayResult", "applyAlipayCertifySuccessAfterQuery", "", "beginRunMidSportAlipayCertifyQuery", "bindCameraUseCases", "cancelAlipayPreRunPollTimeout", "contractFailed", "message", "code", "dismissAlipayCertifyQueryDialog", "faceContract", "tempFile", "Ljava/io/File;", "getNetState", "handleContentUri", ContentProviderManager.PROVIDER_URI, "handleFaceContractResult", "result", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/FaceContractBean;", "handleMaxFailuresReached", a.c, "initView", "isPreRunFaceVerification", "jumpToAlipay", "launchRunAlipayCertifyRequest", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onLeftClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "onResume", "pauseFaceTimer", "queryAlipayFaceResult", "showLoading", "queryAlipayFaceResultLegacy", "runCertifyEndWithPhotoFallback", "runCertifySuccessDismissAndContinue", "scheduleAlipayPreRunPollTimeoutIfNeeded", "setGalleryThumbnail", "filename", "setUpCamera", "showAlipayCertifyQueryDialog", "showAlipayChoiceDialog", "showAlipayReturnDialog", "startCamera", "startCameraFlow", "startFaceTimer", "startFinishTime", "startVibration", "stopFaceTimer", "stopVibration", "updateTimerDisplay", "Companion", "OnFaceContractListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFaceContractActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceContractActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1457:1\n277#2,2:1458\n277#2,2:1460\n256#2,2:1462\n256#2,2:1464\n256#2,2:1467\n256#2,2:1469\n256#2,2:1471\n256#2,2:1473\n256#2,2:1475\n256#2,2:1477\n256#2,2:1479\n256#2,2:1481\n29#3:1466\n*S KotlinDebug\n*F\n+ 1 FaceContractActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity\n*L\n311#1:1458,2\n312#1:1460,2\n424#1:1462,2\n425#1:1464,2\n795#1:1467,2\n796#1:1469,2\n803#1:1471,2\n1003#1:1473,2\n1004#1:1475,2\n1022#1:1477,2\n1023#1:1479,2\n1137#1:1481,2\n463#1:1466\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity extends BaseActivity<ActivityMineFaceBinding> {
    private static final long ALIPAY_CERTIFY_POLL_INTERVAL_MS = 3000;
    private static final int ALIPAY_CERTIFY_QUERY_TERMINAL_CODE = 11307;
    private static final long ALIPAY_PRE_RUN_POLL_TIMEOUT_SEC = 30;
    private static final long ALIPAY_RUN_CERTIFY_MIN_DIALOG_MS = 1500;
    private static final long ALIPAY_RUN_CERTIFY_TIMEOUT_MS = 10000;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FILENAME = "yyyy-MM-dd-HH-mm-ss-SSS";

    @NotNull
    private static final String PHOTO_TYPE = "image/jpeg";

    @Nullable
    private Job alipayCertifyPollJob;

    @Nullable
    private AlipayFaceCertifyQueryDialog.Builder alipayCertifyQueryDialogBuilder;
    private boolean alipayFaceEnable;

    @Nullable
    private Job alipayPreRunPollTimeoutJob;
    private long alipayRunCertifyDeadlineElapsed;
    private long alipayRunCertifyDialogShownAtElapsed;

    @Nullable
    private Camera camera;
    private ExecutorService cameraExecutor;

    @Nullable
    private ProcessCameraProvider cameraProvider;
    private int checkValidTime;

    @Nullable
    private Job faceTimeJob;

    @Nullable
    private Job finishTimeJob;

    @Nullable
    private ImageCapture imageCapture;

    @Nullable
    private Uri imageUrl;
    private boolean isCheckStatus;
    private boolean isShowDialog;
    private boolean isTimerRunning;
    private boolean isUsingAlipayFace;
    private int lastFailureReason;
    private MediaStoreUtils mediaStoreUtils;

    @Nullable
    private Preview preview;
    private int remainingTime;
    private boolean runAlipayCertifySessionActive;
    private boolean runAlipayCertifySuccessScheduled;
    private volatile AndroidAopJoinPoint setUpCamera$$a3df286caa7fc907096b30b1a66c7c30$$AndroidAOPField;
    private volatile AndroidAopJoinPoint startCamera$$a3df286caa7fc907096b30b1a66c7c30$$AndroidAOPField;
    private int status;

    @Nullable
    private Vibrator vibrator;
    private boolean waitingForAlipayResult;
    private int faceContractCount = 1;
    private boolean isNetworkAvailable = true;
    private int finishTimeTime = 3;
    private boolean isCloseActivity = true;

    @Nullable
    private String lastFailureUrl = "";

    @NotNull
    private String alipayUuid = "";

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017JJ\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$Companion;", "", "()V", "ALIPAY_CERTIFY_POLL_INTERVAL_MS", "", "ALIPAY_CERTIFY_QUERY_TERMINAL_CODE", "", "ALIPAY_PRE_RUN_POLL_TIMEOUT_SEC", "ALIPAY_RUN_CERTIFY_MIN_DIALOG_MS", "ALIPAY_RUN_CERTIFY_TIMEOUT_MS", "FILENAME", "", "PHOTO_TYPE", "start", "", "context", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "status", "checkValidTime", "isShowDialog", "", "isCloseActivity", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$OnFaceContractListener;", "message", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, BaseActivity baseActivity, int i, int i2, boolean z, boolean z2, OnFaceContractListener onFaceContractListener, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i3 & 16) != 0) {
                z2 = true;
            }
            boolean z4 = z2;
            if ((i3 & 32) != 0) {
                onFaceContractListener = null;
            }
            companion.start(baseActivity, i, i2, z3, z4, onFaceContractListener);
        }

        public final native void start(@NotNull BaseActivity<?> context, int status, int checkValidTime, @NotNull String message, boolean isShowDialog, boolean isCloseActivity, @Nullable OnFaceContractListener listener);

        public final native void start(@NotNull BaseActivity<?> context, int status, int checkValidTime, boolean isShowDialog, boolean isCloseActivity, @Nullable OnFaceContractListener listener);

        private Companion() {
        }
    }

    public class Invoke57205dda3c0f15cfd9023d2540b998b5 implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public native Object invoke(Object obj, Object[] objArr);
    }

    public class Invokef96f5e6612a61923b611e30a4d12b767 implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public native Object invoke(Object obj, Object[] objArr);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J6\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J0\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016JJ\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$OnFaceContractListener;", "", "onContinue", "", "imageUrl", "", "checkStatus", "", "isContinue", "failureReason", "", "serverCheckStatus", "isAlipayFaceVerify", "alipayUuid", "onError", "onNetworkError", "onSuccess", "isFinish", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnFaceContractListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static native void onContinue(@NotNull OnFaceContractListener onFaceContractListener, @NotNull String str, boolean z, boolean z2, int i, boolean z3, boolean z4, @Nullable String str2);

            public static /* synthetic */ void onContinue$default(OnFaceContractListener onFaceContractListener, String str, boolean z, boolean z2, int i, boolean z3, boolean z4, String str2, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onContinue");
                }
                onFaceContractListener.onContinue(str, z, z2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? true : z3, z4, (i2 & 64) != 0 ? "" : str2);
            }

            public static void onError(@NotNull OnFaceContractListener onFaceContractListener, boolean z, int i, boolean z2, boolean z3, @Nullable String str) {
            }

            public static /* synthetic */ void onError$default(OnFaceContractListener onFaceContractListener, boolean z, int i, boolean z2, boolean z3, String str, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
                }
                if ((i2 & 4) != 0) {
                    z2 = false;
                }
                boolean z4 = z2;
                if ((i2 & 16) != 0) {
                    str = "";
                }
                onFaceContractListener.onError(z, i, z4, z3, str);
            }

            public static void onNetworkError(@NotNull OnFaceContractListener onFaceContractListener, int i, boolean z, boolean z2, @Nullable String str) {
            }

            public static /* synthetic */ void onNetworkError$default(OnFaceContractListener onFaceContractListener, int i, boolean z, boolean z2, String str, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNetworkError");
                }
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                if ((i2 & 2) != 0) {
                    z = false;
                }
                if ((i2 & 8) != 0) {
                    str = "";
                }
                onFaceContractListener.onNetworkError(i, z, z2, str);
            }

            public static /* synthetic */ void onSuccess$default(OnFaceContractListener onFaceContractListener, String str, boolean z, boolean z2, int i, boolean z3, boolean z4, String str2, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
                }
                onFaceContractListener.onSuccess(str, z, z2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? true : z3, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? "" : str2);
            }
        }

        void onContinue(@NotNull String imageUrl, boolean checkStatus, boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid);

        void onError(boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid);

        void onNetworkError(int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid);

        void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void applyAlipayCertifySuccessAfterQuery();

    private final native void beginRunMidSportAlipayCertifyQuery();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void bindCameraUseCases();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void cancelAlipayPreRunPollTimeout();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void contractFailed(String message, int code);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void dismissAlipayCertifyQueryDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void faceContract(File tempFile);

    private final native void getNetState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native File handleContentUri(Uri uri);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void handleFaceContractResult(FaceContractBean result);

    private final native void handleMaxFailuresReached();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void handleMaxFailuresReached$lambda$4(FaceContractActivity faceContractActivity);

    private final native boolean isPreRunFaceVerification();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void jumpToAlipay();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void launchRunAlipayCertifyRequest();

    private final native void pauseFaceTimer();

    private final native void queryAlipayFaceResult(boolean showLoading);

    public static /* synthetic */ void queryAlipayFaceResult$default(FaceContractActivity faceContractActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        faceContractActivity.queryAlipayFaceResult(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void queryAlipayFaceResultLegacy(boolean showLoading);

    public static /* synthetic */ void queryAlipayFaceResultLegacy$default(FaceContractActivity faceContractActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        faceContractActivity.queryAlipayFaceResultLegacy(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void runCertifyEndWithPhotoFallback();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void runCertifySuccessDismissAndContinue();

    private final native void scheduleAlipayPreRunPollTimeoutIfNeeded();

    private final native void setGalleryThumbnail(String filename);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setGalleryThumbnail$lambda$6$lambda$5(FaceContractActivity faceContractActivity, String str);

    @Permissions(requestCode = {"用于拍摄人脸照片", "用于存储拍摄的图片"}, value = {Permission.CAMERA, Permission.READ_MEDIA_IMAGES})
    @SuppressLint({"RestrictedApi"})
    @AopKeep
    private final native void setUpCamera();

    private final native void showAlipayCertifyQueryDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showAlipayChoiceDialog();

    private final native void showAlipayReturnDialog();

    /* JADX INFO: Access modifiers changed from: private */
    @Permissions(requestCode = {"用于拍摄人脸照片", "用于存储拍摄的图片"}, value = {Permission.CAMERA, Permission.READ_MEDIA_IMAGES})
    @AopKeep
    public final native void startCamera();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void startCameraFlow();

    private final native void startFaceTimer();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void startFinishTime();

    private final native void startVibration();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void stopFaceTimer();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void stopVibration();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateTimerDisplay();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int keyCode, @Nullable KeyEvent event);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onLeftClick(@Nullable TitleBar titleBar);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @AopKeep
    public final native void setUpCamera$$a3df286caa7fc907096b30b1a66c7c30$$AndroidAOP();

    @AopKeep
    public final native void startCamera$$a3df286caa7fc907096b30b1a66c7c30$$AndroidAOP();
}
