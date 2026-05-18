package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyTiceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyTiceViewModel;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyTiceActivity$initData$5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ReductionApplyTiceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionApplyTiceActivity$initData$5(ReductionApplyTiceActivity reductionApplyTiceActivity) {
        super(0);
        this.this$0 = reductionApplyTiceActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean satisfyCondition;
        ActivityReductionApplyTiceBinding binding;
        ReductionAdapter reductionAdapter;
        satisfyCondition = this.this$0.satisfyCondition(true);
        if (satisfyCondition) {
            binding = this.this$0.getBinding();
            binding.tvCommit.setEnabled(false);
            ReductionApplyTiceActivity reductionApplyTiceActivity = this.this$0;
            reductionAdapter = reductionApplyTiceActivity.adapter;
            if (reductionAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                reductionAdapter = null;
            }
            List<ImageUploadItem> realData = reductionAdapter.realData();
            final ReductionApplyTiceActivity reductionApplyTiceActivity2 = this.this$0;
            ReductionApplyTiceActivity.upImg$default(reductionApplyTiceActivity, realData, null, 0, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$initData$5.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String images) {
                    ReductionApplyTiceViewModel viewModel;
                    long j;
                    ActivityReductionApplyTiceBinding binding2;
                    Intrinsics.checkNotNullParameter(images, "images");
                    viewModel = ReductionApplyTiceActivity.this.getViewModel();
                    j = ReductionApplyTiceActivity.this.physicalId;
                    binding2 = ReductionApplyTiceActivity.this.getBinding();
                    String obj = binding2.etInput.getText().toString();
                    final ReductionApplyTiceActivity reductionApplyTiceActivity3 = ReductionApplyTiceActivity.this;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity.initData.5.1.1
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
                            ActivityReductionApplyTiceBinding binding3;
                            binding3 = ReductionApplyTiceActivity.this.getBinding();
                            binding3.tvCommit.setEnabled(true);
                        }
                    };
                    final ReductionApplyTiceActivity reductionApplyTiceActivity4 = ReductionApplyTiceActivity.this;
                    viewModel.applyPhysicalFreeTest(j, obj, images, function0, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity.initData.5.1.2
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
                            ToastUtil.INSTANCE.showToast("申请提交成功");
                            ReductionApplyTiceActivity.this.finish();
                        }
                    });
                }
            }, 6, null);
        }
    }
}
