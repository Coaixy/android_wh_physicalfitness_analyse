package com.zjwh.android_wh_physicalfitness.mvi.survey;

import com.zjwh.android_wh_physicalfitness.adapter.WinnerAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityWinnerListBinding;
import com.zjwh.android_wh_physicalfitness.entity.WinnerEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/survey/WinnerListActivity$loadWinnerList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/WinnerEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WinnerListActivity$loadWinnerList$1 implements HttpCallback<List<? extends WinnerEntity>> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ WinnerListActivity this$0;

    public WinnerListActivity$loadWinnerList$1(boolean z, WinnerListActivity winnerListActivity) {
        this.$isRefresh = z;
        this.this$0 = winnerListActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        ActivityWinnerListBinding binding;
        int i;
        ActivityWinnerListBinding binding2;
        if (this.$isRefresh) {
            binding2 = this.this$0.getBinding();
            binding2.smartRefresh.finishRefresh();
        } else {
            binding = this.this$0.getBinding();
            binding.smartRefresh.finishLoadMore();
            WinnerListActivity winnerListActivity = this.this$0;
            i = winnerListActivity.pageNum;
            winnerListActivity.pageNum = i - 1;
        }
        this.this$0.updateEmptyView();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public /* bridge */ /* synthetic */ void onSuccess(List<? extends WinnerEntity> list) {
        onSuccess2((List<WinnerEntity>) list);
    }

    /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
    public void onSuccess2(@Nullable List<WinnerEntity> result) {
        ActivityWinnerListBinding binding;
        ActivityWinnerListBinding binding2;
        WinnerAdapter adapter;
        ActivityWinnerListBinding binding3;
        WinnerAdapter adapter2;
        if (this.$isRefresh) {
            binding3 = this.this$0.getBinding();
            binding3.smartRefresh.finishRefresh();
            adapter2 = this.this$0.getAdapter();
            adapter2.setNewInstance(result != null ? CollectionsKt.toMutableList((Collection) result) : null);
        } else {
            binding = this.this$0.getBinding();
            binding.smartRefresh.finishLoadMore();
            List<WinnerEntity> list = result;
            if (list == null || list.isEmpty()) {
                binding2 = this.this$0.getBinding();
                binding2.smartRefresh.finishLoadMoreWithNoMoreData();
            } else {
                adapter = this.this$0.getAdapter();
                adapter.addData((Collection) list);
            }
        }
        this.this$0.updateEmptyView();
    }
}
