package com.zjwh.android_wh_physicalfitness.activity;

import androidx.constraintlayout.widget.Group;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRunPlanBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunPlanActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanActivity.kt\ncom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$initListener$5\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1038:1\n254#2:1039\n*S KotlinDebug\n*F\n+ 1 RunPlanActivity.kt\ncom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$initListener$5\n*L\n184#1:1039\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RunPlanActivity$initListener$5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ RunPlanActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunPlanActivity$initListener$5(RunPlanActivity runPlanActivity) {
        super(0);
        this.this$0 = runPlanActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        int i;
        ActivityRunPlanBinding binding;
        i = this.this$0.currentStep;
        if (i != 3) {
            this.this$0.toggleStepTwoDown();
            return;
        }
        binding = this.this$0.getBinding();
        Group runPlanStepTowRDown = binding.runPlanStepTowRDown;
        Intrinsics.checkNotNullExpressionValue(runPlanStepTowRDown, "runPlanStepTowRDown");
        if (runPlanStepTowRDown.getVisibility() == 0) {
            this.this$0.toggleStepTwoDown();
        } else {
            this.this$0.toggleStepTwoDown();
        }
    }
}
