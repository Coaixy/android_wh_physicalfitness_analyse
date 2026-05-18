package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordTiceListBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyList;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionCommitRecordTiceListViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordTiceListActivity$setRefreshListener$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<PhysicalFreeTestApplyList, Unit> $setAdapter;
    final /* synthetic */ ReductionCommitRecordTiceListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReductionCommitRecordTiceListActivity$setRefreshListener$2(ReductionCommitRecordTiceListActivity reductionCommitRecordTiceListActivity, Function1<? super PhysicalFreeTestApplyList, Unit> function1) {
        super(0);
        this.this$0 = reductionCommitRecordTiceListActivity;
        this.$setAdapter = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ReductionCommitRecordTiceListViewModel viewModel;
        viewModel = this.this$0.getViewModel();
        final ReductionCommitRecordTiceListActivity reductionCommitRecordTiceListActivity = this.this$0;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionCommitRecordTiceListActivity$setRefreshListener$2.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ActivityReductionCommitRecordTiceListBinding binding;
                binding = ReductionCommitRecordTiceListActivity.this.getBinding();
                binding.srl.finishRefresh();
            }
        };
        final Function1<PhysicalFreeTestApplyList, Unit> function1 = this.$setAdapter;
        viewModel.requestData(function0, new Function1<PhysicalFreeTestApplyList, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionCommitRecordTiceListActivity$setRefreshListener$2.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PhysicalFreeTestApplyList physicalFreeTestApplyList) {
                invoke2(physicalFreeTestApplyList);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PhysicalFreeTestApplyList requestData) {
                Intrinsics.checkNotNullParameter(requestData, "$this$requestData");
                function1.invoke(requestData);
            }
        });
    }
}
