package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.hjq.bar.TitleBar;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.RunHistoryAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.SemesterListAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRunHistoryBinding;
import com.zjwh.android_wh_physicalfitness.entity.AllSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.HistoryRefresh;
import com.zjwh.android_wh_physicalfitness.entity.SingleSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryBean;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.statistics.StatisticsManage;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.MyConfirmDialog;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001WB\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010\"\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010$H\u0007J\b\u0010%\u001a\u00020\u001aH\u0014J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010'\u001a\u00020\u001aH\u0014J\b\u0010(\u001a\u00020\u001aH\u0002J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u001aH\u0014J\u0012\u0010-\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0018\u00100\u001a\u00020\u001a2\u000e\u00101\u001a\n\u0012\u0004\u0012\u000203\u0018\u000102H\u0016J\b\u00104\u001a\u00020\u001aH\u0002J\u0018\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u001cH\u0002J\u0010\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u001cH\u0016J\u0012\u0010:\u001a\u00020\u001a2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020\u001aH\u0016J\u0012\u0010>\u001a\u00020\u001a2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\b\u0010A\u001a\u00020\u001aH\u0016J\b\u0010B\u001a\u00020\u001aH\u0016J\b\u0010C\u001a\u00020\u001aH\u0016J \u0010D\u001a\u00020\u001a2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020F\u0018\u0001022\u0006\u0010G\u001a\u00020\u001cH\u0016J\u0010\u0010H\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020\u001cH\u0016J,\u0010M\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020@2\b\u0010O\u001a\u0004\u0018\u00010@2\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010R\u001a\u00020SH\u0016J\u0012\u0010T\u001a\u00020\u001a2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityRunHistoryBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter;", "mDrawerAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SemesterListAdapter;", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "mNetworkTimeDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MyConfirmDialog;", "mOffsetListener", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IPresenter;", "mSavePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IPresenter;", "mUploadPosition", "", "statisticsManage", "Lcom/zjwh/android_wh_physicalfitness/statistics/StatisticsManage;", "changeHeadInfoState", "", "isShow", "", "clickSingleSemester", "dismissLoading", "expandBanner", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "handlerRefresh", "item", "Lcom/zjwh/android_wh_physicalfitness/entity/HistoryRefresh;", a.c, "initRecyclerView", "initView", "loadMoreData", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "refreshDrawerData", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "removeListener", "requestList", "requestType", "needLoading", "setRefresh", "isRefresh", "showAllHeadInfo", "allSemesterRunInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/AllSemesterRunInfo;", "showEmpty", "showError", "error", "", "showHandleNetworkTime", "showLoadMoreFail", "showLoading", "showRunHistoryList", "temp", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryBean;", "hasMore", "showSingleHeadInfo", "singleSemesterRunInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/SingleSemesterRunInfo;", "showVerticalLine", br.b.V, "uploadFailed", "title", "message", "uploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "flag", "", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,524:1\n1864#2,3:525\n1864#2,3:528\n*S KotlinDebug\n*F\n+ 1 RunHistoryActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryActivity\n*L\n388#1:525,3\n405#1:528,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryActivity extends BaseActivity<ActivityRunHistoryBinding> implements RunHistoryContract.IView, UploadRecordContract.IView, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private RunHistoryAdapter mAdapter;

    @Nullable
    private SemesterListAdapter mDrawerAdapter;

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @Nullable
    private MyConfirmDialog mNetworkTimeDialog;

    @Nullable
    private AppBarLayout.OnOffsetChangedListener mOffsetListener;
    private RunHistoryContract.IPresenter mPresenter;

    @Nullable
    private UploadRecordContract.IPresenter mSavePresenter;
    private int mUploadPosition;

    @Nullable
    private StatisticsManage statisticsManage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    private final native void initRecyclerView();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initRecyclerView$lambda$7(RunHistoryActivity runHistoryActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$0(RunHistoryActivity runHistoryActivity, AppBarLayout appBarLayout, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$1(RunHistoryActivity runHistoryActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$2(RunHistoryActivity runHistoryActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$3(RunHistoryActivity runHistoryActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4(RunHistoryActivity runHistoryActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$5(RunHistoryActivity runHistoryActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadMoreData();

    private final native void removeListener();

    private final native void requestList(int requestType, boolean needLoading);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showHandleNetworkTime$lambda$9(RunHistoryActivity runHistoryActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showLoadMoreFail$lambda$15(RunHistoryActivity runHistoryActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void uploadFailed$lambda$8(RunHistoryActivity runHistoryActivity, UploadFormatEntity uploadFormatEntity, long j, View view);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void changeHeadInfoState(boolean isShow);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void clickSingleSemester();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void dismissLoading();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void expandBanner();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void handlerRefresh(@Nullable HistoryRefresh item);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(@NotNull Configuration newConfig);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void refreshDrawerData(@Nullable List<? extends SemesterInfo> list);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void setRefresh(boolean isRefresh);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void showAllHeadInfo(@Nullable AllSemesterRunInfo allSemesterRunInfo);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void showEmpty();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void showError(@Nullable String error);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void showHandleNetworkTime();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void showLoadMoreFail();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView, com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void showLoading();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void showRunHistoryList(@Nullable List<? extends RunHistoryBean> temp, boolean hasMore);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public native void showSingleHeadInfo(@NotNull SingleSemesterRunInfo singleSemesterRunInfo);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showVerticalLine(boolean show) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void uploadFailed(@NotNull String title, @Nullable String message, @Nullable UploadFormatEntity uploadFormatEntity, long flag);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public native void uploadSuccess(@Nullable GetDrawChanceBean bean);
}
