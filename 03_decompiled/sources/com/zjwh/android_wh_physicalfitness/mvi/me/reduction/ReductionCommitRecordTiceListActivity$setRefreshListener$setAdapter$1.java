package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import androidx.recyclerview.widget.RecyclerView;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.PhysicalFreeTestApplyListAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordTiceListBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "data", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyList;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordTiceListActivity$setRefreshListener$setAdapter$1 extends Lambda implements Function1<PhysicalFreeTestApplyList, Unit> {
    final /* synthetic */ ReductionCommitRecordTiceListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionCommitRecordTiceListActivity$setRefreshListener$setAdapter$1(ReductionCommitRecordTiceListActivity reductionCommitRecordTiceListActivity) {
        super(1);
        this.this$0 = reductionCommitRecordTiceListActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhysicalFreeTestApplyList physicalFreeTestApplyList) {
        invoke2(physicalFreeTestApplyList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull PhysicalFreeTestApplyList data) {
        PhysicalFreeTestApplyListAdapter physicalFreeTestApplyListAdapter;
        ActivityReductionCommitRecordTiceListBinding binding;
        PhysicalFreeTestApplyListAdapter physicalFreeTestApplyListAdapter2;
        Intrinsics.checkNotNullParameter(data, "data");
        physicalFreeTestApplyListAdapter = this.this$0.adapter;
        physicalFreeTestApplyListAdapter.setNewInstance(data);
        this.this$0.isRvEmpty();
        binding = this.this$0.getBinding();
        RecyclerView recyclerView = binding.rvList;
        physicalFreeTestApplyListAdapter2 = this.this$0.adapter;
        recyclerView.setVisibility(physicalFreeTestApplyListAdapter2.getData().isEmpty() ^ true ? 0 : 8);
    }
}
