package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordTiceListBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyList;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordTiceListActivity$setRefreshListener$1$2 extends Lambda implements Function1<PhysicalFreeTestApplyList, Unit> {
    final /* synthetic */ Function1<PhysicalFreeTestApplyList, Unit> $setAdapter;
    final /* synthetic */ ReductionCommitRecordTiceListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReductionCommitRecordTiceListActivity$setRefreshListener$1$2(ReductionCommitRecordTiceListActivity reductionCommitRecordTiceListActivity, Function1<? super PhysicalFreeTestApplyList, Unit> function1) {
        super(1);
        this.this$0 = reductionCommitRecordTiceListActivity;
        this.$setAdapter = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhysicalFreeTestApplyList physicalFreeTestApplyList) {
        invoke2(physicalFreeTestApplyList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull PhysicalFreeTestApplyList requestData) {
        ActivityReductionCommitRecordTiceListBinding binding;
        Intrinsics.checkNotNullParameter(requestData, "$this$requestData");
        binding = this.this$0.getBinding();
        binding.srl.finishRefresh();
        this.$setAdapter.invoke(requestData);
    }
}
