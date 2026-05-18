package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.RankReportAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentRankBinding;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankCheatBean;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankCheatListBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportFragment;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.FabScrollLayout;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter;
import com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001'B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001a\u001a\u00020\u0014H\u0016J\u0012\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u0014H\u0016J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"H\u0016J\u001a\u0010#\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentRankBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportContract$IView;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankReportAdapter;", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportContract$IPresenter;", "presenter", "getPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportContract$IPresenter;", "showMe", "", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "initView", "", "loadData", "onDestroy", "removeMoreItem", "hasMore", "showEmpty", "showFinish", "showFirstError", "error", "", "showMoreError", "showMoreItem", "showPerData", "pageNum", "", "showView", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankCheatListBean;", "isFirst", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRankReportFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RankReportFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n350#2,7:220\n1#3:227\n*S KotlinDebug\n*F\n+ 1 RankReportFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportFragment\n*L\n121#1:220,7\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RankReportFragment extends BaseFragment<FragmentRankBinding> implements StatusAction, RankReportContract.IView {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private RankReportAdapter mAdapter = new RankReportAdapter();

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @Nullable
    private RankReportContract.IPresenter mPresenter;
    private boolean showMe;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportFragment$Companion;", "", "()V", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankReportFragment;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final RankReportFragment newInstance() {
            Bundle bundle = new Bundle();
            RankReportFragment rankReportFragment = new RankReportFragment();
            rankReportFragment.setArguments(bundle);
            return rankReportFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final RankReportFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMoreError$lambda$2(RankReportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerViewStateUtils.setFooterViewState(this$0.requireActivity(), this$0.getBinding().recyclerView, 20, LoadingFooter.State.Loading, null);
        this$0.getPresenter().getData(this$0.requireContext());
    }

    @NotNull
    public final RankReportContract.IPresenter getPresenter() {
        if (this.mPresenter == null) {
            this.mPresenter = new RankReportPImpl(this);
        }
        RankReportContract.IPresenter iPresenter = this.mPresenter;
        Intrinsics.checkNotNull(iPresenter);
        return iPresenter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.mHFAdapter = new HeaderAndFooterRecyclerViewAdapter(this.mAdapter);
        getBinding().recyclerView.setAdapter(this.mAdapter);
        FabScrollLayout floatingView = getBinding().floatingView;
        Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
        ViewExtKt.gone(floatingView);
        getBinding().recyclerView.addOnScrollListener(new EndlessRecyclerOnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportFragment$initView$1
            @Override // com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener, com.zjwh.android_wh_physicalfitness.view.recycler.OnListLoadNextPageListener
            public void onLoadNextPage(@NotNull View view) {
                FragmentRankBinding binding;
                Intrinsics.checkNotNullParameter(view, "view");
                binding = RankReportFragment.this.getBinding();
                RecyclerViewStateUtils.getFooterViewState(binding.recyclerView);
                LoadingFooter.State state = LoadingFooter.State.Loading;
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                boolean z;
                FragmentRankBinding binding;
                FragmentRankBinding binding2;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                z = RankReportFragment.this.showMe;
                if (z) {
                    if (newState == 0) {
                        binding = RankReportFragment.this.getBinding();
                        binding.floatingView.show();
                    } else {
                        if (newState != 1) {
                            return;
                        }
                        binding2 = RankReportFragment.this.getBinding();
                        binding2.floatingView.hide();
                    }
                }
            }
        });
        getBinding().rankSmart.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportFragment$initView$2
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NotNull RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                RankReportFragment.this.getPresenter().loadMore(RankReportFragment.this.requireContext());
            }

            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public void onRefresh(@NotNull RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                RankReportFragment.this.getPresenter().getData(RankReportFragment.this.requireContext());
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        getPresenter().getData(requireContext());
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RankReportContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            Intrinsics.checkNotNull(iPresenter);
            iPresenter.onDestroy();
            this.mPresenter = null;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void removeMoreItem(boolean hasMore) {
        getBinding().rankSmart.finishLoadMore();
        if (this.mAdapter != null) {
            if (hasMore) {
                RecyclerViewStateUtils.setFooterViewState(getBinding().recyclerView, LoadingFooter.State.Normal);
            } else {
                getBinding().rankSmart.finishRefreshWithNoMoreData();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showComplete() {
        StatusAction.DefaultImpls.showComplete(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void showEmpty() {
        if (hasExist()) {
            this.showMe = false;
            FabScrollLayout floatingView = getBinding().floatingView;
            Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
            ViewExtKt.gone(floatingView);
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

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void showFinish() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void showFirstError(@Nullable String error) {
        if (hasExist()) {
            FabScrollLayout floatingView = getBinding().floatingView;
            Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
            ViewExtKt.gone(floatingView);
            showError(null, error, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportFragment$showFirstError$1
                @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
                public void onRetry(@NotNull StatusLayout layout) {
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    RankReportFragment.this.getPresenter().getData(RankReportFragment.this.requireContext());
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

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void showMoreError(@Nullable String error) {
        if (hasExist()) {
            this.showMe = false;
            FabScrollLayout floatingView = getBinding().floatingView;
            Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
            ViewExtKt.gone(floatingView);
            RecyclerViewStateUtils.setFooterViewState(requireActivity(), getBinding().recyclerView, 20, LoadingFooter.State.NetWorkError, new View.OnClickListener() { // from class: rm0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankReportFragment.showMoreError$lambda$2(RankReportFragment.this, view);
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void showMoreItem() {
        RecyclerViewStateUtils.setFooterViewState(getActivity(), getBinding().recyclerView, 20, LoadingFooter.State.Loading, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void showPerData(int pageNum) {
        if (pageNum == 1) {
            StatusAction.DefaultImpls.showLoading$default(this, 0, 1, null);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankReportContract.IView
    public void showView(@Nullable RankCheatListBean bean, boolean isFirst) {
        List<RankCheatBean> list;
        showComplete();
        if ((bean != null ? bean.getSelf() : null) != null) {
            this.showMe = true;
            FabScrollLayout floatingView = getBinding().floatingView;
            Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
            ViewExtKt.visible(floatingView);
            List<RankCheatBean> list2 = bean.getList();
            Intrinsics.checkNotNullExpressionValue(list2, "getList(...)");
            Iterator<RankCheatBean> it = list2.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (it.next().getUid() == bean.getSelf().getUid()) {
                    break;
                } else {
                    i++;
                }
            }
            getBinding().tvNumberMe.setText(i > 0 ? String.valueOf(i + 1) : "未上榜");
            Utils.setIcon(requireContext(), bean.getSelf().getIconUrl(), getBinding().tvHeadMe, bean.getSelf().getSex());
            getBinding().tvTagViewUnit.setText("");
            String str = (UserManager.getInstance().getUnId() == 26702 || UserManager.getInstance().getUnId() == 26703) ? "作弊%d次" : "可疑%d次";
            int length = String.valueOf(bean.getSelf().getCount()).length();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), str, Arrays.copyOf(new Object[]{Integer.valueOf(bean.getSelf().getCount())}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            TextView tvTagView = getBinding().tvTagView;
            Intrinsics.checkNotNullExpressionValue(tvTagView, "tvTagView");
            int i2 = length + 2;
            AppExtendKt.setTextSpan(tvTagView, format, AppExtendKt.go(TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(format.length())), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.white_a60))), AppExtendKt.go(TuplesKt.to(0, 2), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.white))), AppExtendKt.go(TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(format.length())), new RelativeSizeSpan(0.6f)), AppExtendKt.go(TuplesKt.to(0, 2), new RelativeSizeSpan(0.6f)));
            getBinding().tvTitle.setText("我");
        } else {
            this.showMe = false;
            FabScrollLayout floatingView2 = getBinding().floatingView;
            Intrinsics.checkNotNullExpressionValue(floatingView2, "floatingView");
            ViewExtKt.gone(floatingView2);
        }
        if (isFirst) {
            this.mAdapter.getData().clear();
            getBinding().rankSmart.finishRefresh();
            this.mAdapter.setList(bean != null ? bean.getList() : null, false);
        } else {
            getBinding().rankSmart.finishLoadMore();
            if (bean == null || (list = bean.getList()) == null) {
                return;
            }
            this.mAdapter.addData((Collection) list);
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
