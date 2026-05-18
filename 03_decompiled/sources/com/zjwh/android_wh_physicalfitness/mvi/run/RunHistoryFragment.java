package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.RunHistoryAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentRunHistoryBinding;
import com.zjwh.android_wh_physicalfitness.entity.AllSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.HistoryRefresh;
import com.zjwh.android_wh_physicalfitness.entity.SingleSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryBean;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl;
import com.zjwh.android_wh_physicalfitness.statistics.StatisticsManage;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter;
import com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010&H\u0007J\b\u0010'\u001a\u00020\u001cH\u0002J\b\u0010(\u001a\u00020\u001cH\u0014J\b\u0010)\u001a\u00020\u001cH\u0014J\b\u0010*\u001a\u00020\u001cH\u0002J\u0010\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u001cH\u0016J\u0018\u0010/\u001a\u00020\u001c2\u000e\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101H\u0016J\b\u00103\u001a\u00020\u001cH\u0002J\u0018\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u001eH\u0002J\u0010\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001eH\u0016J\u0012\u00109\u001a\u00020\u001c2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020\u001cH\u0016J\u0012\u0010=\u001a\u00020\u001c2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\b\u0010@\u001a\u00020\u001cH\u0016J\b\u0010A\u001a\u00020\u001cH\u0016J\b\u0010B\u001a\u00020\u001cH\u0016J \u0010C\u001a\u00020\u001c2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020E\u0018\u0001012\u0006\u0010F\u001a\u00020\u001eH\u0016J\u0010\u0010G\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020IH\u0016J\u0010\u0010J\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020\u001eH\u0016J,\u0010L\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020?2\b\u0010N\u001a\u0004\u0018\u00010?2\b\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020RH\u0016J\u0012\u0010S\u001a\u00020\u001c2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentRunHistoryBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IView;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter;", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "mNetworkTimeDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "mOffsetListener", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IPresenter;", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IPresenter;", "setMPresenter", "(Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IPresenter;)V", "mSavePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IPresenter;", "mUploadPosition", "", "statisticsManage", "Lcom/zjwh/android_wh_physicalfitness/statistics/StatisticsManage;", "changeHeadInfoState", "", "isShow", "", "clickSingleSemester", "dismissLoading", "expandBanner", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "handlerRefresh", "item", "Lcom/zjwh/android_wh_physicalfitness/entity/HistoryRefresh;", "initRecyclerView", "initView", "loadData", "loadMoreData", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "refreshDrawerData", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "removeListener", "requestList", "requestType", "needLoading", "setRefresh", "isRefresh", "showAllHeadInfo", "allSemesterRunInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/AllSemesterRunInfo;", "showEmpty", "showError", "error", "", "showHandleNetworkTime", "showLoadMoreFail", "showLoading", "showRunHistoryList", "temp", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryBean;", "hasMore", "showSingleHeadInfo", "singleSemesterRunInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/SingleSemesterRunInfo;", "showVerticalLine", br.b.V, "uploadFailed", "title", "message", "uploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "flag", "", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,526:1\n1864#2,3:527\n1864#2,3:530\n*S KotlinDebug\n*F\n+ 1 RunHistoryFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryFragment\n*L\n397#1:527,3\n414#1:530,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryFragment extends BaseFragment<FragmentRunHistoryBinding> implements RunHistoryContract.IView, StatusAction, UploadRecordContract.IView {

    @Nullable
    private RunHistoryAdapter mAdapter;

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @Nullable
    private MessageDialog.Builder mNetworkTimeDialog;

    @Nullable
    private AppBarLayout.OnOffsetChangedListener mOffsetListener;
    public RunHistoryContract.IPresenter mPresenter;

    @Nullable
    private UploadRecordContract.IPresenter mSavePresenter;
    private int mUploadPosition;

    @Nullable
    private StatisticsManage statisticsManage;

    private final void initRecyclerView() {
        FragmentRunHistoryBinding binding = getBinding();
        binding.recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        RunHistoryAdapter runHistoryAdapter = new RunHistoryAdapter();
        this.mAdapter = runHistoryAdapter;
        runHistoryAdapter.setUploadListener(new RunHistoryAdapter.OnUploadListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$initRecyclerView$1$1
            @Override // com.zjwh.android_wh_physicalfitness.adapter.RunHistoryAdapter.OnUploadListener
            public void uploadRecord(int recordId, long flag, int position) {
                UploadRecordContract.IPresenter iPresenter;
                RunHistoryFragment.this.mUploadPosition = position;
                iPresenter = RunHistoryFragment.this.mSavePresenter;
                if (iPresenter == null) {
                    RunHistoryFragment runHistoryFragment = RunHistoryFragment.this;
                    Context requireContext = runHistoryFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    runHistoryFragment.mSavePresenter = new UploadRecordPImpl(runHistoryFragment, requireContext);
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(RunHistoryFragment.this), null, null, new RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1(RunHistoryFragment.this, flag, recordId, null), 3, null);
            }
        });
        HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = new HeaderAndFooterRecyclerViewAdapter(this.mAdapter);
        this.mHFAdapter = headerAndFooterRecyclerViewAdapter;
        binding.recycler.setAdapter(headerAndFooterRecyclerViewAdapter);
        binding.recycler.addOnScrollListener(new EndlessRecyclerOnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$initRecyclerView$1$2
            @Override // com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener, com.zjwh.android_wh_physicalfitness.view.recycler.OnListLoadNextPageListener
            public void onLoadNextPage(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                RunHistoryFragment.this.loadMoreData();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$0(FragmentRunHistoryBinding this_with, AppBarLayout appBarLayout, int i) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        this_with.refresh.setEnabled(i >= 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$1(RunHistoryFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunHistoryContract.IPresenter mPresenter = this$0.getMPresenter();
        Context requireContext = this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mPresenter.refreshData(false, requireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$2(RunHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestList(1, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$3(RunHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestList(2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$4(RunHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestList(3, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadMoreData() {
        LoadingFooter.State footerViewState = RecyclerViewStateUtils.getFooterViewState(getBinding().recycler);
        LoadingFooter.State state = LoadingFooter.State.Loading;
        if (footerViewState == state || !getMPresenter().getMHasMore() || getMPresenter().getMPageNum() == 1) {
            return;
        }
        RecyclerViewStateUtils.setFooterViewState(getActivity(), getBinding().recycler, 20, state, null);
        RunHistoryContract.IPresenter mPresenter = getMPresenter();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mPresenter.requestHistoryList(requireContext);
    }

    private final void removeListener() {
        HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = this.mHFAdapter;
        if (headerAndFooterRecyclerViewAdapter != null) {
            headerAndFooterRecyclerViewAdapter.setAdapter(null);
        }
        this.mHFAdapter = null;
        this.mAdapter = null;
        getBinding().appBar.removeOnOffsetChangedListener(this.mOffsetListener);
        this.mOffsetListener = null;
        getBinding().refresh.setOnRefreshListener(null);
    }

    private final void requestList(int requestType, boolean needLoading) {
        FragmentRunHistoryBinding binding = getBinding();
        binding.tvTypeAll.setSelected(requestType == 1);
        binding.tvTypeMonth.setSelected(requestType == 2);
        binding.tvTypeWeek.setSelected(requestType == 3);
        getMPresenter().setRequestType(requestType);
        RunHistoryContract.IPresenter mPresenter = getMPresenter();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mPresenter.refreshData(needLoading, requireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoadMoreFail$lambda$12(RunHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerViewStateUtils.setFooterViewState(this$0.requireActivity(), this$0.getBinding().recycler, 20, LoadingFooter.State.Loading, null);
        RunHistoryContract.IPresenter mPresenter = this$0.getMPresenter();
        Context requireContext = this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mPresenter.requestHistoryList(requireContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void changeHeadInfoState(boolean isShow) {
        getBinding().tvCount.setVisibility(isShow ? 0 : 8);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void clickSingleSemester() {
        getBinding().llType.setVisibility(8);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void dismissLoading() {
        dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void expandBanner() {
        getBinding().appBar.setExpanded(true);
        getBinding().recycler.scrollToPosition(0);
    }

    @NotNull
    public final RunHistoryContract.IPresenter getMPresenter() {
        RunHistoryContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            return iPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handlerRefresh(@Nullable HistoryRefresh item) {
        if (item == null || !item.isDataChanged()) {
            return;
        }
        RunHistoryContract.IPresenter mPresenter = getMPresenter();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mPresenter.refreshData(false, requireContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        EventBus.getDefault().register(this);
        setMPresenter(new RunHistoryPImpl(this));
        final FragmentRunHistoryBinding binding = getBinding();
        AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = new AppBarLayout.OnOffsetChangedListener() { // from class: mq0
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                RunHistoryFragment.initView$lambda$5$lambda$0(FragmentRunHistoryBinding.this, appBarLayout, i);
            }
        };
        this.mOffsetListener = onOffsetChangedListener;
        binding.appBar.addOnOffsetChangedListener(onOffsetChangedListener);
        binding.refresh.setColorSchemeResources(R.color.color_primary, R.color.gradient_primary_end, R.color.color_warning, R.color.color_module_2);
        binding.refresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: nq0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                RunHistoryFragment.initView$lambda$5$lambda$1(RunHistoryFragment.this);
            }
        });
        binding.refresh.setProgressViewOffset(false, 0, (int) TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics()));
        initRecyclerView();
        this.statisticsManage = new StatisticsManage();
        binding.tvTypeAll.setOnClickListener(new View.OnClickListener() { // from class: oq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunHistoryFragment.initView$lambda$5$lambda$2(RunHistoryFragment.this, view);
            }
        });
        binding.tvTypeMonth.setOnClickListener(new View.OnClickListener() { // from class: pq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunHistoryFragment.initView$lambda$5$lambda$3(RunHistoryFragment.this, view);
            }
        });
        binding.tvTypeWeek.setOnClickListener(new View.OnClickListener() { // from class: qq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunHistoryFragment.initView$lambda$5$lambda$4(RunHistoryFragment.this, view);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        getMPresenter().addSemesterData();
        requestList(1, false);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        UploadRecordContract.IPresenter iPresenter = this.mSavePresenter;
        if (iPresenter != null) {
            iPresenter.onConfigurationChanged();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        removeListener();
        EventBus.getDefault().unregister(this);
        getMPresenter().onDestroy();
        UploadRecordContract.IPresenter iPresenter = this.mSavePresenter;
        if (iPresenter != null) {
            iPresenter.onDestroy();
        }
        this.mSavePresenter = null;
        this.statisticsManage = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void refreshDrawerData(@Nullable List<? extends SemesterInfo> list) {
    }

    public final void setMPresenter(@NotNull RunHistoryContract.IPresenter iPresenter) {
        Intrinsics.checkNotNullParameter(iPresenter, "<set-?>");
        this.mPresenter = iPresenter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void setRefresh(boolean isRefresh) {
        getBinding().refresh.setRefreshing(isRefresh);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showAllHeadInfo(@Nullable AllSemesterRunInfo allSemesterRunInfo) {
        if (allSemesterRunInfo != null) {
            if (allSemesterRunInfo.getTotalCount() > 0) {
                getBinding().tvCount.setText(getString(R.string.run_history_top_all_count, Integer.valueOf(allSemesterRunInfo.getTotalDays()), Utils.convertDouble3(allSemesterRunInfo.getTotalDis() / 1000.0d), Integer.valueOf(allSemesterRunInfo.getTotalCount())));
            } else {
                getBinding().tvCount.setText(getString(R.string.run_history_top_all, Integer.valueOf(allSemesterRunInfo.getTotalDays()), Utils.convertDouble3(allSemesterRunInfo.getTotalDis() / 1000.0d)));
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showComplete() {
        StatusAction.DefaultImpls.showComplete(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showEmpty() {
        showEmptyLayout(ContextCompat.getDrawable(requireContext(), R.drawable.empty_icon), "暂无运动记录");
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout() {
        StatusAction.DefaultImpls.showEmptyLayout(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, drawable, charSequence, onRetryListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void showHandleNetworkTime() {
        MessageDialog.Builder builder = this.mNetworkTimeDialog;
        if (builder == null || !(builder == null || builder.isShowing())) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            MessageDialog.Builder builder2 = new MessageDialog.Builder(requireContext);
            this.mNetworkTimeDialog = builder2;
            MessageDialog.Builder builder3 = this.mNetworkTimeDialog;
            if (builder3 != null) {
            }
            MessageDialog.Builder builder4 = this.mNetworkTimeDialog;
            if (builder4 != null) {
                builder4.setTitle("提示");
            }
            MessageDialog.Builder builder5 = this.mNetworkTimeDialog;
            if (builder5 != null) {
                builder5.setMessage("为了您跑步记录的有效性，请修改为准确的北京时间后再上传记录");
            }
            MessageDialog.Builder builder6 = this.mNetworkTimeDialog;
            if (builder6 != null) {
                builder6.setConfirm("好的");
            }
            MessageDialog.Builder builder7 = this.mNetworkTimeDialog;
            if (builder7 != null) {
                builder7.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$showHandleNetworkTime$1
                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onCancel(@Nullable BaseDialog baseDialog) {
                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onConfirm(@Nullable BaseDialog dialog) {
                        MessageDialog.Builder builder8;
                        builder8 = RunHistoryFragment.this.mNetworkTimeDialog;
                        if (builder8 != null) {
                            builder8.dismiss();
                        }
                    }
                });
            }
            MessageDialog.Builder builder8 = this.mNetworkTimeDialog;
            if (builder8 != null) {
                builder8.show();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, i, i2, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showLoadMoreFail() {
        RecyclerViewStateUtils.setFooterViewState(getActivity(), getBinding().recycler, 20, LoadingFooter.State.NetWorkError, new View.OnClickListener() { // from class: rq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunHistoryFragment.showLoadMoreFail$lambda$12(RunHistoryFragment.this, view);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLoading(@RawRes int i) {
        StatusAction.DefaultImpls.showLoading(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showRunHistoryList(@Nullable List<? extends RunHistoryBean> temp, boolean hasMore) {
        showComplete();
        RunHistoryAdapter runHistoryAdapter = this.mAdapter;
        if (runHistoryAdapter != null) {
            runHistoryAdapter.setList(temp);
            if (hasMore) {
                RecyclerViewStateUtils.setFooterViewState(getBinding().recycler, LoadingFooter.State.Normal);
                return;
            }
            HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = this.mHFAdapter;
            Intrinsics.checkNotNull(headerAndFooterRecyclerViewAdapter);
            HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter2 = this.mHFAdapter;
            Intrinsics.checkNotNull(headerAndFooterRecyclerViewAdapter2);
            headerAndFooterRecyclerViewAdapter.removeFooterView(headerAndFooterRecyclerViewAdapter2.getFooterView());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showSingleHeadInfo(@NotNull SingleSemesterRunInfo singleSemesterRunInfo) {
        int i;
        int lastIndexOf$default;
        Intrinsics.checkNotNullParameter(singleSemesterRunInfo, "singleSemesterRunInfo");
        ArrayList arrayListOf = CollectionsKt.arrayListOf(Utils.convertDouble3(singleSemesterRunInfo.getSemesterDis() / 1000.0d), Utils.convertDouble3(singleSemesterRunInfo.getSemesterValidDis() / 1000.0d), String.valueOf(singleSemesterRunInfo.getSemesterCount()), String.valueOf(singleSemesterRunInfo.getSemesterValidCount()));
        boolean z = false;
        int i2 = 0;
        for (Object obj : arrayListOf) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (Intrinsics.areEqual(str, "0") || Intrinsics.areEqual(str, "0.00")) {
                arrayListOf.set(i2, "-");
            }
            i2 = i3;
        }
        String str2 = getString(R.string.run_history_top_semester, singleSemesterRunInfo.getSname(), arrayListOf.get(0), arrayListOf.get(1)) + getString(R.string.run_history_top_semester_count, "。", arrayListOf.get(2), arrayListOf.get(3)) + "。";
        SpannableString spannableString = new SpannableString(str2);
        int i4 = 0;
        for (Object obj2 : arrayListOf) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj2;
            boolean z2 = i4 % 2 == 0 ? true : z;
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#FC8333"));
            Intrinsics.checkNotNull(str3);
            int indexOf$default = z2 ? StringsKt.indexOf$default((CharSequence) str2, str3, 0, false, 6, (Object) null) : StringsKt.lastIndexOf$default((CharSequence) str2, str3, 0, false, 6, (Object) null);
            if (z2) {
                i = indexOf$default;
                lastIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, str3, 0, false, 6, (Object) null);
            } else {
                i = indexOf$default;
                lastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str2, str3, 0, false, 6, (Object) null);
            }
            spannableString.setSpan(foregroundColorSpan, i, lastIndexOf$default + str3.length(), 17);
            i4 = i5;
            z = false;
        }
        getBinding().tvCount.setText(spannableString);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showVerticalLine(boolean show) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void uploadFailed(@NotNull String title, @Nullable String message, @Nullable final UploadFormatEntity uploadFormatEntity, final long flag) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (requireActivity().isFinishing()) {
            return;
        }
        dismissLoadingDialog();
        try {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            MessageDialog.Builder title2 = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(requireContext).setCancelable(false)).setCanceledOnTouchOutside(false)).setTitle(title);
            if (message == null) {
                message = "";
            }
            title2.setMessage(message).setConfirm("以后再说").setConfirm("继续上传").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$uploadFailed$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog) {
                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    UploadRecordContract.IPresenter iPresenter;
                    iPresenter = RunHistoryFragment.this.mSavePresenter;
                    if (iPresenter != null) {
                        iPresenter.uploadRecord(uploadFormatEntity, flag);
                    }
                }
            }).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void uploadSuccess(@Nullable GetDrawChanceBean bean) {
        if (requireActivity().isFinishing()) {
            return;
        }
        dismissLoadingDialog();
        UploadRecordContract.IPresenter iPresenter = this.mSavePresenter;
        if (iPresenter != null) {
            iPresenter.finish();
        }
        if (bean != null) {
            RunHistoryAdapter runHistoryAdapter = this.mAdapter;
            if (runHistoryAdapter != null) {
                int i = this.mUploadPosition;
                int rrid = bean.getRrid();
                UploadRecordContract.IPresenter iPresenter2 = this.mSavePresenter;
                Intrinsics.checkNotNull(iPresenter2);
                boolean complete = iPresenter2.getComplete();
                UploadRecordContract.IPresenter iPresenter3 = this.mSavePresenter;
                Intrinsics.checkNotNull(iPresenter3);
                runHistoryAdapter.uploadSuccess(i, rrid, complete, iPresenter3.getStatus());
            }
            RunHistoryDetailActivity.Companion companion = RunHistoryDetailActivity.INSTANCE;
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            companion.start(requireActivity, -1, bean, true, getMPresenter().getSportType(), bean.getUuid(), bean.getRrid(), false);
        } else {
            RunHistoryDetailActivity.Companion companion2 = RunHistoryDetailActivity.INSTANCE;
            FragmentActivity requireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity(...)");
            companion2.start((Activity) requireActivity2, getMPresenter().getSportType(), getMPresenter().getUuId(), false, false);
        }
        RunHistoryContract.IPresenter mPresenter = getMPresenter();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mPresenter.refreshData(false, requireContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence) {
        StatusAction.DefaultImpls.showEmptyLayout(this, drawable, charSequence);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, drawable, charSequence, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView, com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void showLoading() {
        showDialog(getString(R.string.txt_loading));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IView
    public void showError(@Nullable String error) {
        showError(new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$showError$1
            @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
            public void onRetry(@NotNull StatusLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                RunHistoryContract.IPresenter mPresenter = RunHistoryFragment.this.getMPresenter();
                Context requireContext = RunHistoryFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                mPresenter.refreshData(true, requireContext);
            }
        });
    }
}
