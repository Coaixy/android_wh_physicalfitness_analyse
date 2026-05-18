package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.PrizeListAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityPrizeListBinding;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.me.PrizeListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.PrizeListActivity$getData$1;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter;
import com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/PrizeListActivity$getData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PrizeListActivity$getData$1 implements HttpCallback<List<? extends PrizeListBean>> {
    final /* synthetic */ int $pageNum;
    final /* synthetic */ PrizeListActivity this$0;

    public PrizeListActivity$getData$1(PrizeListActivity prizeListActivity, int i) {
        this.this$0 = prizeListActivity;
        this.$pageNum = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$0(PrizeListActivity this$0, View view) {
        ActivityPrizeListBinding binding;
        int i;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        binding = this$0.getBinding();
        RecyclerViewStateUtils.setFooterViewState(this$0, binding.rvGift, 20, LoadingFooter.State.Loading, null);
        i = this$0.mPageNum;
        this$0.getData(i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        int i;
        ActivityPrizeListBinding binding;
        if (this.this$0.isFinishing()) {
            return;
        }
        i = this.this$0.mPageNum;
        if (i == 1) {
            final PrizeListActivity prizeListActivity = this.this$0;
            prizeListActivity.showError(null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.PrizeListActivity$getData$1$onError$1
                @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
                public void onRetry(@NotNull StatusLayout layout) {
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    PrizeListActivity prizeListActivity2 = PrizeListActivity.this;
                    prizeListActivity2.showDialog(prizeListActivity2.getString(R.string.txt_loading));
                    PrizeListActivity.this.getData(1);
                }
            });
            return;
        }
        PrizeListActivity prizeListActivity2 = this.this$0;
        binding = prizeListActivity2.getBinding();
        RecyclerView recyclerView = binding.rvGift;
        LoadingFooter.State state = LoadingFooter.State.NetWorkError;
        final PrizeListActivity prizeListActivity3 = this.this$0;
        RecyclerViewStateUtils.setFooterViewState(prizeListActivity2, recyclerView, 20, state, new View.OnClickListener() { // from class: wj0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrizeListActivity$getData$1.onError$lambda$0(PrizeListActivity.this, view);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityPrizeListBinding binding;
        binding = this.this$0.getBinding();
        binding.srlRefresh.setRefreshing(false);
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable List<? extends PrizeListBean> result) {
        int i;
        PrizeListAdapter prizeListAdapter;
        boolean z;
        HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter;
        HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter2;
        ActivityPrizeListBinding binding;
        PrizeListAdapter prizeListAdapter2;
        int i2;
        PrizeListAdapter prizeListAdapter3;
        if (this.this$0.isFinishing()) {
            return;
        }
        this.this$0.showComplete();
        List<? extends PrizeListBean> list = result;
        if (list == null || list.isEmpty()) {
            i = this.this$0.mPageNum;
            if (i == 1) {
                PrizeListActivity prizeListActivity = this.this$0;
                prizeListActivity.showEmptyLayout(ContextCompat.getDrawable(prizeListActivity, R.drawable.empty_prize_icon), "暂无任何奖励");
            }
            this.this$0.mHasMoreItem = false;
        } else {
            if (this.$pageNum == 1) {
                prizeListAdapter3 = this.this$0.mAdapter;
                Intrinsics.checkNotNull(prizeListAdapter3);
                prizeListAdapter3.setList(result);
            } else {
                prizeListAdapter2 = this.this$0.mAdapter;
                Intrinsics.checkNotNull(prizeListAdapter2);
                prizeListAdapter2.addList(result);
            }
            this.this$0.mHasMoreItem = result.size() >= 20;
            PrizeListActivity prizeListActivity2 = this.this$0;
            i2 = prizeListActivity2.mPageNum;
            prizeListActivity2.mPageNum = i2 + 1;
        }
        prizeListAdapter = this.this$0.mAdapter;
        if (prizeListAdapter != null) {
            z = this.this$0.mHasMoreItem;
            if (z) {
                binding = this.this$0.getBinding();
                RecyclerViewStateUtils.setFooterViewState(binding.rvGift, LoadingFooter.State.Normal);
                return;
            }
            headerAndFooterRecyclerViewAdapter = this.this$0.mHFAdapter;
            Intrinsics.checkNotNull(headerAndFooterRecyclerViewAdapter);
            headerAndFooterRecyclerViewAdapter2 = this.this$0.mHFAdapter;
            Intrinsics.checkNotNull(headerAndFooterRecyclerViewAdapter2);
            headerAndFooterRecyclerViewAdapter.removeFooterView(headerAndFooterRecyclerViewAdapter2.getFooterView());
        }
    }
}
