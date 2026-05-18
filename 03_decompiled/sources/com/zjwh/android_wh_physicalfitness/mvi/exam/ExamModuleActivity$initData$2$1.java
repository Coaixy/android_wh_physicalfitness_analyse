package com.zjwh.android_wh_physicalfitness.mvi.exam;

import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamModuleBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.exam.ExamReadyActivity;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamModuleViewModel;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/exam/ExamModuleActivity$initData$2$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "(Ljava/lang/Long;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamModuleActivity$initData$2$1 implements HttpCallback<Long> {
    final /* synthetic */ ExamModuleActivity this$0;

    public ExamModuleActivity$initData$2$1(ExamModuleActivity examModuleActivity) {
        this.this$0 = examModuleActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        ToastUtil.showSuccessToast(message, false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityExamModuleBinding binding;
        binding = this.this$0.getBinding();
        binding.clSimulate.setEnabled(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable Long result) {
        ExamModuleViewModel viewModel;
        ExamModuleViewModel viewModel2;
        ExamModuleViewModel viewModel3;
        ExamModuleBean.MockExam mockExam;
        long longValue = result != null ? result.longValue() : 0L;
        viewModel = this.this$0.getViewModel();
        ExamModuleBean examModule = viewModel.getExamModule();
        boolean z = longValue - ((examModule == null || (mockExam = examModule.getMockExam()) == null) ? 0L : mockExam.getValidDateEnd()) < 0;
        if (z) {
            ExamReadyActivity.Companion companion = ExamReadyActivity.INSTANCE;
            ExamModuleActivity examModuleActivity = this.this$0;
            viewModel2 = examModuleActivity.getViewModel();
            int parseInt = Integer.parseInt(viewModel2.getExamId());
            viewModel3 = this.this$0.getViewModel();
            ExamModuleBean examModule2 = viewModel3.getExamModule();
            ExamReadyActivity.Companion.start$default(companion, examModuleActivity, parseInt, examModule2 != null ? examModule2.getMockExam() : null, null, 8, null);
        }
        if (z) {
            return;
        }
        ToastUtil.INSTANCE.show("考试已结束");
    }
}
