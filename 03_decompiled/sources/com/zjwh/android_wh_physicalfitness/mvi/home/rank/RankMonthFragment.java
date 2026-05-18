package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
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
import com.zjwh.android_wh_physicalfitness.databinding.RankMonthFragmentBinding;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract;
import com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankMonthFragment;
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

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001'B\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\u00020\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J'\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0002\u0010$J\u0012\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0015H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankMonthFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/RankMonthFragmentBinding;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$OnItemClickListener;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankContract$IPresenter;", "showMe", "", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "initView", "", "loadData", "onDestroy", "onItemClickListener", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "onResume", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "showData", "items", "", "showEmpty", "showError", "message", "", "type", "", CommonConstant.KEY_GENDER, "(Ljava/lang/String;ILjava/lang/Integer;)V", "showMeData", "item", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RankMonthFragment extends BaseFragment<RankMonthFragmentBinding> implements RankingListAdapter.OnItemClickListener, RankContract.IView, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private RankingListAdapter mAdapter;

    @Nullable
    private RankContract.IPresenter mPresenter;
    private boolean showMe;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankMonthFragment$Companion;", "", "()V", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/rank/RankMonthFragment;", MyKey.RANK_DAY, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final RankMonthFragment newInstance(@Nullable String rankDay) {
            Bundle bundle = new Bundle();
            bundle.putString(RankPImpl.EXTRA_RANK_DAY, rankDay);
            RankMonthFragment rankMonthFragment = new RankMonthFragment();
            rankMonthFragment.setArguments(bundle);
            return rankMonthFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$4$lambda$0(RankMonthFragmentBinding this_with, RankMonthFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_with.tvTypeBoy.setSelected(true);
        this_with.tvTypeGirl.setSelected(false);
        this_with.tvTypeDepart.setSelected(false);
        this_with.tvTypeClass.setSelected(false);
        this$0.showDialog(this$0.getString(R.string.txt_loading));
        RankContract.IPresenter iPresenter = this$0.mPresenter;
        if (iPresenter != null) {
            iPresenter.requestRankList(this$0.getActivity(), 1, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$4$lambda$1(RankMonthFragmentBinding this_with, RankMonthFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_with.tvTypeBoy.setSelected(false);
        this_with.tvTypeGirl.setSelected(true);
        this_with.tvTypeDepart.setSelected(false);
        this_with.tvTypeClass.setSelected(false);
        this$0.showDialog(this$0.getString(R.string.txt_loading));
        RankContract.IPresenter iPresenter = this$0.mPresenter;
        if (iPresenter != null) {
            iPresenter.requestRankList(this$0.getActivity(), 1, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$4$lambda$2(RankMonthFragmentBinding this_with, RankMonthFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_with.tvTypeBoy.setSelected(false);
        this_with.tvTypeGirl.setSelected(false);
        this_with.tvTypeDepart.setSelected(true);
        this_with.tvTypeClass.setSelected(false);
        this$0.showDialog(this$0.getString(R.string.txt_loading));
        RankContract.IPresenter iPresenter = this$0.mPresenter;
        if (iPresenter != null) {
            iPresenter.requestRankList(this$0.getActivity(), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$4$lambda$3(RankMonthFragmentBinding this_with, RankMonthFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_with.tvTypeBoy.setSelected(false);
        this_with.tvTypeGirl.setSelected(false);
        this_with.tvTypeDepart.setSelected(false);
        this_with.tvTypeClass.setSelected(true);
        this$0.showDialog(this$0.getString(R.string.txt_loading));
        RankContract.IPresenter iPresenter = this$0.mPresenter;
        if (iPresenter != null) {
            iPresenter.requestRankList(this$0.getActivity(), 2, null);
        }
    }

    @JvmStatic
    @NotNull
    public static final RankMonthFragment newInstance(@Nullable String str) {
        return INSTANCE.newInstance(str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        RankPImpl rankPImpl = new RankPImpl(this, 2);
        this.mPresenter = rankPImpl;
        rankPImpl.initExtra(getArguments());
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        final RankMonthFragmentBinding binding = getBinding();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        RankingListAdapter rankingListAdapter = new RankingListAdapter();
        this.mAdapter = rankingListAdapter;
        rankingListAdapter.setOnItemClickListener(this);
        binding.recyclerView.setAdapter(this.mAdapter);
        binding.recyclerView.setNestedScrollingEnabled(false);
        getBinding().recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankMonthFragment$loadData$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                boolean z;
                RankMonthFragmentBinding binding2;
                RankMonthFragmentBinding binding3;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                z = RankMonthFragment.this.showMe;
                if (z) {
                    if (newState == 0) {
                        binding2 = RankMonthFragment.this.getBinding();
                        binding2.floatingView.show();
                    } else {
                        if (newState != 1) {
                            return;
                        }
                        binding3 = RankMonthFragment.this.getBinding();
                        binding3.floatingView.hide();
                    }
                }
            }
        });
        binding.tvTypeBoy.setSelected(true);
        binding.tvTypeBoy.setOnClickListener(new View.OnClickListener() { // from class: lm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankMonthFragment.loadData$lambda$4$lambda$0(RankMonthFragmentBinding.this, this, view);
            }
        });
        binding.tvTypeGirl.setOnClickListener(new View.OnClickListener() { // from class: mm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankMonthFragment.loadData$lambda$4$lambda$1(RankMonthFragmentBinding.this, this, view);
            }
        });
        binding.tvTypeDepart.setOnClickListener(new View.OnClickListener() { // from class: nm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankMonthFragment.loadData$lambda$4$lambda$2(RankMonthFragmentBinding.this, this, view);
            }
        });
        binding.tvTypeClass.setOnClickListener(new View.OnClickListener() { // from class: om0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankMonthFragment.loadData$lambda$4$lambda$3(RankMonthFragmentBinding.this, this, view);
            }
        });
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

    @Override // com.zjwh.android_wh_physicalfitness.adapter.RankingListAdapter.OnItemClickListener
    public void onItemClickListener(@NotNull RankBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getIsViewCreated()) {
            showComplete();
            RankContract.IPresenter iPresenter = this.mPresenter;
            if (iPresenter != null) {
                iPresenter.requestRankList(getActivity(), 1, 1);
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
            dismissLoadingDialog();
            showComplete();
            RankingListAdapter rankingListAdapter = this.mAdapter;
            if (rankingListAdapter != null) {
                rankingListAdapter.setRankBeanData(items);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankContract.IView
    public void showEmpty() {
        dismissLoadingDialog();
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
            dismissLoadingDialog();
            showError((Drawable) null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.rank.RankMonthFragment$showError$1
                @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
                public void onRetry(@NotNull StatusLayout layout) {
                    RankContract.IPresenter iPresenter;
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    iPresenter = RankMonthFragment.this.mPresenter;
                    if (iPresenter != null) {
                        iPresenter.requestRankList(RankMonthFragment.this.requireActivity(), type, gender);
                    }
                }
            });
        }
    }
}
