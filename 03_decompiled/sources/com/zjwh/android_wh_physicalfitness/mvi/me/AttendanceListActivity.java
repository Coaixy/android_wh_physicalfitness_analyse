package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import com.zjwh.android_wh_physicalfitness.adapter.AttendanceListAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.SemesterListAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAttendanceListBinding;
import com.zjwh.android_wh_physicalfitness.entity.AttendanceListBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListPImpl;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00017B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\"\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0014J\u0018\u0010\u001c\u001a\u00020\u00112\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016J\b\u0010 \u001a\u00020\u0011H\u0014J\u0018\u0010!\u001a\u00020\u00112\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016J\u0012\u0010#\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fH\u0002J \u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020(2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u001eH\u0016J\b\u0010/\u001a\u00020\u0011H\u0016J\"\u00100\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u00102\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000fH\u0016J\b\u00104\u001a\u00020\u0011H\u0016J\"\u00105\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u00102\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000fH\u0016J\b\u00106\u001a\u00020\u0011H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/AttendanceListActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAttendanceListBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceListContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/AttendanceListAdapter;", "mDrawerAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SemesterListAdapter;", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceListContract$IPresenter;", "mSelectedViewId", "", "changeTab", "", "view", "Landroid/view/View;", "changeTabView", "invalid", FileDownloadModel.TOTAL, "finished", "", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", a.c, "initSemesterView", "semesterList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "initView", "notifySemesterView", "semesterInfo", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "removeMoreItem", "hasMore", "", "selectTab", "viewId", "showAttendanceList", "isNew", "list", "Lcom/zjwh/android_wh_physicalfitness/entity/AttendanceListBean;", "showEmpty", "showFirstError", "error", "status", "sId", "showLoadingDialog", "showMoreError", "showMoreItem", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendanceListActivity extends BaseActivity<ActivityAttendanceListBinding> implements AttendanceListContract.IView, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private AttendanceListAdapter mAdapter;

    @Nullable
    private SemesterListAdapter mDrawerAdapter;

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @NotNull
    private AttendanceListContract.IPresenter mPresenter = new AttendanceListPImpl(this);
    private int mSelectedViewId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/AttendanceListActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void changeTab(View view);

    private final native int selectTab(int viewId);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showMoreError$lambda$0(AttendanceListActivity attendanceListActivity, int i, int i2, View view);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void changeTabView(int invalid, int total, @Nullable String finished);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void initSemesterView(@Nullable List<SemesterInfo> semesterList);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void notifySemesterView(@Nullable List<SemesterInfo> semesterInfo);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void removeMoreItem(boolean hasMore);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void showAttendanceList(boolean isNew, @Nullable List<AttendanceListBean> list);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void showEmpty();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void showFirstError(@Nullable String error, int status, int sId);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void showLoadingDialog();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void showMoreError(@Nullable String error, int status, int sId);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IView
    public native void showMoreItem();
}
