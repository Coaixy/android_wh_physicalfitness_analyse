package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.RankingListAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentRankBinding;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.FabScrollLayout;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001$B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u000fH\u0016J'\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0002\u0010!J\u0012\u0010\"\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\u0019H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankDepartFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentRankBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IPresenter;", "showMe", "", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "initView", "", "loadData", "onDestroy", "onResume", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "showData", "items", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "showEmpty", "showError", "message", "", "type", "", CommonConstant.KEY_GENDER, "(Ljava/lang/String;ILjava/lang/Integer;)V", "showMeData", "item", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RankDepartFragment extends BaseFragment<FragmentRankBinding> implements RankContract.IView, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private RankingListAdapter mAdapter;

    @Nullable
    private RankContract.IPresenter mPresenter;
    private boolean showMe;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankDepartFragment$Companion;", "", "()V", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankDepartFragment;", MyKey.RANK_DAY, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final RankDepartFragment newInstance(@Nullable String rankDay) {
            Bundle bundle = new Bundle();
            bundle.putString(RankPImpl.EXTRA_RANK_DAY, rankDay);
            RankDepartFragment rankDepartFragment = new RankDepartFragment();
            rankDepartFragment.setArguments(bundle);
            return rankDepartFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final RankDepartFragment newInstance(@Nullable String str) {
        return INSTANCE.newInstance(str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        RankPImpl rankPImpl = new RankPImpl(this, 0, 2, null);
        this.mPresenter = rankPImpl;
        rankPImpl.initExtra(getArguments());
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        RecyclerView recyclerView = getBinding().recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        RankingListAdapter rankingListAdapter = new RankingListAdapter();
        this.mAdapter = rankingListAdapter;
        recyclerView.setAdapter(rankingListAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankDepartFragment$loadData$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView2, int newState) {
                boolean z;
                FragmentRankBinding binding;
                FragmentRankBinding binding2;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                z = RankDepartFragment.this.showMe;
                if (z) {
                    if (newState == 0) {
                        binding = RankDepartFragment.this.getBinding();
                        binding.floatingView.show();
                    } else {
                        if (newState != 1) {
                            return;
                        }
                        binding2 = RankDepartFragment.this.getBinding();
                        binding2.floatingView.hide();
                    }
                }
            }
        });
        getBinding().rankSmart.setEnableLoadMore(false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RankContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            iPresenter.onDestroy();
        }
        this.mPresenter = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getIsViewCreated()) {
            showComplete();
            RankContract.IPresenter iPresenter = this.mPresenter;
            if (iPresenter != null) {
                iPresenter.requestRankList(getActivity(), 3, null);
            }
            setViewCreated(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        RankContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            iPresenter.onSaveInstanceState(outState);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showComplete() {
        StatusAction.DefaultImpls.showComplete(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IView
    public void showData(@NotNull List<RankBean> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (hasExist()) {
            getBinding().rankSmart.finishRefresh();
            showComplete();
            RankingListAdapter rankingListAdapter = this.mAdapter;
            if (rankingListAdapter != null) {
                rankingListAdapter.setRankBeanData(items);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IView
    public void showEmpty() {
        this.showMe = false;
        FabScrollLayout floatingView = getBinding().floatingView;
        Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
        ViewExtKt.gone(floatingView);
        showEmptyLayout(ContextCompat.getDrawable(requireActivity(), R.drawable.empty_icon), "暂无榜单数据");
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

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IView
    public void showMeData(@Nullable RankBean item) {
        String str;
        if (item == null) {
            this.showMe = false;
            FabScrollLayout floatingView = getBinding().floatingView;
            Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
            ViewExtKt.gone(floatingView);
            return;
        }
        this.showMe = true;
        FabScrollLayout floatingView2 = getBinding().floatingView;
        Intrinsics.checkNotNullExpressionValue(floatingView2, "floatingView");
        ViewExtKt.visible(floatingView2);
        getBinding().tvNumberMe.setText(item.getOrder() > 0 ? String.valueOf(item.getOrder()) : "未上榜");
        Utils.setIcon(requireContext(), item.getLogo(), getBinding().tvHeadMe, item.getGender());
        getBinding().tvTagViewUnit.setText("公里/人");
        TextView textView = getBinding().tvTagView;
        if (item.getLength() > 0.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(Utils.convertKmDouble(item.getLength()))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "";
        }
        textView.setText(str);
        getBinding().tvTitle.setText("我");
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

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IView
    public void showError(@NotNull String message, final int type, @Nullable final Integer gender) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (hasExist()) {
            this.showMe = false;
            FabScrollLayout floatingView = getBinding().floatingView;
            Intrinsics.checkNotNullExpressionValue(floatingView, "floatingView");
            ViewExtKt.gone(floatingView);
            showError((Drawable) null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankDepartFragment$showError$1
                @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
                public void onRetry(@NotNull StatusLayout layout) {
                    RankContract.IPresenter iPresenter;
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    iPresenter = RankDepartFragment.this.mPresenter;
                    if (iPresenter != null) {
                        iPresenter.requestRankList(RankDepartFragment.this.requireActivity(), type, gender);
                    }
                }
            });
        }
    }
}
