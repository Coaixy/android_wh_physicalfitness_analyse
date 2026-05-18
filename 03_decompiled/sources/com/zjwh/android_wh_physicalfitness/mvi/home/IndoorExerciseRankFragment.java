package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.IndoorExerciseRankAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentIndoorExerciseRankBinding;
import com.zjwh.android_wh_physicalfitness.entity.rank.IndoorExerciseRankBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.IndoorExerciseRankFragment;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentPImpl;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter;
import com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001$B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0016\u0010\u0019\u001a\u00020\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u000fH\u0016J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0016\u0010!\u001a\u00020\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020\u000fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/IndoorExerciseRankFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentIndoorExerciseRankBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/IndoorExerciseRankFragmentContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/IndoorExerciseRankAdapter;", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/IndoorExerciseRankFragmentContract$IPresenter;", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "initView", "", "loadData", "onDestroy", "onResume", "removeMoreItem", "hasMoreItem", "", "requestRank", "dataRange", "", "showData", "items", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/IndoorExerciseRankBean;", "showEmpty", "showFirstError", "message", "", "showMoreData", "showMoreError", "showMoreItem", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class IndoorExerciseRankFragment extends BaseFragment<FragmentIndoorExerciseRankBinding> implements IndoorExerciseRankFragmentContract.IView, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int DATA_RANGE_DAY = 1;
    private static final int DATA_RANGE_MONTH = 3;
    private static final int DATA_RANGE_WEEK = 2;

    @NotNull
    public static final String EXTRA_TYPE = "extra_type";
    public static final int GENDER_TYPE_ALL = 0;
    public static final int GENDER_TYPE_FEMALE = 2;
    public static final int GENDER_TYPE_MALE = 1;

    @Nullable
    private IndoorExerciseRankAdapter mAdapter;

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @Nullable
    private IndoorExerciseRankFragmentContract.IPresenter mPresenter;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/IndoorExerciseRankFragment$Companion;", "", "()V", "DATA_RANGE_DAY", "", "DATA_RANGE_MONTH", "DATA_RANGE_WEEK", "EXTRA_TYPE", "", "GENDER_TYPE_ALL", "GENDER_TYPE_FEMALE", "GENDER_TYPE_MALE", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/IndoorExerciseRankFragment;", "type", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IndoorExerciseRankFragment newInstance(int type) {
            IndoorExerciseRankFragment indoorExerciseRankFragment = new IndoorExerciseRankFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("extra_type", type);
            indoorExerciseRankFragment.setArguments(bundle);
            return indoorExerciseRankFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$3$lambda$0(IndoorExerciseRankFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestRank(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$3$lambda$1(IndoorExerciseRankFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestRank(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$3$lambda$2(IndoorExerciseRankFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestRank(3);
    }

    private final void requestRank(int dataRange) {
        getBinding().tvTypeMonth.setSelected(dataRange == 3);
        getBinding().tvTypeWeek.setSelected(dataRange == 2);
        getBinding().tvTypeDay.setSelected(dataRange == 1);
        StatusAction.DefaultImpls.showLoading$default(this, 0, 1, null);
        IndoorExerciseRankFragmentContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            iPresenter.requestRank(requireContext, dataRange);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMoreError$lambda$4(IndoorExerciseRankFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerViewStateUtils.setFooterViewState(this$0.requireActivity(), this$0.getBinding().recyclerView, 20, LoadingFooter.State.Loading, null);
        IndoorExerciseRankFragmentContract.IPresenter iPresenter = this$0.mPresenter;
        if (iPresenter != null) {
            Context requireContext = this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            iPresenter.getData(requireContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        IndoorExerciseRankFragmentPImpl indoorExerciseRankFragmentPImpl = new IndoorExerciseRankFragmentPImpl(this);
        this.mPresenter = indoorExerciseRankFragmentPImpl;
        indoorExerciseRankFragmentPImpl.initExtra(getArguments());
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        final FragmentIndoorExerciseRankBinding binding = getBinding();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        IndoorExerciseRankAdapter indoorExerciseRankAdapter = new IndoorExerciseRankAdapter();
        this.mAdapter = indoorExerciseRankAdapter;
        HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = new HeaderAndFooterRecyclerViewAdapter(indoorExerciseRankAdapter);
        this.mHFAdapter = headerAndFooterRecyclerViewAdapter;
        binding.recyclerView.setAdapter(headerAndFooterRecyclerViewAdapter);
        binding.recyclerView.setNestedScrollingEnabled(false);
        binding.recyclerView.addOnScrollListener(new EndlessRecyclerOnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.IndoorExerciseRankFragment$loadData$1$1
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
            
                r3 = r2.mPresenter;
             */
            @Override // com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener, com.zjwh.android_wh_physicalfitness.view.recycler.OnListLoadNextPageListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onLoadNextPage(@org.jetbrains.annotations.NotNull android.view.View r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentIndoorExerciseRankBinding r3 = com.zjwh.android_wh_physicalfitness.databinding.FragmentIndoorExerciseRankBinding.this
                    androidx.recyclerview.widget.RecyclerView r3 = r3.recyclerView
                    com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter$State r3 = com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils.getFooterViewState(r3)
                    com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter$State r0 = com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter.State.Loading
                    if (r3 != r0) goto L12
                    return
                L12:
                    com.zjwh.android_wh_physicalfitness.mvi.home.IndoorExerciseRankFragment r3 = r2
                    com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract$IPresenter r3 = com.zjwh.android_wh_physicalfitness.mvi.home.IndoorExerciseRankFragment.access$getMPresenter$p(r3)
                    if (r3 == 0) goto L28
                    com.zjwh.android_wh_physicalfitness.mvi.home.IndoorExerciseRankFragment r0 = r2
                    android.content.Context r0 = r0.requireContext()
                    java.lang.String r1 = "requireContext(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    r3.loadMore(r0)
                L28:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.IndoorExerciseRankFragment$loadData$1$1.onLoadNextPage(android.view.View):void");
            }
        });
        binding.tvTypeDay.setOnClickListener(new View.OnClickListener() { // from class: uv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndoorExerciseRankFragment.loadData$lambda$3$lambda$0(IndoorExerciseRankFragment.this, view);
            }
        });
        binding.tvTypeWeek.setOnClickListener(new View.OnClickListener() { // from class: vv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndoorExerciseRankFragment.loadData$lambda$3$lambda$1(IndoorExerciseRankFragment.this, view);
            }
        });
        binding.tvTypeMonth.setOnClickListener(new View.OnClickListener() { // from class: wv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndoorExerciseRankFragment.loadData$lambda$3$lambda$2(IndoorExerciseRankFragment.this, view);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IndoorExerciseRankFragmentContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            iPresenter.onDestroy();
        }
        this.mPresenter = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getIsViewCreated()) {
            requestRank(1);
            setViewCreated(false);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IView
    public void removeMoreItem(boolean hasMoreItem) {
        if (hasExist()) {
            if (hasMoreItem) {
                RecyclerViewStateUtils.setFooterViewState(getBinding().recyclerView, LoadingFooter.State.Normal);
            } else {
                RecyclerViewStateUtils.setFooterViewState(getBinding().recyclerView, LoadingFooter.State.TheEnd);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showComplete() {
        StatusAction.DefaultImpls.showComplete(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IView
    public void showData(@NotNull List<IndoorExerciseRankBean> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (hasExist()) {
            dismissLoadingDialog();
            showComplete();
            IndoorExerciseRankAdapter indoorExerciseRankAdapter = this.mAdapter;
            if (indoorExerciseRankAdapter != null) {
                indoorExerciseRankAdapter.setData(items);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IView
    public void showEmpty() {
        if (hasExist()) {
            dismissLoadingDialog();
            showEmptyLayout(ContextCompat.getDrawable(requireActivity(), R.drawable.empty_icon), "暂无榜单数据");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout() {
        StatusAction.DefaultImpls.showEmptyLayout(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, drawable, charSequence, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IView
    public void showFirstError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (hasExist()) {
            dismissLoadingDialog();
            showError(null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.IndoorExerciseRankFragment$showFirstError$1
                @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
                public void onRetry(@NotNull StatusLayout layout) {
                    IndoorExerciseRankFragmentContract.IPresenter iPresenter;
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    iPresenter = IndoorExerciseRankFragment.this.mPresenter;
                    if (iPresenter != null) {
                        Context requireContext = IndoorExerciseRankFragment.this.requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        iPresenter.getData(requireContext);
                    }
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, i, i2, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLoading(@RawRes int i) {
        StatusAction.DefaultImpls.showLoading(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IView
    public void showMoreData(@NotNull List<IndoorExerciseRankBean> items) {
        IndoorExerciseRankAdapter indoorExerciseRankAdapter;
        Intrinsics.checkNotNullParameter(items, "items");
        if (hasExist() && (indoorExerciseRankAdapter = this.mAdapter) != null) {
            indoorExerciseRankAdapter.addData(items);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IView
    public void showMoreError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (hasExist()) {
            RecyclerViewStateUtils.setFooterViewState(requireActivity(), getBinding().recyclerView, 20, LoadingFooter.State.NetWorkError, new View.OnClickListener() { // from class: xv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IndoorExerciseRankFragment.showMoreError$lambda$4(IndoorExerciseRankFragment.this, view);
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.IndoorExerciseRankFragmentContract.IView
    public void showMoreItem() {
        if (hasExist()) {
            RecyclerViewStateUtils.setFooterViewState(requireActivity(), getBinding().recyclerView, 20, LoadingFooter.State.Loading, null);
        }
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
}
