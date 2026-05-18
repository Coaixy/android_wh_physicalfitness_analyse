package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import com.huawei.openalliance.ad.constant.ba;
import com.zjwh.android_wh_physicalfitness.adapter.TrainingDetailAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGymTrainingBinding;
import com.zjwh.android_wh_physicalfitness.entity.GymTrainingData;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.GymTrainingViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", ba.as, "Lcom/zjwh/android_wh_physicalfitness/entity/GymTrainingData;", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingActivity$initObserver$2 extends Lambda implements Function1<GymTrainingData, Unit> {
    final /* synthetic */ GymTrainingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GymTrainingActivity$initObserver$2(GymTrainingActivity gymTrainingActivity) {
        super(1);
        this.this$0 = gymTrainingActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GymTrainingData gymTrainingData) {
        invoke2(gymTrainingData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(GymTrainingData gymTrainingData) {
        ActivityGymTrainingBinding binding;
        GymTrainingViewModel viewModel;
        TrainingDetailAdapter trainingDetailAdapter;
        this.this$0.showComplete();
        binding = this.this$0.getBinding();
        GymTrainingActivity gymTrainingActivity = this.this$0;
        TextView textView = binding.tvSemesterLabel;
        viewModel = gymTrainingActivity.getViewModel();
        textView.setText(viewModel.getMSname() + "，完成情况:");
        binding.tvCompletionCount.setText(String.valueOf(gymTrainingData.getFinishCount()));
        binding.tvTotalCount.setText("/" + gymTrainingData.getTotalCount());
        binding.tvScore.setText(gymTrainingData.getScore() + "分");
        trainingDetailAdapter = this.this$0.trainingAdapter;
        trainingDetailAdapter.setList(gymTrainingData.getSportRecordList());
    }
}
