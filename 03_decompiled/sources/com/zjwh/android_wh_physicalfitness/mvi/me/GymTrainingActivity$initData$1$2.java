package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.GymTrainingData;
import com.zjwh.android_wh_physicalfitness.entity.TaskRuleDetail;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.GymTrainingViewModel;
import com.zjwh.android_wh_physicalfitness.view.dialog.GymRuleDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingActivity$initData$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ GymTrainingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GymTrainingActivity$initData$1$2(GymTrainingActivity gymTrainingActivity) {
        super(0);
        this.this$0 = gymTrainingActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        GymTrainingViewModel viewModel;
        TaskRuleDetail taskRuleDetail;
        viewModel = this.this$0.getViewModel();
        GymTrainingData value = viewModel.getTrainingDetail().getValue();
        if (value == null || (taskRuleDetail = value.getTaskRuleDetail()) == null) {
            return;
        }
        new GymRuleDialog.Builder(this.this$0).setRuleData(taskRuleDetail).show();
    }
}
