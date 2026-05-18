package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.alipay.sdk.widget.d;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ExerciseRecordAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExerciseRecordBinding;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.RecordOperateEvt;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import java.util.List;
import kotlin.Metadata;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001DB\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u0016H\u0014J\b\u0010\u001f\u001a\u00020\u0016H\u0014J\b\u0010 \u001a\u00020\u0016H\u0002J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0016H\u0014J\u001a\u0010%\u001a\u00020\u00162\u0010\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010'H\u0016J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+H\u0016J\u0018\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020+H\u0002J\u0010\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020+H\u0016J\u0016\u00102\u001a\u00020\u00162\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140'H\u0016J\b\u00103\u001a\u00020\u0016H\u0016J\u0010\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u000206H\u0016J\b\u00107\u001a\u00020\u0016H\u0016J\b\u00108\u001a\u00020\u0016H\u0016J\u0010\u00109\u001a\u00020\u00162\u0006\u00105\u001a\u000206H\u0016J,\u0010:\u001a\u00020\u00162\u0006\u0010;\u001a\u0002062\b\u0010<\u001a\u0004\u0018\u0001062\b\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020@H\u0016J\u0012\u0010A\u001a\u00020\u00162\b\u0010B\u001a\u0004\u0018\u00010CH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExerciseRecordBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExerciseRecordAdapter;", "mGPSDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "mNetworkTimeDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IPresenter;", "mSavePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IPresenter;", "recordBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "checkGPS", "", "clickSingleSemester", "dismissLoading", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "handlerRefresh", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/RecordOperateEvt;", a.c, "initView", "loadMoreData", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "refreshDrawerData", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "removeMoreItem", "hasMore", "", "requestList", "requestType", "", "needLoading", "setRefresh", d.n, "showData", "showEmpty", "showFirstError", "error", "", "showHandleNetworkTime", "showLoading", "showMoreError", "uploadFailed", "title", "message", "uploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "flag", "", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordActivity extends BaseActivity<ActivityExerciseRecordBinding> implements ExerciseRecordContract.IView, UploadRecordContract.IView, StatusAction {
    public static final int REQUEST_TYPE_ALL = 1;
    public static final int REQUEST_TYPE_MONTH = 2;
    public static final int REQUEST_TYPE_WEEK = 3;
    public static final int STATE_TYPE_CHEAT = 2;
    public static final int STATE_TYPE_NORMAL = 0;
    public static final int STATE_TYPE_NOT_PUNCH = 1;
    public static final int STATE_TYPE_NOT_UPLOAD = 99;

    @Nullable
    private ExerciseRecordAdapter mAdapter;

    @Nullable
    private BaseDialog mGPSDialog;

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @Nullable
    private MessageDialog.Builder mNetworkTimeDialog;
    private ExerciseRecordContract.IPresenter mPresenter;

    @Nullable
    private UploadRecordContract.IPresenter mSavePresenter;

    @Nullable
    private ExerciseRecordBean recordBean;

    /* JADX INFO: Access modifiers changed from: private */
    public final native void checkGPS();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$0(ExerciseRecordActivity exerciseRecordActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$1(ExerciseRecordActivity exerciseRecordActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$2(ExerciseRecordActivity exerciseRecordActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$3(ExerciseRecordActivity exerciseRecordActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadMoreData();

    private final native void requestList(int requestType, boolean needLoading);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showMoreError$lambda$6(ExerciseRecordActivity exerciseRecordActivity, View view);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void clickSingleSemester() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void dismissLoading() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void handlerRefresh(@Nullable RecordOperateEvt evt);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(@NotNull Configuration newConfig);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void refreshDrawerData(@Nullable List<? extends SemesterInfo> list) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public native void removeMoreItem(boolean hasMore);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public native void setRefresh(boolean refresh);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public native void showData(@NotNull List<ExerciseRecordBean> list);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public native void showEmpty();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public native void showFirstError(@NotNull String error);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void showHandleNetworkTime();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView, com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void showLoading();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public native void showMoreError(@NotNull String error);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void uploadFailed(@NotNull String title, @Nullable String message, @Nullable UploadFormatEntity uploadFormatEntity, long flag);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void uploadSuccess(@Nullable GetDrawChanceBean bean);
}
