package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.cdo.oaps.ad.Launcher;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentAiHistoryBinding;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.SportRecorderListViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AIHistoryFragment$smartRefreshListener$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AIHistoryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIHistoryFragment$smartRefreshListener$1(AIHistoryFragment aIHistoryFragment) {
        super(0);
        this.this$0 = aIHistoryFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(AIHistoryFragment this$0, RefreshLayout it) {
        SportRecorderListViewModel sportRecorderListViewModel;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        sportRecorderListViewModel = this$0.viewModel;
        sportRecorderListViewModel.setPageIndex(1);
        this$0.requestData(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(AIHistoryFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.requestData(false);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FragmentAiHistoryBinding binding;
        FragmentAiHistoryBinding binding2;
        binding = this.this$0.getBinding();
        SmartRefreshLayout smartRefreshLayout = binding.smartRefresh;
        final AIHistoryFragment aIHistoryFragment = this.this$0;
        smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OooO00o
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                AIHistoryFragment$smartRefreshListener$1.invoke$lambda$0(AIHistoryFragment.this, refreshLayout);
            }
        });
        binding2 = this.this$0.getBinding();
        SmartRefreshLayout smartRefreshLayout2 = binding2.smartRefresh;
        final AIHistoryFragment aIHistoryFragment2 = this.this$0;
        smartRefreshLayout2.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OooO0O0
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                AIHistoryFragment$smartRefreshListener$1.invoke$lambda$1(AIHistoryFragment.this, refreshLayout);
            }
        });
    }
}
