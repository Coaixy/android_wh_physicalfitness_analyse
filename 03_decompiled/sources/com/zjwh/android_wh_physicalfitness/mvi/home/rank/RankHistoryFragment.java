package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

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
import com.zjwh.android_wh_physicalfitness.adapter.HistoryRankAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentRankHistoryBinding;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankHistoryBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment;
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

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001%B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001e\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u000fH\u0016J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u000fH\u0016J\b\u0010$\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankHistoryFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentRankHistoryBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IHistoryView;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/HistoryRankAdapter;", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IHistoryPresenter;", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "loadData", "onDestroy", "onResume", "onSaveInstanceState", "outState", "removeMoreItem", "hasMore", "", "showData", "items", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankHistoryBean;", "isFirst", "showEmpty", "showError", "message", "", "showMoreError", "showMoreItem", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RankHistoryFragment extends BaseFragment<FragmentRankHistoryBinding> implements StatusAction, RankContract.IHistoryView {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private HistoryRankAdapter adapter;

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @Nullable
    private RankContract.IHistoryPresenter mPresenter;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankHistoryFragment$Companion;", "", "()V", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankHistoryFragment;", "sortType", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RankHistoryFragment newInstance(int sortType) {
            Bundle bundle = new Bundle();
            bundle.putInt("extra_rank_sort_type", sortType);
            RankHistoryFragment rankHistoryFragment = new RankHistoryFragment();
            rankHistoryFragment.setArguments(bundle);
            return rankHistoryFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMoreError$lambda$0(RankHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerViewStateUtils.setFooterViewState(this$0.getActivity(), this$0.getBinding().recyclerView, 20, LoadingFooter.State.Loading, null);
        RankContract.IHistoryPresenter iHistoryPresenter = this$0.mPresenter;
        if (iHistoryPresenter != null) {
            iHistoryPresenter.requestHistoryRankList(this$0.getContext());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        super.initView(savedInstanceState);
        RankHistoryPImpl rankHistoryPImpl = new RankHistoryPImpl(this);
        this.mPresenter = rankHistoryPImpl;
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        rankHistoryPImpl.initExtra(savedInstanceState);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RankContract.IHistoryPresenter iHistoryPresenter = this.mPresenter;
        if (iHistoryPresenter != null) {
            iHistoryPresenter.onDestroy();
        }
        this.mPresenter = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getIsViewCreated()) {
            StatusAction.DefaultImpls.showLoading$default(this, 0, 1, null);
            RankContract.IHistoryPresenter iHistoryPresenter = this.mPresenter;
            if (iHistoryPresenter != null) {
                iHistoryPresenter.requestHistoryRankList(getContext());
            }
            setViewCreated(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        RankContract.IHistoryPresenter iHistoryPresenter = this.mPresenter;
        if (iHistoryPresenter != null) {
            iHistoryPresenter.onSaveInstanceState(outState);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryView
    public void removeMoreItem(boolean hasMore) {
        if (this.mHFAdapter != null) {
            if (hasMore) {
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

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryView
    public void showData(@NotNull List<RankHistoryBean> items, boolean isFirst) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (hasExist()) {
            if (isFirst) {
                dismissLoadingDialog();
                showComplete();
            }
            HistoryRankAdapter historyRankAdapter = this.adapter;
            if (historyRankAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                historyRankAdapter = null;
            }
            historyRankAdapter.setData(items, isFirst);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryView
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

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, i, i2, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLoading(@RawRes int i) {
        StatusAction.DefaultImpls.showLoading(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryView
    public void showMoreError() {
        if (hasExist()) {
            RecyclerViewStateUtils.setFooterViewState(getActivity(), getBinding().recyclerView, 20, LoadingFooter.State.NetWorkError, new View.OnClickListener() { // from class: km0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankHistoryFragment.showMoreError$lambda$0(RankHistoryFragment.this, view);
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryView
    public void showMoreItem() {
        RecyclerViewStateUtils.setFooterViewState(getActivity(), getBinding().recyclerView, 20, LoadingFooter.State.Loading, null);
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

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IHistoryView
    public void showError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (hasExist()) {
            dismissLoadingDialog();
            showError(null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment$showError$1
                @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
                public void onRetry(@NotNull StatusLayout layout) {
                    RankContract.IHistoryPresenter iHistoryPresenter;
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    RankHistoryFragment rankHistoryFragment = RankHistoryFragment.this;
                    rankHistoryFragment.showDialog(rankHistoryFragment.getString(R.string.txt_loading));
                    iHistoryPresenter = RankHistoryFragment.this.mPresenter;
                    if (iHistoryPresenter != null) {
                        iHistoryPresenter.requestHistoryRankList(RankHistoryFragment.this.getContext());
                    }
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        HistoryRankAdapter historyRankAdapter = new HistoryRankAdapter(requireContext);
        this.adapter = historyRankAdapter;
        this.mHFAdapter = new HeaderAndFooterRecyclerViewAdapter(historyRankAdapter);
        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getBinding().recyclerView.setAdapter(this.mHFAdapter);
        getBinding().recyclerView.addOnScrollListener(new EndlessRecyclerOnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment$initView$1
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
            
                r2 = r1.this$0.mPresenter;
             */
            @Override // com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener, com.zjwh.android_wh_physicalfitness.view.recycler.OnListLoadNextPageListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onLoadNextPage(@org.jetbrains.annotations.NotNull android.view.View r2) {
                /*
                    r1 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment r2 = com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentRankHistoryBinding r2 = com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment.access$getBinding(r2)
                    androidx.recyclerview.widget.RecyclerView r2 = r2.recyclerView
                    com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter$State r2 = com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils.getFooterViewState(r2)
                    com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter$State r0 = com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter.State.Loading
                    if (r2 != r0) goto L16
                    return
                L16:
                    com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment r2 = com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment.this
                    com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract$IHistoryPresenter r2 = com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment.access$getMPresenter$p(r2)
                    if (r2 == 0) goto L27
                    com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment.this
                    android.content.Context r0 = r0.getContext()
                    r2.loadMore(r0)
                L27:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankHistoryFragment$initView$1.onLoadNextPage(android.view.View):void");
            }
        });
    }
}
