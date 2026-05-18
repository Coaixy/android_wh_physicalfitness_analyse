package com.zjwh.android_wh_physicalfitness.mvi.exam;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamModuleBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.exam.ExamReadyActivity;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamModuleViewModel;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamModuleActivity$initData$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ExamModuleActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamModuleActivity$initData$3(ExamModuleActivity examModuleActivity) {
        super(0);
        this.this$0 = examModuleActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ExamModuleViewModel viewModel;
        ActivityExamModuleBinding binding;
        ExamModuleViewModel viewModel2;
        ExamModuleViewModel viewModel3;
        viewModel = this.this$0.getViewModel();
        ExamModuleBean examModule = viewModel.getExamModule();
        ExamModuleBean.RealExam realExam = examModule != null ? examModule.getRealExam() : null;
        if ((realExam == null || realExam.getStatus() != 2) && !(realExam != null && realExam.getStatus() == 1 && realExam.getHaveTakenExam())) {
            binding = this.this$0.getBinding();
            binding.clFormal.setEnabled(false);
            viewModel2 = this.this$0.getViewModel();
            ExamModuleViewModel.ExamModule examModule2 = ExamModuleViewModel.ExamModule.Formal;
            final ExamModuleActivity examModuleActivity = this.this$0;
            viewModel2.syncTimestamp(examModule2, new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamModuleActivity$initData$3.1
                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onError(int code, @Nullable String message, @Nullable String data) {
                    ToastUtil.showSuccessToast(message, false);
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onFinished() {
                    ActivityExamModuleBinding binding2;
                    binding2 = ExamModuleActivity.this.getBinding();
                    binding2.clFormal.setEnabled(true);
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onSuccess(@Nullable Long result) {
                    ExamModuleViewModel viewModel4;
                    ExamModuleViewModel viewModel5;
                    ExamModuleViewModel viewModel6;
                    ExamModuleBean.RealExam realExam2;
                    long longValue = result != null ? result.longValue() : 0L;
                    viewModel4 = ExamModuleActivity.this.getViewModel();
                    ExamModuleBean examModule3 = viewModel4.getExamModule();
                    boolean z = longValue - ((examModule3 == null || (realExam2 = examModule3.getRealExam()) == null) ? 0L : realExam2.getEndDate()) < 0;
                    if (z) {
                        ExamReadyActivity.Companion companion = ExamReadyActivity.INSTANCE;
                        ExamModuleActivity examModuleActivity2 = ExamModuleActivity.this;
                        viewModel5 = examModuleActivity2.getViewModel();
                        int parseInt = Integer.parseInt(viewModel5.getExamId());
                        viewModel6 = ExamModuleActivity.this.getViewModel();
                        ExamModuleBean examModule4 = viewModel6.getExamModule();
                        ExamReadyActivity.Companion.start$default(companion, examModuleActivity2, parseInt, null, examModule4 != null ? examModule4.getRealExam() : null, 4, null);
                        ExamModuleActivity.this.finish();
                    }
                    if (z) {
                        return;
                    }
                    ToastUtil.INSTANCE.show("考试已结束");
                }
            });
            return;
        }
        viewModel3 = this.this$0.getViewModel();
        JPushCmdUtils.jumpAppActivity(this.this$0, "https://h5.gxapp.iydsj.com/gxapp/exam/index.html?examId=" + viewModel3.getExamId());
    }
}
