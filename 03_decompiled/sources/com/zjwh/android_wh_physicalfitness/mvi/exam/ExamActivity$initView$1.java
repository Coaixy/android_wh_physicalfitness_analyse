package com.zjwh.android_wh_physicalfitness.mvi.exam;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamBinding;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel$AnswerProcessStatus;", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity$initView$1 extends Lambda implements Function1<ExamViewModel.AnswerProcessStatus, Unit> {
    final /* synthetic */ ExamActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamActivity$initView$1(ExamActivity examActivity) {
        super(1);
        this.this$0 = examActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ExamViewModel.AnswerProcessStatus answerProcessStatus) {
        invoke2(answerProcessStatus);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ExamViewModel.AnswerProcessStatus answerProcessStatus) {
        ActivityExamBinding binding;
        ActivityExamBinding binding2;
        ActivityExamBinding binding3;
        binding = this.this$0.getBinding();
        binding.tvErrorNum.setText(String.valueOf(answerProcessStatus.getErrorNum()));
        binding2 = this.this$0.getBinding();
        binding2.tvPoint.setText(String.valueOf(answerProcessStatus.getScore()));
        binding3 = this.this$0.getBinding();
        binding3.tvRightNum.setText(String.valueOf(answerProcessStatus.getRightNum()));
    }
}
