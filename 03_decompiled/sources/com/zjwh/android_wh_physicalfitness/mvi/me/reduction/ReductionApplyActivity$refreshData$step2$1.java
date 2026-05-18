package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReductionApplyEntity;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyActivity$refreshData$step2$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ReductionApplyActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionApplyActivity$refreshData$step2$1(ReductionApplyActivity reductionApplyActivity) {
        super(0);
        this.this$0 = reductionApplyActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ReductionApplyViewModel viewModel;
        viewModel = this.this$0.getViewModel();
        final ReductionApplyActivity reductionApplyActivity = this.this$0;
        viewModel.requestData(new Function1<ReductionApplyEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity$refreshData$step2$1.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ReductionApplyEntity reductionApplyEntity) {
                invoke2(reductionApplyEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ReductionApplyEntity requestData) {
                ActivityReductionApplyBinding binding;
                ActivityReductionApplyBinding binding2;
                ActivityReductionApplyBinding binding3;
                ActivityReductionApplyBinding binding4;
                ActivityReductionApplyBinding binding5;
                ActivityReductionApplyBinding binding6;
                ActivityReductionApplyBinding binding7;
                Intrinsics.checkNotNullParameter(requestData, "$this$requestData");
                ReductionApplyActivity.this.showComplete();
                binding = ReductionApplyActivity.this.getBinding();
                binding.tvSemester.setText("学期：" + requestData.getSemeterName());
                binding2 = ReductionApplyActivity.this.getBinding();
                binding2.tvMorningRun.setVisibility(requestData.isShowMorningRun() ? 0 : 8);
                if (requestData.isShowMorningRun()) {
                    binding7 = ReductionApplyActivity.this.getBinding();
                    binding7.tvMorningRun.setText(requestData.morningRunDes());
                }
                binding3 = ReductionApplyActivity.this.getBinding();
                binding3.tvKewaiRun.setVisibility(requestData.isShowOutRun() ? 0 : 8);
                if (requestData.isShowOutRun()) {
                    binding6 = ReductionApplyActivity.this.getBinding();
                    binding6.tvKewaiRun.setText(requestData.outRunDes());
                }
                binding4 = ReductionApplyActivity.this.getBinding();
                binding4.tvIndoorRun.setVisibility(requestData.isShowIndoorReduced() ? 0 : 8);
                if (requestData.isShowIndoorReduced()) {
                    binding5 = ReductionApplyActivity.this.getBinding();
                    binding5.tvIndoorRun.setText(requestData.indoorReducedDes());
                }
            }
        });
    }
}
