package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiCameraParamSealed;
import com.zjwh.android_wh_physicalfitness.entity.ai.CertificateEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiCameraViewModel;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\u000fJ\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0010J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiCameraViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "aiCertificate", "", "getAiCertificate", "()Ljava/lang/String;", "setAiCertificate", "(Ljava/lang/String;)V", "addVideoToGallery", "", "context", "Landroid/content/Context;", "videoPath", "onComplete", "Lkotlin/Function1;", "", "checkLicense", "crateAiSportSealed", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "aiSportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "paramSealed", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;", "saveToGallery", "createVideoInGallery", "createVideoPath", "fallbackPath", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiCameraViewModel extends ViewModel {

    @Nullable
    private String aiCertificate = "";

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addVideoToGallery$default(AiCameraViewModel aiCameraViewModel, Context context, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        aiCameraViewModel.addVideoToGallery(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addVideoToGallery$lambda$1(Function1 function1, String str, Uri uri) {
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public static /* synthetic */ AiSportSealed crateAiSportSealed$default(AiCameraViewModel aiCameraViewModel, AiSportEnum aiSportEnum, AiCameraParamSealed aiCameraParamSealed, Context context, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return aiCameraViewModel.crateAiSportSealed(aiSportEnum, aiCameraParamSealed, context, z);
    }

    private final String createVideoInGallery(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 29 ? new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "运动世界") : new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "运动世界");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath() + "/" + System.currentTimeMillis() + ".mp4";
        } catch (Exception e) {
            e.printStackTrace();
            return fallbackPath();
        }
    }

    private final String createVideoPath(Context context, boolean saveToGallery) {
        if (saveToGallery) {
            return createVideoInGallery(context);
        }
        return MyApplication.INSTANCE.getMInstance().getCacheDir() + "/" + System.currentTimeMillis() + ".mp4";
    }

    public static /* synthetic */ String createVideoPath$default(AiCameraViewModel aiCameraViewModel, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return aiCameraViewModel.createVideoPath(context, z);
    }

    private final String fallbackPath() {
        return MyApplication.INSTANCE.getMInstance().getCacheDir() + "/" + System.currentTimeMillis() + ".mp4";
    }

    public final void addVideoToGallery(@NotNull Context context, @NotNull String videoPath, @Nullable final Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        try {
            File file = new File(videoPath);
            if (!file.exists()) {
                if (onComplete != null) {
                    onComplete.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT < 29) {
                MediaScannerConnection.scanFile(context, new String[]{videoPath}, new String[]{"video/mp4"}, new MediaScannerConnection.OnScanCompletedListener() { // from class: oo0ooO
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str, Uri uri) {
                        AiCameraViewModel.addVideoToGallery$lambda$1(Function1.this, str, uri);
                    }
                });
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", file.getName());
            contentValues.put("mime_type", "video/mp4");
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES + "/运动世界");
            contentValues.put("_data", videoPath);
            Uri insert = context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (onComplete != null) {
                onComplete.invoke(Boolean.valueOf(insert != null));
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (onComplete != null) {
                onComplete.invoke(Boolean.FALSE);
            }
        }
    }

    public final void checkLicense(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AiCertificateUtils aiCertificateUtils = AiCertificateUtils.INSTANCE;
        File certificateDir = aiCertificateUtils.getCertificateDir(context);
        String absolutePath = certificateDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        if (aiCertificateUtils.isExpired(absolutePath)) {
            FlowKt.launchIn(CommonApiManager.INSTANCE.upDateAiCertificate(new HttpCallback<CertificateEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiCameraViewModel$checkLicense$1
                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onError(int code, @Nullable String message, @Nullable String data) {
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onFinished() {
                    HttpCallback.DefaultImpls.onFinished(this);
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onSuccess(@Nullable CertificateEntity result) {
                    if (result != null) {
                        AiCameraViewModel aiCameraViewModel = AiCameraViewModel.this;
                        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(aiCameraViewModel), null, null, new AiCameraViewModel$checkLicense$1$onSuccess$1$1(aiCameraViewModel, result, context, null), 3, null);
                    }
                }
            }), ViewModelKt.getViewModelScope(this));
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AiCameraViewModel$checkLicense$2(this, certificateDir, null), 3, null);
        }
    }

    @NotNull
    public final AiSportSealed crateAiSportSealed(@NotNull AiSportEnum aiSportEnum, @NotNull AiCameraParamSealed paramSealed, @NotNull Context context, boolean saveToGallery) {
        Intrinsics.checkNotNullParameter(aiSportEnum, "aiSportEnum");
        Intrinsics.checkNotNullParameter(paramSealed, "paramSealed");
        Intrinsics.checkNotNullParameter(context, "context");
        String createVideoPath = createVideoPath(context, saveToGallery);
        if (paramSealed instanceof AiCameraParamSealed.Count) {
            return new AiSportSealed.Count(((AiCameraParamSealed.Count) paramSealed).getTargetCount(), aiSportEnum, createVideoPath, paramSealed.getIsFree(), 1, !paramSealed.getIsFree(), 0L, 0, "", 64, null);
        }
        if (paramSealed instanceof AiCameraParamSealed.Timer) {
            return new AiSportSealed.Timer(((AiCameraParamSealed.Timer) paramSealed).getTargetTimestamp(), aiSportEnum, createVideoPath, paramSealed.getIsFree(), 1, !paramSealed.getIsFree(), 0L, 0, "", 64, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final String getAiCertificate() {
        return this.aiCertificate;
    }

    public final void setAiCertificate(@Nullable String str) {
        this.aiCertificate = str;
    }
}
