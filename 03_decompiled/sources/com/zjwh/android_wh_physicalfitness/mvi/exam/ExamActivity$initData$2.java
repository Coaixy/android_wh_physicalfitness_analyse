package com.zjwh.android_wh_physicalfitness.mvi.exam;

import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.ExamRecordAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamBean;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "examBean", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity$initData$2 extends Lambda implements Function1<ExamBean, Unit> {
    final /* synthetic */ ExamActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamActivity$initData$2(ExamActivity examActivity) {
        super(1);
        this.this$0 = examActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ExamBean examBean) {
        invoke2(examBean);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ExamBean examBean) {
        ExamViewModel viewModel;
        ExamAdapter adapter;
        ExamViewModel viewModel2;
        ExamRecordAdapter recordAdapter;
        ExamViewModel viewModel3;
        ActivityExamBinding binding;
        ActivityExamBinding binding2;
        ExamAdapter adapter2;
        Intrinsics.checkNotNullParameter(examBean, "examBean");
        ExamActivity examActivity = this.this$0;
        if (examBean.countDownTime() < 1) {
            AppExtendKt.toast("考试已结束");
            examActivity.finish();
        } else {
            viewModel = examActivity.getViewModel();
            viewModel.injectDownTime(examBean.countDownTime());
        }
        List<ExamBean.Questions> questions = examBean.getQuestions();
        if (questions != null) {
            ExamActivity examActivity2 = this.this$0;
            adapter = examActivity2.getAdapter();
            viewModel2 = examActivity2.getViewModel();
            adapter.setData(questions, viewModel2.getExamUserAnswerMap());
            recordAdapter = examActivity2.getRecordAdapter();
            viewModel3 = examActivity2.getViewModel();
            recordAdapter.setDate(questions, viewModel3.getExamUserAnswerMap());
            binding = examActivity2.getBinding();
            TextView textView = binding.tvProgress;
            binding2 = examActivity2.getBinding();
            int currentItem = binding2.viewPage.getCurrentItem() + 1;
            adapter2 = examActivity2.getAdapter();
            textView.setText(currentItem + "/" + adapter2.getItemCount());
        }
    }
}
