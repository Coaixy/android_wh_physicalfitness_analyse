package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.animation.Animator;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExerciseRunBinding;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.VideoListBean;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.RecordOperateEvt;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import com.zjwh.android_wh_physicalfitness.view.dialog.CusDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 w2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001wB\u0005¢\u0006\u0002\u0010\u0007J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020#H\u0016J\u0012\u0010/\u001a\u00020#2\b\u00100\u001a\u0004\u0018\u000101H\u0007J\b\u00102\u001a\u00020#H\u0016J\b\u00103\u001a\u00020#H\u0014J\b\u00104\u001a\u00020#H\u0002J\b\u00105\u001a\u00020#H\u0014J\"\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020*2\u0006\u00108\u001a\u00020*2\b\u00109\u001a\u0004\u0018\u00010%H\u0014J\u0010\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020#H\u0014J\u001a\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020*2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\u0012\u0010C\u001a\u00020#2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\b\u0010F\u001a\u00020#H\u0014J\u001a\u0010G\u001a\u00020#2\b\u0010D\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020#H\u0014J\u0010\u0010L\u001a\u00020#2\u0006\u0010M\u001a\u00020NH\u0014J\b\u0010O\u001a\u00020#H\u0002J\b\u0010P\u001a\u00020#H\u0016J\u0010\u0010Q\u001a\u00020#2\u0006\u0010R\u001a\u00020?H\u0002J \u0010S\u001a\u00020#2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020XH\u0016J\u001c\u0010Y\u001a\u00020#2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010]\u001a\u00020*J\b\u0010^\u001a\u00020#H\u0016J\u0010\u0010_\u001a\u00020#2\u0006\u0010V\u001a\u00020UH\u0016J\b\u0010`\u001a\u00020#H\u0016J\b\u0010a\u001a\u00020#H\u0016J\u0010\u0010b\u001a\u00020#2\u0006\u0010V\u001a\u00020UH\u0016J\u0010\u0010c\u001a\u00020#2\u0006\u0010V\u001a\u00020UH\u0016J\u0010\u0010d\u001a\u00020#2\u0006\u0010V\u001a\u00020UH\u0016J\b\u0010e\u001a\u00020#H\u0016J\u0006\u0010f\u001a\u00020#J\b\u0010g\u001a\u00020#H\u0002J\u001c\u0010h\u001a\u00020#2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010]\u001a\u00020*J\b\u0010i\u001a\u00020#H\u0016J\b\u0010j\u001a\u00020#H\u0002J\b\u0010k\u001a\u00020#H\u0002J\b\u0010l\u001a\u00020#H\u0002J\u0010\u0010m\u001a\u00020#2\u0006\u0010&\u001a\u00020'H\u0016J,\u0010n\u001a\u00020#2\u0006\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010U2\b\u0010o\u001a\u0004\u0018\u00010p2\u0006\u0010q\u001a\u00020-H\u0016J\b\u0010r\u001a\u00020#H\u0016J\u0012\u0010r\u001a\u00020#2\b\u0010s\u001a\u0004\u0018\u00010tH\u0016J\u0010\u0010u\u001a\u00020#2\u0006\u0010v\u001a\u00020*H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0018\u00010 R\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006x"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExerciseRunBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnClickListener;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnProgressListener;", "()V", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "mNetworkTimeDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract$IPresenter;", "mSavePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IPresenter;", "mStepAnim", "Landroid/animation/Animator;", "mTimeAnim", "mTimeDownDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/CusDialog$Builder;", "mTimeDownHandler", "Landroid/os/Handler;", "mTimeDownRunnable", "Ljava/lang/Runnable;", "mVibratorManage", "Lcom/zjwh/android_wh_physicalfitness/othe/VibratorManage;", "mVideoListFragment", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListFragment;", "mVideoPlayFragment", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoPlayFragment;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "bindLocService", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "locationConn", "Landroid/content/ServiceConnection;", "changeStep", "step", "", "changeTime", CrashHianalyticsData.TIME, "", "finish", "handlePunchOperate", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/RecordOperateEvt;", "hideKeepOnBtn", a.c, "initDevice", "initView", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "onOperateClick", "view", "Landroid/view/View;", "onPause", "onProgress", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton;", NotificationCompat.CATEGORY_PROGRESS, "", "onResume", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "runPause", "saveSportRecord", "setLockLayoutVisibility", "lock", "showConfirmDialog", "title", "", "message", "onClickListener", "Landroid/view/View$OnClickListener;", "showDownloadView", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoListBean;", "position", "showExtraError", "showGiveUpTip", "showHandleNetworkTime", "showLoading", "showLoadingDialog", "showNotReachTip", "showPauseTimeTip", "showTimeDown", "showVideoList", "showVideoPlay", "showVideoPlayView", "showWarning", "startAlphaAnimator", "startLockAnimator", "stopAlphaAnimator", "unbindLocService", "uploadFailed", "uploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "flag", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "vibratorPhone", com.hihonor.adsdk.base.g.j.e.a.Q0, "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseRunActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,676:1\n296#2:677\n*S KotlinDebug\n*F\n+ 1 ExerciseRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunActivity\n*L\n660#1:677\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRunActivity extends BaseActivity<ActivityExerciseRunBinding> implements ExerciseRunContract.IView, UploadRecordContract.IView, NewRunOperateButton.OnClickListener, NewRunOperateButton.OnProgressListener {
    public static final int REQUEST_CODE_VIDEO = 10000;

    @Nullable
    private FragmentManager mFragmentManager;

    @Nullable
    private MessageDialog.Builder mNetworkTimeDialog;

    @Nullable
    private ExerciseRunContract.IPresenter mPresenter;

    @Nullable
    private UploadRecordContract.IPresenter mSavePresenter;

    @Nullable
    private Animator mStepAnim;

    @Nullable
    private Animator mTimeAnim;

    @Nullable
    private CusDialog.Builder mTimeDownDialog;

    @Nullable
    private Handler mTimeDownHandler;

    @Nullable
    private Runnable mTimeDownRunnable;

    @Nullable
    private VibratorManage mVibratorManage;

    @Nullable
    private VideoListFragment mVideoListFragment;

    @Nullable
    private VideoPlayFragment mVideoPlayFragment;

    @Nullable
    private PowerManager.WakeLock wakeLock;

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void changeStep$lambda$2(ExerciseRunActivity exerciseRunActivity, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void changeTime$lambda$3(ExerciseRunActivity exerciseRunActivity, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void hideKeepOnBtn$lambda$4(ExerciseRunActivity exerciseRunActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(ExerciseRunActivity exerciseRunActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void initDevice();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void runPause();

    private final native void setLockLayoutVisibility(boolean lock);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showDownloadView$lambda$8(ExerciseRunActivity exerciseRunActivity, List list, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showTimeDown$lambda$1(ExerciseRunActivity exerciseRunActivity);

    private final native void showVideoPlay();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showVideoPlayView$lambda$9(ExerciseRunActivity exerciseRunActivity, List list, int i);

    private final native void startAlphaAnimator();

    private final native void startLockAnimator();

    private final native void stopAlphaAnimator();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void bindLocService(@NotNull Intent intent, @NotNull ServiceConnection locationConn);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void changeStep(int step);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void changeTime(long time);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, android.app.Activity
    public native void finish();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void handlePunchOperate(@Nullable RecordOperateEvt evt);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void hideKeepOnBtn();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(@NotNull Configuration newConfig);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int keyCode, @Nullable KeyEvent event);

    @Override // com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.OnClickListener
    public native void onOperateClick(@Nullable View view);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.OnProgressListener
    public native void onProgress(@Nullable NewRunOperateButton view, float progress);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void saveSportRecord();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showConfirmDialog(@NotNull String title, @NotNull String message, @NotNull View.OnClickListener onClickListener);

    public final native void showDownloadView(@NotNull List<VideoListBean> list, int position);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showExtraError();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showGiveUpTip(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void showHandleNetworkTime();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void showLoading();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showLoadingDialog(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showNotReachTip(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showPauseTimeTip(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showTimeDown();

    public final native void showVideoList();

    public final native void showVideoPlayView(@NotNull List<VideoListBean> list, int position);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void showWarning();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void unbindLocService(@NotNull ServiceConnection locationConn);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void uploadFailed(@NotNull String title, @Nullable String message, @Nullable UploadFormatEntity uploadFormatEntity, long flag);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void uploadSuccess();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void uploadSuccess(@Nullable GetDrawChanceBean bean);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView
    public native void vibratorPhone(int count);
}
